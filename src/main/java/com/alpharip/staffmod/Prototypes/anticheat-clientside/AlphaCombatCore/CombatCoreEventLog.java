package com.alpharip.staffmod.alphacombatcore;

import java.util.ArrayList; import java.util.Collections; import java.util.List;

public final class CombatCoreEventLog { private final int capacity; private final List<CombatCoreEvent> events=new ArrayList<CombatCoreEvent>(); public CombatCoreEventLog(){this(200);} public CombatCoreEventLog(int c){if(c<1)throw new IllegalArgumentException("Capacity must be positive.");capacity=c;} public synchronized void add(String type,String message){events.add(new CombatCoreEvent(type,message,System.currentTimeMillis()));while(events.size()>capacity)events.remove(0);} public synchronized List<CombatCoreEvent> list(){return Collections.unmodifiableList(new ArrayList<CombatCoreEvent>(events));} public synchronized void clear(){events.clear();} }
