package com.alpharip.staffmod.detectioncenter.core;
import java.util.*;
public final class DetectionCenterBus {
 private final int capacity; private final List<DetectionCenterEvent> history=new ArrayList<DetectionCenterEvent>(); private final List<DetectionCenterListener> listeners=new ArrayList<DetectionCenterListener>();
 public DetectionCenterBus(int capacity){this.capacity=Math.max(1,Math.min(50000,capacity));}
 public void subscribe(DetectionCenterListener listener){if(listener==null)return;synchronized(this){if(!listeners.contains(listener))listeners.add(listener);}}
 public void unsubscribe(DetectionCenterListener listener){synchronized(this){listeners.remove(listener);}}
 public void publish(DetectionCenterEvent event){if(event==null)return;List<DetectionCenterListener> copy;synchronized(this){history.add(event);while(history.size()>capacity)history.remove(0);copy=new ArrayList<DetectionCenterListener>(listeners);}for(DetectionCenterListener l:copy){try{l.onDetectionCenterEvent(event);}catch(RuntimeException ignored){/* Keep other observers isolated. */}}}
 public synchronized List<DetectionCenterEvent> snapshot(){return Collections.unmodifiableList(new ArrayList<DetectionCenterEvent>(history));}
 public synchronized void clear(){history.clear();}
}