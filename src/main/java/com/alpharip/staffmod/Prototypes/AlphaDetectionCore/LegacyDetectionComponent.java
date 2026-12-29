package com.alpharip.staffmod.alphadetectioncore;

/** Adapter preserving the original register(String) API. */ public final class LegacyDetectionComponent implements DetectionComponent { private final DetectionComponentDescriptor descriptor; public LegacyDetectionComponent(String n){descriptor=new DetectionComponentDescriptor("legacy:"+n,n,"Registered through the original string API.","legacy",DetectionCategory.OTHER);} public DetectionComponentDescriptor getDescriptor(){return descriptor;} }
