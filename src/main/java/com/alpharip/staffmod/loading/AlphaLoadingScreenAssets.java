package com.alpharip.staffmod.loading;

import net.minecraft.client.Minecraft;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.FileInputStream;
import java.util.Properties;

/** Installs the bundled splash background into Forge's configured misc resource pack. */
public final class AlphaLoadingScreenAssets {
    private static final String RESOURCE_NAME = "alphaclient:alpha-loading-background.jpg";
    private static final String BUNDLED_RESOURCE =
            "assets/alphastaffmod/loading/alpha-loading-background.jpg";

    private AlphaLoadingScreenAssets() {
    }

    public static void prepare() {
        File gameDirectory = Minecraft.getMinecraft().mcDataDir;
        File configFile = new File(gameDirectory, "config/splash.properties");
        Properties properties = new Properties();

        if (configFile.isFile()) {
            try (InputStream input = new FileInputStream(configFile)) {
                properties.load(input);
            } catch (Exception ignored) {
                return;
            }
        }

        String resourcePackPath = properties.getProperty("resourcePackPath", "resources");
        File resourcePackDirectory = new File(gameDirectory, resourcePackPath);
        File backgroundFile = new File(resourcePackDirectory,
                "assets/" + RESOURCE_NAME.replace(':', '/'));

        try {
            File parent = backgroundFile.getParentFile();
            if (parent != null && !parent.exists() && !parent.mkdirs()) {
                return;
            }

            try (InputStream input = AlphaLoadingScreenAssets.class.getClassLoader()
                    .getResourceAsStream(BUNDLED_RESOURCE)) {
                if (input == null) {
                    return;
                }
                try (FileOutputStream output = new FileOutputStream(backgroundFile)) {
                    byte[] buffer = new byte[8192];
                    int read;
                    while ((read = input.read(buffer)) != -1) {
                        output.write(buffer, 0, read);
                    }
                }
            }

            properties.setProperty("logoTexture", RESOURCE_NAME);
            properties.setProperty("bar", "0xFFC83D");
            properties.setProperty("barBorder", "0xFFC83D");
            properties.setProperty("barBackground", "0x202020");
            properties.setProperty("font", "0xFFFFFF");

            File configDirectory = configFile.getParentFile();
            if (configDirectory != null && !configDirectory.exists()) {
                configDirectory.mkdirs();
            }
            try (FileOutputStream output = new FileOutputStream(configFile)) {
                properties.store(output, "Forge splash screen properties - AlphaClient appearance");
            }
        } catch (Exception ignored) {
            // Keep Forge's default splash if the custom asset cannot be installed.
        }
    }
}
