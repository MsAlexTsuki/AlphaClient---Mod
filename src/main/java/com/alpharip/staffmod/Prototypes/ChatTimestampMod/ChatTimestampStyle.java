package com.alpharip.staffmod.chattimestampmod;
public final class ChatTimestampStyle {
    private final String colorCode;
    private final String prefix;
    private final String suffix;
    public ChatTimestampStyle(String colorCode, String prefix, String suffix) {
        if (colorCode == null || !colorCode.matches("§[0-9a-fk-or]"))
            throw new IllegalArgumentException("A valid Minecraft formatting color is required");
        if (prefix == null || suffix == null || prefix.length() > 16 || suffix.length() > 16)
            throw new IllegalArgumentException("Timestamp delimiters must be present and at most 16 characters");
        this.colorCode = colorCode;
        this.prefix = prefix;
        this.suffix = suffix;
    }
    public static ChatTimestampStyle defaults() { return new ChatTimestampStyle("§8", "[", "] "); }
    public String getColorCode() { return colorCode; }
    public String getPrefix() { return prefix; }
    public String getSuffix() { return suffix; }
}
