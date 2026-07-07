package net.mcreator.mutcreate.mixin;

import com.simibubi.create.content.equipment.armor.BacktankUtil;
import net.mcreator.mutcreate.api.armor.IBacktankAirProvider;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BacktankUtil.class, remap = false)
public class BacktankUtilMixin {

    @Inject(method = "maxAir(Lnet/minecraft/world/item/ItemStack;)I", at = @At("HEAD"), cancellable = true, remap = false)
    private static void mutcreate$maxAir(ItemStack stack, CallbackInfoReturnable<Integer> cir) {
        if (stack.getItem() instanceof IBacktankAirProvider provider) {
            cir.setReturnValue(provider.getMaxAir(stack));
        }
    }
}