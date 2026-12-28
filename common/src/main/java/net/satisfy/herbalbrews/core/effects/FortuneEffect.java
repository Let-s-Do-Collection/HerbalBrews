package net.satisfy.herbalbrews.core.effects;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.satisfy.herbalbrews.core.util.HerbalBrewsIdentifier;

import java.util.function.BiConsumer;

public class FortuneEffect extends MobEffect {
    public FortuneEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x00FF00);
        addAttributeModifier(Attributes.LUCK, HerbalBrewsIdentifier.identifier("effect.fortune.luck"), 1.0, AttributeModifier.Operation.ADD_VALUE);
    }

    @Override
    public void addAttributeModifiers(AttributeMap attributeMap, int amplifier) {
        super.addAttributeModifiers(attributeMap, amplifier + 1);
    }

    @Override
    public void createModifiers(int amplifier, BiConsumer<Holder<Attribute>, AttributeModifier> consumer) {
        super.createModifiers(amplifier + 1, consumer);
    }
}
