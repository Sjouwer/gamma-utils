package io.github.sjouwer.gammautils.mobeffect;

import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;

public class ClientEffect extends MobEffect {
    private final String key;
    private final String namespace;

    public ClientEffect(String namespace, String key, MobEffectCategory category, int color) {
        super(category, color);
        this.namespace = namespace;
        this.key = key;
    }

    @Override
    protected @NonNull String getOrCreateDescriptionId() {
        return "effect." + namespace + "." + key;
    }

    public Identifier getSpriteIdentifier() {
        return Identifier.fromNamespaceAndPath(namespace, "mob_effect/" + key);
    }

    public Component getPercentageLiteral() {
        return Component.literal("-%");
    }
}
