package com.alpharip.staffmod.clickanalyzer;
import java.util.List;public interface ClickHistory {void add(ClickHistoryEntry e);List<ClickHistoryEntry> list();void clear();}
