package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.loading.AlphaLoadingScreenRenderer;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adapts Forge 1.8.9's existing splash render thread to AlphaClient's 16:9
 * background while retaining Forge's real ProgressManager bars and lifecycle.
 */
@Mixin(targets = "net.minecraftforge.fml.client.SplashProgress$3")
public abstract class SplashProgressThreadMixin {

    @Redirect(method = "run",
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glVertex2f(FF)V", ordinal = 0))
    private void alphaclient$backgroundTopLeft(float x, float y) {
        GL11.glVertex2f(320.0F - Display.getWidth() / 2.0F,
                240.0F - Display.getHeight() / 2.0F);
    }

    @Redirect(method = "run",
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glVertex2f(FF)V", ordinal = 1))
    private void alphaclient$backgroundBottomLeft(float x, float y) {
        GL11.glVertex2f(320.0F - Display.getWidth() / 2.0F,
                240.0F + Display.getHeight() / 2.0F);
    }

    @Redirect(method = "run",
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glVertex2f(FF)V", ordinal = 2))
    private void alphaclient$backgroundBottomRight(float x, float y) {
        GL11.glVertex2f(320.0F + Display.getWidth() / 2.0F,
                240.0F + Display.getHeight() / 2.0F);
    }

    @Redirect(method = "run",
            at = @At(value = "INVOKE",
                    target = "Lorg/lwjgl/opengl/GL11;glVertex2f(FF)V", ordinal = 3))
    private void alphaclient$backgroundTopRight(float x, float y) {
        GL11.glVertex2f(320.0F + Display.getWidth() / 2.0F,
                240.0F - Display.getHeight() / 2.0F);
    }

    @ModifyConstant(method = "run", constant = @org.spongepowered.asm.mixin.injection.Constant(floatValue = 310.0F))
    private float alphaclient$moveProgressBarsToLowerArea(float original) {
        return 500.0F;
    }

    @Inject(method = "run",
            at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/Display;update()V"))
    private void alphaclient$drawRamUsage(CallbackInfo callbackInfo) {
        AlphaLoadingScreenRenderer.drawRamUsage();
    }
}
