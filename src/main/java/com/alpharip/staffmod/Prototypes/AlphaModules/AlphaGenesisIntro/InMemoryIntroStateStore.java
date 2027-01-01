package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Process-local store; replace with approved disk persistence for cross-launch behavior. */
public final class InMemoryIntroStateStore implements IntroStateStore {
 private boolean played;
 public synchronized boolean hasPlayed(){return played;}
 public synchronized void markPlayed(){played=true;}
 public synchronized void reset(){played=false;}
}
