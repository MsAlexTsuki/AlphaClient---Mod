package com.alpharip.staffmod.cosmetics.mixin;

import com.alpharip.staffmod.Cosmetics.System.EmoteController;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Applies the active emote pose after vanilla has calculated the player model pose. */
@Mixin(ModelBiped.class)
public abstract class ModelBipedEmoteMixin {
    @Shadow public ModelRenderer bipedRightArm;

    @Inject(method = "setRotationAngles", at = @At("TAIL"))
    private void alphaclient$applyEmotePose(float limbSwing, float limbSwingAmount,
                                            float ageInTicks, float netHeadYaw, float headPitch,
                                            float scaleFactor, Entity entityIn, CallbackInfo callbackInfo) {
        if (!(entityIn instanceof EntityPlayer)
                || !EmoteController.isPlayingLocal((EntityPlayer) entityIn)
                || bipedRightArm == null) {
            return;
        }

        float[] rotation = EmoteController.getRightArmRotation((EntityPlayer) entityIn);
        bipedRightArm.rotateAngleX = rotation[0];
        bipedRightArm.rotateAngleY = rotation[1];
        bipedRightArm.rotateAngleZ = rotation[2];
    }
}
