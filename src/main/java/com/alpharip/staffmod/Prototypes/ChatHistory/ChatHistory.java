package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chathistory.ChatHistoryService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Compatibility facade for the original ChatHistory idea.
 * The original enabled default and record-management methods are retained.
 */
public class ChatHistory {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final ChatHistoryService service = new ChatHistoryService();

    public synchronized boolean isEnabled() { return enabled; }

    public synchronized void setEnabled(boolean value) {
        enabled = value;
        service.setEnabled(value);
    }

    public synchronized void addRecord(String value) {
        if (value != null) {
            records.add(value);
            service.capture(value);
        }
    }

    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }

    public synchronized void clearRecords() {
        records.clear();
        service.clear();
    }

    public ChatHistoryService getService() { return service; }
}