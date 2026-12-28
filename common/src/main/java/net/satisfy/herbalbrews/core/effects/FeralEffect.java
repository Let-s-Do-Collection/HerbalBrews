package net.satisfy.herbalbrews.core.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.satisfy.herbalbrews.core.util.HerbalBrewsIdentifier;

public class FeralEffect extends MobEffect {
    public FeralEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x00FF00);
        addAttributeModifier(Attributes.ATTACK_DAMAGE, HerbalBrewsIdentifier.identifier("effect.feral.attack_damage"), 3.0, AttributeModifier.Operation.ADD_VALUE);
        addAttributeModifier(Attributes.MAX_HEALTH, HerbalBrewsIdentifier.identifier("effect.feral.max_health"), 4.0, AttributeModifier.Operation.ADD_VALUE);
    }
}
