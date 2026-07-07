package net.mcreator.mutcreate.block;

import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.mcreator.mutcreate.init.IdeaContext.MutCItems;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.SoundType;

public class SteelBacktankBlock extends MutCreateBacktankBlock {

    public SteelBacktankBlock() {
        super(BlockBehaviour.Properties.of()
                        .mapColor(MapColor.METAL)
                        .sound(SoundType.NETHERITE_BLOCK)
                        .strength(4.0F, 5.0F)
                        .requiresCorrectToolForDrops()
                        .noOcclusion(),
                () -> MutCItems.STEEL_BACKTANK.get());
    }
    @Override
    public Class<BacktankBlockEntity> getBlockEntityClass() {
        return (Class<BacktankBlockEntity>) (Class<?>) SteelBacktankBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends SteelBacktankBlockEntity> getBlockEntityType() {
        return MutCBlockEntities.STEEL_BACKTANK.get();
    }
}
