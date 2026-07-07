package net.mcreator.mutcreate.init;

import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.mcreator.mutcreate.MutcreateMod;
import net.minecraft.resources.ResourceLocation;

public class MutCreatePartialModels {

    public static final PartialModel NETHERITE_COPPER_BACKTANK_COGS =
            PartialModel.of(ResourceLocation.parse("create:block/netherite_backtank/block_cogs"));
    public static final PartialModel NETHERITE_COPPER_BACKTANK_SHAFT =
            PartialModel.of(ResourceLocation.parse("mutcreate:block/netherite_copper_backtank/block_shaft_input"));
    public static final PartialModel STEEL_BACKTANK_SHAFT =
            PartialModel.of(ResourceLocation.parse("mutcreate:block/steel_backtank/block_shaft_input"));
    public static final PartialModel IRON_BACKTANK_SHAFT =
            PartialModel.of(ResourceLocation.parse("mutcreate:block/iron_backtank/block_shaft_input"));
    public static final PartialModel ADVANCED_STEEL_BACKTANK_SHAFT =
            PartialModel.of(ResourceLocation.parse("mutcreate:block/advanced_steel_backtank/block_shaft_input"));

    public static final PartialModel DEBRIS_LOG_WATER_WHEEL =
            PartialModel.of(ResourceLocation.parse("mutcreate:block/debris_log_water_wheel/wheel"));
    private static PartialModel block(String path) {
        return PartialModel.of(ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/" + path));
    }
    public static final PartialModel LARGE_DEBRIS_LOG_WATER_WHEEL =
            block("large_debris_log_water_wheel/block");
    public static final PartialModel LARGE_DEBRIS_LOG_WATER_WHEEL_EXTENSION =
            block("large_debris_log_water_wheel/block_extension");
    public static final PartialModel OBSIDIAN_WATER_WHEEL =
            block("obsidian_water_wheel/wheel");

    public static void init() {
    }
}