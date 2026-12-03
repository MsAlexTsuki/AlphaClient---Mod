package com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.gui;

import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.AlphaCoins;
import com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.Wallet;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import java.io.IOException;

/** Read-only in-game wallet preview. Opening it requires an explicit caller; no keybind/menu is registered. */
public final class AlphaCoinsGui extends GuiScreen {
    private final AlphaCoins alphaCoins; private final String accountId; private GuiButton close;
    public AlphaCoinsGui(AlphaCoins alphaCoins,String accountId){if(alphaCoins==null||accountId==null)throw new IllegalArgumentException();this.alphaCoins=alphaCoins;this.accountId=accountId;}
    @Override public void initGui(){buttonList.clear();close=new GuiButton(0,width/2-50,height-34,100,20,"Close");buttonList.add(close);}
    @Override public void drawScreen(int mouseX,int mouseY,float partialTicks){
        drawDefaultBackground();Wallet wallet=alphaCoins.wallets().getOrCreate(accountId);
        drawCenteredString(fontRendererObj,"ALPHACOINS",width/2,36,0xFFC83D);
        drawCenteredString(fontRendererObj,"Account: "+accountId,width/2,70,0xFFFFFF);
        drawCenteredString(fontRendererObj,"Balance: "+wallet.balance()+" AC",width/2,94,0xFFFFFF);
        drawCenteredString(fontRendererObj,"Reserved: "+wallet.reserved()+" AC",width/2,112,0xAAAAAA);
        drawCenteredString(fontRendererObj,"Available: "+wallet.available()+" AC",width/2,130,0xFFFFFF);
        drawCenteredString(fontRendererObj,"Recent activity",width/2,164,0xFFC83D);
        int y=184;java.util.List<com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.WalletTransaction> entries=wallet.journal();
        for(int i=entries.size()-1;i>=0&&y<height-52&&i>=entries.size()-8;i--){com.alpharip.staffmod.Prototypes.AlphaCoinsSystem.core.WalletTransaction tx=entries.get(i);drawCenteredString(fontRendererObj,tx.kind()+"  "+tx.amount()+" AC  "+tx.description(),width/2,y,0xDDDDDD);y+=14;}
        super.drawScreen(mouseX,mouseY,partialTicks);
    }
    @Override protected void actionPerformed(GuiButton button)throws IOException{if(button.id==0)Minecraft.getMinecraft().displayGuiScreen(null);}
    @Override public boolean doesGuiPauseGame(){return false;}
}
