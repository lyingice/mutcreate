/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.mutcreate.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.mutcreate.block.HeavyWaterBlock;
import net.mcreator.mutcreate.MutcreateMod;

public class MutcreateModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(MutcreateMod.MODID);
	public static final DeferredBlock<Block> HEAVY_WATER;
	static {
		HEAVY_WATER = REGISTRY.register("heavy_water", HeavyWaterBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}