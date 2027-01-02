package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatmentionalerts.ChatMentionAlertController;
import com.alpharip.staffmod.chatmentionalerts.ChatMentionAlertService;
import com.alpharip.staffmod.chatmentionalerts.ChatMentionAlertSettings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade preserving the original ChatMentionAlerts API. */
public class ChatMentionAlerts {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final ChatMentionAlertService service;
    private final ChatMentionAlertController controller;

    public ChatMentionAlerts() {
        service = ChatMentionAlertService.createDefault(ChatMentionAlertSettings.defaults());
        controller = new ChatMentionAlertController(service);
    }

    public synchronized boolean isEnabled() { return enabled; }
    public synchronized void setEnabled(boolean enabled) {
        this.enabled = enabled;
        service.setEnabled(enabled);
    }
    public synchronized void addRecord(String record) {
        if (record != null) records.add(record);
    }
    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }
    public synchronized void clearRecords() { records.clear(); }
    public ChatMentionAlertService getService() { return service; }
    public ChatMentionAlertController getController() { return controller; }
}