package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlock;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class DebrisLogWaterWheelBlock extends WaterWheelBlock {

    public DebrisLogWaterWheelBlock(Properties properties) {
        super(properties);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Class<WaterWheelBlockEntity> getBlockEntityClass() {
        return (Class<WaterWheelBlockEntity>) (Class<?>) DebrisLogWaterWheelBlockEntity.class;
    }

    @Override
    @SuppressWarnings("unchecked")
    public BlockEntityType<? extends WaterWheelBlockEntity> getBlockEntityType() {
        return (BlockEntityType<? extends WaterWheelBlockEntity>) (BlockEntityType<?>) MutCBlockEntities.DEBRIS_LOG_WATER_WHEEL.get();
    }
}