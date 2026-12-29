package com.alpharip.staffmod.alphacombatcore;

import java.util.List;

public interface CombatStatisticStore { boolean add(CombatStatistic s); List<CombatStatistic> list(); void clear(); }
