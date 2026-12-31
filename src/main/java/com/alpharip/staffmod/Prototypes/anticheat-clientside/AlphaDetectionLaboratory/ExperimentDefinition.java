package com.alpharip.staffmod.alphadetectionlaboratory;

public final class ExperimentDefinition { private final String id,name,description; private final long createdAt; private final boolean enabled;
 public ExperimentDefinition(String id,String name,String description,long createdAt,boolean enabled){this.id=id;this.name=name;this.description=description;this.createdAt=createdAt;this.enabled=enabled;} public String getId(){return id;} public String getName(){return name;} public String getDescription(){return description;} public long getCreatedAt(){return createdAt;} public boolean isEnabled(){return enabled;} public ExperimentDefinition withEnabled(boolean v){return new ExperimentDefinition(id,name,description,createdAt,v);} }
