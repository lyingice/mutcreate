package net.mcreator.mutcreate.item;

import com.simibubi.create.content.equipment.armor.DivingBootsItem;
import com.simibubi.create.content.equipment.armor.DivingHelmetItem;
import net.mcreator.mutcreate.init.Attributes.MutCArmorMaterials;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;

public abstract class IronDivingItem extends ArmorItem {
    public static final Holder<ArmorMaterial> ARMOR_MATERIAL = MutCArmorMaterials.IRON_DIVING;

    public IronDivingItem(ArmorItem.Type type, Item.Properties properties) {
        super(ARMOR_MATERIAL, type, properties);
    }

    public static class Helmet extends DivingHelmetItem {
        public Helmet() {
            super(IronDivingItem.ARMOR_MATERIAL,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(15)),
                    ResourceLocation.parse("mutcreate:iron_diving"));
        }
    }

    public static class Boots extends DivingBootsItem {
        public Boots() {
            super(IronDivingItem.ARMOR_MATERIAL,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(15)),
                    ResourceLocation.parse("mutcreate:iron_diving"));
        }
    }
}