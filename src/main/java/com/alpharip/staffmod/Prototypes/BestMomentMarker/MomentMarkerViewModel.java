package com.alpharip.staffmod.Prototypes.BestMomentMarker;
public final class MomentMarkerViewModel {
    private final long id, timestamp;
    private final String label, timeText;
    public MomentMarkerViewModel(long id, long timestamp, String label, String timeText) {
        this.id=id;
        this.timestamp=timestamp;
        this.label=label;
        this.timeText=timeText;
    }
    public long getId() {
        return id;
    }
    public long getTimestamp() {
        return timestamp;
    }
    public String getLabel() {
        return label;
    }
    public String getTimeText() {
        return timeText;
    }
}
