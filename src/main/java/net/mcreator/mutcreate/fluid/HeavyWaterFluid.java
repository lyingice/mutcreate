package net.mcreator.mutcreate.fluid;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.ParticleOptions;

import net.mcreator.mutcreate.init.MutcreateModItems;
import net.mcreator.mutcreate.init.MutcreateModFluids;
import net.mcreator.mutcreate.init.MutcreateModFluidTypes;
import net.mcreator.mutcreate.init.MutcreateModBlocks;

public abstract class HeavyWaterFluid extends BaseFlowingFluid {
	public static final BaseFlowingFluid.Properties PROPERTIES = new BaseFlowingFluid.Properties(() -> MutcreateModFluidTypes.HEAVY_WATER_TYPE.get(), () -> MutcreateModFluids.HEAVY_WATER.get(), () -> MutcreateModFluids.FLOWING_HEAVY_WATER.get())
			.explosionResistance(100f).tickRate(15).bucket(() -> MutcreateModItems.HEAVY_WATER_BUCKET.get()).block(() -> (LiquidBlock) MutcreateModBlocks.HEAVY_WATER.get());

	private HeavyWaterFluid() {
		super(PROPERTIES);
	}

	@Override
	public ParticleOptions getDripParticle() {
		return ParticleTypes.ASH;
	}

	public static class Source extends HeavyWaterFluid {
		public int getAmount(FluidState state) {
			return 8;
		}

		public boolean isSource(FluidState state) {
			return true;
		}
	}

	public static class Flowing extends HeavyWaterFluid {
		protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
			super.createFluidStateDefinition(builder);
			builder.add(LEVEL);
		}

		public int getAmount(FluidState state) {
			return state.getValue(LEVEL);
		}

		public boolean isSource(FluidState state) {
			return false;
		}
	}
}