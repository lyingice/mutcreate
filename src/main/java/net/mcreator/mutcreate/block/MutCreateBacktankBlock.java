package net.mcreator.mutcreate.block;

import com.simibubi.create.AllDataComponents;
import com.simibubi.create.AllEnchantments;
import com.simibubi.create.content.equipment.armor.BacktankBlock;
import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;

import java.util.List;
import java.util.function.Supplier;

public abstract class MutCreateBacktankBlock extends BacktankBlock {

    private final Supplier<? extends Item> backtankItemSupplier;

    public MutCreateBacktankBlock(Properties properties, Supplier<? extends Item> itemSupplier) {
        super(properties);
        this.backtankItemSupplier = itemSupplier;
    }

    @Override
    public Item asItem() {
        return backtankItemSupplier.get();
    }

    @Override
    public ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state) {
        return getBlockEntityOptional(level, pos)
                .map(be -> {
                    ItemStack stack = new ItemStack(backtankItemSupplier.get());
                    stack.set(AllDataComponents.BACKTANK_AIR, be.getAirLevel());
                    return stack;
                })
                .orElse(new ItemStack(backtankItemSupplier.get()));
    }

    // ===== 放置时同步物品数据 =====

    @Override
    public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(worldIn, pos, state, placer, stack);
        if (worldIn.isClientSide) return;
        withBlockEntityDo(worldIn, pos, be -> {
            be.setCapacityEnchantLevel(stack.getEnchantmentLevel(worldIn.holderOrThrow(AllEnchantments.CAPACITY)));
            be.setAirLevel(stack.getOrDefault(AllDataComponents.BACKTANK_AIR, 0));
            if (stack.has(DataComponents.CUSTOM_NAME))
                be.setCustomName(stack.getHoverName());
            be.setComponentPatch(stack.getComponentsPatch());
        });
    }

    // ===== 破坏时保留数据 =====

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        List<ItemStack> drops = super.getDrops(state, builder);
        BlockEntity be = builder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (!(be instanceof BacktankBlockEntity bbe)) return drops;

        var components = bbe.getComponentPatch()
                .forget(c -> c.equals(AllDataComponents.BACKTANK_AIR));
        if (components.isEmpty()) return drops;

        drops.forEach(stack -> {
            if (stack.getItem() == backtankItemSupplier.get())
                stack.applyComponents(components);
        });
        return drops;
    }
}