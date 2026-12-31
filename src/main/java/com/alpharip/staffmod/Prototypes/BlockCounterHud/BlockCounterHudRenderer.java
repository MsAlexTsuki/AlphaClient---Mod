package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.Collections;

/** Builds a render model only when the visibility policy allows the HUD. */
public final class BlockCounterHudRenderer {
    private final BlockCounterRenderModelFactory factory =
            new BlockCounterRenderModelFactory();
    private final BlockCounterVisibilityPolicy visibility =
            new BlockCounterVisibilityPolicy();

    public BlockCounterRenderModel renderModel(
            BlockCounterService service,
            BlockCounterVisibilityContext context,
            int screenWidth,
            int screenHeight,
            int textWidth,
            int lineHeight) {
        if (service == null || !visibility.shouldRender(context, service.getSettings())) {
            return new BlockCounterRenderModel(
                    Collections.<BlockCounterRenderRow>emptyList(),
                    0,
                    0,
                    0,
                    0,
                    false);
        }

        return factory.create(
                service.getAggregate(),
                service.getSettings(),
                screenWidth,
                screenHeight,
                textWidth,
                lineHeight,
                context.isDebug());
    }
}
