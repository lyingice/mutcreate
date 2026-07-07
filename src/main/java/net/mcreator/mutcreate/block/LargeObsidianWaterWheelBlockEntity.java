package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.LargeWaterWheelBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.mcreator.mutcreate.util.WaterWheelFluidConfig;
import net.mcreator.mutcreate.util.WaterWheelFluidConfig.FluidBonus;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

public class LargeObsidianWaterWheelBlockEntity extends LargeWaterWheelBlockEntity {

    public LargeObsidianWaterWheelBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public LargeObsidianWaterWheelBlockEntity(BlockPos pos, BlockState state) {
        super(MutCBlockEntities.LARGE_OBSIDIAN_WATER_WHEEL.get(), pos, state);
    }

    @Override
    public float getGeneratedSpeed() {
        FluidBonus bonus = getFluidBonus();
        float multiplier = bonus != null ? bonus.speedMultiplier() : 1.0f;
        return Mth.clamp(flowScore, -1, 1) * 4 * multiplier / getSize();
    }

    @Override
    public float calculateAddedStressCapacity() {
        FluidBonus bonus = getFluidBonus();
        float multiplier = bonus != null ? bonus.stressMultiplier() : 1.0f;
        return 1024.0f * multiplier;
    }

    private FluidBonus getFluidBonus() {
        for (BlockPos offset : getOffsetsToCheck()) {
            FluidState fluid = level.getFluidState(worldPosition.offset(offset));
            for (FluidBonus bonus : WaterWheelFluidConfig.all()) {
                if (bonus.wheelClass() != null && !bonus.wheelClass().isInstance(getBlockState().getBlock())) continue;
                if (bonus.matches(fluid)) return bonus;
            }
        }
        return null;
    }
}