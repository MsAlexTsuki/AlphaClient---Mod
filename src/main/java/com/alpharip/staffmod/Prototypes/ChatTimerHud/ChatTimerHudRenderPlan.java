package com.alpharip.staffmod.chattimerhud;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Renderer-neutral layout description; it does not draw on the Minecraft screen. */
public final class ChatTimerHudRenderPlan {
    private final ChatTimerHudSnapshot snapshot;
    private final ChatTimerHudStyle style;
    private final List<String> lines;
    public ChatTimerHudRenderPlan(ChatTimerHudSnapshot snapshot,
            ChatTimerHudStyle style, List<String> lines) {
        if (snapshot == null || style == null || lines == null)
            throw new IllegalArgumentException("Render plan inputs are required");
        this.snapshot = snapshot;
        this.style = style;
        this.lines = Collections.unmodifiableList(new ArrayList<String>(lines));
    }
    public ChatTimerHudSnapshot getSnapshot() { return snapshot; }
    public ChatTimerHudStyle getStyle() { return style; }
    public List<String> getLines() { return lines; }
}
