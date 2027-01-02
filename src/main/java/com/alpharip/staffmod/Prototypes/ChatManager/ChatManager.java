package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatmanager.ChatManagerService;
import com.alpharip.staffmod.chatmanager.ChatManagerSettings;
import com.alpharip.staffmod.chatmanager.ChatManagerController;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Compatibility facade for the original ChatManager idea.
 * The legacy record list remains independent from the new manager event history.
 */
public class ChatManager {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final ChatManagerService service;
    private final ChatManagerController controller;

    public ChatManager() {
        service = ChatManagerService.createDefault(ChatManagerSettings.defaults());
        controller = new ChatManagerController(service);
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

    public ChatManagerService getService() { return service; }
    public ChatManagerController getController() { return controller; }
}