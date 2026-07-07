package net.mcreator.mutcreate.item;

import com.simibubi.create.content.equipment.armor.BacktankUtil;
import net.mcreator.mutcreate.api.armor.IBacktankAirProvider;
import net.mcreator.mutcreate.api.armor.MutCreateAirBonuses;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class SteelBacktankItem extends MutCreateBacktankItem implements IBacktankAirProvider {
    public SteelBacktankItem(Holder<ArmorMaterial> material, Properties properties,
                             ResourceLocation textureLoc, Supplier<? extends Block> blockSupplier) {
        super(material, properties, textureLoc, blockSupplier);
    }
    @Override
    public int getMaxAir(ItemStack stack) {
        return BacktankUtil.maxAirWithoutEnchants() + MutCreateAirBonuses.STEEL;
    }
}