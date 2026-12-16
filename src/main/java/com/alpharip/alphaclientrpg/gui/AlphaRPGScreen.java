package com.alpharip.alphaclientrpg.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

import com.alpharip.alphaclientrpg.story.AlphaRPGPrologueScreen;

import java.io.IOException;

import com.alpharip.alphaclientrpg.progression.AlphaRPGProgression;
import com.alpharip.alphaclientrpg.progression.AlphaRPGClassSelection;
import com.alpharip.alphaclientrpg.inventory.AlphaRPGInventory;
import com.alpharip.alphaclientrpg.inventory.AlphaRPGItemStack;
import org.lwjgl.input.Mouse;

/**
 * First in-game interface for AlphaClient RPG.
 * The screen is deliberately self-contained and does not copy Pixel Garden code.
 */
public final class AlphaRPGScreen extends GuiScreen {
    private static final int SIDEBAR_WIDTH = 116;
    private static final int HEADER_HEIGHT = 48;
    private static final int CLOSE_BUTTON = 90;
    private static final int START_STORY_BUTTON = 91;
    private static final int CLASS_BUTTON_BASE = 100;

    private static final int COLOR_BACKGROUND = 0xFF080D14;
    private static final int COLOR_PANEL = 0xF0141D29;
    private static final int COLOR_PANEL_LIGHT = 0xFF1B2736;
    private static final int COLOR_GOLD = 0xFFFFC83D;
    private static final int COLOR_TEXT = 0xFFF1F4F8;
    private static final int COLOR_MUTED = 0xFF9AA9BA;

    private Page selectedPage = Page.WORLD;
    private PlayerClass selectedClass;
    private final AlphaRPGProgression progression = AlphaRPGProgression.load();
    private final AlphaRPGInventory inventory = AlphaRPGInventory.load();
    private int inventoryScrollRow;

    private enum PlayerClass {
        WARRIOR("Warrior"),
        MAGE("Mage"),
        ARCHER("Archer"),
        SAINT("Saint"),
        DETECTIVE("Detective"),
        DEMON("Demon");

        private final String label;

        PlayerClass(String label) {
            this.label = label;
        }

        private static PlayerClass fromLabel(String label) {
            for (PlayerClass value : values()) if (value.label.equals(label)) return value;
            return null;
        }
    }

    private enum Page {
        WORLD("WORLD"),
        CHARACTER("CHARACTER"),
        INVENTORY("INVENTORY"),
        JOURNAL("JOURNAL"),
        NPCS("NPCs"),
        SHOP("SHOP"),
        MAP("MAP"),
        SETTINGS("SETTINGS");

        private final String label;

        Page(String label) {
            this.label = label;
        }
    }

