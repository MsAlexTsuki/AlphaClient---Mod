package com.alpharip.staffmod.autohidehud;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

/** Immutable input snapshot; this class does not inspect Minecraft or Forge state. */
public final class HudVisibilityContext {
    private final long timestamp; private final List<HudVisibilitySignal> signals;
    public HudVisibilityContext(long timestamp,List<HudVisibilitySignal> signals){this.timestamp=timestamp;this.signals=signals==null?Collections.<HudVisibilitySignal>emptyList():Collections.unmodifiableList(new ArrayList<HudVisibilitySignal>(signals));}
    public long getTimestamp(){return timestamp;} public List<HudVisibilitySignal> getSignals(){return signals;}
}
