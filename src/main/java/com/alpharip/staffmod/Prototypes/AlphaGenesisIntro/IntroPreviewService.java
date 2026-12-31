package com.alpharip.staffmod.Prototypes.AlphaGenesisIntro;

/** Generates deterministic preview frames without starting a real game renderer. */
public final class IntroPreviewService {
 private final IntroAnimator animator;
 public IntroPreviewService(IntroAnimator animator){if(animator==null)throw new IllegalArgumentException("animator required");this.animator=animator;}
 public IntroFrame currentFrame(IntroController controller){return animator.frame(controller);}
}
