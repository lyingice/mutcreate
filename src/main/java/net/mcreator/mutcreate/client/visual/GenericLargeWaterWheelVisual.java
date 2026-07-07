package net.mcreator.mutcreate.client.visual;

import com.simibubi.create.content.kinetics.base.KineticBlockEntityVisual;
import com.simibubi.create.content.kinetics.base.RotatingInstance;
import com.simibubi.create.content.kinetics.waterwheel.LargeWaterWheelBlock;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import com.simibubi.create.foundation.render.AllInstanceTypes;
import dev.engine_room.flywheel.api.instance.Instance;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.model.Models;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.mcreator.mutcreate.block.LargeDebrisLogWaterWheelBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

import java.util.function.Consumer;

public class GenericLargeWaterWheelVisual extends KineticBlockEntityVisual<WaterWheelBlockEntity> {

    private final RotatingInstance rotatingModel;

    public GenericLargeWaterWheelVisual(VisualizationContext ctx, WaterWheelBlockEntity be, float partialTick) {
        super(ctx, be, partialTick);
        PartialModel model = getWheelModel(be.getBlockState().getBlock(), be.getBlockState().getValue(LargeWaterWheelBlock.EXTENSION));
        rotatingModel = (RotatingInstance) instancerProvider()
                .instancer(AllInstanceTypes.ROTATING, Models.partial(model))
                .createInstance();
        rotatingModel.setup(be)
                .setPosition(getVisualPosition())
                .rotateToFace(rotationAxis())
                .setChanged();
    }

    private static PartialModel getWheelModel(Block block, boolean extension) {
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
        String path = "block/" + id.getPath() + "/" + (extension ? "block_extension" : "block");
        return PartialModel.of(ResourceLocation.fromNamespaceAndPath(id.getNamespace(), path));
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