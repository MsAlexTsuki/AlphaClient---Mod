package com.alpharip.staffmod.detectioncenter.core;
public final class DetectionCenterDescriptor {
 private final String id,category;
 public DetectionCenterDescriptor(String id,String category){this.id=id;this.category=category;}
 public String getId(){return id;} public String getCategory(){return category;}
}