// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.modules.AlphaModule;
import com.alpharip.staffmod.modules.AlphaModuleRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.entity.EntityLivingBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Allows vanilla to render the local player's normal nametag in third person
 * while the Name Viewer module is enabled.
 */
@Mixin(RendererLivingEntity.class)
public abstract class LocalNameTagMixin {
    @Inject(method = "canRenderName", at = @At("HEAD"), cancellable = true)
    private void alphaclient$allowLocalNameTag(EntityLivingBase entity,
                                                CallbackInfoReturnable<Boolean> callback) {
        Minecraft minecraft = Minecraft.getMinecraft();
        if (entity == null || entity.isInvisible() || minecraft == null || minecraft.thePlayer == null
                || minecraft.gameSettings == null || minecraft.gameSettings.thirdPersonView == 0
                || !entity.getUniqueID().equals(minecraft.thePlayer.getUniqueID())) {
            return;
        }

        AlphaModule module = AlphaModuleRegistry.find("name-viewer");
        if (module != null && module.isEnabled() && module.isUnlocked()) {
            callback.setReturnValue(true);
        }
    }
}