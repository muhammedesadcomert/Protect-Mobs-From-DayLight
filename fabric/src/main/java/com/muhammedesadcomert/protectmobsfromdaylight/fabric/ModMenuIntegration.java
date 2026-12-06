package com.muhammedesadcomert.protectmobsfromdaylight.fabric;

import com.muhammedesadcomert.protectmobsfromdaylight.client.ModConfigScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (FabricLoader.getInstance().isModLoaded("cloth-config")
                || FabricLoader.getInstance().isModLoaded("cloth-config2")) {
            return ModConfigScreen::create;
        }
        return parent -> null;
    }
}
