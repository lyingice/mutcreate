package net.mcreator.mutcreate.api.armor;

import com.simibubi.create.content.equipment.armor.BacktankUtil;
import com.simibubi.create.content.equipment.armor.DivingHelmetItem;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;

import java.util.List;

/**
 * 潜水头盔接口
 * 实现此接口的物品将自动获得水下呼吸功能
 * 使用机械动力的 BacktankUtil 管理空气
 */
public interface IDivingHelmet {

    static boolean isWornBy(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD);
        return stack.getItem() instanceof IDivingHelmet;
    }

    static ItemStack getWornItem(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD);
        if (stack.getItem() instanceof IDivingHelmet) {
            return stack;
        }
        return ItemStack.EMPTY;
    }

    /**
     * 复用机械动力的背罐空气查找
     */
    default List<ItemStack> findAirSources(LivingEntity entity) {
        return BacktankUtil.getAllWithAir(entity);
    }
}