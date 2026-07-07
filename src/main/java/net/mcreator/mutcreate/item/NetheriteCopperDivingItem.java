
package net.mcreator.mutcreate.item;

import com.simibubi.create.content.equipment.armor.DivingBootsItem;
import com.simibubi.create.content.equipment.armor.DivingHelmetItem;
import net.mcreator.mutcreate.api.armor.INetheriteDivingBoots;
import net.mcreator.mutcreate.api.armor.INetheriteDivingHelmet;
import net.mcreator.mutcreate.init.Attributes.MutCArmorMaterials;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;

public abstract class NetheriteCopperDivingItem extends ArmorItem {
    public static final Holder<ArmorMaterial> ARMOR_MATERIAL = MutCArmorMaterials.NETHERITE_COPPER_DIVING;

    public NetheriteCopperDivingItem(ArmorItem.Type type, Item.Properties properties) {
        super(ARMOR_MATERIAL, type, properties);
    }

    public static class Helmet extends DivingHelmetItem implements INetheriteDivingHelmet {
        public Helmet() {
            super(NetheriteCopperDivingItem.ARMOR_MATERIAL,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(34)).fireResistant(),
                    ResourceLocation.parse("mutcreate:netherite_copper_diving"));
        }
    }

    public static class Boots extends DivingBootsItem implements INetheriteDivingBoots {
        public Boots() {
            super(NetheriteCopperDivingItem.ARMOR_MATERIAL,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(34)).fireResistant(),
                    ResourceLocation.parse("mutcreate:netherite_copper_diving"));
        }
    }
}