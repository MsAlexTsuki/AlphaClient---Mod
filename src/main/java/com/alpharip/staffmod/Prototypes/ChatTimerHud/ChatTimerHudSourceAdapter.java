package com.alpharip.staffmod.chattimerhud;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Normalizes and defensively copies timer data received from a source boundary. */
public final class ChatTimerHudSourceAdapter {
    private final ChatTimerHudDataSource source;
    public ChatTimerHudSourceAdapter(ChatTimerHudDataSource source) {
        if (source == null) throw new IllegalArgumentException("source");
        this.source = source;
    }
    public List<ChatTimerHudTimerData> readTimers() {
        List<ChatTimerHudTimerData> values = source.getTimers();
        if (values == null) return Collections.emptyList();
        List<ChatTimerHudTimerData> copy = new ArrayList<ChatTimerHudTimerData>();
        for (ChatTimerHudTimerData timer : values) {
            if (timer != null) copy.add(timer);
        }
        return Collections.unmodifiableList(copy);
    }
}
