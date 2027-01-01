package com.alpharip.staffmod.chatautocomplete;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Compatibility facade for the original ChatAutocomplete idea.
 * The original enabled default and record-list methods are retained.
 */
public final class ChatAutocomplete {
    private boolean enabled = true;
    private final ChatAutocompleteService service;

    public ChatAutocomplete() {
        this(new ChatAutocompleteService());
    }

    public ChatAutocomplete(ChatAutocompleteService service) {
        if (service == null) {
            throw new IllegalArgumentException("Service must not be null.");
        }
        this.service = service;
    }

    public synchronized boolean isEnabled() {
        return enabled;
    }

    public synchronized void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void addRecord(String record) {
        if (record != null) {
            service.addRecord(record);
        }
    }

    public List<String> getRecords() {
        List<String> records = new ArrayList<String>();
        for (ChatAutocompleteRecord record : service.getRecords()) {
            records.add(record.getValue());
        }
        return Collections.unmodifiableList(records);
    }

    public void clearRecords() {
        service.clearRecords();
    }

    public ChatAutocompleteService getService() {
        return service;
    }
}
