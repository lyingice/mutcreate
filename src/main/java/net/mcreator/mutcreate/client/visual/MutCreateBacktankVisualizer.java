package net.mcreator.mutcreate.client.visual;

import dev.engine_room.flywheel.api.visual.BlockEntityVisual;
import dev.engine_room.flywheel.api.visualization.BlockEntityVisualizer;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import net.mcreator.mutcreate.block.MutCreateBacktankBlockEntity;

public enum MutCreateBacktankVisualizer implements BlockEntityVisualizer<MutCreateBacktankBlockEntity> {
    INSTANCE;

    @Override
    public BlockEntityVisual<? super MutCreateBacktankBlockEntity> createVisual(
            VisualizationContext ctx, MutCreateBacktankBlockEntity be, float partialTick) {
        return new MutCreateBacktankVisual(ctx, be, partialTick);
    }

    @Override
    public boolean skipVanillaRender(MutCreateBacktankBlockEntity be) {
        return false;
    }
}