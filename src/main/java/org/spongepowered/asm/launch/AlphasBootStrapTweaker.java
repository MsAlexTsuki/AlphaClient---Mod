package org.spongepowered.asm.launch;

import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.LaunchClassLoader;
import org.spongepowered.asm.mixin.Mixins;

import java.io.File;
import java.util.List;

/**
 * AlphaClient's production Mixin bootstrap.
 *
 * This class is packaged in a separate internal JAR and loaded by Alpha
 * Launcher before Forge injects AlphaClient's CoreMod.
 */
public final class AlphasBootStrapTweaker implements ITweaker {

    public AlphasBootStrapTweaker() {
        MixinBootstrap.init();
    }

    @Override
    public void acceptOptions(List<String> args, File gameDir, File assetsDir, String profile) {
        Mixins.addConfiguration("alphacosmetics.mixins.json");
    }

    @Override
    public void injectIntoClassLoader(LaunchClassLoader classLoader) {
        // MixinBootstrap.init() performs the Mixin 0.7.11 initialization.
    }

    @Override
    public String getLaunchTarget() {
        return "net.minecraft.client.main.Main";
    }

    @Override
    public String[] getLaunchArguments() {
        return new String[0];
    }
}
