package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Coordinates playback without depending on Minecraft or a concrete GUI. */
public final class IntroController {
 private final IntroStateStore store; private final IntroSettings settings; private final IntroTimeline timeline=new IntroTimeline();
 private IntroState state=IntroState.NOT_STARTED; private IntroPhase phase=IntroPhase.IDLE; private long stepElapsed; private int stepIndex;
 public IntroController(IntroStateStore store,IntroSettings settings){if(store==null||settings==null)throw new IllegalArgumentException("dependencies required");this.store=store;this.settings=settings;}
 public synchronized boolean hasPlayed(){return store.hasPlayed();}
 public synchronized void setEnabled(boolean enabled){settings.setEnabled(enabled);}
 public synchronized IntroSettings getSettings(){return settings;}
 public synchronized IntroState getState(){return state;}
 public synchronized IntroPhase getPhase(){return phase;}
 public synchronized void begin(){if(!settings.isEnabled()||state==IntroState.PLAYING)return;if(settings.isPlayOnFirstStart()&&store.hasPlayed())return;state=IntroState.PLAYING;stepIndex=0;stepElapsed=0;phase=IntroPhase.FADE_IN;store.markPlayed();}
 public synchronized void tick(long deltaMs){if(state!=IntroState.PLAYING||deltaMs<=0)return;long remaining=deltaMs;while(remaining>0&&state==IntroState.PLAYING){IntroStep step=timeline.getSteps().get(stepIndex);long duration=timeline.duration(step,settings);long available=Math.max(0,duration-stepElapsed);long consumed=Math.min(remaining,available);stepElapsed+=consumed;remaining-=consumed;if(stepElapsed>=duration){advance();if(duration==0&&remaining==0)break;}}}
 private void advance(){stepIndex++;stepElapsed=0;if(stepIndex>=timeline.getSteps().size()){state=IntroState.COMPLETED;phase=IntroPhase.COMPLETED;return;}phase=phaseFor(timeline.getSteps().get(stepIndex));}
 private IntroPhase phaseFor(IntroStep s){switch(s){case FADE_IN:return IntroPhase.FADE_IN;case LOGO_REVEAL:return IntroPhase.LOGO_REVEAL;case TITLE_REVEAL:return IntroPhase.TITLE_REVEAL;case HOLD:return IntroPhase.HOLD;case FADE_OUT:return IntroPhase.FADE_OUT;default:return IntroPhase.IDLE;}}
 public synchronized boolean skip(){if(state!=IntroState.PLAYING||!settings.isAllowSkip())return false;state=IntroState.SKIPPED;phase=IntroPhase.SKIPPED;return true;}
 public synchronized void replay(){if(!settings.isEnabled())return;state=IntroState.NOT_STARTED;phase=IntroPhase.IDLE;begin();}
 public synchronized void resetCompletion(){store.reset();state=IntroState.NOT_STARTED;phase=IntroPhase.IDLE;stepIndex=0;stepElapsed=0;}
 public synchronized float getStepProgress(){if(state!=IntroState.PLAYING)return state==IntroState.COMPLETED||state==IntroState.SKIPPED?1f:0f;long d=timeline.duration(timeline.getSteps().get(stepIndex),settings);return d==0?1f:IntroValidator.progress((float)stepElapsed/(float)d);}
 public synchronized int getStepIndex(){return stepIndex;}
}
