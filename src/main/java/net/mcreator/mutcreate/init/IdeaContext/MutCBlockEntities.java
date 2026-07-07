package net.mcreator.mutcreate.init.IdeaContext;

import net.mcreator.mutcreate.MutcreateMod;
import net.mcreator.mutcreate.block.*;
import net.mcreator.mutcreate.block.NetheriteCopperBacktankBlockEntity;
import net.mcreator.mutcreate.block.SteelBacktankBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;

public class MutCBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTRY =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MutcreateMod.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NetheriteCopperBacktankBlockEntity>> NETHERITE_COPPER_BACKTANK =
            REGISTRY.register("netherite_copper_backtank",
                    () -> new BlockEntityType<>(
                            NetheriteCopperBacktankBlockEntity::new,
                            Set.of(MutCBlocks.NETHERITE_COPPER_BACKTANK.get()),
                            null
                    ));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SteelBacktankBlockEntity>> STEEL_BACKTANK =
            REGISTRY.register("steel_backtank",
                    () -> new BlockEntityType<>(
                            SteelBacktankBlockEntity::new,
                            Set.of(MutCBlocks.STEEL_BACKTANK.get()),
                            null
                    ));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<IronBacktankBlockEntity>> IRON_BACKTANK =
            REGISTRY.register("iron_backtank",
                    () -> new BlockEntityType<>(
                            IronBacktankBlockEntity::new,
                            Set.of(MutCBlocks.IRON_BACKTANK.get()),
                            null
                    ));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AdvancedSteelBacktankBlockEntity>> ADVANCED_STEEL_BACKTANK =
            REGISTRY.register("advanced_steel_backtank",
            () -> new BlockEntityType<>(AdvancedSteelBacktankBlockEntity::new,
            Set.of(MutCBlocks.ADVANCED_STEEL_BACKTANK.get()),
            null
            ));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DebrisLogWaterWheelBlockEntity>> DEBRIS_LOG_WATER_WHEEL =
            REGISTRY.register("debris_log_water_wheel",
                    () -> new BlockEntityType<>(
                            DebrisLogWaterWheelBlockEntity::new,
                            Set.of(MutCBlocks.DEBRIS_LOG_WATER_WHEEL.get()),
                            null
                    ));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LargeDebrisLogWaterWheelBlockEntity>> LARGE_DEBRIS_LOG_WATER_WHEEL =
            REGISTRY.register("large_debris_log_water_wheel",
                    () -> new BlockEntityType<>(
                            LargeDebrisLogWaterWheelBlockEntity::new,
                            Set.of(MutCBlocks.LARGE_DEBRIS_LOG_WATER_WHEEL.get()),
                            null
                    ));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ObsidianWaterWheelBlockEntity>> OBSIDIAN_WATER_WHEEL =
            REGISTRY.register("obsidian_water_wheel",
                    () -> new BlockEntityType<>(
                            ObsidianWaterWheelBlockEntity::new,
                            Set.of(MutCBlocks.OBSIDIAN_WATER_WHEEL.get()),
                            null
                    ));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SteelWaterWheelBlockEntity>> STEEL_WATER_WHEEL =
            REGISTRY.register("steel_water_wheel",
                    () -> new BlockEntityType<>(
                            SteelWaterWheelBlockEntity::new,
                            Set.of(MutCBlocks.STEEL_WATER_WHEEL.get()),
                            null
                    ));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<GildingWaterWheelBlockEntity>> GILDING_WATER_WHEEL =
            REGISTRY.register("gilding_water_wheel", () -> new BlockEntityType<>(GildingWaterWheelBlockEntity::new, Set.of(MutCBlocks.GILDING_WATER_WHEEL.get()), null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<BlueDiamondWaterWheelBlockEntity>> BLUE_DIAMOND_WATER_WHEEL =
            REGISTRY.register("blue_diamond_water_wheel", () -> new BlockEntityType<>(BlueDiamondWaterWheelBlockEntity::new, Set.of(MutCBlocks.BLUE_DIAMOND_WATER_WHEEL.get()), null));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<LargeObsidianWaterWheelBlockEntity>> LARGE_OBSIDIAN_WATER_WHEEL =
            REGISTRY.register("large_obsidian_water_wheel", () -> new BlockEntityType<>(LargeObsidianWaterWheelBlockEntity::new, Set.of(MutCBlocks.LARGE_OBSIDIAN_WATER_WHEEL.get()), null));
}