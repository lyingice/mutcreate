package net.mcreator.mutcreate.client.visual;

import com.simibubi.create.content.kinetics.base.KineticBlockEntityVisual;
import com.simibubi.create.content.kinetics.base.RotatingInstance;
import com.simibubi.create.foundation.render.AllInstanceTypes;
import dev.engine_room.flywheel.api.instance.Instance;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.model.Models;
import net.mcreator.mutcreate.block.DebrisLogWaterWheelBlockEntity;
import net.mcreator.mutcreate.init.MutCreatePartialModels;

import java.util.function.Consumer;

public class DebrisLogWaterWheelVisual extends KineticBlockEntityVisual<DebrisLogWaterWheelBlockEntity> {

    private final RotatingInstance rotatingModel;

    public DebrisLogWaterWheelVisual(VisualizationContext ctx, DebrisLogWaterWheelBlockEntity be, float partialTick) {
        super(ctx, be, partialTick);
        rotatingModel = (RotatingInstance) instancerProvider()
                .instancer(AllInstanceTypes.ROTATING, Models.partial(MutCreatePartialModels.DEBRIS_LOG_WATER_WHEEL))
                .createInstance();
        rotatingModel.setup(be)
                .setPosition(getVisualPosition())
                .rotateToFace(rotationAxis())
                .setChanged();
    }

    @Override
    public void update(float pt) {
        rotatingModel.setup(blockEntity).setChanged();
    }

    @Override
    public void updateLight(float partialTick) {
        relight(rotatingModel);
    }

    @Override
    protected void _delete() {
        rotatingModel.delete();
    }

    @Override
    public void collectCrumblingInstances(Consumer<Instance> consumer) {
        consumer.accept(rotatingModel);
    }
}