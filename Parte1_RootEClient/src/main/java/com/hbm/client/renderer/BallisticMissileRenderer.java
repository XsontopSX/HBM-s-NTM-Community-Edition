package com.hbm.client.renderer;

import com.hbm.entity.BallisticMissileEntity;
import com.hbm.registry.ModItems;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class BallisticMissileRenderer extends EntityRenderer<BallisticMissileEntity> {
    private final ItemRenderer itemRenderer;

    public BallisticMissileRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemRenderer = context.getItemRenderer();
    }

    @Override
    public void render(BallisticMissileEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.translate(0.0, 0.9, 0.0);

        Vec3 vel = entity.getDeltaMovement();
        if (vel.lengthSqr() > 1.0E-4) {
            float yaw = (float) Math.toDegrees(Math.atan2(vel.x, vel.z));
            double horiz = Math.hypot(vel.x, vel.z);
            float pitch = (float) Math.toDegrees(Math.atan2(horiz, vel.y));
            poseStack.mulPose(Axis.YP.rotationDegrees(yaw));
            poseStack.mulPose(Axis.XP.rotationDegrees(pitch));
        }

        poseStack.scale(2.2f, 2.2f, 2.2f);
        ItemStack stack = switch (entity.getMissileType()) {
            case HE -> ModItems.MISSILE_GENERIC.get().getDefaultInstance();
            case INCENDIARY -> ModItems.MISSILE_INCENDIARY.get().getDefaultInstance();
            case NUCLEAR -> ModItems.MISSILE_NUCLEAR.get().getDefaultInstance();
        };
        itemRenderer.renderStatic(stack, ItemDisplayContext.FIXED, packedLight, OverlayTexture.NO_OVERLAY,
                poseStack, buffer, entity.level(), entity.getId());
        poseStack.popPose();
        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(BallisticMissileEntity entity) {
        return InventoryMenu.BLOCK_ATLAS;
    }
}
