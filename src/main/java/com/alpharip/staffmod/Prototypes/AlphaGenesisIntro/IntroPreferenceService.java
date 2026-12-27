package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Small settings facade; persistence can be supplied independently later. */
public final class IntroPreferenceService {
 private final IntroSettings settings;
 public IntroPreferenceService(IntroSettings settings){if(settings==null)throw new IllegalArgumentException("settings required");this.settings=settings;}
 public IntroConfigSnapshot snapshot(){return new IntroConfigSnapshot(settings);}
 public void setEnabled(boolean v){settings.setEnabled(v);}
 public void setAllowSkip(boolean v){settings.setAllowSkip(v);}
 public void setPlayOnFirstStart(boolean v){settings.setPlayOnFirstStart(v);}
 public void setShowLogo(boolean v){settings.setShowLogo(v);}
 public void setShowSubtitle(boolean v){settings.setShowSubtitle(v);}
}
