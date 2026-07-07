package net.mcreator.mutcreate.item;

import com.simibubi.create.content.equipment.armor.DivingBootsItem;
import com.simibubi.create.content.equipment.armor.DivingHelmetItem;
import net.mcreator.mut.init.MutModItems;
import net.mcreator.mutcreate.api.armor.INetheriteDivingBoots;
import net.mcreator.mutcreate.api.armor.INetheriteDivingHelmet;
import net.mcreator.mutcreate.init.Attributes.MutCArmorMaterials;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Holder;
import net.minecraft.Util;

import java.util.List;
import java.util.EnumMap;

import static com.simibubi.create.content.equipment.armor.DivingBootsItem.isWornBy;

public abstract class SteelDivingItem extends ArmorItem {
    public static final Holder<ArmorMaterial> ARMOR_MATERIAL = MutCArmorMaterials.STEEL_DIVING;

    public SteelDivingItem(ArmorItem.Type type, Item.Properties properties) {
        super(ARMOR_MATERIAL, type, properties);
    }

    public static class Helmet extends DivingHelmetItem implements INetheriteDivingHelmet {
        public Helmet() {
            super(SteelDivingItem.ARMOR_MATERIAL,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(35)).fireResistant(),
                    ResourceLocation.parse("mutcreate:steel_diving"));
        }
    }

    public static class Boots extends DivingBootsItem implements INetheriteDivingBoots {
        public Boots() {
            super(SteelDivingItem.ARMOR_MATERIAL,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(35)).fireResistant(),
                    ResourceLocation.parse("mutcreate:steel_diving"));
        }
    }
}