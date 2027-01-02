package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayDeque;
import java.util.Deque;

public final class SpamPlayerState {
    private final Deque<Long> messageTimes = new ArrayDeque<Long>();
    private String previousMessage = "";
    private long previousTimestamp = -1L;
    private long lastAlertTimestamp = -1L;
    private int totalMessages;
    private int detectedMessages;

    public synchronized void prune(long timestamp, long windowMillis) {
        while (!messageTimes.isEmpty() && timestamp >= messageTimes.peekFirst()
                && timestamp - messageTimes.peekFirst() > windowMillis) {
            messageTimes.removeFirst();
        }
    }

    public synchronized void record(long timestamp, String message, long windowMillis) {
        prune(timestamp, windowMillis);
        messageTimes.addLast(timestamp);
        previousMessage = message;
        previousTimestamp = timestamp;
        totalMessages++;
    }

    public synchronized int getMessagesInWindow() { return messageTimes.size(); }
    public synchronized String getPreviousMessage() { return previousMessage; }
    public synchronized long getPreviousTimestamp() { return previousTimestamp; }
    public synchronized long getLastAlertTimestamp() { return lastAlertTimestamp; }
    public synchronized void markAlert(long timestamp) { lastAlertTimestamp = timestamp; detectedMessages++; }
    public synchronized int getTotalMessages() { return totalMessages; }
    public synchronized int getDetectedMessages() { return detectedMessages; }
}