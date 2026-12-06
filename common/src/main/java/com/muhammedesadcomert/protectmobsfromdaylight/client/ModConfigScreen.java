package com.muhammedesadcomert.protectmobsfromdaylight.client;

import com.muhammedesadcomert.protectmobsfromdaylight.config.FilterMode;
import com.muhammedesadcomert.protectmobsfromdaylight.config.ModConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public final class ModConfigScreen {
    private ModConfigScreen() {
    }

    public static Screen create(Screen parent) {
        ModConfig config = ModConfig.get();

        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("config.protectmobsfromdaylight.title"));

        ConfigCategory general = builder.getOrCreateCategory(
                Component.translatable("config.protectmobsfromdaylight.category.general")
        );

        ConfigEntryBuilder entryBuilder = builder.entryBuilder();

        general.addEntry(entryBuilder.startEnumSelector(
                        Component.translatable("config.protectmobsfromdaylight.mode"),
                        FilterMode.class,
                        config.getMode()
                )
                .setDefaultValue(FilterMode.BLACKLIST)
                .setEnumNameProvider(mode -> Component.translatable(
                        "config.protectmobsfromdaylight.mode." + mode.name().toLowerCase(Locale.ROOT)
                ))
                .setTooltip(Component.translatable("config.protectmobsfromdaylight.mode.tooltip"))
                .setSaveConsumer(config::setMode)
                .build());

        general.addEntry(entryBuilder.startStrList(
                        Component.translatable("config.protectmobsfromdaylight.mobs"),
                        new ArrayList<>(config.getMobs())
                )
                .setDefaultValue(List.of())
                .setExpanded(true)
                .setTooltip(Component.translatable("config.protectmobsfromdaylight.mobs.tooltip"))
                .setCellErrorSupplier(ModConfigScreen::validateMobId)
                .setSaveConsumer(config::setMobs)
                .build());

        builder.setSavingRunnable(ModConfig::save);
        return builder.build();
    }

    private static Optional<Component> validateMobId(String value) {
        String normalized = ModConfig.normalizeEntityId(value);
        if (normalized.isEmpty()) {
            return Optional.of(Component.translatable("config.protectmobsfromdaylight.mobs.error.empty"));
        }
        boolean exists = BuiltInRegistries.ENTITY_TYPE.keySet().stream()
                .anyMatch(key -> key.toString().equals(normalized));
        if (!exists) {
            return Optional.of(Component.translatable("config.protectmobsfromdaylight.mobs.error.unknown", normalized));
        }
        return Optional.empty();
    }
}
