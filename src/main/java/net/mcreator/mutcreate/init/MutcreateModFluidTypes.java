/*
 * MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.mutcreate.init;

import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.fluids.FluidType;

import net.mcreator.mutcreate.fluid.types.HeavyWaterFluidType;
import net.mcreator.mutcreate.MutcreateMod;

public class MutcreateModFluidTypes {
	public static final DeferredRegister<FluidType> REGISTRY = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, MutcreateMod.MODID);
	public static final DeferredHolder<FluidType, FluidType> HEAVY_WATER_TYPE = REGISTRY.register("heavy_water", () -> new HeavyWaterFluidType());
}