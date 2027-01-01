package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Per-launch playback session wrapper. */
public final class IntroSession {
 private final IntroController controller; private final IntroEventBus events;
 public IntroSession(IntroController controller,IntroEventBus events){if(controller==null||events==null)throw new IllegalArgumentException("dependencies required");this.controller=controller;this.events=events;}
 public void start(){controller.begin();events.publish(controller);}
 public void update(long deltaMs){IntroState before=controller.getState();IntroPhase old=controller.getPhase();controller.tick(deltaMs);if(before!=controller.getState()||old!=controller.getPhase())events.publish(controller);}
 public boolean skip(){boolean result=controller.skip();if(result)events.publish(controller);return result;}
 public void replay(){controller.replay();events.publish(controller);}
 public IntroController getController(){return controller;}
}
