/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.mutcreate.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.ItemBlockRenderTypes;

import net.mcreator.mutcreate.fluid.HeavyWaterFluid;
import net.mcreator.mutcreate.MutcreateMod;

public class MutcreateModFluids {
	public static final DeferredRegister<Fluid> REGISTRY = DeferredRegister.create(BuiltInRegistries.FLUID, MutcreateMod.MODID);
	public static final DeferredHolder<Fluid, FlowingFluid> HEAVY_WATER = REGISTRY.register("heavy_water", () -> new HeavyWaterFluid.Source());
	public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_HEAVY_WATER = REGISTRY.register("flowing_heavy_water", () -> new HeavyWaterFluid.Flowing());

	@EventBusSubscriber(Dist.CLIENT)
	public static class FluidsClientSideHandler {
		@SubscribeEvent
		public static void clientSetup(FMLClientSetupEvent event) {
			ItemBlockRenderTypes.setRenderLayer(HEAVY_WATER.get(), RenderType.translucent());
			ItemBlockRenderTypes.setRenderLayer(FLOWING_HEAVY_WATER.get(), RenderType.translucent());
		}
	}
}