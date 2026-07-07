package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.mcreator.mutcreate.util.WaterWheelFluidConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class ObsidianWaterWheelBlockEntity extends WaterWheelBlockEntity {

    public ObsidianWaterWheelBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public ObsidianWaterWheelBlockEntity(BlockPos pos, BlockState state) {
        super(MutCBlockEntities.OBSIDIAN_WATER_WHEEL.get(), pos, state);
    }
    @Override
    public float getGeneratedSpeed() {
        WaterWheelFluidConfig.FluidBonus bonus = WaterWheelFluidConfig.getBonus(this);
        float multiplier = bonus != null ? bonus.speedMultiplier() : 1.0f;
        return Mth.clamp(flowScore, -1, 1) * 8 * multiplier / getSize();
    }

    @Override
    public float calculateAddedStressCapacity() {
        WaterWheelFluidConfig.FluidBonus bonus = WaterWheelFluidConfig.getBonus(this);
        float multiplier = bonus != null ? bonus.stressMultiplier() : 1.0f;
        return 64.0f * multiplier;
    }
}