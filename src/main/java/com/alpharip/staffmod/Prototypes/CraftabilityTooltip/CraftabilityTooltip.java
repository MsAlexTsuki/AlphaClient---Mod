package com.alpharip.staffmod.craftabilitytooltip;
import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
/** Standalone inventory craftability tooltip. The owner calls start/stop from an approved lifecycle. */
public final class CraftabilityTooltip {
 public static final String NAME="Craftability Tooltip", CATEGORY="Inventory";
 public static final boolean REQUIRES_SUPABASE=false;
 // Original idea fields retained.
 public boolean enabled=true, showMissingIngredients=true, includeInventoryAndNearbyStorage=false;
 private final CraftabilitySettings settings=new CraftabilitySettings();
 private final CraftabilitySettingsStorage storage=new CraftabilitySettingsStorage();
 private final CraftabilityRecipeCatalog recipes=new CraftabilityRecipeCatalog();
 private final CraftabilityInventoryScanner scanner=new CraftabilityInventoryScanner();
 private final CraftabilityCalculator calculator=new CraftabilityCalculator();
 private final CraftabilityTooltipRenderer renderer=new CraftabilityTooltipRenderer();
 private final CraftabilityTooltipHandler handler=new CraftabilityTooltipHandler(this,recipes,scanner,calculator,renderer);
 private final File settingsFile;
 private boolean running;
 public CraftabilityTooltip(){
  File root=Minecraft.getMinecraft().mcDataDir==null?new File("."):Minecraft.getMinecraft().mcDataDir;
  settingsFile=new File(root,"config/alphaclient/craftability-tooltip.properties");
  storage.load(settingsFile,settings); copySettingsToFields();
 }
 public void start(){if(running)return;recipes.refresh();MinecraftForge.EVENT_BUS.register(handler);MinecraftForge.EVENT_BUS.register(renderer);running=true;}
 public void stop(){if(!running)return;MinecraftForge.EVENT_BUS.unregister(handler);MinecraftForge.EVENT_BUS.unregister(renderer);running=false;saveSettings();renderer.clear();}
 public boolean isRunning(){return running;}
 public boolean isEnabled(){return enabled;}
 public CraftabilitySettings getSettings(){copyFieldsToSettings();return settings;}
 public void setEnabled(boolean v){enabled=v;settings.setEnabled(v);}
 public void setShowMissingIngredients(boolean v){showMissingIngredients=v;settings.setShowMissingIngredients(v);}
 public void setIncludeInventoryAndNearbyStorage(boolean v){includeInventoryAndNearbyStorage=v;settings.setIncludeInventoryAndNearbyStorage(v);}
 public void saveSettings(){copyFieldsToSettings();storage.save(settingsFile,settings);}
 private void copySettingsToFields(){enabled=settings.isEnabled();showMissingIngredients=settings.isShowMissingIngredients();includeInventoryAndNearbyStorage=settings.isIncludeInventoryAndNearbyStorage();}
 private void copyFieldsToSettings(){settings.setEnabled(enabled);settings.setShowMissingIngredients(showMissingIngredients);settings.setIncludeInventoryAndNearbyStorage(includeInventoryAndNearbyStorage);}
}