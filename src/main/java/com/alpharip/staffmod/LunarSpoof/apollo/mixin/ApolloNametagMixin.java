// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.LunarSpoof.apollo.mixin;

import com.alpharip.staffmod.LunarSpoofApollo.apollo.ApolloNametagRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Draws Apollo-provided extra nametag lines separately from Alpha decorations. */
@Mixin(Render.class)
public abstract class ApolloNametagMixin {
    @Inject(method = "renderLivingLabel", at = @At("TAIL"))
    private void alphaclient$renderApolloNametag(Entity entity, String name,
                                                  double x, double y, double z, int maxDistance,
                                                  CallbackInfo callbackInfo) {
        ApolloNametagRenderer.render(
                ((Render<?>) (Object) this).getRenderManager(), entity, name, x, y, z
        );
    }
}
