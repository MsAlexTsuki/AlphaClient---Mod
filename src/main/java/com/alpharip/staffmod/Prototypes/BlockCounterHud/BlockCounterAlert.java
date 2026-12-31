package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterAlert {
    private final String itemId, message;
    private final int count;
    private final long timestamp;
    public BlockCounterAlert(String id, String message, int count, long time) {
        itemId=id;
        this.message=message;
        this.count=count;
        timestamp=time;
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
