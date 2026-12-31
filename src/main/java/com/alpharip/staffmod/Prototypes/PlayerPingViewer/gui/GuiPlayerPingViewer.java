package com.alpharip.staffmod.Prototypes.PlayerPingViewer.gui;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.format.PingFormatter;
import com.alpharip.staffmod.Prototypes.PlayerPingViewer.logic.PingViewController;
import net.minecraft.client.gui.*;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import java.io.IOException;
public class GuiPlayerPingViewer extends GuiScreen {
    private static final int LIST_TOP=58;
    private final PingViewController controller;private final PingScrollState scroll=new PingScrollState();
    private final PingListRenderer renderer=new PingListRenderer();private GuiTextField search;
    public GuiPlayerPingViewer(PingViewController controller){this.controller=controller;}
    public void initGui(){
        Keyboard.enableRepeatEvents(true);int x=width/2-150;
        search=new GuiTextField(0,fontRendererObj,x,24,170,18);search.setMaxStringLength(32);
        search.setText(controller.getQuery());search.setFocused(true);buttonList.clear();
        buttonList.add(new GuiButton(0,x+176,23,124,20,controller.getSortMode().getLabel()));
        buttonList.add(new GuiButton(1,width/2-50,height-26,100,20,"Close"));controller.refresh();
    }
    private int rows(){return Math.max(1,(height-32-LIST_TOP)/PingListRenderer.ROW_HEIGHT);}
    public void updateScreen(){search.updateCursorCounter();controller.tick();scroll.clamp(controller.getVisiblePlayers().size(),rows());}
    protected void actionPerformed(GuiButton b)throws IOException{
        if(b.id==0){controller.cycleSort();b.displayString=controller.getSortMode().getLabel();scroll.reset();}
        else if(b.id==1)mc.displayGuiScreen(null);
    }
    protected void keyTyped(char c,int key)throws IOException{
        if(key!=Keyboard.KEY_ESCAPE&&search.textboxKeyTyped(c,key)){controller.setQuery(search.getText());scroll.reset();return;}
        super.keyTyped(c,key);
    }
    protected void mouseClicked(int x,int y,int button)throws IOException{super.mouseClicked(x,y,button);search.mouseClicked(x,y,button);}
    public void handleMouseInput()throws IOException{
        super.handleMouseInput();int wheel=Mouse.getEventDWheel();
        if(wheel!=0)scroll.scroll(wheel<0?1:-1,controller.getVisiblePlayers().size(),rows());
    }
    public void drawScreen(int mouseX,int mouseY,float partialTicks){
        drawDefaultBackground();drawCenteredString(fontRendererObj,"Player Ping Viewer",width/2,8,0xFFFFFF);
        search.drawTextBox();drawCenteredString(fontRendererObj,PingFormatter.summary(controller.getStatistics()),width/2,46,0xAAAAAA);
        if(controller.getVisiblePlayers().isEmpty()){
            String empty=controller.hasFailed()?"Could not read player data":!controller.isConnected()?"Not connected":"No matching players";
            drawCenteredString(fontRendererObj,empty,width/2,LIST_TOP+6,0xAAAAAA);
        }else renderer.draw(fontRendererObj,controller.getVisiblePlayers(),scroll.getOffset(),rows(),width/2-150,LIST_TOP,300);
        super.drawScreen(mouseX,mouseY,partialTicks);
    }
    public void onGuiClosed(){Keyboard.enableRepeatEvents(false);}
    public boolean doesGuiPauseGame(){return false;}
}
