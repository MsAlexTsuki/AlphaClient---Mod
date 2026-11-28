package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.creativetab.CreativeTabs;
/** Creative-tab categories for the SI browser. */
public final class SIItemCategoryService {
 public List<String> getCategories(){List<String> r=new ArrayList<String>();r.add("*");for(CreativeTabs t:CreativeTabs.creativeTabArray)if(t!=null)r.add(t.getTabLabel());r.add("Other");return Collections.unmodifiableList(r);}
}