package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.util.*; import net.minecraft.item.ItemStack;
/** Browser state and filtering logic, separate from GuiScreen. */
public final class SIController {
 public enum View{ITEMS,RECIPES,USES}
 private final List<SIItemEntry> catalogue; private final SIItemSearchService search=new SIItemSearchService(); private final SIRecipeViewModel recipeModel; private final SIFavoritesStore favourites; private final List<String> categories;
 private String text="",category="*"; private boolean favouritesOnly; private int page,perPage=54; private SIItemEntry selected; private View view=View.ITEMS;
 public SIController(List<SIItemEntry> all,SIRecipeIndex recipes,SIFavoritesStore fav){catalogue=new ArrayList<SIItemEntry>(all);recipeModel=new SIRecipeViewModel(recipes);favourites=fav;categories=new SIItemCategoryService().getCategories();}
 public void setText(String v){text=v==null?"":v;page=0;} public void setItemsPerPage(int v){perPage=Math.max(18,Math.min(90,v));page=0;}
 public void setCategory(String v){category=v==null?"*":v;page=0;} public void cycleCategory(){int i=categories.indexOf(category);category=categories.get((i+1+categories.size())%categories.size());page=0;}
 public void toggleFavourites(){favouritesOnly=!favouritesOnly;page=0;} public void setPage(int v){page=Math.max(0,Math.min(getPageCount()-1,v));}
 public void nextPage(){setPage(page+1);} public void previousPage(){setPage(page-1);} public void select(SIItemEntry e){selected=e;}
 public void toggleFavourite(){if(selected!=null)favourites.toggle(selected.getId(),selected.getStack());}
 public void setView(View v){view=v==null?View.ITEMS:v;} public void setViewByIndex(int i){if(i>=0&&i<View.values().length)view=View.values()[i];}
 public SIItemEntry getSelected(){return selected;} public View getView(){return view;} public int getPage(){return page;} public String getText(){return text;} public String getCategory(){return category;} public boolean isFavouritesOnly(){return favouritesOnly;} public SIFavoritesStore getFavourites(){return favourites;}
 public List<SIItemEntry> getFiltered(){return search.search(catalogue,new SIItemSearchQuery(text,category,favouritesOnly),favourites);}
 public int getPageCount(){return Math.max(1,(getFiltered().size()+perPage-1)/perPage);}
 public List<SIItemEntry> getPageItems(){List<SIItemEntry>a=getFiltered();int s=Math.min(page*perPage,a.size()),e=Math.min(s+perPage,a.size());return Collections.unmodifiableList(a.subList(s,e));}
 public List<SIRecipe> getRecipes(){return recipeModel.recipes(selected==null?null:selected.getStack());}
 public List<SIRecipe> getUses(){return recipeModel.uses(selected==null?null:selected.getStack());}
}