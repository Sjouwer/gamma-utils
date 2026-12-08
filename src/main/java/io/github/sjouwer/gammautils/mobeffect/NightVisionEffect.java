package io.github.sjouwer.gammautils.mobeffect;

import io.github.sjouwer.gammautils.GammaUtils;
import io.github.sjouwer.gammautils.NightVisionManager;
import io.github.sjouwer.gammautils.config.ModConfig;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffectCategory;

public class NightVisionEffect extends ClientEffect {
    private static final String KEY = "night_vision";
    private static final ModConfig config = GammaUtils.getConfig();

    protected NightVisionEffect() {
        super(GammaUtils.NAMESPACE, KEY, MobEffectCategory.BENEFICIAL, 0);
    }

    @Override
    public Identifier getSpriteIdentifier() {
        String namespace = config.nightVision.isVanillaIconEnabled() ? "minecraft" : GammaUtils.NAMESPACE;
        return Identifier.fromNamespaceAndPath(namespace, "mob_effect/" + KEY);
    }

    @Override
    public Component getPercentageLiteral() {
        int percentage = NightVisionManager.getNightVisionPercentage();
        return Component.literal(percentage + "%");
    }
}
