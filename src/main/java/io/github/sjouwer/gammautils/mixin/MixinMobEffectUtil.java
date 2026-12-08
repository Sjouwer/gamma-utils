package io.github.sjouwer.gammautils.mixin;

import io.github.sjouwer.gammautils.mobeffect.ClientEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEffectUtil.class)
public class MixinMobEffectUtil {

    /**
     * Mixin to show the gamma or night vision percentage instead of the MobEffect duration
     */
    @Inject(method = "formatDuration", at = @At(value = "HEAD"), cancellable = true)
    private static void getPercentageText(MobEffectInstance instance, float multiplier, float tickRate, CallbackInfoReturnable<Component> info) {
        if ((instance.getEffect().value() instanceof ClientEffect clientEffect)) {
            info.setReturnValue(clientEffect.getPercentageLiteral());
        }
    }
}
