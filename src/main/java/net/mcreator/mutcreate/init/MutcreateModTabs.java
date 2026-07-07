/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.mutcreate.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;

import net.mcreator.mutcreate.MutcreateMod;

public class MutcreateModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MutcreateMod.MODID);
	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MUT_CREATE = REGISTRY.register("mut_create",
			() -> CreativeModeTab.builder().title(Component.translatable("item_group.mutcreate.mut_create")).icon(() -> new ItemStack(MutcreateModItems.STEEL_DIVING_HELMET.get())).displayItems((parameters, tabData) -> {
				tabData.accept(MutcreateModItems.NETHERITE_COPPER_DIVING_HELMET.get());
				tabData.accept(MutcreateModItems.NETHERITE_COPPER_DIVING_BOOTS.get());
				tabData.accept(MutcreateModItems.STEEL_DIVING_HELMET.get());
				tabData.accept(MutcreateModItems.STEEL_DIVING_BOOTS.get());
				tabData.accept(MutcreateModItems.IRON_DIVING_HELMET.get());
				tabData.accept(MutcreateModItems.IRON_DIVING_BOOTS.get());
				tabData.accept(MutcreateModItems.ADVANCED_STEEL_DIVING_HELMET.get());
				tabData.accept(MutcreateModItems.ADVANCED_STEEL_DIVING_BOOTS.get());
				tabData.accept(MutcreateModItems.HEAVY_WATER_BUCKET.get());
			}).build());
}