package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.List;
/** Contract for bounded analysis history. */
public interface ClickConsistencyHistory {void add(ClickConsistencyHistoryEntry entry);List<ClickConsistencyHistoryEntry> list();void clear();}
