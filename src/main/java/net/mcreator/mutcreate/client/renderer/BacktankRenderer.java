package net.mcreator.mutcreate.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createmod.catnip.math.AngleHelper;
import net.createmod.catnip.render.CachedBuffers;
import net.createmod.catnip.render.SuperByteBuffer;
import net.mcreator.mutcreate.block.MutCreateBacktankBlockEntity;
import net.mcreator.mutcreate.block.*;
import net.mcreator.mutcreate.init.MutCreatePartialModels;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.Map;
import java.util.HashMap;

public class BacktankRenderer extends KineticBlockEntityRenderer<MutCreateBacktankBlockEntity> {

    private static final Map<Class<? extends Block>, PartialModel> SHAFT_MODELS = new HashMap<>();
    private static final Map<Class<? extends Block>, PartialModel> COGS_MODELS = new HashMap<>();

    static {
        SHAFT_MODELS.put(NetheriteCopperBacktankBlock.class, MutCreatePartialModels.NETHERITE_COPPER_BACKTANK_SHAFT);
        SHAFT_MODELS.put(SteelBacktankBlock.class, MutCreatePartialModels.STEEL_BACKTANK_SHAFT);
        SHAFT_MODELS.put(IronBacktankBlock.class, MutCreatePartialModels.IRON_BACKTANK_SHAFT);
        SHAFT_MODELS.put(AdvancedSteelBacktankBlock.class, MutCreatePartialModels.ADVANCED_STEEL_BACKTANK_SHAFT);

        COGS_MODELS.put(NetheriteCopperBacktankBlock.class, MutCreatePartialModels.NETHERITE_COPPER_BACKTANK_COGS);
        COGS_MODELS.put(SteelBacktankBlock.class, MutCreatePartialModels.NETHERITE_COPPER_BACKTANK_COGS);
        COGS_MODELS.put(IronBacktankBlock.class, MutCreatePartialModels.NETHERITE_COPPER_BACKTANK_COGS);
        COGS_MODELS.put(AdvancedSteelBacktankBlock.class, MutCreatePartialModels.NETHERITE_COPPER_BACKTANK_COGS);
    }

    public BacktankRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected void renderSafe(MutCreateBacktankBlockEntity be, float partialTicks, PoseStack ms,
                              MultiBufferSource buffer, int light, int overlay) {
        super.renderSafe(be, partialTicks, ms, buffer, light, overlay);

        BlockState blockState = be.getBlockState();
        PartialModel cogsModel = getCogsModel(blockState);
        if (cogsModel == null) return;

        SuperByteBuffer cogs = CachedBuffers.partial(cogsModel, blockState);
        cogs.center()
                .rotateYDegrees(180 + AngleHelper.horizontalAngle(
                        blockState.getValue(BlockStateProperties.HORIZONTAL_FACING)))
                .uncenter()
                .translate(0, 6.5f / 16, 11f / 16)
                .rotate(AngleHelper.rad(be.getSpeed() / 4f
                        * AnimationTickHolder.getRenderTime(be.getLevel()) % 360), Direction.EAST)
                .translate(0, -6.5f / 16, -11f / 16);
        cogs.light(light)
                .renderInto(ms, buffer.getBuffer(RenderType.solid()));
    }

    @Override
    protected SuperByteBuffer getRotatedModel(MutCreateBacktankBlockEntity be, BlockState state) {
        PartialModel shaftModel = getShaftModel(state);
        if (shaftModel == null) return null;
        return CachedBuffers.partial(shaftModel, state);
    }

    public static PartialModel getShaftModel(BlockState state) {
        return SHAFT_MODELS.get(state.getBlock().getClass());
    }

    public static PartialModel getCogsModel(BlockState state) {
        return COGS_MODELS.get(state.getBlock().getClass());
    }
}