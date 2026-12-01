package org.spongepowered.asm.launch;

import net.minecraft.launchwrapper.ITweaker;
import net.minecraft.launchwrapper.LaunchClassLoader;
import org.spongepowered.asm.launch.platform.CommandLineOptions;
import org.spongepowered.asm.mixin.Mixins;

import java.io.File;
import java.util.List;

/**
 * AlphaClient's production Mixin bootstrap.
 *
 * This is intentionally a separate internal JAR, loaded by Alpha Launcher
 * before Forge injects AlphaClient's CoreMod. It uses Mixin's supported
 * LaunchWrapper bootstrap lifecycle without relying on MixinTweaker.
 */
public final class AlphasBootStrapTweaker implements ITweaker {

    public AlphasBootStrapTweaker() {
        MixinBootstrap.start();
    }

    @Override
    public void acceptOptions(List<String> args, File gameDir, File assetsDir, String profile) {
        MixinBootstrap.doInit(CommandLineOptions.ofArgs(args));
        Mixins.addConfiguration("alphacosmetics.mixins.json");
    }

    @Override
    public void injectIntoClassLoader(LaunchClassLoader classLoader) {
        MixinBootstrap.inject();
    }

    @Override
    public String getLaunchTarget() {
        return MixinBootstrap.getPlatform().getLaunchTarget();
    }

    @Override
    public String[] getLaunchArguments() {
        return new String[0];
    }
}
