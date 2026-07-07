package net.mcreator.mutcreate.client.visual;

import dev.engine_room.flywheel.api.visual.BlockEntityVisual;
import dev.engine_room.flywheel.api.visualization.BlockEntityVisualizer;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import net.mcreator.mutcreate.block.LargeDebrisLogWaterWheelBlockEntity;

public enum LargeDebrisLogWaterWheelVisualizer implements BlockEntityVisualizer<LargeDebrisLogWaterWheelBlockEntity> {
    INSTANCE;

    @Override
    public BlockEntityVisual<? super LargeDebrisLogWaterWheelBlockEntity> createVisual(
            VisualizationContext ctx, LargeDebrisLogWaterWheelBlockEntity be, float partialTick) {
        return new LargeDebrisLogWaterWheelVisual(ctx, be, partialTick);
    }

    @Override
    public boolean skipVanillaRender(LargeDebrisLogWaterWheelBlockEntity be) {
        return true;
    }
}