package com.muhammedesadcomert.protectmobsfromdaylight.fabric;

import com.muhammedesadcomert.protectmobsfromdaylight.Constants;
import com.muhammedesadcomert.protectmobsfromdaylight.config.ModConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class ProtectMobsFromDayLightFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ModConfig.init(FabricLoader.getInstance().getConfigDir());
        Constants.LOG.info("{} initialized on Fabric (mode: {}).", Constants.MOD_NAME, ModConfig.get().getMode());
    }
}
