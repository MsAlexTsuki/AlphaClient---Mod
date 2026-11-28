package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;import net.minecraft.client.Minecraft;import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;import net.minecraft.item.ItemStack;import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
/** Adds recipe availability and icon-backed ingredient rows to inventory item tooltips. */
public final class CraftabilityTooltipHandler {
 private final CraftabilityTooltip module;private final CraftabilityRecipeCatalog recipes;
 private final CraftabilityInventoryScanner scanner;private final CraftabilityCalculator calculator;private final CraftabilityTooltipRenderer renderer;
 public CraftabilityTooltipHandler(CraftabilityTooltip m,CraftabilityRecipeCatalog r,CraftabilityInventoryScanner s,
  CraftabilityCalculator c,CraftabilityTooltipRenderer draw){module=m;recipes=r;scanner=s;calculator=c;renderer=draw;}
 @SubscribeEvent public void onItemTooltip(ItemTooltipEvent event){
  if(event==null||event.getItemStack()==null||!module.isEnabled())return;
  Minecraft mc=Minecraft.getMinecraft();if(mc==null||mc.thePlayer==null||!(mc.currentScreen instanceof GuiContainer))return;
  EntityPlayer player=mc.thePlayer;ItemStack hovered=event.getItemStack();CraftabilitySettings settings=module.getSettings();
  List<CraftabilityRecipe> matches=recipes.findRecipes(hovered,settings.getMaximumRecipes());if(matches.isEmpty())return;
  List<ItemStack> available=scanner.scan(player,settings.isIncludeInventoryAndNearbyStorage());
  List<TooltipIconRow> icons=new ArrayList<TooltipIconRow>();List<String> lines=event.getToolTip();
  lines.add("");lines.add(EnumChatFormatting.GOLD+"Craftability");
  for(int i=0;i<matches.size();i++){
   CraftabilityRecipe recipe=matches.get(i);CraftabilityResult result=calculator.evaluate(recipe,available);
   String status=result.canCraft()?EnumChatFormatting.GREEN+"Craftable":EnumChatFormatting.RED+"Missing ingredients";
   lines.add(EnumChatFormatting.GRAY+recipe.getOutput().getDisplayName()+EnumChatFormatting.DARK_GRAY+"  -  "+status);
   lines.add(EnumChatFormatting.DARK_GRAY+"Ingredients "+EnumChatFormatting.GRAY+result.getSatisfiedCount()+"/"+result.getTotalCount());
   if(settings.isShowMissingIngredients()||result.canCraft())for(CraftabilityIngredientStatus ingredient:result.getIngredients()){
    ItemStack display=ingredient.getDisplayStack();if(display==null)continue;int lineIndex=lines.size();
    String line=EnumChatFormatting.GRAY+"    "+ingredient.getRequiredCount()+"x "+display.getDisplayName();
    line+=ingredient.isSatisfied()?EnumChatFormatting.GREEN+"  Available":EnumChatFormatting.RED+"  Missing";
    lines.add(line);icons.add(new TooltipIconRow(lineIndex,display));
   }
   if(i+1<matches.size())lines.add("");
  }
  renderer.remember(hovered,new TooltipRenderPlan(icons));
 }
}