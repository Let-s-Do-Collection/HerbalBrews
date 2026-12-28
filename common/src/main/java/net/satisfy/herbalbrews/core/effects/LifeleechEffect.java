package net.satisfy.herbalbrews.core.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;

public class LifeleechEffect extends MobEffect {
    private static final double RADIUS = 10.0;
    private static final float DAMAGE = 1.0F;
    private static final float MAX_HEAL_PER_PULSE = 4.0F;

    public LifeleechEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x00FF00);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide && entity instanceof Player player && player.isAlive()) {
            float drained = 0.0F;
            for (Monster monster : player.level().getEntitiesOfClass(Monster.class, player.getBoundingBox().inflate(RADIUS), LivingEntity::isAlive)) {
                drained += drain(player, monster);
            }
            if (drained > 0.0F) {
                player.heal(Math.min(drained, MAX_HEAL_PER_PULSE));
            }
        }
        return true;
    }

    private static float drain(Player player, Monster monster) {
        float healthBefore = monster.getHealth();
        monster.setLastHurtByPlayer(player);
        monster.hurt(player.damageSources().magic(), DAMAGE);
        return Math.max(healthBefore - monster.getHealth(), 0.0F);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return duration % (amplifier > 0 ? 80 : 160) == 0;
    }
}
