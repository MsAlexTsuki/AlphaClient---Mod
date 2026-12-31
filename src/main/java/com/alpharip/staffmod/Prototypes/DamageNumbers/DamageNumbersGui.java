package com.alpharip.staffmod.prototypes.damagenumbers;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public final class DamageNumbersGui extends GuiScreen {
    private final DamageNumbers prototype;
    private String feedback="";
    public DamageNumbersGui(DamageNumbers prototype) {
        if (prototype == null) throw new IllegalArgumentException("prototype must not be null");
        this.prototype=prototype;
    }
    @Override public void initGui() {
        buttonList.clear();
        int x=width/2-100, y=height/2;
        buttonList.add(new GuiButton(0,x,y-54,200,20,"Add normal damage"));
        buttonList.add(new GuiButton(1,x,y-28,200,20,"Add critical damage"));
        buttonList.add(new GuiButton(2,x,y-2,200,20,"Add healing number"));
        buttonList.add(new GuiButton(3,x,y+24,200,20,"Clear history"));
        buttonList.add(new GuiButton(4,x,y+58,200,20,"Close"));
    }
    @Override protected void actionPerformed(GuiButton button) throws IOException {
        long now=System.currentTimeMillis();
        DamageNumberType type;
        double amount;
        switch(button.id) {
            case 0: type=DamageNumberType.NORMAL; amount=4.5D; break;
            case 1: type=DamageNumberType.CRITICAL; amount=8.0D; break;
            case 2: type=DamageNumberType.HEAL; amount=2.0D; break;
            case 3: prototype.getService().clear(); feedback="History cleared"; return;
            case 4: mc.displayGuiScreen(null); return;
            default: return;
        }
        boolean added=prototype.getService().record(new DamageNumberEvent(
                "demo-target","Practice Target",amount,type,0.0D,64.0D,0.0D,now));
        feedback=added ? "Demo number recorded" : "Demo event rejected";
    }
    @Override public void drawScreen(int mouseX,int mouseY,float partialTicks) {
        drawDefaultBackground();
        DamageNumberSnapshot s=prototype.getGuiModel().snapshot(System.currentTimeMillis());
        drawCenteredString(fontRendererObj,"DAMAGE NUMBERS",width/2,height/2-100,0xFFC83D);
        drawCenteredString(fontRendererObj,"Recorded: "+s.getTotal()+"  Visible: "+s.getVisible(),
                width/2,height/2-78,0xFFFFFF);
        drawCenteredString(fontRendererObj,"Latest: "+s.getLatest(),width/2,height/2+88,0xCCCCCC);
        if(!feedback.isEmpty()) drawCenteredString(fontRendererObj,feedback,width/2,height/2+104,0xAAAAAA);
        super.drawScreen(mouseX,mouseY,partialTicks);
    }
    @Override public boolean doesGuiPauseGame() { return false; }
}