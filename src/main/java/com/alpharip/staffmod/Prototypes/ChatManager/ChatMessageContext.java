package com.alpharip.staffmod.chatmanager;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable message plus metadata shared with modules during one pipeline run. */
public final class ChatMessageContext {
    private final ChatMessage message;
    private final Map<String, String> attributes;

    public ChatMessageContext(ChatMessage message, Map<String, String> attributes) {
        if (message == null) throw new IllegalArgumentException("Message is required.");
        this.message = message;
        this.attributes = Collections.unmodifiableMap(
                attributes == null ? new LinkedHashMap<String, String>()
                        : new LinkedHashMap<String, String>(attributes));
    }

    public ChatMessage getMessage() { return message; }
    public Map<String, String> getAttributes() { return attributes; }
    public String getAttribute(String key) { return attributes.get(key); }
}