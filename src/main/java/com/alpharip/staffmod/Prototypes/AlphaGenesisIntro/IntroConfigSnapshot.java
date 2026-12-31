package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Immutable settings snapshot suitable for a future settings screen. */
public final class IntroConfigSnapshot {
 public final boolean enabled,allowSkip,playOnFirstStart,showLogo,showSubtitle;
 public final long fadeInMs,logoRevealMs,titleRevealMs,holdMs,fadeOutMs;
 public IntroConfigSnapshot(IntroSettings s){enabled=s.isEnabled();allowSkip=s.isAllowSkip();playOnFirstStart=s.isPlayOnFirstStart();showLogo=s.isShowLogo();showSubtitle=s.isShowSubtitle();fadeInMs=s.getFadeInMs();logoRevealMs=s.getLogoRevealMs();titleRevealMs=s.getTitleRevealMs();holdMs=s.getHoldMs();fadeOutMs=s.getFadeOutMs();}
}
