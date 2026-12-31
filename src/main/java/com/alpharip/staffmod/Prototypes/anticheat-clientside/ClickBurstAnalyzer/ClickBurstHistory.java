package com.alpharip.staffmod.clickburstanalyzer;

import java.util.List;
/** Contract for bounded analysis-history storage. */
public interface ClickBurstHistory { void add(ClickBurstHistoryEntry entry); List<ClickBurstHistoryEntry> list(); void clear(); }
