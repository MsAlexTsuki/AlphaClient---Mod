package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.loading.AlphaLoadingScreenRenderer;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adapts Forge 1.8.9's existing splash render thread to AlphaClient's 16:9
 * background while retaining Forge's real ProgressManager bars and lifecycle.
 */
@Mixin(targets = "net.minecraftforge.fml.client.SplashProgress$3", remap = false)
public abstract class SplashProgressThreadMixin {

    @Redirect(method = "run()V", remap = false,
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glTranslatef(FFF)V",
                    ordinal = 0, remap = false))
    private void alphaclient$moveProgressBarsBelowLogo(float x, float y, float z) {
        // Forge hardcodes the progress group at Y=310, which overlaps AlphaClient's logo.
        // Anchor it below the logo using the current display height so it stays positioned
        // consistently in windowed and fullscreen modes at different resolutions.
        GL11.glTranslatef(x, 240.0F + Display.getHeight() * 0.14F, z);
    }

    @Redirect(method = "run()V", remap = false,
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glVertex2f(FF)V",
                    ordinal = 0, remap = false))
    private void alphaclient$backgroundTopLeft(float x, float y) {
        GL11.glVertex2f(320.0F - Display.getWidth() / 2.0F,
                240.0F - Display.getHeight() / 2.0F);
    }

    @Redirect(method = "run()V", remap = false,
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glVertex2f(FF)V",
                    ordinal = 1, remap = false))
    private void alphaclient$backgroundBottomLeft(float x, float y) {
        GL11.glVertex2f(320.0F - Display.getWidth() / 2.0F,
                240.0F + Display.getHeight() / 2.0F);
    }

    @Redirect(method = "run()V", remap = false,
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glVertex2f(FF)V",
                    ordinal = 2, remap = false))
    private void alphaclient$backgroundBottomRight(float x, float y) {
        GL11.glVertex2f(320.0F + Display.getWidth() / 2.0F,
                240.0F + Display.getHeight() / 2.0F);
    }

    @Redirect(method = "run()V", remap = false,
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glVertex2f(FF)V",
                    ordinal = 3, remap = false))
    private void alphaclient$backgroundTopRight(float x, float y) {
        GL11.glVertex2f(320.0F + Display.getWidth() / 2.0F,
                240.0F - Display.getHeight() / 2.0F);
    }

    @Inject(method = "run()V", remap = false,
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/Display;update()V",
                    remap = false))
    private void alphaclient$drawRamUsage(CallbackInfo callbackInfo) {
        AlphaLoadingScreenRenderer.drawRamUsage();
    }
}
