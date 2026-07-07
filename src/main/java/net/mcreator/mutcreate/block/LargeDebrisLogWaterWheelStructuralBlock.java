package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelStructuralBlock;
import com.simibubi.create.foundation.block.render.MultiPosDestructionHandler;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlocks;
import net.mcreator.mutcreate.init.IdeaContext.MutCItems;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.client.extensions.common.IClientBlockExtensions;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.Set;
import java.util.function.Consumer;

public class LargeDebrisLogWaterWheelStructuralBlock extends WaterWheelStructuralBlock {

    public LargeDebrisLogWaterWheelStructuralBlock(Properties properties) {
        super(properties);
    }

    public static class RenderProperties implements IClientBlockExtensions, MultiPosDestructionHandler {
        @Override
        public boolean addDestroyEffects(BlockState state, Level level, BlockPos pos, ParticleEngine manager) {
            return true;
        }

        @Override
        public boolean addHitEffects(BlockState state, Level level, HitResult target, ParticleEngine manager) {
            if (target instanceof BlockHitResult bhr) {
                BlockPos targetPos = bhr.getBlockPos();
                BlockPos masterPos = WaterWheelStructuralBlock.getMaster(level, targetPos, state);
                manager.crack(masterPos, bhr.getDirection());
                return true;
            }
            return IClientBlockExtensions.super.addHitEffects(state, level, target, manager);
        }

        @Override
        @Nullable
        public Set<BlockPos> getExtraPositions(ClientLevel level, BlockPos pos, BlockState blockState, int progress) {
            return Set.of(WaterWheelStructuralBlock.getMaster(level, pos, blockState));
        }
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        return new ItemStack(MutCItems.LARGE_DEBRIS_LOG_WATER_WHEEL.get());
    }
}