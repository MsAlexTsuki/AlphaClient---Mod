package com.alpharip.staffmod.prototypes.enchantglinttuner;

/**
 * Integration boundary for a future Minecraft item-render hook.
 * Implementations must preserve and restore the renderer's GL state.
 */
public interface EnchantGlintRenderAdapter {
    GlintRenderStyle resolveStyle(GlintRenderContext context);
}
