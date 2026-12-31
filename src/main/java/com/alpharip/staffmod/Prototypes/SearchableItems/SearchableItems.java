package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.io.File;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
/** Standalone Searchable Items prototype entry point. */
public final class SearchableItems {
 private final SIConfig config=new SIConfig();
 private final SIConfigStorage storage=new SIConfigStorage();
 private final SIFavoritesStore favorites=new SIFavoritesStore();
 private final SIItemRegistry items=new SIItemRegistry();
 private final SIRecipeIndex recipes=new SIRecipeIndex();
 private SIController controller; private boolean started;
 public void start(){if(started)return; File dir=new File(Minecraft.getMinecraft().mcDataDir,"config/alphaclient"); storage.load(new File(dir,"searchable-items.properties"),config); favorites.load(new File(dir,"searchable-items-favorites.properties")); items.rebuild(); recipes.rebuild(); controller=new SIController(items.getItems(),recipes,favorites); controller.setItemsPerPage(config.getItemsPerPage()); started=true;}
 public void stop(){if(!started)return; File dir=new File(Minecraft.getMinecraft().mcDataDir,"config/alphaclient"); storage.save(new File(dir,"searchable-items.properties"),config); favorites.save(new File(dir,"searchable-items-favorites.properties")); started=false;}
 public void open(){if(!config.isEnabled())return; if(!started)start(); Minecraft.getMinecraft().displayGuiScreen(new SIGuiScreen(this,controller));}
 public boolean isStarted(){return started;} public SIConfig getConfig(){return config;} public SIController getController(){return controller;}
 public List<SIItemEntry> getItems(){return items.getItems();} public List<SIRecipe> getRecipesFor(ItemStack stack){return recipes.getRecipesForOutput(stack);}
}