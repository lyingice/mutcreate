package net.mcreator.mutcreate.client.renderer;

import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import com.simibubi.create.content.kinetics.waterwheel.LargeWaterWheelBlock;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.mcreator.mutcreate.block.DebrisLogWaterWheelBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlocks;
import net.mcreator.mutcreate.init.MutCreatePartialModels;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

public class DebrisLogWaterWheelRenderer extends KineticBlockEntityRenderer<WaterWheelBlockEntity> {

    public DebrisLogWaterWheelRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }
    @Override
    protected SuperByteBuffer getRotatedModel(WaterWheelBlockEntity be, BlockState state) {
        PartialModel model;
        if (be.getBlockState().getBlock() instanceof LargeWaterWheelBlock) {
            model = MutCreatePartialModels.LARGE_DEBRIS_LOG_WATER_WHEEL;
        } else {
            model = MutCreatePartialModels.DEBRIS_LOG_WATER_WHEEL;
        }
        return CachedBuffers.partial(model, state);
    }
}