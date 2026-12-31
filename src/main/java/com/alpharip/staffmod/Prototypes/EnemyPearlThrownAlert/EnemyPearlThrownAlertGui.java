package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;
import java.util.List;

public final class EnemyPearlThrownAlertGui extends GuiScreen {
    private final EnemyPearlThrownAlert tracker;
    private String feedback = "";
    public EnemyPearlThrownAlertGui(EnemyPearlThrownAlert tracker) {
        if (tracker == null) throw new IllegalArgumentException("tracker cannot be null");
        this.tracker=tracker;
    }
    @Override public void initGui() {
        buttonList.clear();
        int x=width/2-100, y=height/2+55;
        buttonList.add(new GuiButton(0,x,y,98,20,"Toggle alerts"));
        buttonList.add(new GuiButton(1,x+102,y,98,20,"Add demo alert"));
        buttonList.add(new GuiButton(2,x,y+25,98,20,"Clear history"));
        buttonList.add(new GuiButton(3,x+102,y+25,98,20,"Close"));
    }
    @Override protected void actionPerformed(GuiButton b) throws IOException {
        if (b.id==0) {
            tracker.getConfig().setAlertsEnabled(!tracker.getConfig().isAlertsEnabled());
            feedback="Alert setting changed";
        } else if (b.id==1) {
            long now=System.currentTimeMillis();
            PearlThrowDetection demo=new PearlThrowDetection("ExampleEnemy","demo-player",0,64,0,0.7,0.5,0.2,now,false);
            feedback="Demo: "+tracker.getService().onPearlThrown(demo).name();
        } else if (b.id==2) {
            tracker.getService().clearHistory(); feedback="History cleared";
        } else if (b.id==3) mc.displayGuiScreen(null);
    }
    @Override public void drawScreen(int mouseX,int mouseY,float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj,"ENEMY PEARL THROWN ALERT",width/2,height/2-105,0xFFC83D);
        drawCenteredString(fontRendererObj,new PearlAlertGuiModel(tracker.getService()).statusText(),width/2,height/2-86,0xFFFFFF);
        List<PearlThrowRecord> records=tracker.getService().getHistory().snapshot();
        int y=height/2-62;
        for (int i=0;i<records.size() && i<4;i++) {
            PearlThrowRecord r=records.get(i);
            String line=PearlAlertFormatter.time(r.getDetection().getDetectedAtMillis())+"  "+PearlAlertFormatter.alertText(r);
            drawCenteredString(fontRendererObj,line,width/2,y,0xDDDDDD);
            drawCenteredString(fontRendererObj,PearlAlertFormatter.coordinates(r.getEstimate()),width/2,y+12,0x999999);
            y+=28;
        }
        if (records.isEmpty()) drawCenteredString(fontRendererObj,"No recent pearl throws",width/2,height/2-35,0x999999);
        if (!feedback.isEmpty()) drawCenteredString(fontRendererObj,feedback,width/2,height/2+38,0xFFFFFF);
        super.drawScreen(mouseX,mouseY,partialTicks);
    }
    @Override public boolean doesGuiPauseGame(){return false;}
}
