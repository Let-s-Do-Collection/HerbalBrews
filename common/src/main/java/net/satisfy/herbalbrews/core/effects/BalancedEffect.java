package net.satisfy.herbalbrews.core.effects;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class BalancedEffect extends MobEffect {
    private static final float ABSORPTION_AMOUNT = 8.0F;
    private static final int ABSORPTION_AMPLIFIER = 1;

    public BalancedEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x00FF00);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide && entity instanceof Player player && player.isAlive()
                && player.getAbsorptionAmount() < ABSORPTION_AMOUNT && hasRested(player, amplifier)) {
            MobEffectInstance self = player.getEffect(BuiltInRegistries.MOB_EFFECT.wrapAsHolder(this));
            if (self != null) {
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, self.getDuration(), ABSORPTION_AMPLIFIER, false, false, true));
            }
        }
        return true;
    }

    private static boolean hasRested(Player player, int amplifier) {
        int restTicks = amplifier > 0 ? 100 : 200;
        return player.level().getGameTime() - player.lastDamageStamp >= restTicks;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % 20 == 0;
    }
}
