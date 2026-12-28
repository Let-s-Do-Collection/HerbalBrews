package net.satisfy.herbalbrews.core.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class DeeprushEffect extends MobEffect {
    private static final int MAX_HASTE_AMPLIFIER = 2;

    public DeeprushEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x00FF00);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide && entity instanceof Player player && player.isAlive()) {
            int hasteAmplifier = Math.min(getHasteAmplifier(player.getBlockY()) + amplifier, MAX_HASTE_AMPLIFIER);
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 40, hasteAmplifier, false, false, false));
        }
        return true;
    }

    private static int getHasteAmplifier(int y) {
        if (y >= 50) return 0;
        return y >= 0 ? 1 : 2;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 20 == 0;
    }
}
