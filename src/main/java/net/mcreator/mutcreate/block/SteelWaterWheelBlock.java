package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlock;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class SteelWaterWheelBlock extends WaterWheelBlock {

    public SteelWaterWheelBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .sound(SoundType.NETHERITE_BLOCK)
                .strength(50.0F, 1200.0F)
                .requiresCorrectToolForDrops()
                .noOcclusion());
    }

    @Override
    @SuppressWarnings("unchecked")
    public Class<WaterWheelBlockEntity> getBlockEntityClass() {
        return (Class<WaterWheelBlockEntity>) (Class<?>) SteelWaterWheelBlockEntity.class;
    }

    @Override
    @SuppressWarnings("unchecked")
    public BlockEntityType<? extends WaterWheelBlockEntity> getBlockEntityType() {
        return (BlockEntityType<? extends WaterWheelBlockEntity>) (BlockEntityType<?>) MutCBlockEntities.STEEL_WATER_WHEEL.get();
    }
}