package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatclipboardhistory.ChatClipboardHistoryService;
import com.alpharip.staffmod.chatclipboardhistory.ClipboardCaptureResult;
import com.alpharip.staffmod.chatclipboardhistory.ClipboardCaptureRequest;
import com.alpharip.staffmod.chatclipboardhistory.ClipboardHistoryMatch;
import com.alpharip.staffmod.chatclipboardhistory.ClipboardHistoryQuery;

import java.util.Collections;
import java.util.List;

/**
 * Compatibility facade for the original ChatClipboardHistory idea.
 * The original public enabled and searchQuery fields and their defaults are retained.
 * Text is captured only when a caller explicitly supplies it.
 */
public final class ChatClipboardHistory {
    public boolean enabled = true;
    public String searchQuery = "";

    private final ChatClipboardHistoryService service;

    public ChatClipboardHistory() {
        this(new ChatClipboardHistoryService());
    }

    public ChatClipboardHistory(ChatClipboardHistoryService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service must not be null.");
        }
        this.service = service;
    }

    public ClipboardCaptureResult captureCopiedText(String text) {
        if (!enabled) {
            return new ClipboardCaptureResult(
                com.alpharip.staffmod.chatclipboardhistory.ClipboardCaptureStatus.DISABLED,
                "Chat clipboard history is disabled.", null
            );
        }
        return service.capture(new ClipboardCaptureRequest(
            text, "", System.currentTimeMillis()
        ));
    }

    public List<ClipboardHistoryMatch> search() {
        if (!enabled || searchQuery == null || searchQuery.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return service.search(ClipboardHistoryQuery.text(
            searchQuery, service.getSettings().getMaximumSearchResults()
        ));
    }

    public ChatClipboardHistoryService getService() {
        return service;
    }
}
