package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Converts controller state into normalized visual properties for a renderer. */
public final class DefaultIntroAnimator implements IntroAnimator {
 private final String title,subtitle;
 public DefaultIntroAnimator(String title,String subtitle){this.title=title==null?"AlphaClient":title;this.subtitle=subtitle==null?"":subtitle;}
 public IntroFrame frame(IntroController c){IntroPhase phase=c.getPhase();float p=c.getStepProgress(),opacity=1f,logo=0f,text=0f;
  switch(phase){case FADE_IN:opacity=p;break;case LOGO_REVEAL:logo=p;break;case TITLE_REVEAL:logo=1f;text=p;break;case HOLD:logo=1f;text=1f;break;case FADE_OUT:logo=1f;text=1f;opacity=1f-p;break;case COMPLETED:case SKIPPED:opacity=0f;logo=1f;text=1f;break;default:opacity=0f;}
  return new IntroFrame(phase,opacity,logo,text,title,subtitle);
 }
}
