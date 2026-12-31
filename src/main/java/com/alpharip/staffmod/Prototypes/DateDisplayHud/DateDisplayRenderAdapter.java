package com.alpharip.staffmod.prototypes.datedisplayhud;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;

/** Minecraft 1.8.9 HUD drawing adapter. */
public final class DateDisplayRenderAdapter {
    public void render(Minecraft mc,DateDisplaySnapshot snapshot){
        if(mc==null||snapshot==null||mc.fontRendererObj==null)return;
        FontRenderer font=mc.fontRendererObj;
        DateDisplayConfig config=snapshot.getConfig();
        float scale=config.getScale();
        ScaledResolution resolution=new ScaledResolution(mc);
        int width=DateDisplayTextMetrics.width(font,snapshot.getText(),scale);
        int height=DateDisplayTextMetrics.height(font,scale);
        int[] point=DateDisplayRenderLayout.resolve(config.getPosition(),resolution.getScaledWidth(),
                resolution.getScaledHeight(),width,height,config.getXOffset(),config.getYOffset());
        GlStateManager.pushMatrix();
        try{
            GlStateManager.translate(point[0],point[1],0.0F);
            GlStateManager.scale(scale,scale,1.0F);
            if(config.hasBackground()){
                int textWidth=font.getStringWidth(snapshot.getText());
                Gui.drawRect(-3,-2,textWidth+3,font.FONT_HEIGHT+2,0x99000000);
            }
            font.drawStringWithShadow(snapshot.getText(),0,0,config.getColor().getArgb());
        }finally{GlStateManager.popMatrix();}
    }
}
