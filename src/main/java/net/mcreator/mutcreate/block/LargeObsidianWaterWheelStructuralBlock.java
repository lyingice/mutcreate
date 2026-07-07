package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelStructuralBlock;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlocks;
import net.mcreator.mutcreate.init.IdeaContext.MutCItems;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.HitResult;

public class LargeObsidianWaterWheelStructuralBlock extends WaterWheelStructuralBlock {

    public LargeObsidianWaterWheelStructuralBlock() {
        super(Properties.of()
                .sound(SoundType.STONE)
                .strength(50.0F, 1200.0F)
                .noOcclusion());
    }

    @Override
    public ItemStack getCloneItemStack(BlockState state, HitResult target, LevelReader level, BlockPos pos, Player player) {
        return new ItemStack(MutCItems.LARGE_OBSIDIAN_WATER_WHEEL.get());
    }
}