package com.muhammedesadcomert.protectmobsfromdaylight.neoforge;

import com.muhammedesadcomert.protectmobsfromdaylight.Constants;
import com.muhammedesadcomert.protectmobsfromdaylight.config.ModConfig;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;

@Mod(Constants.MOD_ID)
public class ProtectMobsFromDayLightNeoForge {
    public ProtectMobsFromDayLightNeoForge() {
        ModConfig.init(FMLPaths.CONFIGDIR.get());
        Constants.LOG.info("{} initialized on NeoForge (mode: {}).", Constants.MOD_NAME, ModConfig.get().getMode());
    }
}