    @Override
    public void initGui() {
        buttonList.clear();
        selectedClass = PlayerClass.fromLabel(AlphaRPGClassSelection.load());

        int navY = HEADER_HEIGHT + 22;
        int navWidth = SIDEBAR_WIDTH - 22;
        for (Page page : Page.values()) {
            buttonList.add(new RPGButton(page.ordinal(), 11, navY,
                    navWidth, 25, page.label));
            navY += 31;
        }

        buttonList.add(new RPGButton(CLOSE_BUTTON, width - 91, 13,
                76, 22, "CLOSE"));

        if (selectedPage == Page.WORLD) {
            buttonList.add(new RPGButton(START_STORY_BUTTON, SIDEBAR_WIDTH + 34,
                    height - 53, 124, 24, "START STORY"));
        } else if (selectedPage == Page.CHARACTER) {
            int contentX = SIDEBAR_WIDTH + 34;
            int contentY = HEADER_HEIGHT + 18 + 132;
            int contentWidth = Math.max(120, width - contentX - 34);
            int buttonWidth = (contentWidth - 12) / 2;
            PlayerClass[] classes = PlayerClass.values();
            for (int i = 0; i < classes.length; i++) {
                int column = i % 2;
                int row = i / 2;
                buttonList.add(new RPGButton(CLASS_BUTTON_BASE + i,
                        contentX + column * (buttonWidth + 12),
                        contentY + row * 35, buttonWidth, 27, classes[i].label));
            }
        }
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        if (button == null) return;

        if (button.id == START_STORY_BUTTON) {
            mc.displayGuiScreen(new AlphaRPGPrologueScreen(this));
            return;
        }

        if (button.id >= CLASS_BUTTON_BASE
                && button.id < CLASS_BUTTON_BASE + PlayerClass.values().length) {
            PlayerClass chosen = PlayerClass.values()[button.id - CLASS_BUTTON_BASE];
            if (AlphaRPGClassSelection.save(chosen.label)) selectedClass = chosen;
            return;
        }

        if (button.id == CLOSE_BUTTON) {
            mc.displayGuiScreen(null);
            return;
        }

        if (button.id >= 0 && button.id < Page.values().length) {
            selectedPage = Page.values()[button.id];
            initGui();
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawGradientRect(0, 0, width, height, 0xFF0A111B, COLOR_BACKGROUND);
        drawHeader();
        drawSidebar();

        int contentX = SIDEBAR_WIDTH + 18;
        int contentY = HEADER_HEIGHT + 18;
        int contentWidth = Math.max(120, width - contentX - 18);
        int contentHeight = Math.max(100, height - contentY - 22);

        drawRect(contentX, contentY, contentX + contentWidth,
                contentY + contentHeight, COLOR_PANEL);
        drawRect(contentX, contentY, contentX + contentWidth,
                contentY + 2, COLOR_GOLD);

        if (selectedPage == Page.WORLD) {
            drawWorldPage(contentX, contentY, contentWidth, contentHeight);
        } else if (selectedPage == Page.CHARACTER) {
            drawCharacterPage(contentX, contentY, contentWidth, contentHeight);
        } else if (selectedPage == Page.INVENTORY) {
            drawInventoryPage(contentX, contentY, contentWidth, contentHeight);
        } else {
            drawPlaceholderPage(contentX, contentY, contentWidth, contentHeight);
        }

        drawFooter();
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    private void drawHeader() {
        drawRect(0, 0, width, HEADER_HEIGHT, 0xF0101722);
        drawRect(0, HEADER_HEIGHT - 2, width, HEADER_HEIGHT, COLOR_GOLD);
        drawString(fontRendererObj, "ALPHA", 18, 12, COLOR_TEXT);
        drawString(fontRendererObj, "CLIENT", 58, 12, COLOR_GOLD);
        drawString(fontRendererObj, "RPG", 111, 12, COLOR_TEXT);
        drawString(fontRendererObj, "A SEPARATE IN-GAME ADVENTURE",
                18, 29, COLOR_MUTED);
        drawString(fontRendererObj, "INTERFACE PROTOTYPE",
                width - 245, 18, COLOR_GOLD);
    }

    private void drawSidebar() {
        drawRect(0, HEADER_HEIGHT, SIDEBAR_WIDTH, height, 0xF00D141E);
        drawRect(SIDEBAR_WIDTH - 1, HEADER_HEIGHT, SIDEBAR_WIDTH, height,
                0xFF293648);
        drawString(fontRendererObj, "GAME MENU", 13, HEADER_HEIGHT + 9, COLOR_MUTED);
    }

    private void drawWorldPage(int x, int y, int w, int h) {
        drawString(fontRendererObj, "WORLD", x + 16, y + 13, COLOR_GOLD);
        drawString(fontRendererObj, "Your adventure starts here.",
                x + 16, y + 27, COLOR_MUTED);

        int sceneX = x + 16;
        int sceneY = y + 48;
        int sceneW = Math.max(80, w - 32);
        int sceneH = Math.max(55, h - 105);
        drawPixelLandscape(sceneX, sceneY, sceneW, sceneH);

        int infoY = sceneY + sceneH + 12;
        drawString(fontRendererObj, "WORLD SYSTEM",
                x + 16, infoY, COLOR_TEXT);

    }

    private void drawPixelLandscape(int x, int y, int w, int h) {
        drawRect(x, y, x + w, y + h, 0xFF17283A);

        int horizon = y + (h * 2 / 3);
        drawRect(x, y, x + w, horizon, 0xFF263F5A);
        drawRect(x, horizon, x + w, y + h, 0xFF243C31);

        // Distant block-shaped ridges.
        drawRect(x, horizon - 38, x + w / 5, horizon, 0xFF304B5B);
        drawRect(x + w / 8, horizon - 57, x + w / 3, horizon, 0xFF304B5B);
        drawRect(x + w / 3, horizon - 31, x + (w * 3 / 5), horizon, 0xFF355364);
        drawRect(x + (w * 3 / 5), horizon - 49, x + w, horizon, 0xFF304B5B);

        // Foreground terrain and a simple stone path.
        drawRect(x, horizon + 9, x + w, y + h, 0xFF294936);
        drawRect(x + w / 2 - 24, horizon + 9, x + w / 2 + 23, y + h, 0xFF59604B);
        drawRect(x + w / 2 - 17, horizon + 18, x + w / 2 + 16, y + h, 0xFF77735A);

        // Pixel trees along the edge of the scene.
        drawPixelTree(x + 24, horizon - 4, 1);
        drawPixelTree(x + w - 52, horizon - 4, 1);
        drawPixelTree(x + w - 104, horizon + 5, 0);

        // A time-rift motif establishes the game's visual identity without
        // defining story events or gameplay rules.
        int portalX = x + w / 2;
        int portalY = horizon - 36;
        drawRect(portalX - 19, portalY - 24, portalX + 19, portalY + 28, 0xFF6C4A9A);
        drawRect(portalX - 13, portalY - 18, portalX + 13, portalY + 22, 0xFFB18AE8);
        drawRect(portalX - 7, portalY - 12, portalX + 7, portalY + 16, 0xFF263F5A);
        drawRect(portalX - 25, portalY - 28, portalX - 19, portalY + 31, COLOR_GOLD);
        drawRect(portalX + 19, portalY - 28, portalX + 25, portalY + 31, COLOR_GOLD);

        drawString(fontRendererObj, "WORLD PREVIEW",
                x + 10, y + 9, COLOR_TEXT);
    }

    private void drawPixelTree(int x, int y, int scale) {
        int unit = scale == 1 ? 8 : 6;
        drawRect(x + unit, y - unit * 4, x + unit * 2, y + unit, 0xFF60452F);
        drawRect(x, y - unit * 4, x + unit * 3, y - unit, 0xFF315D3E);
        drawRect(x - unit, y - unit * 3, x + unit * 4, y, 0xFF3C7548);
        drawRect(x + unit, y - unit * 5, x + unit * 2, y - unit * 2, 0xFF477F4F);
    }

    private void drawCharacterPage(int x, int y, int w, int h) {
        drawString(fontRendererObj, "CHARACTER", x + 16, y + 16, COLOR_GOLD);
        drawString(fontRendererObj, "Choose your class", x + 16, y + 43, COLOR_TEXT);
        drawString(fontRendererObj,
                "Your class will have a major influence on how your story unfolds.",
                x + 16, y + 59, COLOR_MUTED);
        drawString(fontRendererObj, "LEVEL  " + progression.getLevel(),
                x + 16, y + 82, COLOR_TEXT);
        drawString(fontRendererObj, "XP  " + progression.getExperience() + " / "
                + progression.getXpForNextLevel(), x + 16, y + 96, COLOR_MUTED);
        drawString(fontRendererObj, "AVAILABLE STAT POINTS  "
                + progression.getAvailableStatPoints(), x + 16, y + 110, COLOR_GOLD);

        String selection = selectedClass == null
                ? "No class selected"
                : "Selected class: " + selectedClass.label;
        drawString(fontRendererObj, selection, x + 16, y + h - 29,
                selectedClass == null ? COLOR_MUTED : COLOR_GOLD);
    }


    private void drawInventoryPage(int x, int y, int w, int h) {
        drawString(fontRendererObj, "INVENTORY", x + 16, y + 13, COLOR_GOLD);
        drawString(fontRendererObj, "SLOTS  " + inventory.getUsedSlots() + " / "
                + inventory.getCapacity(), x + 16, y + 29, COLOR_TEXT);

        int columns = 3;
        int gap = 8;
        int slotWidth = Math.max(48, (w - 32 - gap * (columns - 1)) / columns);
        int slotHeight = 42;
        int rowGap = 8;
        int gridY = y + 49;
        int visibleRows = Math.max(1, (y + h - gridY - 12) / (slotHeight + rowGap));
        int totalRows = (inventory.getCapacity() + columns - 1) / columns;
        int maxScrollRow = Math.max(0, totalRows - visibleRows);
        inventoryScrollRow = Math.max(0, Math.min(inventoryScrollRow, maxScrollRow));

        java.util.List<AlphaRPGItemStack> slots = inventory.getSlots();
        int firstSlot = inventoryScrollRow * columns;
        int lastSlot = Math.min(slots.size(), firstSlot + visibleRows * columns);

        for (int slotIndex = firstSlot; slotIndex < lastSlot; slotIndex++) {
            int relativeIndex = slotIndex - firstSlot;
            int column = relativeIndex % columns;
            int row = relativeIndex / columns;
            int slotX = x + 16 + column * (slotWidth + gap);
            int slotY = gridY + row * (slotHeight + rowGap);
            drawRect(slotX, slotY, slotX + slotWidth, slotY + slotHeight,
                    COLOR_PANEL_LIGHT);
            drawRect(slotX, slotY, slotX + 2, slotY + slotHeight, 0xFF52647A);
            drawString(fontRendererObj, "#" + (slotIndex + 1),
                    slotX + 7, slotY + 5, COLOR_MUTED);

            AlphaRPGItemStack stack = slots.get(slotIndex);
            if (stack == null) {
                drawString(fontRendererObj, "Empty",
                        slotX + 7, slotY + 22, COLOR_MUTED);
            } else {
                String itemName = fontRendererObj.trimStringToWidth(
                        stack.getDisplayName(), slotWidth - 14);
                drawString(fontRendererObj, itemName,
                        slotX + 7, slotY + 20, COLOR_TEXT);
                drawString(fontRendererObj, "x" + stack.getAmount(),
                        slotX + slotWidth - 7
                                - fontRendererObj.getStringWidth("x" + stack.getAmount()),
                        slotY + 5, COLOR_GOLD);
            }
        }

        if (totalRows > visibleRows) {
            drawString(fontRendererObj, "Scroll to view more slots",
                    x + 16, y + h - 13, COLOR_MUTED);
        } else if (inventory.getUsedSlots() == 0) {
            drawString(fontRendererObj, "Your inventory is empty.",
                    x + 16, y + h - 13, COLOR_MUTED);
        }
    }

    @Override
    protected void handleMouseInput() throws IOException {
        super.handleMouseInput();
        if (selectedPage != Page.INVENTORY) return;
        int wheel = Mouse.getEventDWheel();
        if (wheel == 0) return;

        int contentY = HEADER_HEIGHT + 18;
        int contentHeight = Math.max(100, height - contentY - 22);
        int gridY = contentY + 49;
        int visibleRows = Math.max(1, (contentY + contentHeight - gridY - 12) / 50);
        int totalRows = (inventory.getCapacity() + 2) / 3;
        int maxScrollRow = Math.max(0, totalRows - visibleRows);
        inventoryScrollRow = Math.max(0, Math.min(maxScrollRow,
                inventoryScrollRow + (wheel < 0 ? 1 : -1)));
    }

    private void drawPlaceholderPage(int x, int y, int w, int h) {
        drawString(fontRendererObj, selectedPage.label, x + 16, y + 16, COLOR_GOLD);

        int cardX = x + 16;
        int cardY = y + 43;
        int cardW = Math.max(80, w - 32);
        int cardH = Math.max(55, h - 60);
        drawRect(cardX, cardY, cardX + cardW, cardY + cardH, COLOR_PANEL_LIGHT);
        drawRect(cardX, cardY, cardX + 3, cardY + cardH, COLOR_GOLD);

        String heading = selectedPage == Page.NPCS ? "NPC SYSTEM"
                : selectedPage == Page.SHOP ? "SHOP SYSTEM"
                : selectedPage == Page.INVENTORY ? "INVENTORY SYSTEM"
                : selectedPage == Page.CHARACTER ? "CHARACTER SYSTEM"
                : selectedPage == Page.JOURNAL ? "JOURNAL SYSTEM"
                : selectedPage == Page.MAP ? "WORLD MAP SYSTEM"
                : "GAME SETTINGS";

        drawString(fontRendererObj, heading, cardX + 16, cardY + 18, COLOR_TEXT);
        drawString(fontRendererObj, "This section is reserved for its own RPG system.",
                cardX + 16, cardY + 38, COLOR_MUTED);
        drawString(fontRendererObj, "Gameplay and data for this section have not been implemented yet.",
                cardX + 16, cardY + 52, COLOR_MUTED);
    }

    private void drawFooter() {
        drawRect(SIDEBAR_WIDTH, height - 18, width, height, 0xE00D141E);
        drawString(fontRendererObj, "ALPHACLIENT RPG",
                SIDEBAR_WIDTH + 12, height - 13, COLOR_MUTED);
        drawString(fontRendererObj, "MINECRAFT 1.8.9",
                width - 112, height - 13, COLOR_MUTED);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    private final class RPGButton extends GuiButton {
        RPGButton(int id, int x, int y, int width, int height, String label) {
            super(id, x, y, width, height, label);
        }

        @Override
        public void drawButton(Minecraft minecraft, int mouseX, int mouseY) {
            if (!visible) return;
            hovered = mouseX >= xPosition && mouseY >= yPosition
                    && mouseX < xPosition + width && mouseY < yPosition + height;

            int background = hovered ? 0xFF26364A : 0xFF172231;
            if (id == selectedPage.ordinal()) background = 0xFF34445A;
            if (id == CLOSE_BUTTON) background = hovered ? 0xFF5B3434 : 0xFF38272B;
            if (id >= CLASS_BUTTON_BASE && id < CLASS_BUTTON_BASE + PlayerClass.values().length
                    && selectedClass != null
                    && PlayerClass.values()[id - CLASS_BUTTON_BASE] == selectedClass) {
                background = hovered ? 0xFF66512A : 0xFF493B25;
            }

            AlphaRPGScreen.this.drawRect(xPosition, yPosition, xPosition + width, yPosition + height, background);
            int accent = id == CLOSE_BUTTON ? 0xFFB65A5A
                    : id >= CLASS_BUTTON_BASE && id < CLASS_BUTTON_BASE + PlayerClass.values().length
                    && selectedClass != null
                    && PlayerClass.values()[id - CLASS_BUTTON_BASE] == selectedClass
                    ? COLOR_GOLD : id == selectedPage.ordinal() ? COLOR_GOLD : 0xFF35465A;
            AlphaRPGScreen.this.drawRect(xPosition, yPosition, xPosition + 2,
                    yPosition + height, accent);
            AlphaRPGScreen.this.drawCenteredString(fontRendererObj, displayString,
                    xPosition + width / 2, yPosition + (height - 8) / 2,
                    (id == selectedPage.ordinal()
                            || (id >= CLASS_BUTTON_BASE
                            && id < CLASS_BUTTON_BASE + PlayerClass.values().length
                            && selectedClass != null
                            && PlayerClass.values()[id - CLASS_BUTTON_BASE] == selectedClass))
                            ? COLOR_GOLD : COLOR_TEXT);
        }
    }
}
