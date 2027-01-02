package com.alpharip.staffmod.chattimerhud;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
/** Builds HUD view data from an injected source; never starts or mutates timers. */
public final class ChatTimerHudService {
    private final ChatTimerHudSourceAdapter adapter;
    private final ChatTimerHudClock clock;
    private final ChatTimerHudFormatter formatter = new ChatTimerHudFormatter();
    private final ChatTimerHudBarCalculator bars = new ChatTimerHudBarCalculator();
    private ChatTimerHudConfig config;
    private ChatTimerHudFilter filter = ChatTimerHudFilter.all();
    public ChatTimerHudService(ChatTimerHudSourceAdapter adapter,
            ChatTimerHudConfig config, ChatTimerHudClock clock) {
        if (adapter == null || config == null || clock == null)
            throw new IllegalArgumentException("Adapter, config and clock are required");
        this.adapter = adapter;
        this.config = config;
        this.clock = clock;
    }
    public synchronized ChatTimerHudConfig getConfig() { return config; }
    public synchronized void setConfig(ChatTimerHudConfig value) {
        if (value == null) throw new IllegalArgumentException("config");
        config = value;
    }
    public synchronized void setFilter(ChatTimerHudFilter value) {
        if (value == null) throw new IllegalArgumentException("filter");
        filter = value;
    }
    public synchronized ChatTimerHudSnapshot snapshot() {
        long now = clock.nowMillis();
        List<ChatTimerHudTimerData> timers = adapter.readTimers();
        List<ChatTimerHudDisplayEntry> entries = new ArrayList<ChatTimerHudDisplayEntry>();
        if (!config.isEnabled()) {
            return new ChatTimerHudSnapshot(now, false, entries, timers.size());
        }
        for (ChatTimerHudTimerData timer : timers) {
            ChatTimerHudTimerState state = effectiveState(timer, now);
            if (state == ChatTimerHudTimerState.EXPIRED && !config.isShowExpired()) continue;
            if (!matchesFilter(timer, state)) continue;
            long remaining = timer.getRemainingMillis(now);
            boolean warning = state == ChatTimerHudTimerState.RUNNING
                    && remaining <= config.getWarningThresholdMillis();
            entries.add(new ChatTimerHudDisplayEntry(timer, remaining, state, warning,
                    formatter.format(remaining, config.getStyle().isShowHours()),
                    bars.progressPercent(timer, remaining)));
        }
        sort(entries, config.getSortOrder());
        if (entries.size() > config.getMaxVisibleTimers()) {
            entries = new ArrayList<ChatTimerHudDisplayEntry>(
                    entries.subList(0, config.getMaxVisibleTimers()));
        }
        return new ChatTimerHudSnapshot(now, true, entries, timers.size());
    }
    public synchronized ChatTimerHudRenderPlan renderPlan() {
        ChatTimerHudSnapshot snapshot = snapshot();
        List<String> lines = new ArrayList<String>();
        if (snapshot.isEnabled()) {
            for (ChatTimerHudDisplayEntry entry : snapshot.getEntries()) {
                String line = entry.getTimer().getName() + "  " + entry.getFormattedRemaining();
                if (config.getStyle().isShowSource()
                        && !entry.getTimer().getSource().isEmpty()) {
                    line += "  [" + entry.getTimer().getSource() + "]";
                }
                lines.add(line);
            }
        }
        return new ChatTimerHudRenderPlan(snapshot, config.getStyle(), lines);
    }
    private boolean matchesFilter(ChatTimerHudTimerData timer,
            ChatTimerHudTimerState state) {
        if (state == ChatTimerHudTimerState.PAUSED && !filter.isIncludePaused()) return false;
        if (state == ChatTimerHudTimerState.RUNNING && !filter.isIncludeRunning()) return false;
        if (!contains(timer.getName(), filter.getNameContains())) return false;
        return contains(timer.getSource(), filter.getSourceContains());
    }
    private boolean contains(String value, String fragment) {
        return fragment == null || value.toLowerCase(Locale.ROOT)
                .contains(fragment.toLowerCase(Locale.ROOT));
    }
    private ChatTimerHudTimerState effectiveState(ChatTimerHudTimerData timer, long now) {
        if (timer.getState() == ChatTimerHudTimerState.PAUSED) return ChatTimerHudTimerState.PAUSED;
        if (timer.getState() == ChatTimerHudTimerState.EXPIRED
                || timer.getRemainingMillis(now) == 0L) return ChatTimerHudTimerState.EXPIRED;
        return ChatTimerHudTimerState.RUNNING;
    }
    private void sort(List<ChatTimerHudDisplayEntry> entries, ChatTimerHudSortOrder order) {
        Collections.sort(entries, new Comparator<ChatTimerHudDisplayEntry>() {
            @Override
            public int compare(ChatTimerHudDisplayEntry first, ChatTimerHudDisplayEntry second) {
                int value;
                switch (order) {
                    case NAME:
                        value = first.getTimer().getName().compareToIgnoreCase(
                                second.getTimer().getName());
                        break;
                    case SOURCE:
                        value = first.getTimer().getSource().compareToIgnoreCase(
                                second.getTimer().getSource());
                        break;
                    case START_TIME:
                        value = Long.compare(first.getTimer().getStartedAtMillis(),
                                second.getTimer().getStartedAtMillis());
                        break;
                    case REMAINING_TIME:
                    default:
                        value = Long.compare(first.getRemainingMillis(),
                                second.getRemainingMillis());
                        break;
                }
                return value != 0 ? value
                        : first.getTimer().getId().compareTo(second.getTimer().getId());
            }
        });
    }
}
