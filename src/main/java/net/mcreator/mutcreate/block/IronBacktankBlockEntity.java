package net.mcreator.mutcreate.block;

import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public class IronBacktankBlockEntity extends MutCreateBacktankBlockEntity{
    public IronBacktankBlockEntity(BlockPos pos, BlockState state) {
        super(MutCBlockEntities.IRON_BACKTANK.get(), pos, state);
    }
}
