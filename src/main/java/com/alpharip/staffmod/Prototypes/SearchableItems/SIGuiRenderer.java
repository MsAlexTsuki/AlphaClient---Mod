package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.client.Minecraft; import net.minecraft.client.gui.Gui; import net.minecraft.client.gui.FontRenderer; import net.minecraft.client.renderer.RenderItem; import net.minecraft.item.ItemStack;
/** SI's original browser layout and visual rendering. */
public final class SIGuiRenderer {
 private final SIRecipePanelRenderer recipePanel=new SIRecipePanelRenderer(); private final SIItemGridLayout grid=new SIItemGridLayout();
 public void draw(Minecraft mc,SIController c,int w,int h,int mx,int my){FontRenderer f=mc.fontRendererObj;RenderItem ri=mc.getRenderItem();int left=18,right=w-178,top=76,bottom=h-38;
  Gui.drawRect(10,10,w-10,h-10,0xEE15171C);Gui.drawRect(10,10,w-10,34,0xFF20242C);f.drawString("SEARCHABLE ITEMS",20,18,0xFFFFC83D);f.drawString("SI",w-38,18,0xFFFFFFFF);
  Gui.drawRect(left,top,right,bottom,0xAA20242B);Gui.drawRect(right+8,top,w-18,bottom,0xAA20242B);
  f.drawString("ITEMS",left,58,c.getView()==SIController.View.ITEMS?0xFFFFC83D:0xFFAAAAAA);f.drawString("RECIPES",left+54,58,c.getView()==SIController.View.RECIPES?0xFFFFC83D:0xFFAAAAAA);f.drawString("USES",left+120,58,c.getView()==SIController.View.USES?0xFFFFC83D:0xFFAAAAAA);
  f.drawString("CATEGORY: "+c.getCategory(),right-120,58,0xFFFFC83D);f.drawString(c.isFavouritesOnly()?"FAVOURITES: ON":"FAVOURITES: OFF",right-120,70,0xFFCCCCCC);
  List<SIItemEntry> entries=c.getPageItems();int cols=grid.columns(left,right);
  for(int i=0;i<entries.size();i++){int x=grid.itemX(left,i,cols),y=grid.itemY(top,i,cols);if(y+18>bottom)break;SIItemEntry e=entries.get(i);if(e==c.getSelected())Gui.drawRect(x-2,y-2,x+19,y+19,0xAA9A772E);ItemStack s=e.getStack();if(s!=null){ri.renderItemAndEffectIntoGUI(s,x,y);ri.renderItemOverlayIntoGUI(f,s,x,y,null);}}
  f.drawString("Page "+(c.getPage()+1)+" / "+c.getPageCount()+"   <  >",left,bottom+10,0xFFCCCCCC);
  SIItemEntry selected=c.getSelected();if(selected==null){f.drawString("Select an item",right+18,82,0xFFFFFFFF);f.drawString("Search the catalogue",right+18,98,0xFFAAAAAA);return;}
  ItemStack stack=selected.getStack();if(stack!=null)ri.renderItemAndEffectIntoGUI(stack,right+18,82);f.drawString(selected.getName(),right+42,88,0xFFFFFFFF);f.drawString(selected.getId(),right+18,108,0xFFAAAAAA);
  if(c.getView()==SIController.View.ITEMS){f.drawString("Select RECIPES or USES above.",right+18,132,0xFFCCCCCC);return;}
  List<SIRecipe> recipes=c.getView()==SIController.View.RECIPES?c.getRecipes():c.getUses();f.drawString(c.getView()==SIController.View.RECIPES?"CRAFTING RECIPES":"USED IN RECIPES",right+18,132,0xFFFFC83D);
  if(recipes.isEmpty())f.drawString("No supported recipe data found.",right+18,150,0xFFAAAAAA);else for(int i=0;i<Math.min(2,recipes.size());i++)recipePanel.draw(mc,ri,f,recipes.get(i),right+18,154+i*112);
  if(recipes.size()>2)f.drawString("+"+(recipes.size()-2)+" additional results",right+18,bottom-14,0xFFAAAAAA);
 }
}