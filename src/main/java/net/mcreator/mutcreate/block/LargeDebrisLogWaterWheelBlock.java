package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.LargeWaterWheelBlock;
import com.simibubi.create.content.kinetics.waterwheel.LargeWaterWheelBlockEntity;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelStructuralBlock;
import net.createmod.catnip.data.Iterate;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlocks;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.core.Direction;

public class LargeDebrisLogWaterWheelBlock extends LargeWaterWheelBlock {

    public LargeDebrisLogWaterWheelBlock(Properties properties) {
        super(properties);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Class<LargeWaterWheelBlockEntity> getBlockEntityClass() {
        return (Class<LargeWaterWheelBlockEntity>) (Class<?>) LargeDebrisLogWaterWheelBlockEntity.class;
    }

    @Override
    @SuppressWarnings("unchecked")
    public BlockEntityType<? extends LargeWaterWheelBlockEntity> getBlockEntityType() {
        return (BlockEntityType<? extends LargeWaterWheelBlockEntity>) (BlockEntityType<?>) MutCBlockEntities.LARGE_DEBRIS_LOG_WATER_WHEEL.get();
    }

    @Override
    public boolean isFlammable(BlockState state, BlockGetter level, BlockPos pos, Direction direction) {
        return false;
    }
    @Override
    public void tick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        Direction.Axis axis = pState.getValue(AXIS);
        for (Direction side : Iterate.directions) {
            if (side.getAxis() == axis)
                continue;
            for (boolean secondary : Iterate.falseAndTrue) {
                Direction targetSide = secondary ? side.getClockWise(axis) : side;
                BlockPos structurePos = (secondary ? pPos.relative(side) : pPos).relative(targetSide);
                BlockState occupiedState = pLevel.getBlockState(structurePos);
                BlockState requiredStructure = MutCBlocks.LARGE_DEBRIS_LOG_WATER_WHEEL_STRUCTURAL.get()
                        .defaultBlockState()
                        .setValue(WaterWheelStructuralBlock.FACING, targetSide.getOpposite());
                if (occupiedState == requiredStructure)
                    continue;
                if (!occupiedState.canBeReplaced()) {
                    pLevel.destroyBlock(pPos, false);
                    return;
                }
                pLevel.setBlockAndUpdate(structurePos, requiredStructure);
            }
        }
        withBlockEntityDo(pLevel, pPos, WaterWheelBlockEntity::determineAndApplyFlowScore);
    }
}