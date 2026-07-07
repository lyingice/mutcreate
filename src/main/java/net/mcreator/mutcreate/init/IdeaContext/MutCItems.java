package net.mcreator.mutcreate.init.IdeaContext;

import net.mcreator.mutcreate.MutcreateMod;
import net.mcreator.mutcreate.item.*;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class MutCItems {
    public static final DeferredRegister<Item> REGISTRY =
            DeferredRegister.create(Registries.ITEM, MutcreateMod.MODID);

    // 关键：用 Supplier 延迟获取 ARMOR_MATERIAL，而不是类加载时立即读取
    public static final DeferredHolder<Item, Item> NETHERITE_COPPER_BACKTANK =
            registerBacktank("netherite_copper_backtank",
                    "netherite_copper_diving",   // ← 纹理名Supplier
                    () -> NetheriteCopperDivingItem.ARMOR_MATERIAL,
                    MutCBlocks.NETHERITE_COPPER_BACKTANK,
                    true,
                    NetheriteCopperBacktankItem::new);

    public static final DeferredHolder<Item, Item> STEEL_BACKTANK =
            registerBacktank("steel_backtank",
                    "steel_diving",            // ← Supplier
                    () -> SteelDivingItem.ARMOR_MATERIAL,
                    MutCBlocks.STEEL_BACKTANK,
                    true,
                    SteelBacktankItem::new);
    public static final DeferredHolder<Item, Item> IRON_BACKTANK =
            registerBasicBacktank("iron_backtank",
                    "iron_diving",
                    () -> IronDivingItem.ARMOR_MATERIAL,
                    MutCBlocks.IRON_BACKTANK,
                    false,
                    IronBacktankItem::new);
    public static final DeferredHolder<Item, Item> ADVANCED_STEEL_BACKTANK =
            registerBacktank("advanced_steel_backtank",                     "advanced_steel_diving",                     () -> AdvancedSteelDivingItem.ARMOR_MATERIAL,                     MutCBlocks.ADVANCED_STEEL_BACKTANK,                     true,                     AdvancedSteelBacktankItem::new);
    public static final DeferredHolder<Item, Item> DEBRIS_LOG_WATER_WHEEL =
            REGISTRY.register("debris_log_water_wheel",
                    () -> new BlockItem(MutCBlocks.DEBRIS_LOG_WATER_WHEEL.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> LARGE_DEBRIS_LOG_WATER_WHEEL =
            REGISTRY.register("large_debris_log_water_wheel",
                    () -> new BlockItem(MutCBlocks.LARGE_DEBRIS_LOG_WATER_WHEEL.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> OBSIDIAN_WATER_WHEEL =
            REGISTRY.register("obsidian_water_wheel",
                    () -> new BlockItem(MutCBlocks.OBSIDIAN_WATER_WHEEL.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> STEEL_WATER_WHEEL =
            REGISTRY.register("steel_water_wheel",
                    () -> new BlockItem(MutCBlocks.STEEL_WATER_WHEEL.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> GILDING_WATER_WHEEL = REGISTRY.register("gilding_water_wheel", () -> new BlockItem(MutCBlocks.GILDING_WATER_WHEEL.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> BLUE_DIAMOND_WATER_WHEEL = REGISTRY.register("blue_diamond_water_wheel", () -> new BlockItem(MutCBlocks.BLUE_DIAMOND_WATER_WHEEL.get(), new Item.Properties()));
    public static final DeferredHolder<Item, Item> LARGE_OBSIDIAN_WATER_WHEEL = REGISTRY.register("large_obsidian_water_wheel", () -> new BlockItem(MutCBlocks.LARGE_OBSIDIAN_WATER_WHEEL.get(), new Item.Properties()));

    @FunctionalInterface
    private interface BacktankFactory<B extends MutCreateBacktankItem> {
        B create(Holder<ArmorMaterial> material, Item.Properties properties,
                 ResourceLocation textureLoc, Supplier<? extends Block> blockSupplier);
    }
    @FunctionalInterface
    private interface BasicBacktankFactory<B extends MutCreateBasicBacktankItem> {
        B create(Holder<ArmorMaterial> material, Item.Properties properties,
                 ResourceLocation textureLoc, Supplier<? extends Block> blockSupplier);
    }

    private static <B extends MutCreateBasicBacktankItem> DeferredHolder<Item, Item> registerBasicBacktank(
            String name,
            String textureName,
            Supplier<Holder<ArmorMaterial>> materialSupplier,
            Supplier<? extends Block> blockSupplier,
            boolean fireResistant,
            BasicBacktankFactory<B> factory) {

        return REGISTRY.register(name, () -> {
            Holder<ArmorMaterial> material = materialSupplier.get();
            Item.Properties props = new Item.Properties().stacksTo(1);
            if (fireResistant) props = props.fireResistant();
            ResourceLocation textureLoc = ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, textureName);
            return factory.create(material, props, textureLoc, blockSupplier);
        });
    }

    private static <B extends MutCreateBacktankItem> DeferredHolder<Item, Item> registerBacktank(
            String name,
            String textureName,   // ← 新增
            Supplier<Holder<ArmorMaterial>> materialSupplier,
            Supplier<? extends Block> blockSupplier,
            boolean fireResistant,
            BacktankFactory<B> factory) {

        return REGISTRY.register(name, () -> {
            Holder<ArmorMaterial> material = materialSupplier.get();
            Item.Properties props = new Item.Properties().stacksTo(1);
            if (fireResistant) props = props.fireResistant();
            ResourceLocation textureLoc = ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, textureName);
            return factory.create(material, props, textureLoc, blockSupplier);
        });
    }
}