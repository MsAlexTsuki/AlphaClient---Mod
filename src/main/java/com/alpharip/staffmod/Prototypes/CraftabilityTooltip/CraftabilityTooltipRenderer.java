package com.alpharip.staffmod.craftabilitytooltip;
import java.util.*;import net.minecraft.client.Minecraft;import net.minecraft.client.renderer.*;import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.RenderTooltipEvent;import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
/** Draws small item icons beside the added ingredient rows in the normal tooltip. */
public final class CraftabilityTooltipRenderer {
 private static final int MAX_PLANS=48;
 private final Map<String,TooltipRenderPlan> plans=new LinkedHashMap<String,TooltipRenderPlan>(MAX_PLANS,0.75F,true){
  protected boolean removeEldestEntry(Map.Entry<String,TooltipRenderPlan> e){return size()>MAX_PLANS;}};
 public synchronized void remember(ItemStack hovered,TooltipRenderPlan plan){String key=CraftabilityTooltipKey.of(hovered);if(!key.isEmpty()&&plan!=null)plans.put(key,plan);}
 public synchronized void clear(){plans.clear();}
 @SubscribeEvent public void onTooltipPostText(RenderTooltipEvent.PostText event){
  if(event==null||event.getStack()==null)return;TooltipRenderPlan plan;
  synchronized(this){plan=plans.get(CraftabilityTooltipKey.of(event.getStack()));}
  if(plan==null)return;Minecraft mc=Minecraft.getMinecraft();if(mc==null)return;RenderItem renderer=mc.getRenderItem();if(renderer==null)return;
  for(TooltipIconRow row:plan.getRows()){
   ItemStack stack=row.getStack();if(stack==null)continue;
   GlStateManager.pushMatrix();
   try{
    GlStateManager.translate(event.getX()+4,event.getY()+4+row.getLineIndex()*10,0);
    GlStateManager.scale(0.625F,0.625F,1.0F);RenderHelper.enableGUIStandardItemLighting();
    renderer.renderItemAndEffectIntoGUI(stack,0,0);renderer.renderItemOverlays(event.getFontRenderer(),stack,0,0);
   }finally{RenderHelper.disableStandardItemLighting();GlStateManager.popMatrix();}
  }
 }
}