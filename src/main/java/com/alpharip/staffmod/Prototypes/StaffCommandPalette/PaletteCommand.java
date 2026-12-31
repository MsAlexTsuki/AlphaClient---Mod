package com.alpharip.staffmod.StaffCommandPalette;
import java.util.*;
public final class PaletteCommand {
 private final String id,title,description,usage,permissionKey;private final PaletteCommandCategory category;private final List<String> aliases;private final PaletteCommandAction action;private final boolean enabled;
 public PaletteCommand(String id,String title,String description,String usage,PaletteCommandCategory category,String permissionKey,List<String> aliases,boolean enabled,PaletteCommandAction action){
 this.id=req(id,"id");this.title=req(title,"title");this.description=clean(description);this.usage=clean(usage);if(category==null||action==null)throw new IllegalArgumentException("category and action required");
 this.category=category;this.permissionKey=req(permissionKey,"permissionKey");this.enabled=enabled;this.action=action;List<String> a=new ArrayList<String>();if(aliases!=null)for(String x:aliases)if(x!=null&&!x.trim().isEmpty())a.add(x.trim());this.aliases=Collections.unmodifiableList(a);}
 private static String req(String s,String n){if(s==null||s.trim().isEmpty())throw new IllegalArgumentException(n+" required");return s.trim();}private static String clean(String s){return s==null?"":s.trim();}
 public String getId(){return id;}public String getTitle(){return title;}public String getDescription(){return description;}public String getUsage(){return usage;}public PaletteCommandCategory getCategory(){return category;}public String getPermissionKey(){return permissionKey;}public List<String> getAliases(){return aliases;}public boolean isEnabled(){return enabled;}public PaletteCommandAction getAction(){return action;}
}