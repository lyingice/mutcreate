package net.mcreator.mutcreate.block;

import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.mcreator.mutcreate.init.IdeaContext.MutCItems;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.SoundType;

public class NetheriteCopperBacktankBlock extends MutCreateBacktankBlock {

    public NetheriteCopperBacktankBlock() {
        super(BlockBehaviour.Properties.of()
                        .mapColor(MapColor.COLOR_ORANGE)
                        .sound(SoundType.NETHERITE_BLOCK)
                        .strength(5.0F, 6.0F)
                        .requiresCorrectToolForDrops()
                        .noOcclusion(),
                () -> MutCItems.NETHERITE_COPPER_BACKTANK.get());
    }

    @Override
    public Class<BacktankBlockEntity> getBlockEntityClass() {
        return (Class<BacktankBlockEntity>) (Class<?>) NetheriteCopperBacktankBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends NetheriteCopperBacktankBlockEntity> getBlockEntityType() {
        return MutCBlockEntities.NETHERITE_COPPER_BACKTANK.get();
    }
}