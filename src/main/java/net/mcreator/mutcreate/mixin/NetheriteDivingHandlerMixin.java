package net.mcreator.mutcreate.mixin;

import com.simibubi.create.content.equipment.armor.NetheriteDivingHandler;
import net.mcreator.mutcreate.api.armor.INetheriteChest;
import net.mcreator.mutcreate.api.armor.INetheriteDivingBoots;
import net.mcreator.mutcreate.api.armor.INetheriteDivingHelmet;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = NetheriteDivingHandler.class, remap = false)
public class NetheriteDivingHandlerMixin {

    @Inject(method = "isNetheriteDivingHelmet", at = @At("HEAD"), cancellable = true, remap = false)
    private static void mutcreate$isNetheriteDivingHelmet(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.getItem() instanceof INetheriteDivingHelmet 
                && NetheriteDivingHandler.isNetheriteArmor(stack)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "isNetheriteBacktank", at = @At("HEAD"), cancellable = true, remap = false)
    private static void mutcreate$isNetheriteBacktank(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.getItem() instanceof INetheriteChest 
                && NetheriteDivingHandler.isNetheriteArmor(stack)) {
            cir.setReturnValue(true);
        }
    }
}