package com.alpharip.staffmod.Prototypes.AlphaUpdateChecker;

public enum UpdateChannel {
    STABLE("stable"), BETA("beta");
    private final String id;
    UpdateChannel(String id) { this.id = id; }
    public String getId() { return id; }
    public static UpdateChannel fromId(String value) {
        for (UpdateChannel channel : values()) if (channel.id.equalsIgnoreCase(value)) return channel;
        throw new IllegalArgumentException("Unsupported update channel: " + value);
    }
}
