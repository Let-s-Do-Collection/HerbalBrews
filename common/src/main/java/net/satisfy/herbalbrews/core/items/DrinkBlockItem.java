package net.satisfy.herbalbrews.core.items;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.satisfy.foundation.food.EffectTooltips;
import net.satisfy.foundation.food.PlaceableDrinkItem;

import java.util.List;
import java.util.function.Supplier;

public class DrinkBlockItem extends PlaceableDrinkItem {
    private final Supplier<MobEffectInstance> defaultEffect;

    public DrinkBlockItem(Block block, Properties settings, Supplier<MobEffectInstance> defaultEffect) {
        super(block, settings.stacksTo(16));
        this.defaultEffect = defaultEffect;
        crouchToPlace().container(() -> Items.GLASS_BOTTLE);
    }

    public PotionContents getDrinkContents(ItemStack stack) {
        PotionContents contents = stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY);
        return contents.hasEffects() ? contents : contents.withEffectAdded(defaultEffect.get());
    }

    @Override
    protected void applyEffects(ItemStack stack, Level level, LivingEntity user) {
        getDrinkContents(stack).forEachEffect(user::addEffect);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext tooltipContext, List<Component> tooltip, TooltipFlag context) {
        ItemStack displayed = stack.copy();
        displayed.set(DataComponents.POTION_CONTENTS, getDrinkContents(stack));
        EffectTooltips.append(displayed, tooltipContext, tooltip);
        tooltip.add(Component.empty());
        tooltip.add(Component.translatable("tooltip.herbalbrews.canbeplaced").withStyle(ChatFormatting.GRAY));
    }
}
