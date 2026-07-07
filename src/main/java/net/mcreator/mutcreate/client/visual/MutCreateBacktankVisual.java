package net.mcreator.mutcreate.client.visual;

import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.model.Models;
import net.mcreator.mutcreate.block.MutCreateBacktankBlockEntity;
import net.mcreator.mutcreate.client.renderer.BacktankRenderer;

public class MutCreateBacktankVisual extends SingleAxisRotatingVisual<MutCreateBacktankBlockEntity> {

    public MutCreateBacktankVisual(VisualizationContext ctx, MutCreateBacktankBlockEntity be, float partialTick) {
        super(ctx, be, partialTick, Models.partial(BacktankRenderer.getShaftModel(be.getBlockState())));
    }
}