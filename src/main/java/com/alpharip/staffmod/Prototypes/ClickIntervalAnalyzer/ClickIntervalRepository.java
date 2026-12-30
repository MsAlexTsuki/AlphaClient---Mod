package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.List;
public interface ClickIntervalRepository {boolean save(ClickIntervalSession session);ClickIntervalSession find(String id);List<ClickIntervalSession> list();boolean remove(String id);void clear();}