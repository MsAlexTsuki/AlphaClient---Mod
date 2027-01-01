package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.*;
public final class CameraPathValidator {
 public CameraPathValidation validate(CameraPath p,CameraPathSettings s){
  List<String> e=new ArrayList<String>();if(p==null){e.add("Path is required.");return new CameraPathValidation(e);}
  if(s==null){e.add("Settings are required.");return new CameraPathValidation(e);}
  if(p.getPointCount()<2)e.add("At least two keyframes are required.");
  if(p.getPointCount()>s.getMaximumPoints())e.add("Point limit exceeded.");
  if(p.getName().trim().isEmpty())e.add("Path name is empty.");
  return new CameraPathValidation(e);
 }
}