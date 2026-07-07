package net.mcreator.mutcreate.api.armor;

import com.simibubi.create.content.equipment.armor.BacktankUtil;
import com.simibubi.create.foundation.advancement.AllAdvancements;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingBreatheEvent;

import java.util.List;

/**
 * 下界合金潜水头盔接口
 * 支持水下和岩浆呼吸
 */
public interface INetheriteDivingHelmet extends IDivingHelmet {

    static boolean isWornBy(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD);
        return stack.getItem() instanceof INetheriteDivingHelmet;
    }

    static ItemStack getWornItem(LivingEntity entity) {
        ItemStack stack = entity.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.HEAD);
        if (stack.getItem() instanceof INetheriteDivingHelmet) {
            return stack;
        }
        return ItemStack.EMPTY;
    }

    @EventBusSubscriber
    class Handler {
        @SubscribeEvent
        public static void breatheUnderwater(LivingBreatheEvent event) {
            LivingEntity entity = event.getEntity();

            if (entity.level().isClientSide) {
                entity.getPersistentData().remove("VisualBacktankAir");
            }

            ItemStack helmet = getWornItem(entity);
            if (helmet.isEmpty()) return;

            boolean lavaDiving = entity.isInLava();

            // 检查是否是下界合金材质（通过组件判断）
            if (!helmet.has(DataComponents.FIRE_RESISTANT) && lavaDiving) return;

            if (event.canBreathe() && !lavaDiving) return;

            List<ItemStack> backtanks = BacktankUtil.getAllWithAir(entity);
            if (backtanks.isEmpty()) return;

            // 岩浆潜水需要下界合金背罐
            if (lavaDiving) {
                if (entity instanceof ServerPlayer sp) {
                    AllAdvancements.DIVING_SUIT_LAVA.awardTo(sp);
                }
                boolean hasNetheriteBacktank = backtanks.stream()
                        .anyMatch(backtank -> backtank.has(DataComponents.FIRE_RESISTANT));
                if (!hasNetheriteBacktank) return;
            }

            if (entity.level().isClientSide) {
                float visualBacktankAir = 0f;
                for (ItemStack stack : backtanks) {
                    visualBacktankAir += BacktankUtil.getAir(stack);
                }
                entity.getPersistentData().putInt("VisualBacktankAir", Math.round(visualBacktankAir));
            }

            if (entity.level().getGameTime() % 20 == 0) {
                BacktankUtil.consumeAir(entity, backtanks.get(0), 1);
            }

            if (lavaDiving) return;

            if (entity instanceof ServerPlayer sp) {
                AllAdvancements.DIVING_SUIT.awardTo(sp);
            }

            event.setCanBreathe(true);
            event.setRefillAirAmount(entity.getMaxAirSupply());
        }
    }
}