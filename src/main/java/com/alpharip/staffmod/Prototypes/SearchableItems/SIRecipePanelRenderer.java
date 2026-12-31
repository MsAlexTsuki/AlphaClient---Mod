package com.alpharip.staffmod.Prototypes.SearchableItems;

import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.item.ItemStack;

/** Draws read-only recipe and ingredient previews. */
public final class SIRecipePanelRenderer {
    public void draw(Minecraft mc, RenderItem render, FontRenderer font,
                     SIRecipe recipe, int x, int y) {
        if (recipe == null) {
            return;
        }

        ItemStack output = recipe.getOutput();
        if (output != null) {
            render.renderItemAndEffectIntoGUI(output, x + 112, y + 18);
            font.drawString("RESULT", x + 104, y + 4, 0xFFFFC83D);
        }

        List<SIRecipeIngredient> ingredients = recipe.getIngredients();
        for (int i = 0; i < Math.min(9, ingredients.size()); i++) {
            int slotX = x + (i % 3) * 22;
            int slotY = y + 18 + (i / 3) * 22;
            List<ItemStack> alternatives = ingredients.get(i).getAlternatives();
            if (!alternatives.isEmpty()) {
                render.renderItemAndEffectIntoGUI(alternatives.get(0), slotX, slotY);
                if (alternatives.size() > 1) {
                    font.drawString("+" + (alternatives.size() - 1), slotX + 10, slotY + 10, 0xFFAAAAAA);
                }
            } else {
                font.drawString("?", slotX + 5, slotY + 4, 0xFFFF5555);
            }
        }

        font.drawString(recipe.getType().name(), x, y + 88, 0xFFAAAAAA);
        if (ingredients.size() > 9) {
            font.drawString("+" + (ingredients.size() - 9) + " ingredients", x, y + 100, 0xFFAAAAAA);
        }
    }
}
