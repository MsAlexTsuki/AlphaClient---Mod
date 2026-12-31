package com.alpharip.staffmod.arrowtostartingpoint;
public final class ArrowNavigationController {
 private final ArrowTargetRegistry registry; private final ArrowNavigationSession session;
 private final ArrowNavigationService service=new ArrowNavigationService(); private final ArrowIndicatorFormatter formatter=new ArrowIndicatorFormatter();
 public ArrowNavigationController(ArrowTargetRegistry r,ArrowNavigationSession s){registry=r;session=s;}
 public ArrowIndicatorModel update(ArrowPosition position,ArrowNavigationSettings settings){
  ArrowTarget target=session==null||registry==null||!session.hasTarget()?null:registry.get(session.getActiveTargetId());
  return formatter.format(service.calculate(position,target,settings),settings);
 }
}