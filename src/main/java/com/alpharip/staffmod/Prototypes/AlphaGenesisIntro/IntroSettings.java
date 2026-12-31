package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Mutable settings snapshot for the prototype sequence. Durations are milliseconds. */
public final class IntroSettings {
 private boolean enabled=true,allowSkip=true,playOnFirstStart=true,showLogo=true,showSubtitle=true;
 private long fadeInMs=450,logoRevealMs=900,titleRevealMs=650,holdMs=1100,fadeOutMs=500;
 public synchronized boolean isEnabled(){return enabled;} public synchronized void setEnabled(boolean v){enabled=v;}
 public synchronized boolean isAllowSkip(){return allowSkip;} public synchronized void setAllowSkip(boolean v){allowSkip=v;}
 public synchronized boolean isPlayOnFirstStart(){return playOnFirstStart;} public synchronized void setPlayOnFirstStart(boolean v){playOnFirstStart=v;}
 public synchronized boolean isShowLogo(){return showLogo;} public synchronized void setShowLogo(boolean v){showLogo=v;}
 public synchronized boolean isShowSubtitle(){return showSubtitle;} public synchronized void setShowSubtitle(boolean v){showSubtitle=v;}
 public synchronized long getFadeInMs(){return fadeInMs;} public synchronized void setFadeInMs(long v){fadeInMs=IntroValidator.duration(v);}
 public synchronized long getLogoRevealMs(){return logoRevealMs;} public synchronized void setLogoRevealMs(long v){logoRevealMs=IntroValidator.duration(v);}
 public synchronized long getTitleRevealMs(){return titleRevealMs;} public synchronized void setTitleRevealMs(long v){titleRevealMs=IntroValidator.duration(v);}
 public synchronized long getHoldMs(){return holdMs;} public synchronized void setHoldMs(long v){holdMs=IntroValidator.duration(v);}
 public synchronized long getFadeOutMs(){return fadeOutMs;} public synchronized void setFadeOutMs(long v){fadeOutMs=IntroValidator.duration(v);}
 public synchronized long getTotalDurationMs(){return fadeInMs+logoRevealMs+titleRevealMs+holdMs+fadeOutMs;}
}
