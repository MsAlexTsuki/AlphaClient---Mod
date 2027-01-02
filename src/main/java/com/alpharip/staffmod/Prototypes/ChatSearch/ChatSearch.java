package com.alpharip.staffmod.staffops.ideas;

import com.alpharip.staffmod.chatsearch.ChatSearchController;
import com.alpharip.staffmod.chatsearch.ChatSearchEntry;
import com.alpharip.staffmod.chatsearch.ChatSearchRepository;
import com.alpharip.staffmod.chatsearch.ChatSearchService;
import com.alpharip.staffmod.chatsearch.ChatSearchSettings;
import com.alpharip.staffmod.chatsearch.InMemoryChatSearchRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade for the original ChatSearch idea. */
public class ChatSearch {
    private boolean enabled = true;
    private final List<String> records = new ArrayList<String>();
    private final ChatSearchController controller;

    public ChatSearch() {
        ChatSearchSettings defaults = ChatSearchSettings.defaults();
        ChatSearchRepository repository = new InMemoryChatSearchRepository(defaults.getMaxEntries());
        this.controller = new ChatSearchController(new ChatSearchService(repository, defaults));
    }

    public synchronized boolean isEnabled() { return enabled; }

    public synchronized void setEnabled(boolean value) { enabled = value; }

    public synchronized void addRecord(String value) {
        if (value == null) return;
        records.add(value);
        long id = records.size();
        controller.add(new ChatSearchEntry(id, value, "", "", System.currentTimeMillis()));
    }

    public synchronized List<String> getRecords() {
        return Collections.unmodifiableList(new ArrayList<String>(records));
    }

    public synchronized void clearRecords() {
        records.clear();
        controller.clear();
    }

    public ChatSearchController getController() { return controller; }
}