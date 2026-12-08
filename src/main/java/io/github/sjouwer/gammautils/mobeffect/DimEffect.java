package io.github.sjouwer.gammautils.mobeffect;

import io.github.sjouwer.gammautils.GammaManager;
import io.github.sjouwer.gammautils.GammaUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectCategory;

public class DimEffect extends ClientEffect {
    private static final String KEY = "dim";

    protected DimEffect() {
        super(GammaUtils.NAMESPACE, KEY, MobEffectCategory.HARMFUL, 0);
    }

    @Override
    public Component getPercentageLiteral() {
        int percentage = GammaManager.getGammaPercentage();
        return Component.literal(percentage + "%");
    }
}
