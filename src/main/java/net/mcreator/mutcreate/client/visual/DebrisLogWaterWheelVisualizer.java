package net.mcreator.mutcreate.client.visual;

import dev.engine_room.flywheel.api.visual.BlockEntityVisual;
import dev.engine_room.flywheel.api.visualization.BlockEntityVisualizer;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import net.mcreator.mutcreate.block.DebrisLogWaterWheelBlockEntity;

public enum DebrisLogWaterWheelVisualizer implements BlockEntityVisualizer<DebrisLogWaterWheelBlockEntity> {
    INSTANCE;

    @Override
    public BlockEntityVisual<? super DebrisLogWaterWheelBlockEntity> createVisual(
            VisualizationContext ctx, DebrisLogWaterWheelBlockEntity be, float partialTick) {
        return new DebrisLogWaterWheelVisual(ctx, be, partialTick);
    }

    @Override
    public boolean skipVanillaRender(DebrisLogWaterWheelBlockEntity be) {
        return true;
    }
}