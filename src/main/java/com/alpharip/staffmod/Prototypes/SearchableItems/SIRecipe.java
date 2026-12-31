package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.item.ItemStack;
/** Normalized read-only recipe model. */
public final class SIRecipe {
 private final ItemStack output; private final List<SIRecipeIngredient> ingredients; private final SIRecipeType type; private final int width,height;
 public SIRecipe(ItemStack out,List<SIRecipeIngredient> in,SIRecipeType type,int w,int h){output=out==null?null:out.copy();ingredients=new ArrayList<SIRecipeIngredient>(in==null?Collections.<SIRecipeIngredient>emptyList():in);this.type=type;width=Math.max(1,w);height=Math.max(1,h);}
 public ItemStack getOutput(){return output==null?null:output.copy();} public List<SIRecipeIngredient> getIngredients(){return Collections.unmodifiableList(ingredients);} public SIRecipeType getType(){return type;} public int getWidth(){return width;} public int getHeight(){return height;}
}