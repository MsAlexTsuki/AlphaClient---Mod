package com.alpharip.staffmod.buttonhoversounds;

/** Compatibility facade retaining the original public enabled and volume fields. */
public final class ButtonHoverSounds {
 public boolean enabled=true;public float volume=1.0F;private final ButtonHoverSoundService service;
 public ButtonHoverSounds(){this(new ButtonHoverAudioBackend(){public boolean play(String id,float volume,float pitch){return false;}},new InMemoryButtonHoverSettingsRepository());}
 public ButtonHoverSounds(ButtonHoverAudioBackend backend,ButtonHoverSettingsRepository repository){service=new ButtonHoverSoundService(backend,repository);ButtonHoverSettings s=service.snapshot().getSettings();enabled=s.isEnabled();volume=s.getVolume();}
 public ButtonHoverSoundService getService(){sync();return service;}public void setEnabled(boolean v){enabled=v;sync();}public void setVolume(float v){volume=v;sync();}
 private void sync(){service.updateSettings(new ButtonHoverSettings(enabled,volume,service.snapshot().getSettings().getCooldownMillis()));}
}
