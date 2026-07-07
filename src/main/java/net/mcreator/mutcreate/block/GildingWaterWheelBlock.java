package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlock;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class GildingWaterWheelBlock extends WaterWheelBlock {

    public GildingWaterWheelBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_YELLOW)
                .sound(SoundType.NETHERITE_BLOCK)
                .strength(50.0F, 1200.0F)
                .requiresCorrectToolForDrops()
                .noOcclusion());
    }

    @Override
    @SuppressWarnings("unchecked")
    public Class<WaterWheelBlockEntity> getBlockEntityClass() {
        return (Class<WaterWheelBlockEntity>) (Class<?>) GildingWaterWheelBlockEntity.class;
    }

    @Override
    @SuppressWarnings("unchecked")
    public BlockEntityType<? extends WaterWheelBlockEntity> getBlockEntityType() {
        return (BlockEntityType<? extends WaterWheelBlockEntity>) (BlockEntityType<?>) MutCBlockEntities.GILDING_WATER_WHEEL.get();
    }
}