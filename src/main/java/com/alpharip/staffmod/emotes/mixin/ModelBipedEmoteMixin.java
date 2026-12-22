package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.Cosmetics.System.EmoteController;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Applies the active emote pose after vanilla has calculated the player model pose. */
@Mixin(ModelBiped.class)
public abstract class ModelBipedEmoteMixin {
    @Shadow public ModelRenderer bipedHead;
    @Shadow public ModelRenderer bipedRightArm;
    @Shadow public ModelRenderer bipedLeftArm;
    @Shadow public ModelRenderer bipedRightLeg;
    @Shadow public ModelRenderer bipedLeftLeg;

    @Unique
    private boolean alphaclient$flyRootTransformActive;

    @Inject(method = "setRotationAngles", at = @At("TAIL"))
    private void alphaclient$applyEmotePose(float limbSwing, float limbSwingAmount,
                                            float ageInTicks, float netHeadYaw, float headPitch,
                                            float scaleFactor, Entity entityIn, CallbackInfo callbackInfo) {
        if (!(entityIn instanceof EntityPlayer)
                || !EmoteController.isPlayingLocal((EntityPlayer) entityIn)
                || bipedRightArm == null) {
            return;
        }

        EntityPlayer player = (EntityPlayer) entityIn;
        if (!EmoteController.isFlyLocal(player)) {
            float[] rotation = EmoteController.getRightArmRotation(player);
            bipedRightArm.rotateAngleX = rotation[0];
            bipedRightArm.rotateAngleY = rotation[1];
            bipedRightArm.rotateAngleZ = rotation[2];
            return;
        }

        float[] pose = EmoteController.getModelPose(player);
        bipedRightArm.rotateAngleX = pose[0];
        bipedRightArm.rotateAngleY = pose[1];
        bipedRightArm.rotateAngleZ = pose[2];

        if (bipedLeftArm != null) {
            bipedLeftArm.rotateAngleX = pose[3];
            bipedLeftArm.rotateAngleY = pose[4];
            bipedLeftArm.rotateAngleZ = pose[5];
        }
        if (bipedHead != null) {
            bipedHead.rotateAngleX = pose[6];
            bipedHead.rotateAngleY = pose[7];
            bipedHead.rotateAngleZ = pose[8];
        }
        if (bipedRightLeg != null) {
            bipedRightLeg.rotateAngleX = pose[9];
            bipedRightLeg.rotateAngleY = pose[10];
            bipedRightLeg.rotateAngleZ = pose[11];
        }
        if (bipedLeftLeg != null) {
            bipedLeftLeg.rotateAngleX = pose[12];
            bipedLeftLeg.rotateAngleY = pose[13];
            bipedLeftLeg.rotateAngleZ = pose[14];
        }
    }

    /**
     * ModelBiped.render calls setRotationAngles and then renders every body part.
     * Apply the root translation around that complete render call instead of
     * modifying rotationPointY, which vanilla does not reset for every part.
     */
    @Inject(method = "render", at = @At("HEAD"))
    private void alphaclient$beginFlyRootTransform(Entity entityIn, float limbSwing,
                                                   float limbSwingAmount, float ageInTicks,
                                                   float netHeadYaw, float headPitch, float scale,
                                                   CallbackInfo callbackInfo) {
        alphaclient$flyRootTransformActive = false;
        if (!(entityIn instanceof EntityPlayer)
                || !EmoteController.isFlyLocal((EntityPlayer) entityIn)) {
            return;
        }

        float[] pose = EmoteController.getModelPose((EntityPlayer) entityIn);
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, -pose[15] * scale, 0.0F);
        alphaclient$flyRootTransformActive = true;
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void alphaclient$endFlyRootTransform(Entity entityIn, float limbSwing,
                                                 float limbSwingAmount, float ageInTicks,
                                                 float netHeadYaw, float headPitch, float scale,
                                                 CallbackInfo callbackInfo) {
        if (alphaclient$flyRootTransformActive) {
            GlStateManager.popMatrix();
            alphaclient$flyRootTransformActive = false;
        }
    }
}
