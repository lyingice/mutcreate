package net.mcreator.mutcreate.api.armor;

import com.simibubi.create.content.equipment.armor.DivingBootsItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public interface IDivingBoots {

    static boolean isWornBy(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET);
        return stack.getItem() instanceof IDivingBoots;
    }

    static ItemStack getWornItem(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET);
        if (stack.getItem() instanceof IDivingBoots) {
            return stack;
        }
        return ItemStack.EMPTY;
    }

    static Vec3 getMovementMultiplier(LivingEntity entity) {
        return DivingBootsItem.getMovementMultiplier(entity);
    }
}