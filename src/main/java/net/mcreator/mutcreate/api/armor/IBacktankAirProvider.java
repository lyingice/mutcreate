package net.mcreator.mutcreate.api.armor;

import net.minecraft.world.item.ItemStack;

public interface IBacktankAirProvider {
    int getMaxAir(ItemStack stack);
}