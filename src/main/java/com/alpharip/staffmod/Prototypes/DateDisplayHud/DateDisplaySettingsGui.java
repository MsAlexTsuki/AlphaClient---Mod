package com.alpharip.staffmod.prototypes.datedisplayhud;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

/** Standalone demonstration settings screen; it is not registered in the live client. */
public final class DateDisplaySettingsGui extends GuiScreen {
    private final DateDisplayHud hud;
    private final GuiScreen parent;
    private DateDisplayGuiModel model;

    public DateDisplaySettingsGui(DateDisplayHud hud,GuiScreen parent){
        if(hud==null)throw new IllegalArgumentException("hud is required");
        this.hud=hud;this.parent=parent;
    }
    @Override public void initGui(){
        buttonList.clear();
        model=new DateDisplayGuiModel(hud.getConfig());
        int x=width/2-105,y=height/2-65;
        add(1,x,y,210,"Enabled: "+onOff(model.build().isEnabled()));
        add(2,x,y+25,210,"Format: "+model.build().getFormat().getLabel());
        add(3,x,y+50,210,"Style: "+model.build().getStyle().getLabel());
        add(4,x,y+75,210,"Position: "+model.build().getPosition().getLabel());
        add(5,x,y+100,100,"Color: "+model.build().getColor().name());
        add(6,x+110,y+100,100,"Background: "+onOff(model.build().hasBackground()));
        add(7,x,y+130,210,"Save and close");
    }
    private void add(int id,int x,int y,int w,String label){buttonList.add(new GuiButton(id,x,y,w,20,label));}
    private String onOff(boolean v){return v?"ON":"OFF";}
    @Override protected void actionPerformed(GuiButton b)throws IOException{
        if(b==null)return;
        switch(b.id){
            case 1:model.toggleEnabled();break;
            case 2:model.cycleFormat();break;
            case 3:model.cycleStyle();break;
            case 4:model.cyclePosition();break;
            case 5:model.cycleColor();break;
            case 6:model.toggleBackground();break;
            case 7:hud.setConfig(model.build());mc.displayGuiScreen(parent);return;
            default:return;
        }
        initGui();
    }
    @Override public void drawScreen(int mouseX,int mouseY,float partialTicks){
        drawDefaultBackground();
        drawCenteredString(fontRendererObj,"DATE DISPLAY HUD",width/2,height/2-100,0xFFC83D);
        if(model!=null){
            String preview=new DateDisplayPreview().create(model.build());
            drawCenteredString(fontRendererObj,"Preview: "+preview,width/2,height/2+90,0xFFFFFF);
            drawCenteredString(fontRendererObj,"Date only - no time-of-day display",width/2,height/2+104,0xAAAAAA);
        }
        super.drawScreen(mouseX,mouseY,partialTicks);
    }
    @Override public boolean doesGuiPauseGame(){return false;}
}
