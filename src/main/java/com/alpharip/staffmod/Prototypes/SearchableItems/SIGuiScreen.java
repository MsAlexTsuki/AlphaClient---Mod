package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.io.IOException; import org.lwjgl.input.Mouse; import net.minecraft.client.Minecraft; import net.minecraft.client.gui.*;
/** Searchable Items browser. It opens only when its owner explicitly calls open(). */
public final class SIGuiScreen extends GuiScreen {
 private final SearchableItems owner; private final SIController controller; private final SIGuiRenderer renderer=new SIGuiRenderer(); private final SIItemGridLayout grid=new SIItemGridLayout(); private GuiTextField search;
 public SIGuiScreen(SearchableItems owner,SIController controller){this.owner=owner;this.controller=controller;}
 @Override public void initGui(){search=new GuiTextField(0,fontRendererObj,18,38,width-210,14);search.setMaxStringLength(80);search.setText(controller.getText());}
 @Override public void drawScreen(int mx,int my,float partial){drawDefaultBackground();renderer.draw(Minecraft.getMinecraft(),controller,width,height,mx,my);search.drawTextBox();super.drawScreen(mx,my,partial);}
 @Override protected void mouseClicked(int x,int y,int button)throws IOException{search.mouseClicked(x,y,button);if(button==0){int right=width-178;
  if(y>=54&&y<=70){if(x<72)controller.setView(SIController.View.ITEMS);else if(x<138)controller.setView(SIController.View.RECIPES);else if(x<190)controller.setView(SIController.View.USES);else if(x>=right-124)controller.cycleCategory();}
  if(y>=70&&y<=84&&x>=right-124)controller.toggleFavourites();
  if(y>=height-30&&y<=height-12){if(x>=right-34&&x<right-16)controller.previousPage();else if(x>=right-16&&x<right+4)controller.nextPage();}
  int idx=grid.indexAt(x,y,18,76,right,height-38);if(idx>=0&&idx<controller.getPageItems().size())controller.select(controller.getPageItems().get(idx));
 }else if(button==1){int idx=grid.indexAt(x,y,18,76,width-178,height-38);if(idx>=0&&idx<controller.getPageItems().size()){controller.select(controller.getPageItems().get(idx));controller.toggleFavourite();}}
 super.mouseClicked(x,y,button);}
 @Override protected void keyTyped(char ch,int code)throws IOException{if(code==1){if(owner!=null&&owner.isStarted())owner.stop();mc.displayGuiScreen(null);return;}if(search.textboxKeyTyped(ch,code)){controller.setText(search.getText());return;}super.keyTyped(ch,code);}
 @Override public void handleMouseInput()throws IOException{super.handleMouseInput();int wheel=Mouse.getEventDWheel();if(wheel!=0){if(wheel<0)controller.nextPage();else controller.previousPage();}}
 @Override public boolean doesGuiPauseGame(){return false;}
}