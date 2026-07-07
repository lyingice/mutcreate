package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class DebrisLogWaterWheelBlockEntity extends WaterWheelBlockEntity {

    public DebrisLogWaterWheelBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public DebrisLogWaterWheelBlockEntity(BlockPos pos, BlockState state) {
        super(MutCBlockEntities.DEBRIS_LOG_WATER_WHEEL.get(), pos, state);
    }
    @Override
    public float calculateAddedStressCapacity() {
        return 96.0f;
    }
}