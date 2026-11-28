package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.item.*; import net.minecraft.item.crafting.*; import net.minecraft.util.ResourceLocation;
/** Indexes supported recipes by output and supports reverse ingredient lookups. */
public final class SIRecipeIndex {
 private final SIRecipeExtractor extractor=new SIRecipeExtractor(); private final Map<String,List<SIRecipe>> outputs=new HashMap<String,List<SIRecipe>>(); private final List<SIRecipe> all=new ArrayList<SIRecipe>();
 public void rebuild(){outputs.clear();all.clear();for(Object o:CraftingManager.getInstance().getRecipeList()){if(!(o instanceof IRecipe))continue;SIRecipe r=extractor.extract((IRecipe)o);if(r==null||r.getOutput()==null)continue;all.add(r);String k=key(r.getOutput());List<SIRecipe> l=outputs.get(k);if(l==null){l=new ArrayList<SIRecipe>();outputs.put(k,l);}l.add(r);}}
 public List<SIRecipe> getRecipesForOutput(ItemStack s){List<SIRecipe> l=outputs.get(key(s));return l==null?Collections.<SIRecipe>emptyList():Collections.unmodifiableList(l);}
 public List<SIRecipe> getRecipesUsing(ItemStack s){List<SIRecipe> r=new ArrayList<SIRecipe>();if(s==null)return r;for(SIRecipe x:all)for(SIRecipeIngredient i:x.getIngredients())if(i.matches(s)){r.add(x);break;}return Collections.unmodifiableList(r);}
 private String key(ItemStack s){if(s==null||s.getItem()==null)return "";Object raw=Item.itemRegistry.getNameForObject(s.getItem());return (raw==null?"":raw.toString())+"#"+s.getItemDamage();}
}