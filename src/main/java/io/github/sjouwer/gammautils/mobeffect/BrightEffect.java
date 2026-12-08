package io.github.sjouwer.gammautils.mobeffect;

import io.github.sjouwer.gammautils.GammaManager;
import io.github.sjouwer.gammautils.GammaUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectCategory;

public class BrightEffect extends ClientEffect {
    private static final String KEY = "bright";

    protected BrightEffect() {
        super(GammaUtils.NAMESPACE, KEY, MobEffectCategory.BENEFICIAL, 0);
    }

    @Override
    public Component getPercentageLiteral() {
        int percentage = GammaManager.getGammaPercentage();
        return Component.literal(percentage + "%");
    }
}
