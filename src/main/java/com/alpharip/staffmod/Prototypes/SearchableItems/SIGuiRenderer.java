package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.ItemStack;

/** SI's original browser layout and visual rendering. */
public final class SIGuiRenderer {
    private final SIRecipePanelRenderer recipePanel = new SIRecipePanelRenderer();
    private final SIItemGridLayout grid = new SIItemGridLayout();

    public void draw(Minecraft mc, SIController controller, int width, int height,
                     int mouseX, int mouseY) {
        FontRenderer font = mc.fontRendererObj;
        RenderItem renderItem = mc.getRenderItem();
        int left = 18;
        int right = width - 178;
        int top = 76;
        int bottom = height - 38;

        Gui.drawRect(10, 10, width - 10, height - 10, 0xEE15171C);
        Gui.drawRect(10, 10, width - 10, 34, 0xFF20242C);
        font.drawString("SEARCHABLE ITEMS", 20, 18, 0xFFFFC83D);
        font.drawString("SI", width - 38, 18, 0xFFFFFFFF);

        Gui.drawRect(left, top, right, bottom, 0xAA20242B);
        Gui.drawRect(right + 8, top, width - 18, bottom, 0xAA20242B);

        font.drawString("ITEMS", left, 58,
                controller.getView() == SIController.View.ITEMS ? 0xFFFFC83D : 0xFFAAAAAA);
        font.drawString("RECIPES", left + 54, 58,
                controller.getView() == SIController.View.RECIPES ? 0xFFFFC83D : 0xFFAAAAAA);
        font.drawString("USES", left + 120, 58,
                controller.getView() == SIController.View.USES ? 0xFFFFC83D : 0xFFAAAAAA);
        font.drawString("CATEGORY: " + controller.getCategory(), right - 120, 58, 0xFFFFC83D);
        font.drawString(controller.isFavouritesOnly() ? "FAVOURITES: ON" : "FAVOURITES: OFF",
                right - 120, 70, 0xFFCCCCCC);
        font.drawString("@mod  #tooltip  $ore  %tab  | OR search",
                left, 70, 0xFF888888);

        List<SIItemEntry> entries = controller.getPageItems();
        int columns = grid.columns(left, right);
        for (int i = 0; i < entries.size(); i++) {
            int x = grid.itemX(left, i, columns);
            int y = grid.itemY(top, i, columns);
            if (y + 18 > bottom) {
                break;
            }
            SIItemEntry entry = entries.get(i);
            if (entry == controller.getSelected()) {
                Gui.drawRect(x - 2, y - 2, x + 19, y + 19, 0xAA9A772E);
            }
            ItemStack stack = entry.getStack();
            if (stack != null) {
                renderItem.renderItemAndEffectIntoGUI(stack, x, y);
                renderItem.renderItemOverlayIntoGUI(font, stack, x, y, null);
            }
        }

        font.drawString("Page " + (controller.getPage() + 1) + " / "
                + controller.getPageCount() + "   <  >", left, bottom + 10, 0xFFCCCCCC);

        SIItemEntry selected = controller.getSelected();
        if (selected == null) {
            font.drawString("Select an item", right + 18, 82, 0xFFFFFFFF);
            font.drawString("Search the catalogue", right + 18, 98, 0xFFAAAAAA);
            return;
        }

        ItemStack stack = selected.getStack();
        if (stack != null) {
            renderItem.renderItemAndEffectIntoGUI(stack, right + 18, 82);
        }
        font.drawString(selected.getName(), right + 42, 88, 0xFFFFFFFF);
        font.drawString(selected.getId(), right + 18, 108, 0xFFAAAAAA);
        font.drawString("Mod: " + selected.getModName(), right + 18, 120, 0xFFAAAAAA);

        if (controller.getView() == SIController.View.ITEMS) {
            font.drawString("Select RECIPES or USES above.", right + 18, 142, 0xFFCCCCCC);
            return;
        }

        List<SIRecipe> recipes = controller.getView() == SIController.View.RECIPES
                ? controller.getRecipes() : controller.getUses();
        font.drawString(controller.getView() == SIController.View.RECIPES
                ? "RECIPES & SMELTING" : "USED IN RECIPES",
                right + 18, 142, 0xFFFFC83D);

        if (recipes.isEmpty()) {
            font.drawString("No supported recipe data found.", right + 18, 160, 0xFFAAAAAA);
        } else {
            for (int i = 0; i < Math.min(2, recipes.size()); i++) {
                recipePanel.draw(mc, renderItem, font, recipes.get(i), right + 18, 164 + i * 112);
            }
        }
        if (recipes.size() > 2) {
            font.drawString("+" + (recipes.size() - 2) + " additional results",
                    right + 18, bottom - 14, 0xFFAAAAAA);
        }
    }
}
