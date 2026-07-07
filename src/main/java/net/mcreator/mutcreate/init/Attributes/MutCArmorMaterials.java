package net.mcreator.mutcreate.init.Attributes;

import com.simibubi.create.Create;
import net.mcreator.mut.init.MutModItems;
import net.mcreator.mutcreate.MutcreateMod;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

public class MutCArmorMaterials {
    public static final DeferredRegister<ArmorMaterial> REGISTRY =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, MutcreateMod.MODID);

    public static final Holder<ArmorMaterial> NETHERITE_COPPER_DIVING = REGISTRY.register(
            "netherite_copper_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 8);
                    }),
                    8,
                    SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Blocks.COPPER_BLOCK),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:netherite_copper_diving"))),
                    2.0F,
                    0.1F
            )
    );

    public static final Holder<ArmorMaterial> STEEL_DIVING = REGISTRY.register(
            "steel_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 8);
                    }),
                    9,
                    SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(MutModItems.STEEL_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:steel_diving"))),
                    2.5F,
                    0.1F
            )
    );

    public static final Holder<ArmorMaterial> IRON_DIVING = REGISTRY.register(
            "iron_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 2);
                        map.put(ArmorItem.Type.LEGGINGS, 5);
                        map.put(ArmorItem.Type.CHESTPLATE, 6);
                        map.put(ArmorItem.Type.HELMET, 2);
                        map.put(ArmorItem.Type.BODY, 6);
                    }),
                    9,
                    SoundEvents.ARMOR_EQUIP_IRON,
                    () -> Ingredient.of(Items.IRON_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:iron_diving"))),
                    0.5F,
                    0.0F
            )
    );

    public static final Holder<ArmorMaterial> ADVANCED_STEEL_DIVING = REGISTRY.register(
            "advanced_steel_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 7);
                        map.put(ArmorItem.Type.CHESTPLATE, 10);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 10);
                    }),
                    9,
                    SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(MutModItems.ADVANCED_STEEL_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:advanced_steel_diving"))),
                    3.0F,
                    0.15F
            )
    );
    // ===== 鎏金 =====
    public static final Holder<ArmorMaterial> GILDING_DIVING = REGISTRY.register("gilding_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 25, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(/* 修复材料 */ Items.NETHERITE_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:gilding_diving"))), 4.0F, 0.1F));

    // ===== 蓝钻合金 =====
    public static final Holder<ArmorMaterial> BLUE_DIAMOND_DIVING = REGISTRY.register("blue_diamond_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 8);
                        map.put(ArmorItem.Type.CHESTPLATE, 10);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 12, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(/* 修复材料 */ Items.NETHERITE_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:blue_diamond_diving"))), 3.0F, 0.125F));

    // ===== 黑曜石 =====
    public static final Holder<ArmorMaterial> OBSIDIAN_DIVING = REGISTRY.register("obsidian_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 1, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Blocks.OBSIDIAN),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:obsidian_diving"))), 2.0F, 0.075F));

    // ===== 下界合金黑曜石 =====
    public static final Holder<ArmorMaterial> NETHERITE_OBSIDIAN_DIVING = REGISTRY.register("netherite_obsidian_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 7);
                        map.put(ArmorItem.Type.CHESTPLATE, 10);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 1, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(/* 修复材料 */ Items.NETHERITE_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:netherite_obsidian_diving"))), 4.0F, 0.15F));

    // ===== 悲悯 =====
    public static final Holder<ArmorMaterial> CRYING_OBSIDIAN_DIVING = REGISTRY.register("crying_obsidian_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 5);
                        map.put(ArmorItem.Type.LEGGINGS, 10);
                        map.put(ArmorItem.Type.CHESTPLATE, 12);
                        map.put(ArmorItem.Type.HELMET, 5);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 1, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Blocks.CRYING_OBSIDIAN),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:crying_obsidian_diving"))), 5.0F, 0.2F));

    // ===== 龙 =====
    public static final Holder<ArmorMaterial> DRAGON_DIVING = REGISTRY.register("dragon_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 5);
                        map.put(ArmorItem.Type.LEGGINGS, 9);
                        map.put(ArmorItem.Type.CHESTPLATE, 11);
                        map.put(ArmorItem.Type.HELMET, 5);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 30, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.DRAGON_HEAD),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:dragon_diving"))), 4.0F, 0.1F));

    // ===== 下界之星 =====
    public static final Holder<ArmorMaterial> NETHER_STAR_DIVING = REGISTRY.register("nether_star_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 22, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.NETHER_STAR),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:nether_star_diving"))), 10.0F, 0.1F));

    // ===== 下界合金红石 =====
    public static final Holder<ArmorMaterial> NETHERITE_REDSTONE_DIVING = REGISTRY.register("netherite_redstone_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 20, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.REDSTONE),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:netherite_redstone_diving"))), 3.0F, 0.1F));

    // ===== 绿宝石 =====
    public static final Holder<ArmorMaterial> EMERALD_DIVING = REGISTRY.register("emerald_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 9, SoundEvents.ARMOR_EQUIP_DIAMOND,
                    () -> Ingredient.of(Items.EMERALD),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:emerald_diving"))), 1.0F, 0.0F));

    // ===== 下界合金绿宝石 =====
    public static final Holder<ArmorMaterial> NETHERITE_EMERALD_DIVING = REGISTRY.register("netherite_emerald_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 8);
                        map.put(ArmorItem.Type.CHESTPLATE, 9);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 9, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.EMERALD),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:netherite_emerald_diving"))), 3.0F, 0.1F));

    // ===== 紫水晶 =====
    public static final Holder<ArmorMaterial> AMETHYST_DIVING = REGISTRY.register("amethyst_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 2);
                        map.put(ArmorItem.Type.LEGGINGS, 5);
                        map.put(ArmorItem.Type.CHESTPLATE, 6);
                        map.put(ArmorItem.Type.HELMET, 2);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 14, SoundEvents.ARMOR_EQUIP_IRON,
                    () -> Ingredient.of(Items.AMETHYST_SHARD),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:amethyst_diving"))), 0.5F, 0.0F));

    // ===== 下界合金紫水晶 =====
    public static final Holder<ArmorMaterial> NETHERITE_AMETHYST_DIVING = REGISTRY.register("netherite_amethyst_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 14, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.AMETHYST_SHARD),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:netherite_amethyst_diving"))), 3.5F, 0.1F));

    // ===== 凋零 =====
    public static final Holder<ArmorMaterial> WITHER_DIVING = REGISTRY.register("wither_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 8);
                        map.put(ArmorItem.Type.CHESTPLATE, 9);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 22, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.NETHER_STAR),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:wither_diving"))), 6.0F, 0.1F));

    // ===== 青金石 =====
    public static final Holder<ArmorMaterial> LAPIS_LAZULI_DIVING = REGISTRY.register("lapis_lazuli_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 2);
                        map.put(ArmorItem.Type.LEGGINGS, 3);
                        map.put(ArmorItem.Type.CHESTPLATE, 4);
                        map.put(ArmorItem.Type.HELMET, 1);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 30, SoundEvents.ARMOR_EQUIP_IRON,
                    () -> Ingredient.of(Items.LAPIS_LAZULI),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:lapis_lazuli_diving"))), 0.0F, 0.0F));

    // ===== 下界合金青金石 =====
    public static final Holder<ArmorMaterial> NETHERITE_LAPIS_LAZULI_DIVING = REGISTRY.register("netherite_lapis_lazuli_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 3);
                        map.put(ArmorItem.Type.LEGGINGS, 6);
                        map.put(ArmorItem.Type.CHESTPLATE, 8);
                        map.put(ArmorItem.Type.HELMET, 3);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 60, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.LAPIS_LAZULI),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:netherite_lapis_lazuli_diving"))), 2.0F, 0.1F));

    // ===== 毒钢 =====
    public static final Holder<ArmorMaterial> POSITION_STEEL_DIVING = REGISTRY.register("position_steel_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 8);
                        map.put(ArmorItem.Type.CHESTPLATE, 9);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 9, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(/* 修复材料 */ Items.NETHERITE_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:position_steel_diving"))), 4.0F, 0.1F));

    // ===== 赤焰金 =====
    public static final Holder<ArmorMaterial> FLAME_GOLD_DIVING = REGISTRY.register("flame_gold_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 8);
                        map.put(ArmorItem.Type.CHESTPLATE, 9);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 25, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.GOLD_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:flame_gold_diving"))), 4.0F, 0.1F));

    // ===== 回响合金 =====
    public static final Holder<ArmorMaterial> ECHOITE_DIVING = REGISTRY.register("echoite_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 9);
                        map.put(ArmorItem.Type.CHESTPLATE, 10);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 30, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.ECHO_SHARD),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:echoite_diving"))), 6.0F, 0.2F));

    // ===== 奇异紫水晶 =====
    public static final Holder<ArmorMaterial> UNCANNY_AMETHYST_DIVING = REGISTRY.register("uncanny_amethyst_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 8);
                        map.put(ArmorItem.Type.CHESTPLATE, 9);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 14, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.AMETHYST_SHARD),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:uncanny_amethyst_diving"))), 4.0F, 0.1F));

    // ===== 闪雷 =====
    public static final Holder<ArmorMaterial> THUNDER_COPPER_DIVING = REGISTRY.register("thunder_copper_diving",
            () -> new ArmorMaterial(
                    Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                        map.put(ArmorItem.Type.BOOTS, 4);
                        map.put(ArmorItem.Type.LEGGINGS, 8);
                        map.put(ArmorItem.Type.CHESTPLATE, 9);
                        map.put(ArmorItem.Type.HELMET, 4);
                        map.put(ArmorItem.Type.BODY, 0);
                    }), 1, SoundEvents.ARMOR_EQUIP_NETHERITE,
                    () -> Ingredient.of(Items.COPPER_INGOT),
                    List.of(new ArmorMaterial.Layer(ResourceLocation.parse("mutcreate:thunder_copper_diving"))), 4.0F, 0.1F));
}