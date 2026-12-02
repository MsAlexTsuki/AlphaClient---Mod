package com.alpharip.staffmod.emotes.mixin;

import com.alpharip.staffmod.loading.AlphaLoadingScreenAssets;
import net.minecraftforge.fml.client.SplashProgress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Prepares AlphaClient's startup background before Forge loads its splash resources. */
@Mixin(value = SplashProgress.class, remap = false)
public abstract class SplashProgressMixin {
    @Inject(method = "start", at = @At("HEAD"), remap = false)
    private static void alphaclient$prepareStartupScreen(CallbackInfo callbackInfo) {
        AlphaLoadingScreenAssets.prepare();
    }
}
