package com.alpharip.staffmod.singleplayer.customenchantments;

import net.minecraft.client.Minecraft;

/** Keeps all AlphaClient custom-enchantment behaviour restricted to integrated Singleplayer. */
public final class CustomEnchantmentAccess {
    private static volatile boolean enabled = true;

    private CustomEnchantmentAccess() { }

    public static boolean isEnabled() {
        return enabled;
    }

    public static void setEnabled(boolean value) {
        enabled = value;
    }

    public static boolean isAvailable() {
        Minecraft mc = Minecraft.getMinecraft();
        return enabled && mc != null && mc.isSingleplayer() && mc.thePlayer != null
                && mc.theWorld != null && mc.getIntegratedServer() != null;
    }
}
