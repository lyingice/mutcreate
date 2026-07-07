package net.mcreator.mutcreate.api.armor;

import com.simibubi.create.content.equipment.armor.DivingBootsItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

public interface INetheriteDivingBoots extends IDivingBoots {

    static boolean isWornBy(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET);
        return stack.getItem() instanceof INetheriteDivingBoots;
    }

    static ItemStack getWornItem(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.FEET);
        if (stack.getItem() instanceof INetheriteDivingBoots) {
            return stack;
        }
        return ItemStack.EMPTY;
    }
}