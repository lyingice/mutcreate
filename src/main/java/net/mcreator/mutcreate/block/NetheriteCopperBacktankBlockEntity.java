package net.mcreator.mutcreate.block;

import net.mcreator.mutcreate.api.armor.IAirBonus;
import net.mcreator.mutcreate.api.armor.MutCreateAirBonuses;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public class NetheriteCopperBacktankBlockEntity extends MutCreateBacktankBlockEntity implements IAirBonus {

    public NetheriteCopperBacktankBlockEntity(BlockPos pos, BlockState state) {
        super(MutCBlockEntities.NETHERITE_COPPER_BACKTANK.get(), pos, state);
    }
    @Override
    public int getAirBonus() {
        return MutCreateAirBonuses.NETHERITE_COPPER;
    }
}
