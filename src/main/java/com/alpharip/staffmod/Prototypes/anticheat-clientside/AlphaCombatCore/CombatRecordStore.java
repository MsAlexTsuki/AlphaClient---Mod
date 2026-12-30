package com.alpharip.staffmod.alphacombatcore;

import java.util.List;

public interface CombatRecordStore { boolean add(CombatRecord r); List<CombatRecord> list(); void clear(); int size(); }
