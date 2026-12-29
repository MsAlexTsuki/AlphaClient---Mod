package com.alpharip.staffmod.prototypes.attackindicator;
/** Produces render instructions; a Forge overlay listener is not registered. */
public final class AttackIndicatorRenderAdapter {
 private final AttackIndicatorHudModel model;public AttackIndicatorRenderAdapter(AttackIndicatorHudModel m){if(m==null)throw new IllegalArgumentException("model required");model=m;}
 public boolean shouldRender(AttackIndicatorResult r){return r!=null&&r.isVisible()&&!model.getText(r).isEmpty();}
 public String getText(AttackIndicatorResult r){return model.getText(r);}public int getX(){return model.getX();}public int getY(){return model.getY();}
 public int getColor(AttackIndicatorResult r){return model.getColor(r);}
}