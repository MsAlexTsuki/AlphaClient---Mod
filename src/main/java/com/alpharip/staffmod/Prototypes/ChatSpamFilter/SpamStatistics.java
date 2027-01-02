package com.alpharip.staffmod.chatspamfilter;

public final class SpamStatistics {
    private final int trackedPlayers;
    private final int retainedAlerts;
    private final long processedMessages;
    private final long detectedMessages;

    public SpamStatistics(int trackedPlayers, int retainedAlerts, long processedMessages, long detectedMessages) {
        this.trackedPlayers = trackedPlayers;
        this.retainedAlerts = retainedAlerts;
        this.processedMessages = processedMessages;
        this.detectedMessages = detectedMessages;
    }

    public int getTrackedPlayers() { return trackedPlayers; }
    public int getRetainedAlerts() { return retainedAlerts; }
    public long getProcessedMessages() { return processedMessages; }
    public long getDetectedMessages() { return detectedMessages; }
}