package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

import java.util.ArrayList;
import java.util.List;
public final class IntroEventBus {
 private final List<IntroPlaybackListener> listeners=new ArrayList<IntroPlaybackListener>();
 public synchronized void subscribe(IntroPlaybackListener l){if(l!=null&&!listeners.contains(l))listeners.add(l);}
 public synchronized void unsubscribe(IntroPlaybackListener l){listeners.remove(l);}
 public void publish(IntroController c){List<IntroPlaybackListener> copy;synchronized(this){copy=new ArrayList<IntroPlaybackListener>(listeners);}for(IntroPlaybackListener l:copy)l.onStateChanged(c.getState(),c.getPhase());}
}
