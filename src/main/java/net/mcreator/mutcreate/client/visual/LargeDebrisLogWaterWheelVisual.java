package net.mcreator.mutcreate.client.visual;

import com.simibubi.create.content.kinetics.base.KineticBlockEntityVisual;
import com.simibubi.create.content.kinetics.base.RotatingInstance;
import com.simibubi.create.content.kinetics.waterwheel.LargeWaterWheelBlock;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelRenderer;
import com.simibubi.create.foundation.render.AllInstanceTypes;
import com.simibubi.create.foundation.render.SpecialModels;
import dev.engine_room.flywheel.api.instance.Instance;
import dev.engine_room.flywheel.api.model.Model;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.model.baked.BakedModelBuilder;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.engine_room.flywheel.lib.util.RendererReloadCache;
import net.mcreator.mutcreate.block.LargeDebrisLogWaterWheelBlockEntity;
import net.mcreator.mutcreate.init.MutCreatePartialModels;
import net.minecraft.client.resources.model.BakedModel;

import java.util.function.Consumer;

public class LargeDebrisLogWaterWheelVisual extends KineticBlockEntityVisual<LargeDebrisLogWaterWheelBlockEntity> {

    private static final RendererReloadCache<ModelKey, Model> MODEL_CACHE =
            new RendererReloadCache<>(LargeDebrisLogWaterWheelVisual::createModel);

    protected RotatingInstance rotatingModel;

    public LargeDebrisLogWaterWheelVisual(VisualizationContext ctx, LargeDebrisLogWaterWheelBlockEntity be, float partialTick) {
        super(ctx, be, partialTick);
        setupInstance();
    }

    private void setupInstance() {
        boolean extension = blockEntity.getBlockState().getValue(LargeWaterWheelBlock.EXTENSION);
        PartialModel model = extension
                ? MutCreatePartialModels.LARGE_DEBRIS_LOG_WATER_WHEEL_EXTENSION
                : MutCreatePartialModels.LARGE_DEBRIS_LOG_WATER_WHEEL;
        BakedModel baked = model.get();
        rotatingModel = instancerProvider()
                .instancer(AllInstanceTypes.ROTATING, MODEL_CACHE.get(new ModelKey(model)))
                .createInstance();
        rotatingModel.setup(blockEntity)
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

    private static Model createModel(ModelKey key) {
        return SpecialModels.flatLit(key.partial());
    }

    public record ModelKey(dev.engine_room.flywheel.lib.model.baked.PartialModel partial) {
    }
}