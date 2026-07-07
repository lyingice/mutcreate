package net.mcreator.mutcreate.item;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class IronBacktankItem extends MutCreateBasicBacktankItem {
    public IronBacktankItem(Holder<ArmorMaterial> material, Properties properties,
                           ResourceLocation textureLoc, Supplier<? extends Block> blockSupplier) {
        super(material, properties, textureLoc, blockSupplier);
    }
}

