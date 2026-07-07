/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.mutcreate.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.fluids.capability.wrappers.FluidBucketWrapper;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.Item;

import net.mcreator.mutcreate.item.SteelDivingItem;
import net.mcreator.mutcreate.item.NetheriteCopperDivingItem;
import net.mcreator.mutcreate.item.IronDivingItem;
import net.mcreator.mutcreate.item.HeavyWaterItem;
import net.mcreator.mutcreate.item.AdvancedSteelDivingItem;
import net.mcreator.mutcreate.MutcreateMod;

@EventBusSubscriber
public class MutcreateModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(MutcreateMod.MODID);
	public static final DeferredItem<Item> NETHERITE_COPPER_DIVING_HELMET;
	public static final DeferredItem<Item> NETHERITE_COPPER_DIVING_BOOTS;
	public static final DeferredItem<Item> STEEL_DIVING_HELMET;
	public static final DeferredItem<Item> STEEL_DIVING_BOOTS;
	public static final DeferredItem<Item> IRON_DIVING_HELMET;
	public static final DeferredItem<Item> IRON_DIVING_BOOTS;
	public static final DeferredItem<Item> ADVANCED_STEEL_DIVING_HELMET;
	public static final DeferredItem<Item> ADVANCED_STEEL_DIVING_BOOTS;
	public static final DeferredItem<Item> HEAVY_WATER_BUCKET;
	static {
		NETHERITE_COPPER_DIVING_HELMET = REGISTRY.register("netherite_copper_diving_helmet", NetheriteCopperDivingItem.Helmet::new);
		NETHERITE_COPPER_DIVING_BOOTS = REGISTRY.register("netherite_copper_diving_boots", NetheriteCopperDivingItem.Boots::new);
		STEEL_DIVING_HELMET = REGISTRY.register("steel_diving_helmet", SteelDivingItem.Helmet::new);
		STEEL_DIVING_BOOTS = REGISTRY.register("steel_diving_boots", SteelDivingItem.Boots::new);
		IRON_DIVING_HELMET = REGISTRY.register("iron_diving_helmet", IronDivingItem.Helmet::new);
		IRON_DIVING_BOOTS = REGISTRY.register("iron_diving_boots", IronDivingItem.Boots::new);
		ADVANCED_STEEL_DIVING_HELMET = REGISTRY.register("advanced_steel_diving_helmet", AdvancedSteelDivingItem.Helmet::new);
		ADVANCED_STEEL_DIVING_BOOTS = REGISTRY.register("advanced_steel_diving_boots", AdvancedSteelDivingItem.Boots::new);
		HEAVY_WATER_BUCKET = REGISTRY.register("heavy_water_bucket", HeavyWaterItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	@SubscribeEvent
	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerItem(Capabilities.FluidHandler.ITEM, (stack, context) -> new FluidBucketWrapper(stack), HEAVY_WATER_BUCKET.get());
	}
}