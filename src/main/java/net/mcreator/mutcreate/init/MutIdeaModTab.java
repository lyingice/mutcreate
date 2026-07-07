package net.mcreator.mutcreate.init;

import net.mcreator.mutcreate.MutcreateMod;
import net.mcreator.mutcreate.init.IdeaContext.MutCItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = "mutcreate", value = Dist.CLIENT)
public class MutIdeaModTab {

    @SubscribeEvent
    public static void buildContents(BuildCreativeModeTabContentsEvent event) {
        // 获取 MCR 创建的标签页
        ResourceKey<CreativeModeTab> mutCreateTab = ResourceKey.create(
                Registries.CREATIVE_MODE_TAB,
                ResourceLocation.fromNamespaceAndPath("mutcreate", "mut_create")
        );
        if (event.getTabKey() == mutCreateTab) {
            event.accept(MutCItems.NETHERITE_COPPER_BACKTANK.get());
            event.accept(MutCItems.STEEL_BACKTANK.get());
            event.accept(MutCItems.IRON_BACKTANK.get());
            event.accept(MutCItems.ADVANCED_STEEL_BACKTANK.get());
            event.accept(MutCItems.DEBRIS_LOG_WATER_WHEEL.get());
            event.accept(MutCItems.LARGE_DEBRIS_LOG_WATER_WHEEL.get());
            event.accept(MutCItems.OBSIDIAN_WATER_WHEEL.get());
            event.accept(MutCItems.LARGE_OBSIDIAN_WATER_WHEEL.get());
            event.accept(MutCItems.STEEL_WATER_WHEEL.get());
            event.accept(MutCItems.GILDING_WATER_WHEEL.get());
            event.accept(MutCItems.BLUE_DIAMOND_WATER_WHEEL.get());
            //event.accept(MutCItems..get());
        }
    }
}