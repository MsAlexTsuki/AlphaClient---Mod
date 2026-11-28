package com.alpharip.staffmod.StaffCommandPalette;import net.minecraft.client.gui.*;import java.io.IOException;import java.util.*;
/** Initial searchable in-game picker; register it only through approved StaffMods UI. */
public final class PaletteGui extends GuiScreen {
 private static final int CLOSE=1,CATEGORY=2,FAVORITES=3,FIRST_COMMAND=100,FIRST_FAVORITE=1000;private final GuiScreen parent;private final PaletteController controller;private GuiTextField searchField;private PaletteCommandCategory category;
 private int left,top,right,bottom;private String status="TYPE TO SEARCH";private List<PaletteCommand> shown=Collections.emptyList();
 public PaletteGui(GuiScreen parent,PaletteController controller){if(controller==null)throw new IllegalArgumentException("controller");this.parent=parent;this.controller=controller;}
 @Override public void initGui(){if(!controller.canOpen()){mc.displayGuiScreen(parent);return;}int w=Math.min(520,width-20),h=Math.min(350,height-20);left=(width-w)/2;right=left+w;top=(height-h)/2;bottom=top+h;buttonList.clear();searchField=new GuiTextField(0,fontRendererObj,left+14,top+45,w-28,20);searchField.setMaxStringLength(80);
 buttonList.add(new GuiButton(CATEGORY,left+14,top+14,130,20,"ALL CATEGORIES"));buttonList.add(new GuiButton(FAVORITES,right-154,top+14,140,20,"FAVORITES: "+(controller.getConfig().isFavoritesOnly()?"ON":"OFF")));buttonList.add(new GuiButton(CLOSE,right-84,bottom-28,70,20,"CLOSE"));refresh();}
 private void refresh(){PaletteSearchResult result=controller.search(searchField==null?"":searchField.getText(),category);shown=result.getCommands();status=result.getTotalMatches()+" MATCHES";
 for(int i=buttonList.size()-1;i>=0;i--)if(buttonList.get(i).id>=FIRST_COMMAND)buttonList.remove(i);
 int y=top+76;for(int i=0;i<shown.size();i++){PaletteCommand c=shown.get(i);String label=c.getTitle()+" ["+c.getCategory().getLabel()+"]";buttonList.add(new GuiButton(FIRST_COMMAND+i,left+14,y,right-left-64,22,fontRendererObj.trimStringToWidth(label,right-left-76)));buttonList.add(new GuiButton(FIRST_FAVORITE+i,right-44,y,30,22,controller.isFavorite(c.getId())?"*":"+"));y+=26;}}
 @Override protected void actionPerformed(GuiButton b)throws IOException{if(b.id==CLOSE){mc.displayGuiScreen(parent);return;}
 if(b.id==CATEGORY){category=category==null?PaletteCommandCategory.MODERATION:(category.ordinal()==PaletteCommandCategory.values().length-1?null:category.next());b.displayString=category==null?"ALL CATEGORIES":category.getLabel();refresh();return;}
 if(b.id==FAVORITES){boolean v=!controller.getConfig().isFavoritesOnly();controller.getConfig().setFavoritesOnly(v);b.displayString="FAVORITES: "+(v?"ON":"OFF");refresh();return;}
 if(b.id>=FIRST_FAVORITE&&b.id<FIRST_FAVORITE+shown.size()){controller.toggleFavorite(shown.get(b.id-FIRST_FAVORITE).getId());refresh();return;}
 if(b.id>=FIRST_COMMAND&&b.id<FIRST_COMMAND+shown.size()){PaletteCommandResult r=controller.execute(shown.get(b.id-FIRST_COMMAND).getId());status=r.getMessage();refresh();}}
 @Override protected void keyTyped(char c,int key)throws IOException{if(key==1){mc.displayGuiScreen(parent);return;}if(searchField!=null&&searchField.textboxKeyTyped(c,key))refresh();else super.keyTyped(c,key);}
 @Override protected void mouseClicked(int x,int y,int button)throws IOException{super.mouseClicked(x,y,button);if(searchField!=null)searchField.mouseClicked(x,y,button);}
 @Override public void drawScreen(int mx,int my,float partial){drawDefaultBackground();drawRect(left,top,right,bottom,0xF00D1017);drawRect(left,top,right,top+2,0xFFFFD866);drawCenteredString(fontRendererObj,"STAFF COMMAND PALETTE",width/2,top+4,0xFFF3F4F6);
 if(searchField!=null){drawRect(left+12,top+43,right-12,top+67,0xFF191D25);searchField.drawTextBox();}drawString(fontRendererObj,"REGISTERED ACTIONS ONLY",left+14,bottom-39,0xFF9CA3AF);drawString(fontRendererObj,fontRendererObj.trimStringToWidth(status,right-left-28),left+14,bottom-16,0xFFFFD866);super.drawScreen(mx,my,partial);}
 @Override public boolean doesGuiPauseGame(){return false;}
}