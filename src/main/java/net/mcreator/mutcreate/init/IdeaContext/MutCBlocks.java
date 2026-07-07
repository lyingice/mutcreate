package net.mcreator.mutcreate.init.IdeaContext;

import net.mcreator.mutcreate.MutcreateMod;
import net.mcreator.mutcreate.block.*;
import net.mcreator.mutcreate.block.DebrisLogWaterWheelBlock;
import net.mcreator.mutcreate.block.IronBacktankBlock;
import net.mcreator.mutcreate.block.NetheriteCopperBacktankBlock;
import net.mcreator.mutcreate.block.SteelBacktankBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MutCBlocks {
    public static final DeferredRegister<Block> REGISTRY =
            DeferredRegister.create(Registries.BLOCK, MutcreateMod.MODID);

    public static final DeferredHolder<Block, Block> NETHERITE_COPPER_BACKTANK =
            REGISTRY.register("netherite_copper_backtank",
                    NetheriteCopperBacktankBlock::new);
    public static final DeferredHolder<Block, Block> ADVANCED_STEEL_BACKTANK =             REGISTRY.register("advanced_steel_backtank",                     AdvancedSteelBacktankBlock::new);
    public static final DeferredHolder<Block, Block> STEEL_BACKTANK =
            REGISTRY.register("steel_backtank",
                    SteelBacktankBlock::new);
    public static final DeferredHolder<Block, Block> IRON_BACKTANK =
            REGISTRY.register("iron_backtank",
                    IronBacktankBlock::new);
    public static final DeferredHolder<Block, Block> DEBRIS_LOG_WATER_WHEEL =
            REGISTRY.register("debris_log_water_wheel",
                    () -> new DebrisLogWaterWheelBlock(BlockBehaviour.Properties.of()
                            .strength(3.0F)
                            .noOcclusion()));
    public static final DeferredHolder<Block, Block> LARGE_DEBRIS_LOG_WATER_WHEEL =
            REGISTRY.register("large_debris_log_water_wheel",
                    () -> new LargeDebrisLogWaterWheelBlock(BlockBehaviour.Properties.of()
                            .strength(3.0F)
                            .noOcclusion()));
    public static final DeferredHolder<Block, Block> LARGE_DEBRIS_LOG_WATER_WHEEL_STRUCTURAL =
            REGISTRY.register("large_debris_log_water_wheel_structural",
                    () -> new LargeDebrisLogWaterWheelStructuralBlock(BlockBehaviour.Properties.of()
                            .strength(3.0F)
                            .noOcclusion()));
    public static final DeferredHolder<Block, Block> OBSIDIAN_WATER_WHEEL =
            REGISTRY.register("obsidian_water_wheel", ObsidianWaterWheelBlock::new);
    public static final DeferredHolder<Block, Block> STEEL_WATER_WHEEL =
            REGISTRY.register("steel_water_wheel", SteelWaterWheelBlock::new);
    public static final DeferredHolder<Block, Block> GILDING_WATER_WHEEL = REGISTRY.register("gilding_water_wheel", GildingWaterWheelBlock::new);
    public static final DeferredHolder<Block, Block> BLUE_DIAMOND_WATER_WHEEL = REGISTRY.register("blue_diamond_water_wheel", BlueDiamondWaterWheelBlock::new);
    public static final DeferredHolder<Block, Block> LARGE_OBSIDIAN_WATER_WHEEL = REGISTRY.register("large_obsidian_water_wheel", LargeObsidianWaterWheelBlock::new);
    public static final DeferredHolder<Block, Block> LARGE_OBSIDIAN_WATER_WHEEL_STRUCTURAL =
            REGISTRY.register("large_obsidian_water_wheel_structural", LargeObsidianWaterWheelStructuralBlock::new);
}