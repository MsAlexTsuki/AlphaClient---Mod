package com.alpharip.staffmod.prototypes.blockplacing;
/** Explicit defaults; no restrictions are invented. */
public final class PlacementDefaults  {
    private PlacementDefaults() {

    }
    public static PlacementSettings settings() {
        return new PlacementSettings(true,true,true,PlacementDecision.ALLOW,5000,0);

    }

}
