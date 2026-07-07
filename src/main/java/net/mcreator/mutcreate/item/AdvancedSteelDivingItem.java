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

public abstract class AdvancedSteelDivingItem extends ArmorItem {
    public static final Holder<ArmorMaterial> ARMOR_MATERIAL = MutCArmorMaterials.ADVANCED_STEEL_DIVING;

    public AdvancedSteelDivingItem(ArmorItem.Type type, Item.Properties properties) {
        super(ARMOR_MATERIAL, type, properties);
    }

    public static class Helmet extends DivingHelmetItem implements INetheriteDivingHelmet {
        public Helmet() {
            super(AdvancedSteelDivingItem.ARMOR_MATERIAL,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(37)).fireResistant(),
                    ResourceLocation.parse("mutcreate:advanced_steel_diving"));
        }
    }

    public static class Boots extends DivingBootsItem implements INetheriteDivingBoots {
        public Boots() {
            super(AdvancedSteelDivingItem.ARMOR_MATERIAL,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(37)).fireResistant(),
                    ResourceLocation.parse("mutcreate:advanced_steel_diving"));
        }
    }
}