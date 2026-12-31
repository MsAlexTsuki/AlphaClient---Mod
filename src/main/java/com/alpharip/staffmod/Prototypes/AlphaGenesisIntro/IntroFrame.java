package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Immutable render data; a future GUI renderer consumes this frame. */
public final class IntroFrame {
 private final IntroPhase phase; private final float opacity,logoProgress,titleProgress; private final String title,subtitle;
 public IntroFrame(IntroPhase phase,float opacity,float logoProgress,float titleProgress,String title,String subtitle){
  this.phase=phase;this.opacity=IntroValidator.progress(opacity);this.logoProgress=IntroValidator.progress(logoProgress);this.titleProgress=IntroValidator.progress(titleProgress);this.title=title;this.subtitle=subtitle;
 }
 public IntroPhase getPhase(){return phase;} public float getOpacity(){return opacity;} public float getLogoProgress(){return logoProgress;} public float getTitleProgress(){return titleProgress;} public String getTitle(){return title;} public String getSubtitle(){return subtitle;}
}
