package com.alpharip.staffmod.Prototypes.Back;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
/** Bounded, synchronized diagnostic event log. */
public final class BackEventLog {
 private final int limit; private final Deque<BackEvent> events=new ArrayDeque<BackEvent>();
 public BackEventLog(int limit){if(limit<1)throw new IllegalArgumentException("limit");this.limit=limit;}
 public synchronized void add(BackEvent e){if(e==null)return;events.addFirst(e);while(events.size()>limit)events.removeLast();}
 public synchronized List<BackEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<BackEvent>(events));}
 public synchronized void clear(){events.clear();}
}