package com.alpharip.staffmod.Prototypes.BackgroundFPSLimit;
import java.util.ArrayDeque;import java.util.ArrayList;import java.util.Collections;import java.util.Deque;import java.util.List;
/** Bounded, synchronized newest-first diagnostic log. */
public final class BackgroundFpsEventLog {
 private final int capacity;private final Deque<FpsEvent> events=new ArrayDeque<FpsEvent>();
 public BackgroundFpsEventLog(int capacity){if(capacity<1)throw new IllegalArgumentException("capacity");this.capacity=capacity;}
 public synchronized void add(FpsEvent e){if(e==null)return;events.addFirst(e);while(events.size()>capacity)events.removeLast();}
 public synchronized List<FpsEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<FpsEvent>(events));}
}