package net.mcreator.mutcreate.api.armor;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

/**
 * 背罐物品接口
 * 实现此接口的物品将被识别为背罐，用于盔甲渲染和空气管理
 */
public interface IBacktank {

    /**
     * 获取背罐对应的方块
     * 用于渲染背罐模型
     */
    Block getBacktankBlock();

    /**
     * 判断实体是否穿着背罐
     */
    static boolean isWornBy(LivingEntity entity) {
        return !getWornItem(entity).isEmpty();
    }

    /**
     * 获取实体穿着的背罐物品
     */
    static ItemStack getWornItem(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST);
        if (stack.getItem() instanceof IBacktank) {
            return stack;
        }
        return ItemStack.EMPTY;
    }

    /**
     * 获取实体穿着的背罐实例
     */
    static IBacktank getWorn(LivingEntity entity) {
        ItemStack stack = getWornItem(entity);
        if (stack.getItem() instanceof IBacktank backtank) {
            return backtank;
        }
        return null;
    }
}