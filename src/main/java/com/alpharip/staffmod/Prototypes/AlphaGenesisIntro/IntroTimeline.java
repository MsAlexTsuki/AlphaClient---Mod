package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class IntroTimeline {
 private final List<IntroStep> steps;
 public IntroTimeline(){List<IntroStep> s=new ArrayList<IntroStep>();Collections.addAll(s,IntroStep.values());steps=Collections.unmodifiableList(s);}
 public List<IntroStep> getSteps(){return steps;}
 public long duration(IntroStep step,IntroSettings settings){switch(step){case FADE_IN:return settings.getFadeInMs();case LOGO_REVEAL:return settings.getLogoRevealMs();case TITLE_REVEAL:return settings.getTitleRevealMs();case HOLD:return settings.getHoldMs();case FADE_OUT:return settings.getFadeOutMs();default:return 0L;}}
}
