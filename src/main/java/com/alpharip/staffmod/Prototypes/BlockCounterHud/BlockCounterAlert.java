package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable warning generated when an item count crosses a configured threshold. */
public final class BlockCounterAlert {
    private final String itemId;
    private final String message;
    private final int count;
    private final long timestamp;

    public BlockCounterAlert(String itemId, String message, int count, long timestamp) {
        if (itemId == null || itemId.trim().isEmpty()
                || message == null || message.trim().isEmpty()
                || count < 0 || timestamp < 0L) {
            throw new IllegalArgumentException("Alert item, message, count and timestamp are required.");
        }
        this.itemId = itemId.trim();
        this.message = message.trim();
        this.count = count;
        this.timestamp = timestamp;
    }

    public String getItemId() {
        return itemId;
    }

    public String getMessage() {
        return message;
    }

    public int getCount() {
        return count;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
