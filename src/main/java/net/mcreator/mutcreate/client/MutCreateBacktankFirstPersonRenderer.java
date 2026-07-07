package net.mcreator.mutcreate.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.mcreator.mutcreate.MutcreateMod;
import net.mcreator.mutcreate.api.armor.INetheriteChest;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderArmEvent;

@EventBusSubscriber(modid = MutcreateMod.MODID, value = Dist.CLIENT)
public class MutCreateBacktankFirstPersonRenderer {

    private static boolean rendererActive = false;
    private static ResourceLocation currentTexture = null;

    public static void clientTick() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            rendererActive = false;
            return;
        }
        ItemStack chest = mc.player.getItemBySlot(EquipmentSlot.CHEST);
        if (chest.getItem() instanceof INetheriteChest) {
            rendererActive = true;
            ResourceLocation armorTexture = chest.getItem()
                    .getArmorTexture(chest, mc.player, EquipmentSlot.CHEST, null, false);
            if (armorTexture != null) {
                String path = armorTexture.getPath()
                        .replace("_layer_1.png", "_arm.png");
                currentTexture = ResourceLocation.fromNamespaceAndPath(
                        armorTexture.getNamespace(), path);
            }
        } else {
            rendererActive = false;
            currentTexture = null;
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onRenderPlayerHand(RenderArmEvent event) {
        if (!rendererActive || currentTexture == null) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        if (player == null) return;

        MultiBufferSource buffer = event.getMultiBufferSource();
        if (!(mc.getEntityRenderDispatcher().getRenderer(player) instanceof PlayerRenderer pr)) return;

        PlayerModel<AbstractClientPlayer> model = pr.getModel();
        model.attackTime = 0.0F;
        model.crouching = false;
        model.swimAmount = 0.0F;
        model.setupAnim(player, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);

        ModelPart armPart = event.getArm() == HumanoidArm.LEFT ? model.leftSleeve : model.rightSleeve;
        armPart.xRot = 0.0F;

        armPart.render(
                event.getPoseStack(),
                buffer.getBuffer(RenderType.entitySolid(currentTexture)),
                LightTexture.FULL_BRIGHT,
                OverlayTexture.NO_OVERLAY
        );
        event.setCanceled(true);
    }
}