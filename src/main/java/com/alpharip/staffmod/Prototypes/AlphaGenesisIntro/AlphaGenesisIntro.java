package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** First-start intro facade preserving the original idea's public behavior. */
public final class AlphaGenesisIntro {
 public static final String NAME="Alpha Genesis Intro",CATEGORY="FounderFun",STATUS="NEW",REQUIRED_ACCESS="Unconfirmed";
 private boolean enabled=true,shown;
 private final IntroController controller;
 public AlphaGenesisIntro(){this(new InMemoryIntroStateStore());}
 public AlphaGenesisIntro(IntroStateStore store){controller=new IntroController(store,new IntroSettings());shown=controller.hasPlayed();}
 public synchronized void setEnabled(boolean v){enabled=v;controller.setEnabled(v);}
 public synchronized boolean isEnabled(){return enabled;}
 public synchronized boolean shouldPlay(){if(!enabled||shown)return false;shown=true;controller.begin();return true;}
 public synchronized void resetForTesting(){shown=false;controller.resetCompletion();}
 public IntroController getController(){return controller;}
}
