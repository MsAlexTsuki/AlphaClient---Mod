package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable threshold alert generated from two inventory aggregates. */
public final class BlockCounterAlert {
    private final String itemId;
    private final String message;
    private final int count;
    private final long timestamp;

    public BlockCounterAlert(String id, String message, int count, long time) {
        this.itemId = id;
        this.message = message;
        this.count = count;
        this.timestamp = time;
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
