package com.alpharip.staffmod.Prototypes.BeaconBeamSettings;
/** Renderer-neutral decision data; contains no geometry, color, or OpenGL state. */
public final class BeaconBeamRenderState {
 private final boolean render;private final float thicknessFactor;private final long revision;
 public BeaconBeamRenderState(boolean render,float thicknessFactor,long revision){this.render=render;this.thicknessFactor=thicknessFactor;this.revision=revision;}
 public boolean shouldRender(){return render;}public float getThicknessFactor(){return thicknessFactor;}public long getSettingsRevision(){return revision;}
}