package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Decides whether the intro is eligible for automatic first-start playback. */
public final class IntroCompletionPolicy {
 public boolean shouldAutoPlay(IntroSettings settings,IntroStateStore store){return settings!=null&&store!=null&&settings.isEnabled()&&settings.isPlayOnFirstStart()&&!store.hasPlayed();}
}
