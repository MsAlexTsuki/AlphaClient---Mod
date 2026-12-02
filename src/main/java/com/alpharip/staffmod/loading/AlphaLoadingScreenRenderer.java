package com.alpharip.staffmod.loading;

import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fml.client.SplashProgress;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;

import java.lang.reflect.Field;

/** Draws live JVM memory usage on Forge's splash render thread. */
public final class AlphaLoadingScreenRenderer {
    private static Field fontRendererField;
    private static boolean fontRendererFieldResolved;

    private AlphaLoadingScreenRenderer() {
    }

    public static void drawRamUsage() {
        try {
            FontRenderer renderer = getSplashFontRenderer();
            if (renderer == null) {
                return;
            }

            Runtime runtime = Runtime.getRuntime();
            long usedMegabytes = (runtime.totalMemory() - runtime.freeMemory()) / (1024L * 1024L);
            long maximumMegabytes = runtime.maxMemory() / (1024L * 1024L);
            String text = "RAM: " + usedMegabytes + " / " + maximumMegabytes + " MB";

            int x = 320 + Display.getWidth() / 2 - renderer.getStringWidth(text) - 16;
            int y = 240 + Display.getHeight() / 2 - 20;

            GL11.glColor3f(1.0F, 1.0F, 1.0F);
            GL11.glEnable(GL11.GL_TEXTURE_2D);
            renderer.drawString(text, x, y, 0xFFFFFF);
            GL11.glDisable(GL11.GL_TEXTURE_2D);
        } catch (Exception ignored) {
            // A missing splash font must not interrupt Forge's loading thread.
        }
    }

    private static FontRenderer getSplashFontRenderer() throws Exception {
        if (!fontRendererFieldResolved) {
            fontRendererField = SplashProgress.class.getDeclaredField("fontRenderer");
            fontRendererField.setAccessible(true);
            fontRendererFieldResolved = true;
        }
        return (FontRenderer) fontRendererField.get(null);
    }
}
