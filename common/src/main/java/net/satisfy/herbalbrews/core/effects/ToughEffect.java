package net.satisfy.herbalbrews.core.effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ToughEffect extends MobEffect {
    private static final float HEALTH_THRESHOLD = 8.0F;
    private static final int PROTECTION_TICKS = 100;

    private final Map<UUID, Long> lastTriggered = new HashMap<>();

    public ToughEffect() {
        super(MobEffectCategory.NEUTRAL, 0x00FF00);
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide && entity instanceof Player player && player.isAlive() && !player.isCreative()
                && player.getHealth() <= HEALTH_THRESHOLD && isReady(player, amplifier)) {
            lastTriggered.put(player.getUUID(), player.level().getGameTime());
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, PROTECTION_TICKS, 1, false, false, false));
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, PROTECTION_TICKS, 1, false, false, false));
        }
        return true;
    }

    private boolean isReady(Player player, int amplifier) {
        Long last = lastTriggered.get(player.getUUID());
        if (last == null) return true;
        long elapsed = player.level().getGameTime() - last;
        int pauseTicks = amplifier > 0 ? 200 : 400;
        return elapsed < 0 || elapsed >= PROTECTION_TICKS + pauseTicks;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}
