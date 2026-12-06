package com.muhammedesadcomert.protectmobsfromdaylight.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonParseException;
import com.muhammedesadcomert.protectmobsfromdaylight.Constants;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Mob;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class ModConfig {
    private static final long RELOAD_CHECK_INTERVAL_MS = 1000L;
    private static final Gson GSON = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(FilterMode.class, (JsonDeserializer<FilterMode>) (json, typeOfT, context) -> {
                if (json == null || json.isJsonNull()) {
                    return FilterMode.BLACKLIST;
                }
                String raw = json.getAsString().trim().toUpperCase(Locale.ROOT);
                try {
                    return FilterMode.valueOf(raw);
                } catch (IllegalArgumentException e) {
                    Constants.LOG.warn("Unknown filter mode '{}', defaulting to BLACKLIST.", raw);
                    return FilterMode.BLACKLIST;
                }
            })
            .create();

    private static Path configPath = Path.of("config", Constants.MOD_ID + ".json");
    private static volatile ModConfig instance = new ModConfig();
    private static volatile long lastKnownModifiedMs = -1L;
    private static volatile long lastCheckMs = 0L;

    private FilterMode mode = FilterMode.BLACKLIST;
    private List<String> mobs = new ArrayList<>();
    private transient Set<String> normalizedMobs = Set.of();

    public static void init(Path configDir) {
        configPath = configDir.resolve(Constants.MOD_ID + ".json");
        load();
    }

    public static ModConfig get() {
        return instance;
    }

    public static synchronized void load() {
        if (Files.exists(configPath)) {
            try (Reader reader = Files.newBufferedReader(configPath, StandardCharsets.UTF_8)) {
                ModConfig loaded = GSON.fromJson(reader, ModConfig.class);
                if (loaded != null) {
                    loaded.sanitize();
                    instance = loaded;
                    lastKnownModifiedMs = Files.getLastModifiedTime(configPath).toMillis();
                    return;
                }
            } catch (IOException | JsonParseException e) {
                Constants.LOG.error("Failed to read config from {}, using defaults.", configPath, e);
            }
        }
        ModConfig defaults = new ModConfig();
        defaults.sanitize();
        instance = defaults;
        save();
    }

    public static synchronized void save() {
        instance.sanitize();
        try {
            if (configPath.getParent() != null) {
                Files.createDirectories(configPath.getParent());
            }
            try (Writer writer = Files.newBufferedWriter(configPath, StandardCharsets.UTF_8)) {
                GSON.toJson(instance, writer);
            }
            lastKnownModifiedMs = Files.getLastModifiedTime(configPath).toMillis();
        } catch (IOException e) {
            Constants.LOG.error("Failed to save config to {}.", configPath, e);
        }
    }

    private static void reloadIfChanged() {
        long now = System.currentTimeMillis();
        if (now - lastCheckMs < RELOAD_CHECK_INTERVAL_MS) {
            return;
        }
        lastCheckMs = now;
        try {
            if (Files.exists(configPath)) {
                long modified = Files.getLastModifiedTime(configPath).toMillis();
                if (modified != lastKnownModifiedMs) {
                    load();
                    Constants.LOG.info("Reloaded config from {} (mode: {}, mobs: {}).",
                            configPath, instance.getMode(), instance.getMobs().size());
                }
            }
        } catch (IOException ignored) {
        }
    }

    public FilterMode getMode() {
        return mode;
    }

    public void setMode(FilterMode mode) {
        this.mode = mode != null ? mode : FilterMode.BLACKLIST;
    }

    public List<String> getMobs() {
        return Collections.unmodifiableList(mobs);
    }

    public void setMobs(List<String> mobs) {
        this.mobs = mobs != null ? new ArrayList<>(mobs) : new ArrayList<>();
        sanitize();
    }

    public boolean shouldProtect(Mob mob) {
        reloadIfChanged();
        ModConfig current = instance;
        String entityId = BuiltInRegistries.ENTITY_TYPE.getKey(mob.getType()).toString();
        boolean listed = current.normalizedMobs.contains(entityId);
        return current.mode == FilterMode.WHITELIST ? listed : !listed;
    }

    public static String normalizeEntityId(String raw) {
        if (raw == null) {
            return "";
        }
        String trimmed = raw.trim().toLowerCase(Locale.ROOT);
        if (trimmed.isEmpty()) {
            return "";
        }
        return trimmed.contains(":") ? trimmed : "minecraft:" + trimmed;
    }

    private void sanitize() {
        if (mode == null) {
            mode = FilterMode.BLACKLIST;
        }
        Set<String> cleaned = new LinkedHashSet<>();
        if (mobs != null) {
            for (String entry : mobs) {
                String normalized = normalizeEntityId(entry);
                if (!normalized.isEmpty()) {
                    cleaned.add(normalized);
                }
            }
        }
        this.mobs = new ArrayList<>(cleaned);
        this.normalizedMobs = Set.copyOf(cleaned);
    }
}
