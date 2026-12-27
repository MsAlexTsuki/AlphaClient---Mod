package com.alpharip.staffmod.prototypes.enchantglinttuner;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public final class GlintTunerGui extends GuiScreen {
    private final EnchantGlintTunerPrototype prototype;
    private String feedback = "";
    public GlintTunerGui(EnchantGlintTunerPrototype prototype) {
        if(prototype == null) throw new IllegalArgumentException("prototype must not be null");
        this.prototype=prototype;
    }
    @Override public void initGui() {
        buttonList.clear();
        int x=width/2-105, y=height/2-48;
        buttonList.add(new GuiButton(0,x,y,210,20,"Toggle enchant glint"));
        buttonList.add(new GuiButton(1,x,y+25,210,20,"Cycle color preset"));
        buttonList.add(new GuiButton(2,x,y+50,210,20,"Cycle intensity"));
        buttonList.add(new GuiButton(3,x,y+75,102,20,"Speed -"));
        buttonList.add(new GuiButton(4,x+108,y+75,102,20,"Speed +"));
        buttonList.add(new GuiButton(5,x,y+100,210,20,"Cycle animation"));
        buttonList.add(new GuiButton(6,x,y+130,210,20,"Close"));
    }
    @Override protected void actionPerformed(GuiButton button) throws IOException {
        GlintSettingsService service=prototype.getService();
        switch(button.id) {
            case 0: service.toggleEnabled(); break;
            case 1: service.cyclePreset(); break;
            case 2: service.cycleIntensity(); break;
            case 3: service.adjustSpeed(-0.1F); break;
            case 4: service.adjustSpeed(0.1F); break;
            case 5: service.cycleAnimation(); break;
            case 6: mc.displayGuiScreen(null); return;
            default: return;
        }
        feedback="Settings updated for this prototype session";
    }
    @Override public void drawScreen(int mouseX,int mouseY,float partialTicks) {
        drawDefaultBackground();
        GlintSettingsSnapshot s=prototype.getGuiModel().snapshot();
        drawCenteredString(fontRendererObj,"ENCHANT GLINT TUNER",width/2,height/2-105,0xFFC83D);
        drawCenteredString(fontRendererObj,"Enabled: "+s.isEnabled()+"  Preset: "+s.getPreset().getDisplayName(),
                width/2,height/2-83,0xFFFFFF);
        drawCenteredString(fontRendererObj,"Intensity: "+s.getIntensity()+"  Speed: "+s.getSpeed(),
                width/2,height/2+94,0xDDDDDD);
        drawCenteredString(fontRendererObj,"Animation: "+s.getAnimation().getDisplayName(),
                width/2,height/2+107,0xDDDDDD);
        if(!feedback.isEmpty()) drawCenteredString(fontRendererObj,feedback,width/2,height/2+122,0xAAAAAA);
        super.drawScreen(mouseX,mouseY,partialTicks);
    }
    @Override public boolean doesGuiPauseGame() { return false; }
}
