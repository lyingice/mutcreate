package net.mcreator.mutcreate.item;

import com.simibubi.create.content.equipment.armor.BacktankItem;
import net.mcreator.mutcreate.api.armor.IBacktank;
import net.mcreator.mutcreate.api.armor.INetheriteChest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.function.Supplier;

public abstract class MutCreateBacktankItem extends BacktankItem.Layered implements IBacktank, INetheriteChest {

    private final Supplier<? extends Block> backtankBlockSupplier;

    public MutCreateBacktankItem(Holder<ArmorMaterial> material, Properties properties,
                                 ResourceLocation textureLoc, Supplier<? extends Block> blockSupplier) {
        super(material, properties, textureLoc, () -> null);
        this.backtankBlockSupplier = blockSupplier;
    }

    @Override
    public Block getBlock() {
        return backtankBlockSupplier.get();
    }

    // IBACKTANK 接口
    @Override
    public Block getBacktankBlock() {
        return backtankBlockSupplier.get();
    }

    // 覆写 useOn，在放置方块的同时保留物品的 NBT 数据（如压缩空气量）
    @Override
    public InteractionResult useOn(UseOnContext ctx) {
        Block block = backtankBlockSupplier.get();
        if (block == null) return InteractionResult.FAIL;

        BlockPlaceContext blockCtx = new BlockPlaceContext(ctx);
        BlockState state = block.getStateForPlacement(blockCtx);
        if (state == null) return InteractionResult.FAIL;

        Level level = ctx.getLevel();
        BlockPos pos = blockCtx.getClickedPos();
        ItemStack stack = ctx.getItemInHand();

        if (!level.setBlock(pos, state, 11)) {
            return InteractionResult.FAIL;
        }

        BlockState placedState = level.getBlockState(pos);
        if (placedState.is(block)) {
            // 从物品 ItemStack 复制 NBT 数据（压缩空气量等）到放置后的 BlockEntity
            BlockItem.updateCustomBlockEntityTag(level, ctx.getPlayer(), pos, stack);

            block.setPlacedBy(level, pos, placedState, ctx.getPlayer(), stack);
            level.gameEvent(GameEvent.BLOCK_PLACE, pos,
                    GameEvent.Context.of(ctx.getPlayer(), placedState));
            stack.shrink(1);
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        return InteractionResult.FAIL;
    }
}