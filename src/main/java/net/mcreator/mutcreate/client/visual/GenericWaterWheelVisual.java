package net.mcreator.mutcreate.client.visual;

import com.simibubi.create.content.kinetics.base.KineticBlockEntityVisual;
import com.simibubi.create.content.kinetics.base.RotatingInstance;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import com.simibubi.create.foundation.render.AllInstanceTypes;
import dev.engine_room.flywheel.api.instance.Instance;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.model.Models;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.engine_room.flywheel.lib.util.RendererReloadCache;
import dev.engine_room.flywheel.api.model.Model;
import net.mcreator.mutcreate.init.MutCreatePartialModels;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.function.Consumer;

public class GenericWaterWheelVisual extends KineticBlockEntityVisual<WaterWheelBlockEntity> {

    private static final Map<Class<? extends Block>, PartialModel> WHEEL_MODELS = Map.of(
            // 不需要注册，直接根据方块类动态查
    );

    private final RotatingInstance rotatingModel;

    public GenericWaterWheelVisual(VisualizationContext ctx, WaterWheelBlockEntity be, float partialTick) {
        super(ctx, be, partialTick);
        PartialModel model = getWheelModel(be.getBlockState().getBlock());
        rotatingModel = (RotatingInstance) instancerProvider()
                .instancer(AllInstanceTypes.ROTATING, Models.partial(model))
                .createInstance();
        rotatingModel.setup(be)
                .setPosition(getVisualPosition())
                .rotateToFace(rotationAxis())
                .setChanged();
    }

    private static PartialModel getWheelModel(Block block) {
        // 根据方块注册名自动推断 PartialModel 路径
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
        String path = "block/" + id.getPath() + "/wheel";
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