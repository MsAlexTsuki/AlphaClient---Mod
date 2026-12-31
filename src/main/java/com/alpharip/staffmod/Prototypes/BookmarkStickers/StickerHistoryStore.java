package com.alpharip.staffmod.prototypes.bookmarkstickers;
import java.util.List;
public interface StickerHistoryStore { void append(StickerHistoryEntry entry); List<StickerHistoryEntry> newestFirst(); }