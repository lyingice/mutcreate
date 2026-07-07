package net.mcreator.mutcreate.mixin;

import com.simibubi.create.content.equipment.armor.BacktankBlockEntity;
import net.mcreator.mutcreate.api.armor.IAirBonus;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(value = BacktankBlockEntity.class, remap = false)
public class BacktankBlockEntityMixin {

    @ModifyVariable(method = "tick", at = @At(value = "STORE", ordinal = 0), name = "max", remap = false)
    private int mutcreate$modifyMaxAir(int original) {
        Object self = this;
        if (self instanceof IAirBonus bonus) {
            return original + bonus.getAirBonus();
        }
        return original;
    }
    @ModifyVariable(method = "getComparatorOutput", at = @At(value = "STORE", ordinal = 0), name = "max", remap = false)
    private int mutcreate$modifyComparatorMax(int original) {
        if (this instanceof IAirBonus bonus) {
            return original + bonus.getAirBonus();
        }
        return original;
    }
}