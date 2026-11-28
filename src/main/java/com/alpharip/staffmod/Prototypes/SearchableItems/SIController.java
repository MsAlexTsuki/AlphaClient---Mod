package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Browser state and filtering logic, separate from GuiScreen. */
public final class SIController {
    public enum View { ITEMS, RECIPES, USES }

    private final List<SIItemEntry> catalogue;
    private final SIItemSearchService search = new SIItemSearchService();
    private final SIRecipeViewModel recipeModel;
    private final SIFavoritesStore favourites;
    private final List<String> categories;

    private String text = "";
    private String category = "*";
    private boolean favouritesOnly;
    private int page;
    private int perPage = 54;
    private SIItemEntry selected;
    private View view = View.ITEMS;

    public SIController(List<SIItemEntry> all, SIRecipeIndex recipes, SIFavoritesStore favourites) {
        catalogue = new ArrayList<SIItemEntry>(all);
        recipeModel = new SIRecipeViewModel(recipes);
        this.favourites = favourites;
        categories = new SIItemCategoryService().getCategories();
    }

    public void setText(String value) {
        text = value == null ? "" : value;
        page = 0;
        validateSelection();
    }

    public void setItemsPerPage(int value) {
        perPage = Math.max(18, Math.min(90, value));
        page = 0;
    }

    public void setCategory(String value) {
        category = value == null ? "*" : value;
        page = 0;
        validateSelection();
    }

    public void cycleCategory() {
        int index = categories.indexOf(category);
        category = categories.get((index + 1 + categories.size()) % categories.size());
        page = 0;
        validateSelection();
    }

    public void toggleFavourites() {
        favouritesOnly = !favouritesOnly;
        page = 0;
        validateSelection();
    }

    public void setPage(int value) {
        page = Math.max(0, Math.min(getPageCount() - 1, value));
    }

    public void nextPage() { setPage(page + 1); }
    public void previousPage() { setPage(page - 1); }
    public void select(SIItemEntry entry) { selected = entry; }

    public void toggleFavourite() {
        if (selected != null && favourites != null) {
            favourites.toggle(selected.getId(), selected.getStack());
            search.clearCache();
            validateSelection();
        }
    }

    public void setView(View value) {
        view = value == null ? View.ITEMS : value;
    }

    public void setViewByIndex(int index) {
        if (index >= 0 && index < View.values().length) {
            view = View.values()[index];
        }
    }

    private void validateSelection() {
        if (selected != null && !getFiltered().contains(selected)) {
            selected = null;
        }
    }

    public SIItemEntry getSelected() { return selected; }
    public View getView() { return view; }
    public int getPage() { return page; }
    public String getText() { return text; }
    public String getCategory() { return category; }
    public boolean isFavouritesOnly() { return favouritesOnly; }
    public SIFavoritesStore getFavourites() { return favourites; }

    public List<SIItemEntry> getFiltered() {
        return search.search(catalogue,
                new SIItemSearchQuery(text, category, favouritesOnly), favourites);
    }

    public int getPageCount() {
        return Math.max(1, (getFiltered().size() + perPage - 1) / perPage);
    }

    public List<SIItemEntry> getPageItems() {
        List<SIItemEntry> all = getFiltered();
        int start = Math.min(page * perPage, all.size());
        int end = Math.min(start + perPage, all.size());
        return Collections.unmodifiableList(all.subList(start, end));
    }

    public List<SIRecipe> getRecipes() {
        return recipeModel.recipes(selected == null ? null : selected.getStack());
    }

    public List<SIRecipe> getUses() {
        return recipeModel.uses(selected == null ? null : selected.getStack());
    }
}
