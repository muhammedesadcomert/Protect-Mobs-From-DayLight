package com.muhammedesadcomert.protectmobsfromdaylight.mixin;

import com.muhammedesadcomert.protectmobsfromdaylight.config.ModConfig;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public abstract class MobMixin {
    @Inject(method = "isSunBurnTick()Z", at = @At("HEAD"), cancellable = true)
    private void protectmobsfromdaylight$preventSunBurn(CallbackInfoReturnable<Boolean> cir) {
        if (ModConfig.get().shouldProtect((Mob) (Object) this)) {
            cir.setReturnValue(false);
        }
    }
}
