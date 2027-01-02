package com.alpharip.staffmod.chattriage;
public final class TriageLaneDefinition {
    private final TriageLane lane;
    private final String displayName;
    private final boolean enabled;
    private final int capacity;
    public TriageLaneDefinition(TriageLane lane,String displayName,boolean enabled,int capacity) {
        if(lane==null || displayName==null || displayName.trim().isEmpty() || capacity<1)
        throw new IllegalArgumentException("Lane, display name and positive capacity are required");
        this.lane=lane;
        this.displayName=displayName.trim();
        this.enabled=enabled;
        this.capacity=capacity;
    }
    public TriageLane getLane() {
        return lane;
    }
    public String getDisplayName() {
        return displayName;
    }
    public boolean isEnabled() {
        return enabled;
    }
    public int getCapacity() {
        return capacity;
    }
    public TriageLaneDefinition withEnabled(boolean value) {
        return new TriageLaneDefinition(lane,displayName,value,capacity);
    }
    public TriageLaneDefinition withDisplayName(String value) {
        return new TriageLaneDefinition(lane,value,enabled,capacity);
    }
}
