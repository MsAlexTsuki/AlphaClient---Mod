package com.alpharip.staffmod.prototypes.databoundaryviewer;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import java.io.IOException;
import java.util.List;

/** Demonstration GUI. All displayed records are synthetic local examples. */
public final class DataBoundaryViewerGui extends GuiScreen {
    private final DataBoundaryViewer viewer;
    private GuiTextField searchField;
    private int page;
    private static final int PAGE_SIZE = 6;
    private DataBoundaryCategory categoryFilter;
    private DataSyncDirection syncFilter;

    public DataBoundaryViewerGui(DataBoundaryViewer viewer) {
        if (viewer == null) throw new IllegalArgumentException("viewer is required");
        this.viewer = viewer;
    }

    @Override public void initGui() {
        buttonList.clear();
        searchField = new GuiTextField(0, fontRendererObj, width / 2 - 110, 34, 220, 20);
        searchField.setMaxStringLength(64);
        buttonList.add(new GuiButton(1, width / 2 - 154, height - 48, 100, 20, "Category: All"));
        buttonList.add(new GuiButton(2, width / 2 - 50, height - 48, 100, 20, "Sync: All"));
        buttonList.add(new GuiButton(3, width / 2 + 54, height - 48, 100, 20, "Close"));
        buttonList.add(new GuiButton(4, width / 2 - 105, height - 74, 100, 20, "Previous"));
        buttonList.add(new GuiButton(5, width / 2 + 5, height - 74, 100, 20, "Next"));
        refreshFilter();
    }

    @Override protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 1) {
            DataBoundaryCategory[] values = DataBoundaryCategory.values();
            categoryFilter = categoryFilter == null ? values[0]
                    : (categoryFilter == values[values.length - 1] ? null : next(values, categoryFilter));
            refreshFilter();
        } else if (button.id == 2) {
            DataSyncDirection[] values = DataSyncDirection.values();
            syncFilter = syncFilter == null ? values[0]
                    : (syncFilter == values[values.length - 1] ? null : next(values, syncFilter));
            refreshFilter();
        } else if (button.id == 3) {
            mc.displayGuiScreen(null);
        } else if (button.id == 4) {
            page = Math.max(0, page - 1);
        } else if (button.id == 5) {
            int maxPage = Math.max(0, (viewer.getVisibleEntries().size() - 1) / PAGE_SIZE);
            page = Math.min(maxPage, page + 1);
        }
    }

    private <T> T next(T[] values, T current) {
        if (current == null) return values.length == 0 ? null : values[0];
        int index = -1;
        for (int i = 0; i < values.length; i++) if (values[i] == current) index = i;
        return values[(index + 1) % values.length];
    }

    private void refreshFilter() {
        DataBoundaryFilter filter = DataBoundaryFilter.all()
                .withCategory(categoryFilter).withSync(syncFilter);
        viewer.setFilter(filter);
        page = 0;
        for (GuiButton button : buttonList) {
            if (button.id == 1) button.displayString = "Category: " +
                    (categoryFilter == null ? "All" : categoryFilter.getLabel());
            if (button.id == 2) button.displayString = "Sync: " +
                    (syncFilter == null ? "All" : syncFilter.getLabel());
        }
    }

    @Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (searchField != null && searchField.textboxKeyTyped(typedChar, keyCode)) {
            viewer.setSearchText(searchField.getText());
            page = 0;
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        if (searchField != null) searchField.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "DATA BOUNDARY VIEWER", width / 2, 12, 0xFFC83D);
        if (searchField != null) searchField.drawTextBox();

        DataBoundarySummary summary = viewer.getSummary();
        drawCenteredString(fontRendererObj,
                "Records: " + summary.getTotal() + "  |  Illustrative: " +
                        summary.getCount(DataBoundaryEvidence.ILLUSTRATIVE) +
                        "  |  Unverified: " + summary.getCount(DataBoundaryEvidence.UNKNOWN),
                width / 2, 62, 0xFFFFFF);

        List<DataBoundaryEntry> entries = viewer.getVisibleEntries();
        int start = page * PAGE_SIZE;
        int end = Math.min(entries.size(), start + PAGE_SIZE);
        int y = 88;
        for (int i = start; i < end; i++) {
            DataBoundaryEntry entry = entries.get(i);
            String line = entry.getFeatureName() + " | " +
                    entry.getStorageType().getLabel() + " | " +
                    entry.getSyncDirection().getLabel() + " | " +
                    entry.getEvidence().getLabel();
            drawCenteredString(fontRendererObj, line, width / 2, y, 0xDDDDDD);
            y += 18;
        }
        if (entries.isEmpty()) {
            drawCenteredString(fontRendererObj, "No records match the current filters.",
                    width / 2, y, 0xAAAAAA);
        }
        drawCenteredString(fontRendererObj,
                "Page " + (entries.isEmpty() ? 0 : page + 1) + " / " +
                        Math.max(1, (entries.size() + PAGE_SIZE - 1) / PAGE_SIZE),
                width / 2, height - 96, 0xAAAAAA);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override public boolean doesGuiPauseGame() { return false; }
}
