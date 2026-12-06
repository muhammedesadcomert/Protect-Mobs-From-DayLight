package com.muhammedesadcomert.protectmobsfromdaylight.neoforge;

import com.muhammedesadcomert.protectmobsfromdaylight.Constants;
import com.muhammedesadcomert.protectmobsfromdaylight.client.ModConfigScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class ProtectMobsFromDayLightNeoForgeClient {
    public ProtectMobsFromDayLightNeoForgeClient(ModContainer container) {
        if (ModList.get().isLoaded("cloth_config")) {
            container.registerExtensionPoint(
                    IConfigScreenFactory.class,
                    (minecraft, parent) -> ModConfigScreen.create(parent)
            );
        }
    }
}
