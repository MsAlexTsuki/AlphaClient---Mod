package com.alpharip.staffmod.alphadetectionlaboratory;

public final class ExperimentQuery {
 private final String text; private final Boolean enabled; private final int limit;
 public ExperimentQuery(String text,Boolean enabled,int limit){this.text=text;this.enabled=enabled;this.limit=limit;}
 public String getText(){return text;} public Boolean getEnabled(){return enabled;} public int getLimit(){return limit;}
}
