package com.alpharip.staffmod.alphacombatcore;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class InMemoryCombatStatisticStore implements CombatStatisticStore { private final List<CombatStatistic> values=new ArrayList<CombatStatistic>(); public synchronized boolean add(CombatStatistic s){if(s==null)return false;values.add(s);return true;} public synchronized List<CombatStatistic> list(){return Collections.unmodifiableList(new ArrayList<CombatStatistic>(values));} public synchronized void clear(){values.clear();} }
