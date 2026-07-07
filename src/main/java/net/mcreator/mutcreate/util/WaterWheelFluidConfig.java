package net.mcreator.mutcreate.util;

import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelBlockEntity;
import net.createmod.catnip.data.Iterate;
import net.mcreator.mutcreate.block.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;

import java.util.*;

public class WaterWheelFluidConfig {
    public record FluidBonus(
            TagKey<Fluid> fluidTag,     // 液体标签
            ResourceLocation fluidId,   // 或指定流体 ID（优先于 tag）
            Class<? extends Block> wheelClass, // null 表示所有水车
            float speedMultiplier,
            float stressMultiplier,
            boolean consumeSource,
            boolean damageEntities
    ) {
        public boolean matches(FluidState fluid) {
            ResourceLocation fluidKey = BuiltInRegistries.FLUID.getKey(fluid.getType());
            if (fluidId != null) {
                if (fluidKey.equals(fluidId)) return true;
                ResourceLocation stillId = ResourceLocation.fromNamespaceAndPath(
                        fluidKey.getNamespace(), fluidKey.getPath().replace("flowing_", ""));
                if (stillId.equals(fluidId)) return true;
            }
            if (fluidTag != null && fluid.is(fluidTag)) return true;
            return false;
        }
    }

    private static final Map<String, FluidBonus> BONUSES = new LinkedHashMap<>();

    public static Collection<FluidBonus> all() {
        return BONUSES.values();
    }

    public static void register(String name, FluidBonus bonus) {
        BONUSES.put(name, bonus);
    }


    public static FluidBonus getBonus(WaterWheelBlockEntity be) {
        Block wheelBlock = be.getBlockState().getBlock();
        for (FluidBonus bonus : BONUSES.values()) {
            if (bonus.wheelClass != null && !bonus.wheelClass.isInstance(wheelBlock)) continue;
            for (BlockPos offset : getSurroundingOffsets(be)) {
                FluidState fluid = be.getLevel().getFluidState(offset);
                if (bonus.matches(fluid)) return bonus;
            }
        }
        return null;
    }

    private static Iterable<BlockPos> getSurroundingOffsets(WaterWheelBlockEntity be) {
        BlockPos pos = be.getBlockPos();
        Direction.Axis axis = ((IRotate) be.getBlockState().getBlock()).getRotationAxis(be.getBlockState());
        return () -> Arrays.stream(Iterate.directions)
                .filter(d -> d.getAxis() != axis)
                .map(pos::relative)
                .iterator();
    }


    static {
        register("obsidian_lava", new FluidBonus(
                FluidTags.LAVA, null, ObsidianWaterWheelBlock.class,
                2.0f, 2.0f, false, true
        ));
        register("large_obsidian_lava", new FluidBonus(
                FluidTags.LAVA, null, LargeObsidianWaterWheelBlock.class,
                4.0f, 1f, false, true
        ));
        register("heavy_water",new FluidBonus(
                null, ResourceLocation.parse("mutcreate:heavy_water"),null,
                2f,2f,false,false
        ));
        // 自定义液体示例
        // register("custom_fluid", new FluidBonus(
        //     null, ResourceLocation.parse("mutcreate:super_water"),
        //     DebrisLogWaterWheelBlock.class,
        //     3.0f, 3.0f, true, false
        // ));
    }
}