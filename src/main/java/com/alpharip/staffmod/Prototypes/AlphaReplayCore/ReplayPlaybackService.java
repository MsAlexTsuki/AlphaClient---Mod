package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

import java.util.List;

public final class ReplayPlaybackService {
    private final ReplayPlaybackController controller = new ReplayPlaybackController();
    private ReplayListener listener;
    private int nextEventIndex;

    public synchronized void setListener(ReplayListener listener) { this.listener = listener; }
    public synchronized void load(ReplaySession session) { controller.load(session); nextEventIndex = 0; }
    public synchronized void play() { controller.play(); }
    public synchronized void pause() { controller.pause(); }
    public synchronized void stop() { controller.stop(); nextEventIndex = 0; }
    public synchronized void seek(long positionMillis) {
        controller.seek(positionMillis);
        ReplaySession session = controller.getSession();
        nextEventIndex = 0;
        if (session != null) {
            List<ReplayEvent> events = session.getEvents();
            while (nextEventIndex < events.size() && events.get(nextEventIndex).getTimestampMillis() < controller.getPositionMillis()) nextEventIndex++;
        }
    }
    public synchronized List<ReplayEvent> advance(long elapsedMillis) {
        long previous = controller.getPositionMillis();
        controller.advance(elapsedMillis);
        long current = controller.getPositionMillis();
        ReplaySession session = controller.getSession();
        java.util.ArrayList<ReplayEvent> due = new java.util.ArrayList<ReplayEvent>();
        if (session != null && current >= previous) {
            List<ReplayEvent> events = session.getEvents();
            while (nextEventIndex < events.size() && events.get(nextEventIndex).getTimestampMillis() <= current) {
                ReplayEvent event = events.get(nextEventIndex++);
                if (event.getTimestampMillis() >= previous) due.add(event);
            }
        }
        if (listener != null && current != previous) listener.onPlaybackPositionChanged(current);
        return java.util.Collections.unmodifiableList(due);
    }
    public ReplayPlaybackController getController() { return controller; }
}
