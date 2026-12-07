package org.spongepowered.asm.launch;

import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.LaunchClassLoader;
import org.spongepowered.asm.launch.platform.MixinPlatformManager;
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
        MixinBootstrap.start();
    }

    @Override
    public void acceptOptions(List<String> args, File gameDir, File assetsDir, String profile) {
        MixinBootstrap.doInit(args);
        Mixins.addConfiguration("alphacosmetics.mixins.json");
        Mixins.addConfiguration("alphalunarspoof.mixins.json");
    }

    @Override
    public void injectIntoClassLoader(LaunchClassLoader classLoader) {
        MixinBootstrap.inject();
    }

    @Override
    public String getLaunchTarget() {
        MixinPlatformManager platform = MixinBootstrap.getPlatform();
        return platform.getLaunchTarget();
    }

    @Override
    public String[] getLaunchArguments() {
        return new String[0];
    }
}
