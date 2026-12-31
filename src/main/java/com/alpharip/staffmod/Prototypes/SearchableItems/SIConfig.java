package com.alpharip.staffmod.Prototypes.SearchableItems;
/** Local display preferences. */
public final class SIConfig {
 private boolean enabled=true,showRegistryIds=false,showTooltips=true; private int itemsPerPage=54;
 public boolean isEnabled(){return enabled;} public void setEnabled(boolean v){enabled=v;}
 public boolean isShowRegistryIds(){return showRegistryIds;} public void setShowRegistryIds(boolean v){showRegistryIds=v;}
 public boolean isShowTooltips(){return showTooltips;} public void setShowTooltips(boolean v){showTooltips=v;}
 public int getItemsPerPage(){return itemsPerPage;} public void setItemsPerPage(int v){itemsPerPage=Math.max(18,Math.min(90,v));}
}