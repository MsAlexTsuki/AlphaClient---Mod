package com.alpharip.staffmod.alphadetectioncore;

public final class DetectionRegistryValidator { public boolean valid(DetectionComponent c){if(c==null||c.getDescriptor()==null)return false;DetectionComponentDescriptor d=c.getDescriptor();return text(d.getId(),128)&&text(d.getDisplayName(),128)&&text(d.getDescription(),1024)&&text(d.getVersion(),32)&&d.getCategory()!=null;} private boolean text(String s,int n){return s!=null&&!s.trim().isEmpty()&&s.length()<=n&&!s.contains("\u0000");} }
