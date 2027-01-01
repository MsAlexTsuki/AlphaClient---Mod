package com.alpharip.staffmod.Prototypes.AlphaServerCore.model;
import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashSet;import java.util.List;import java.util.Set;
public final class ServerRecord {
 private final String id,name,address,description;private final boolean enabled;private final Set<String> tags;
 public ServerRecord(String id,String name,String address,String description,boolean enabled,Set<String> tags){
  if(blank(id)||blank(name)||blank(address))throw new IllegalArgumentException("Server id, name and address are required");
  this.id=id.trim();this.name=name.trim();this.address=address.trim();this.description=description==null?"":description.trim();this.enabled=enabled;
  LinkedHashSet<String> copy=new LinkedHashSet<String>();if(tags!=null)for(String tag:tags)if(!blank(tag))copy.add(tag.trim());this.tags=Collections.unmodifiableSet(copy);
 }
 private static boolean blank(String s){return s==null||s.trim().isEmpty();}
 public String getId(){return id;}public String getName(){return name;}public String getAddress(){return address;}public String getDescription(){return description;}public boolean isEnabled(){return enabled;}public Set<String> getTags(){return tags;}
 public ServerRecord withName(String v){return new ServerRecord(id,v,address,description,enabled,tags);}public ServerRecord withAddress(String v){return new ServerRecord(id,name,v,description,enabled,tags);}
 public ServerRecord withDescription(String v){return new ServerRecord(id,name,address,v,enabled,tags);}public ServerRecord withEnabled(boolean v){return new ServerRecord(id,name,address,description,v,tags);}
 public ServerRecord withTag(String tag){LinkedHashSet<String>s=new LinkedHashSet<String>(tags);if(!blank(tag))s.add(tag.trim());return new ServerRecord(id,name,address,description,enabled,s);}
 public ServerRecord withoutTag(String tag){LinkedHashSet<String>s=new LinkedHashSet<String>(tags);s.remove(tag);return new ServerRecord(id,name,address,description,enabled,s);}
}
