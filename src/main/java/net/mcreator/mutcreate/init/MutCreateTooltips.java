package net.mcreator.mutcreate.init;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.TooltipModifier;
import net.createmod.catnip.lang.FontHelper;
import net.mcreator.mutcreate.init.IdeaContext.MutCItems;

public class MutCreateTooltips {
    public static void register() {
        TooltipModifier modifier = new ItemDescription.Modifier(
                AllItems.NETHERITE_BACKTANK.get(),  // 用原版物品获取翻译 key
                FontHelper.Palette.STANDARD_CREATE
        );
        TooltipModifier modifier2 = new ItemDescription.Modifier(
                AllItems.COPPER_BACKTANK.get(),  // 用原版物品获取翻译 key
                FontHelper.Palette.STANDARD_CREATE
        );
        TooltipModifier helmetmodifier = new ItemDescription.Modifier(
                AllItems.NETHERITE_DIVING_HELMET.get(), FontHelper.Palette.STANDARD_CREATE);
        TooltipModifier helmetmodifier2 = new ItemDescription.Modifier(
                AllItems.COPPER_DIVING_HELMET.get(), FontHelper.Palette.STANDARD_CREATE);
        TooltipModifier bootsmodifier = new ItemDescription.Modifier(
                AllItems.NETHERITE_DIVING_BOOTS.get(), FontHelper.Palette.STANDARD_CREATE);
        TooltipModifier bootsmodifier2 = new ItemDescription.Modifier(
                AllItems.COPPER_DIVING_BOOTS.get(), FontHelper.Palette.STANDARD_CREATE);
        TooltipModifier.REGISTRY.register(MutCItems.NETHERITE_COPPER_BACKTANK.get(), modifier);
        TooltipModifier.REGISTRY.register(MutCItems.STEEL_BACKTANK.get(), modifier);
        TooltipModifier.REGISTRY.register(MutCItems.ADVANCED_STEEL_BACKTANK.get(), modifier);
        TooltipModifier.REGISTRY.register(MutCItems.IRON_BACKTANK.get(), modifier2);
        TooltipModifier.REGISTRY.register(MutcreateModItems.NETHERITE_COPPER_DIVING_BOOTS.get(), bootsmodifier);
        TooltipModifier.REGISTRY.register(MutcreateModItems.NETHERITE_COPPER_DIVING_HELMET.get(), helmetmodifier);
        TooltipModifier.REGISTRY.register(MutcreateModItems.STEEL_DIVING_BOOTS.get(), bootsmodifier);
        TooltipModifier.REGISTRY.register(MutcreateModItems.STEEL_DIVING_HELMET.get(), helmetmodifier);
        TooltipModifier.REGISTRY.register(MutcreateModItems.ADVANCED_STEEL_DIVING_BOOTS.get(), bootsmodifier);
        TooltipModifier.REGISTRY.register(MutcreateModItems.ADVANCED_STEEL_DIVING_HELMET.get(), helmetmodifier);
        TooltipModifier.REGISTRY.register(MutcreateModItems.IRON_DIVING_BOOTS.get(), bootsmodifier2);
        TooltipModifier.REGISTRY.register(MutcreateModItems.IRON_DIVING_HELMET.get(), helmetmodifier2);
    }
}