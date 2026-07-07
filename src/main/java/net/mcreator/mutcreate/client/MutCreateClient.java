package net.mcreator.mutcreate.client;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelRenderer;
import com.simibubi.create.content.kinetics.waterwheel.WaterWheelVisual;
import dev.engine_room.flywheel.api.visual.BlockEntityVisual;
import dev.engine_room.flywheel.api.visualization.BlockEntityVisualizer;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.api.visualization.VisualizerRegistry;
import net.mcreator.mutcreate.MutcreateMod;
import net.mcreator.mutcreate.block.ObsidianWaterWheelBlockEntity;
import net.mcreator.mutcreate.client.renderer.BacktankRenderer;
import net.mcreator.mutcreate.client.renderer.DebrisLogWaterWheelRenderer;
import net.mcreator.mutcreate.client.visual.*;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlockEntities;
import net.mcreator.mutcreate.init.IdeaContext.MutCBlocks;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.extensions.common.IClientBlockExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;

import static net.mcreator.mutcreate.init.IdeaContext.MutCBlocks.*;

@EventBusSubscriber(modid = MutcreateMod.MODID, value = Dist.CLIENT)
public class MutCreateClient {

    public static void init(IEventBus modEventBus, ModContainer modContainer) {
    }
    @SubscribeEvent
    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerBlock(new IClientBlockExtensions() {
            @Override
            public boolean addDestroyEffects(BlockState state, Level level, BlockPos pos, ParticleEngine manager) {
                return true;
            }
        }, MutCBlocks.LARGE_DEBRIS_LOG_WATER_WHEEL_STRUCTURAL.get());
        event.registerBlock(new IClientBlockExtensions() {
            @Override
            public boolean addDestroyEffects(BlockState state, Level level, BlockPos pos, ParticleEngine manager) {
                return true;
            }
        }, MutCBlocks.LARGE_OBSIDIAN_WATER_WHEEL_STRUCTURAL.get());
    }


    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(DEBRIS_LOG_WATER_WHEEL.get(), RenderType.cutoutMipped());
        ItemBlockRenderTypes.setRenderLayer(MutCBlocks.LARGE_DEBRIS_LOG_WATER_WHEEL.get(), RenderType.cutoutMipped());
        ItemBlockRenderTypes.setRenderLayer(OBSIDIAN_WATER_WHEEL.get(),RenderType.cutoutMipped());
        ItemBlockRenderTypes.setRenderLayer(STEEL_WATER_WHEEL.get(),RenderType.cutoutMipped());
        ItemBlockRenderTypes.setRenderLayer(GILDING_WATER_WHEEL.get(),RenderType.cutoutMipped());
        ItemBlockRenderTypes.setRenderLayer(BLUE_DIAMOND_WATER_WHEEL.get(),RenderType.cutoutMipped());
        ItemBlockRenderTypes.setRenderLayer(LARGE_OBSIDIAN_WATER_WHEEL.get(),RenderType.cutoutMipped());
        event.enqueueWork(() -> {
            VisualizerRegistry.setVisualizer(
                    MutCBlockEntities.NETHERITE_COPPER_BACKTANK.get(),
                    MutCreateBacktankVisualizer.INSTANCE
            );
            VisualizerRegistry.setVisualizer(
                    MutCBlockEntities.STEEL_BACKTANK.get(),
                    MutCreateBacktankVisualizer.INSTANCE
            );
            VisualizerRegistry.setVisualizer(
                    MutCBlockEntities.DEBRIS_LOG_WATER_WHEEL.get(),
                    DebrisLogWaterWheelVisualizer.INSTANCE
            );
            VisualizerRegistry.setVisualizer(
                    MutCBlockEntities.IRON_BACKTANK.get(),
                    MutCreateBacktankVisualizer.INSTANCE
            );
            VisualizerRegistry.setVisualizer(
                    MutCBlockEntities.ADVANCED_STEEL_BACKTANK.get(),
                    MutCreateBacktankVisualizer.INSTANCE
            );
            VisualizerRegistry.setVisualizer(
                    MutCBlockEntities.LARGE_DEBRIS_LOG_WATER_WHEEL.get(),
                    LargeDebrisLogWaterWheelVisualizer.INSTANCE
            );
            VisualizerRegistry.setVisualizer(MutCBlockEntities.OBSIDIAN_WATER_WHEEL.get(), GenericWaterWheelVisualizer.INSTANCE);
            VisualizerRegistry.setVisualizer(MutCBlockEntities.STEEL_WATER_WHEEL.get(), GenericWaterWheelVisualizer.INSTANCE);
            VisualizerRegistry.setVisualizer(MutCBlockEntities.GILDING_WATER_WHEEL.get(), GenericWaterWheelVisualizer.INSTANCE);
            VisualizerRegistry.setVisualizer(MutCBlockEntities.BLUE_DIAMOND_WATER_WHEEL.get(), GenericWaterWheelVisualizer.INSTANCE);
            VisualizerRegistry.setVisualizer(MutCBlockEntities.LARGE_OBSIDIAN_WATER_WHEEL.get(), GenericLargeWaterWheelVisualizer.INSTANCE);
        });
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(
                MutCBlockEntities.NETHERITE_COPPER_BACKTANK.get(),
                BacktankRenderer::new
        );
        event.registerBlockEntityRenderer(
                MutCBlockEntities.STEEL_BACKTANK.get(),
                BacktankRenderer::new
        );
        event.registerBlockEntityRenderer(
                MutCBlockEntities.IRON_BACKTANK.get(),
                BacktankRenderer::new
        );
        event.registerBlockEntityRenderer(
                MutCBlockEntities.ADVANCED_STEEL_BACKTANK.get(),
                BacktankRenderer::new
        );
        event.registerBlockEntityRenderer(
                MutCBlockEntities.DEBRIS_LOG_WATER_WHEEL.get(),
                DebrisLogWaterWheelRenderer::new
        );
        event.registerBlockEntityRenderer(
                MutCBlockEntities.LARGE_DEBRIS_LOG_WATER_WHEEL.get(),
                ctx -> new DebrisLogWaterWheelRenderer(ctx)
        );
        event.registerBlockEntityRenderer(
                MutCBlockEntities.OBSIDIAN_WATER_WHEEL.get(),
                WaterWheelRenderer::standard
        );
        event.registerBlockEntityRenderer(MutCBlockEntities.STEEL_WATER_WHEEL.get(), DebrisLogWaterWheelRenderer::new);
        event.registerBlockEntityRenderer(MutCBlockEntities.GILDING_WATER_WHEEL.get(), DebrisLogWaterWheelRenderer::new);
        event.registerBlockEntityRenderer(MutCBlockEntities.BLUE_DIAMOND_WATER_WHEEL.get(), DebrisLogWaterWheelRenderer::new);
        event.registerBlockEntityRenderer(MutCBlockEntities.LARGE_OBSIDIAN_WATER_WHEEL.get(), ctx -> new DebrisLogWaterWheelRenderer(ctx));
    }
    @SubscribeEvent
    public static void registerAdditionalModels(ModelEvent.RegisterAdditional event) {
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/netherite_copper_backtank/block_shaft_input")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/steel_backtank/block_shaft_input")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/iron_backtank/block_shaft_input")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/advanced_steel_backtank/block_shaft_input")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/debris_log_water_wheel/wheel")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/debris_log_water_wheel/textures")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/debris_log_water_wheel/item")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/large_debris_log_water_wheel/item")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/large_debris_log_water_wheel/block")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/large_debris_log_water_wheel/block_extension")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/large_debris_log_water_wheel/textures")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/obsidian_water_wheel/wheel")));
        event.register(ModelResourceLocation.standalone(
                ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/steel_water_wheel/wheel")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/gilding_water_wheel/wheel")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/blue_diamond_water_wheel/wheel")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/large_obsidian_water_wheel/block")));
        event.register(ModelResourceLocation.standalone(ResourceLocation.fromNamespaceAndPath(MutcreateMod.MODID, "block/large_obsidian_water_wheel/block_extension")));
    }
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        MutCreateBacktankFirstPersonRenderer.clientTick();
    }
}