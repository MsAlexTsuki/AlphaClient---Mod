package com.alpharip.staffmod.clickconsistencianalyzer;

import java.util.List;
/** Replaceable contract for storing caller-supplied click sessions. */
public interface ClickConsistencyRepository { boolean save(ClickConsistencySession session);ClickConsistencySession find(String id);List<ClickConsistencySession> list();boolean remove(String id);void clear(); }
