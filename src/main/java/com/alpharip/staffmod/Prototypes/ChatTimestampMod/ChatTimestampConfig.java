package com.alpharip.staffmod.chattimestampmod;
public final class ChatTimestampConfig {
    private final boolean enabled;
    private final ChatTimestampFormat format;
    private final ChatTimestampZone zone;
    private final ChatTimestampStyle style;
    private final boolean avoidDuplicates;
    private final boolean systemMessages;
    private final boolean playerMessages;
    private final boolean actionBarMessages;
    public ChatTimestampConfig(boolean enabled, ChatTimestampFormat format,
            ChatTimestampZone zone, ChatTimestampStyle style, boolean avoidDuplicates,
            boolean systemMessages, boolean playerMessages, boolean actionBarMessages) {
        if (format == null || zone == null || style == null)
            throw new IllegalArgumentException("Format, zone and style are required");
        this.enabled = enabled; this.format = format; this.zone = zone; this.style = style;
        this.avoidDuplicates = avoidDuplicates; this.systemMessages = systemMessages;
        this.playerMessages = playerMessages; this.actionBarMessages = actionBarMessages;
    }
    public static ChatTimestampConfig defaults() {
        return new ChatTimestampConfig(true, ChatTimestampFormat.HH_MM_SS,
                new ChatTimestampZone(java.util.TimeZone.getDefault().getID()), ChatTimestampStyle.defaults(),
                true, true, true, false);
    }
    public boolean isEnabled() { return enabled; }
    public ChatTimestampFormat getFormat() { return format; }
    public ChatTimestampZone getZone() { return zone; }
    public ChatTimestampStyle getStyle() { return style; }
    public boolean isAvoidDuplicates() { return avoidDuplicates; }
    public boolean isSystemMessages() { return systemMessages; }
    public boolean isPlayerMessages() { return playerMessages; }
    public boolean isActionBarMessages() { return actionBarMessages; }
    public ChatTimestampConfig withEnabled(boolean v) {
        return new ChatTimestampConfig(v,format,zone,style,avoidDuplicates,systemMessages,playerMessages,actionBarMessages);
    }
    public ChatTimestampConfig withFormat(ChatTimestampFormat v) {
        return new ChatTimestampConfig(enabled,v,zone,style,avoidDuplicates,systemMessages,playerMessages,actionBarMessages);
    }
    public ChatTimestampConfig withZone(ChatTimestampZone v) {
        return new ChatTimestampConfig(enabled,format,v,style,avoidDuplicates,systemMessages,playerMessages,actionBarMessages);
    }
    public ChatTimestampConfig withStyle(ChatTimestampStyle v) {
        return new ChatTimestampConfig(enabled,format,zone,v,avoidDuplicates,systemMessages,playerMessages,actionBarMessages);
    }
}
