package com.alpharip.staffmod.chattimestampmod;
/** Pure message transformation service; no Forge event or Minecraft singleton dependency. */
public final class ChatTimestampService {
    private final ChatTimestampClock clock;
    private final ChatTimestampFormatter formatter;
    private final ChatTimestampDuplicateDetector duplicateDetector;
    private ChatTimestampConfig config;
    public ChatTimestampService(ChatTimestampConfig config, ChatTimestampClock clock) {
        this(config, clock, new ChatTimestampFormatter(), new ChatTimestampDuplicateDetector());
    }
    public ChatTimestampService(ChatTimestampConfig config, ChatTimestampClock clock,
            ChatTimestampFormatter formatter, ChatTimestampDuplicateDetector duplicateDetector) {
        if (config == null || clock == null || formatter == null || duplicateDetector == null)
            throw new IllegalArgumentException("Service dependencies are required");
        this.config=config; this.clock=clock; this.formatter=formatter; this.duplicateDetector=duplicateDetector;
    }
    public synchronized ChatTimestampConfig getConfig() { return config; }
    public synchronized void setConfig(ChatTimestampConfig value) {
        if (value == null) throw new IllegalArgumentException("config");
        config=value;
    }
    public synchronized ChatTimestampResult apply(ChatTimestampRequest request) {
        if (request == null) return new ChatTimestampResult(ChatTimestampResultCode.INVALID_REQUEST,"Request is required",null);
        if (!config.isEnabled()) return new ChatTimestampResult(ChatTimestampResultCode.DISABLED,"Timestamp module is disabled",request.getFormattedMessage());
        if (!includes(request.getType())) return new ChatTimestampResult(ChatTimestampResultCode.MESSAGE_TYPE_EXCLUDED,"Message type is excluded",request.getFormattedMessage());
        if (config.isAvoidDuplicates() && duplicateDetector.hasTimestamp(request.getFormattedMessage()))
            return new ChatTimestampResult(ChatTimestampResultCode.ALREADY_PREFIXED,"Message already has a timestamp",request.getFormattedMessage());
        String timestamp=formatter.format(request.getReceivedAtMillis(),config.getFormat(),config.getZone());
        String output=config.getStyle().getColorCode()+config.getStyle().getPrefix()+timestamp
                +config.getStyle().getSuffix()+"§r"+request.getFormattedMessage();
        return new ChatTimestampResult(ChatTimestampResultCode.PREFIXED,"Timestamp added",output);
    }
    private boolean includes(ChatTimestampMessageType type) {
        switch(type) {
            case PLAYER: return config.isPlayerMessages();
            case SYSTEM: return config.isSystemMessages();
            case ACTION_BAR: return config.isActionBarMessages();
            default: return false;
        }
    }
}
