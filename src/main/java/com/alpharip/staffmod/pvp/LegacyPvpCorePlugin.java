// --- Made By MsAlexTsuki ---
package com.alpharip.staffmod.pvp;

import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

import java.util.Map;

/**
 * Loads the narrowly scoped renderer transformers used by AlphaClient.
 */
@IFMLLoadingPlugin.Name("AlphaClientLegacyPvp")
@IFMLLoadingPlugin.MCVersion("1.8.9")
@IFMLLoadingPlugin.SortingIndex(1001)
public final class LegacyPvpCorePlugin implements IFMLLoadingPlugin {
    static {
        org.spongepowered.asm.launch.MixinBootstrap.init();
        org.spongepowered.asm.mixin.Mixins.addConfiguration("alphacosmetics.mixins.json");
    }

    @Override
    public String[] getASMTransformerClass() {
        return new String[] {
                LegacyPvpTransformer.class.getName(),
                com.alpharip.staffmod.singleplayer.customenchantments.CustomEnchantmentTableTransformer.class.getName(),
                com.alpharip.staffmod.singleplayer.customenchantments.EnchantmentLevelCapTransformer.class.getName(),
                com.alpharip.staffmod.singleplayer.customenchantments.PiercingArrowTransformer.class.getName(),
                com.alpharip.staffmod.gui.AlphaOptionsTransformer.class.getName(),
                com.alpharip.staffmod.gui.AlphaChatAutocompleteTransformer.class.getName(),
                com.alpharip.staffmod.quality.enchantingname.EnchantingNameHoverTransformer.class.getName()
        };
    }

    @Override public String getModContainerClass() { return null; }
    @Override public String getSetupClass() { return null; }
    @Override public void injectData(Map<String, Object> data) { }
    @Override public String getAccessTransformerClass() { return null; }
}
