package com.alpharip.staffmod.chatclipboardhistory;

import com.alpharip.staffmod.staffops.ideas.ChatClipboardHistory;

/** Service-oriented entry point for the original ChatClipboardHistory idea. */
public final class ClipboardHistory {
    private final ChatClipboardHistoryService service;

    public ClipboardHistory() {
        this(new ChatClipboardHistoryService());
    }

    public ClipboardHistory(ChatClipboardHistoryService service) {
        if (service == null) throw new IllegalArgumentException("Service must not be null.");
        this.service = service;
    }

    public ChatClipboardHistoryService getService() { return service; }
}
