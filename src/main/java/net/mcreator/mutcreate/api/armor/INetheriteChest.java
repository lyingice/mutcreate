package net.mcreator.mutcreate.api.armor;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

/**
 * 下界合金潜水胸甲接口
 * 实现此接口的胸甲将被识别为潜水套装的一部分
 * 同时作为背罐空气源
 */
public interface INetheriteChest {

    static boolean isWornBy(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST);
        return stack.getItem() instanceof INetheriteChest;
    }

    static ItemStack getWornItem(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST);
        if (stack.getItem() instanceof INetheriteChest) {
            return stack;
        }
        return ItemStack.EMPTY;
    }
}