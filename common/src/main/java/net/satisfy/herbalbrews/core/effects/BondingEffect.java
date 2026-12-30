package net.satisfy.herbalbrews.core.effects;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class BondingEffect extends MobEffect {
    private static final double RADIUS = 10.0;
    private static final float HEAL_AMOUNT = 2.0F;

    public BondingEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x00FF00);
    }

    @Override
    public void onEffectStarted(LivingEntity entity, int amplifier) {
        super.onEffectStarted(entity, amplifier);
        MobEffectInstance self = entity.getEffect(holder());
        if (!entity.level().isClientSide && self != null) {
            entity.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, self.getDuration(), 0, false, false, false));
        }
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide && entity instanceof Player player && player.isAlive() && hasBondedCompanion(player)) {
            player.heal(HEAL_AMOUNT);
        }
        return true;
    }

    private boolean hasBondedCompanion(Player player) {
        return !player.level().getEntitiesOfClass(Player.class, player.getBoundingBox().inflate(RADIUS),
                other -> other != player && other.isAlive() && !other.isSpectator() && other.hasEffect(holder())).isEmpty();
    }

    private Holder<MobEffect> holder() {
        return BuiltInRegistries.MOB_EFFECT.wrapAsHolder(this);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % (amplifier > 0 ? 60 : 100) == 0;
    }
}
