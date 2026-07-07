package net.mcreator.mutcreate.block;

import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.mcreator.mutcreate.init.IdeaContext.MutCItems;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class IronBacktankBlock extends MutCreateBacktankBlock{
    public IronBacktankBlock() {
        super(BlockBehaviour.Properties.of()
                        .mapColor(MapColor.METAL)
                        .sound(SoundType.METAL)
                        .strength(4.0F, 5.0F)
                        .requiresCorrectToolForDrops()
                        .noOcclusion(),
                () -> MutCItems.IRON_BACKTANK.get());
    }
    @Override
    @SuppressWarnings("unchecked")
    public Class<BacktankBlockEntity> getBlockEntityClass() {
        return (Class<BacktankBlockEntity>) (Class<?>) IronBacktankBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends IronBacktankBlockEntity> getBlockEntityType() {
        return MutCBlockEntities.IRON_BACKTANK.get();
    }
}
