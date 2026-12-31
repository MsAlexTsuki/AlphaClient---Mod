package com.alpharip.staffmod.automaticsessionjournal;

import java.util.List; public interface JournalRepository { void saveSession(SessionRecord s); SessionRecord getSession(String id); void addEntry(JournalEntry e); List<SessionRecord> sessions(); List<JournalEntry> entries(); void trimEntries(int max); void clear(); }
