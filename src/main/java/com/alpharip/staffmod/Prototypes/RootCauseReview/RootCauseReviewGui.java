package com.alpharip.staffmod.prototypes.rootcausereview;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.io.IOException;

public final class RootCauseReviewGui extends GuiScreen {
    private final RootCauseReview prototype;
    public RootCauseReviewGui(RootCauseReview prototype){if(prototype==null)throw new IllegalArgumentException("prototype required");this.prototype=prototype;}
    @Override public void initGui(){buttonList.clear();int x=width/2-105,y=height/2;buttonList.add(new GuiButton(0,x,y-35,210,20,"Create demo incident"));buttonList.add(new GuiButton(1,x,y-8,210,20,"Export selected review"));buttonList.add(new GuiButton(2,x,y+19,210,20,"Close"));}
    @Override protected void actionPerformed(GuiButton button)throws IOException{if(button.id==0){prototype.getGuiModel().createDemo(System.currentTimeMillis());}else if(button.id==1){IncidentRecord r=prototype.getGuiModel().getSelected();prototype.getGuiModel().setFeedback(r==null?"Select an incident first":"Review export prepared ("+prototype.getService().exportPostMortem(r.getId()).length()+" characters)");}else if(button.id==2){mc.displayGuiScreen(null);}}
    @Override public void drawScreen(int mouseX,int mouseY,float partialTicks){drawDefaultBackground();IncidentReviewSnapshot s=prototype.getGuiModel().snapshot();drawCenteredString(fontRendererObj,"ROOT CAUSE REVIEW",width/2,height/2-100,0xFFC83D);drawCenteredString(fontRendererObj,"Total: "+s.getTotal()+"  Open: "+s.getOpen()+"  Investigating: "+s.getInvestigating(),width/2,height/2-76,0xFFFFFF);IncidentRecord selected=prototype.getGuiModel().getSelected();drawCenteredString(fontRendererObj,selected==null?"No incident selected":"Selected: "+selected.getTitle(),width/2,height/2+57,0xCCCCCC);drawCenteredString(fontRendererObj,prototype.getGuiModel().getFeedback(),width/2,height/2+76,0xAAAAAA);super.drawScreen(mouseX,mouseY,partialTicks);}
    @Override public boolean doesGuiPauseGame(){return false;}
}
