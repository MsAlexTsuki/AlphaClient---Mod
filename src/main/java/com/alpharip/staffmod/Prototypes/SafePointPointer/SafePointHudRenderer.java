package com.alpharip.staffmod.SafePointPointer;
import net.minecraft.client.Minecraft; import net.minecraft.client.gui.ScaledResolution; import org.lwjgl.opengl.GL11;
/** Draws the pointer when invoked by a registered HUD render callback. */
public final class SafePointHudRenderer {
 public void render(Minecraft mc,SafePointSnapshot s,SafePointConfig c){if(mc==null||s==null||c==null||!c.isEnabled())return;new ScaledResolution(mc);int x=c.getHudX(),y=c.getHudY();String d=c.isShowDistance()?String.format(java.util.Locale.ROOT,"%.1fm",s.getDistance()):"";String coords=c.isShowCoordinates()?"X "+s.getTarget().getX()+" Y "+s.getTarget().getY()+" Z "+s.getTarget().getZ():"";String detail=d;if(!coords.isEmpty())detail=detail.isEmpty()?coords:detail+"  "+coords;mc.fontRendererObj.drawString("SAFE POINT",x,y,0xFFFFC83D,true);mc.fontRendererObj.drawString(detail,x,y+11,0xFFF3F4F6,true);GL11.glPushMatrix();try{GL11.glTranslatef(x+5,y+34,0);GL11.glRotatef((float)s.getRelativeBearingDegrees(),0,0,1);mc.fontRendererObj.drawString("↑",-3,-4,0xFFFFC83D,true);}finally{GL11.glPopMatrix();}}
}
