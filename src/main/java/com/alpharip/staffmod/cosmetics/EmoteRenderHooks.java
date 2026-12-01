// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.cosmetics;

import com.alpharip.staffmod.Cosmetics.System.EmoteController;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.player.EntityPlayer;

/** Runtime hook called by AlphaClient's ModelBiped CoreMod transformer. */
public final class EmoteRenderHooks {
    private EmoteRenderHooks() { }

    public static void applyEmotePose(Object modelObject, Object entityObject) {
        if (!(modelObject instanceof ModelBiped) || !(entityObject instanceof EntityPlayer)) {
            return;
        }

        ModelBiped model = (ModelBiped) modelObject;
        EntityPlayer player = (EntityPlayer) entityObject;
        if (model.bipedRightArm == null || !EmoteController.isPlayingLocal(player)) {
            return;
        }

        float[] rotation = EmoteController.getRightArmRotation();
        if (rotation == null || rotation.length < 3) {
            return;
        }

        model.bipedRightArm.rotateAngleX = rotation[0];
        model.bipedRightArm.rotateAngleY = rotation[1];
        model.bipedRightArm.rotateAngleZ = rotation[2];
    }
}
