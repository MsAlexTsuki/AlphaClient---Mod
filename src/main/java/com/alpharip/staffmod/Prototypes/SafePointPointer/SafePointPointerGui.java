package com.alpharip.staffmod.SafePointPointer;
import net.minecraft.client.gui.GuiButton; import net.minecraft.client.gui.GuiScreen; import java.io.IOException;
/** Initial management screen; open it through an approved client menu entry. */
public final class SafePointPointerGui extends GuiScreen {
 private static final int SET=0,CLEAR=1,DONE=2; private final GuiScreen parent; private final SafePointPointerController controller; private String message="Select a safe location to create a pointer.";
 public SafePointPointerGui(GuiScreen parent,SafePointPointerController controller){if(controller==null)throw new IllegalArgumentException("controller");this.parent=parent;this.controller=controller;}
 @Override public void initGui(){buttonList.clear();int c=width/2;buttonList.add(new GuiButton(SET,c-102,height/2+28,98,20,"SET HERE"));buttonList.add(new GuiButton(CLEAR,c+4,height/2+28,98,20,"CLEAR"));buttonList.add(new GuiButton(DONE,c-50,height/2+56,100,20,"DONE"));}
 @Override protected void actionPerformed(GuiButton b)throws IOException{if(b.id==SET)message=controller.setCurrentPositionAsTarget()?"Safe point set to your current block position.":"Player/world is not available.";else if(b.id==CLEAR){controller.clearTarget();message="Safe point cleared.";}else if(b.id==DONE)mc.displayGuiScreen(parent);}
 @Override public void drawScreen(int mx,int my,float pt){drawDefaultBackground();drawCenteredString(fontRendererObj,"SAFE POINT POINTER",width/2,height/2-54,0xFFFFC83D);SafePoint p=controller.getTarget();if(p==null)drawCenteredString(fontRendererObj,"No safe point selected",width/2,height/2-28,0xFFB8BDC8);else{drawCenteredString(fontRendererObj,p.getWorld(),width/2,height/2-34,0xFFF3F4F6);drawCenteredString(fontRendererObj,"X "+p.getX()+"   Y "+p.getY()+"   Z "+p.getZ(),width/2,height/2-18,0xFFB8BDC8);}drawCenteredString(fontRendererObj,message,width/2,height/2+8,0xFFF3F4F6);super.drawScreen(mx,my,pt);}
 @Override public boolean doesGuiPauseGame(){return false;}
}
