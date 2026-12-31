package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Provides standard, compact and category-focused HUD setting presets. */
public final class BlockCounterDefaults {
    private BlockCounterDefaults() {
    }

    public static BlockCounterSettings standard() {
        return BlockCounterSettings.defaults();
    }

    public static BlockCounterSettings compact() {
        return new BlockCounterSettingsBuilder()
                .maxLines(2)
                .mode(BlockCounterDisplayMode.TOTAL_AND_TYPES)
                .showBreakdown(false)
                .build();
    }

    public static BlockCounterSettings categoryView() {
        return new BlockCounterSettingsBuilder()
                .mode(BlockCounterDisplayMode.CATEGORY_BREAKDOWN)
                .maxLines(8)
                .build();
    }
}
