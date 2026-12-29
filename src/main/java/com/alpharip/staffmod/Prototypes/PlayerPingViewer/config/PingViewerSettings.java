package com.alpharip.staffmod.Prototypes.PlayerPingViewer.config;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.model.PingSortMode;
public final class PingViewerSettings {
    private final int refreshTicks; private final PingSortMode initialSort;
    public PingViewerSettings(int refreshTicks, PingSortMode initialSort) {
        if (refreshTicks < 5 || refreshTicks > 200) throw new IllegalArgumentException("refreshTicks must be 5-200");
        if (initialSort == null) throw new IllegalArgumentException("initialSort is required");
        this.refreshTicks=refreshTicks; this.initialSort=initialSort;
    }
    public static PingViewerSettings defaults() { return new PingViewerSettings(20, PingSortMode.HIGHEST); }
    public int getRefreshTicks() { return refreshTicks; }
    public PingSortMode getInitialSort() { return initialSort; }
}
