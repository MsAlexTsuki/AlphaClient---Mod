package com.alpharip.staffmod.clickburstanalyzer;

import java.util.List;
/** Replaceable process-local session storage contract. */
public interface ClickBurstRepository { boolean save(ClickBurstSession session); ClickBurstSession find(String id); List<ClickBurstSession> list(); boolean remove(String id); void clear(); }
