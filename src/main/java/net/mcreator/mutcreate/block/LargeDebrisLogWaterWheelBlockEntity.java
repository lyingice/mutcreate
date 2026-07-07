package net.mcreator.mutcreate.block;

import com.simibubi.create.content.kinetics.waterwheel.LargeWaterWheelBlockEntity;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class LargeDebrisLogWaterWheelBlockEntity extends LargeWaterWheelBlockEntity {

    public LargeDebrisLogWaterWheelBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public LargeDebrisLogWaterWheelBlockEntity(BlockPos pos, BlockState state) {
        this(MutCBlockEntities.LARGE_DEBRIS_LOG_WATER_WHEEL.get(), pos, state);
    }
    @Override
    public float calculateAddedStressCapacity() {
        return 576.0f;
    }
    @Override
    public ItemInteractionResult applyMaterialIfValid(ItemStack stack) {
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
}