package net.mcreator.mutcreate.client.visual;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import dev.engine_room.flywheel.api.visual.BlockEntityVisual;
import dev.engine_room.flywheel.api.visualization.BlockEntityVisualizer;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;

public enum GenericLargeWaterWheelVisualizer implements BlockEntityVisualizer<WaterWheelBlockEntity> {
    INSTANCE;

    @Override
    public BlockEntityVisual<? super WaterWheelBlockEntity> createVisual(VisualizationContext ctx, WaterWheelBlockEntity be, float partialTick) {
        return new GenericLargeWaterWheelVisual(ctx, be, partialTick);
    }

    @Override
    public boolean skipVanillaRender(WaterWheelBlockEntity be) {
        return false;
    }
}