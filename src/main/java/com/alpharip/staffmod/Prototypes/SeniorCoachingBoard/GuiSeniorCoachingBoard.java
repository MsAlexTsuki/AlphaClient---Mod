package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Mouse;

import java.io.IOException;
import java.util.List;

/** Local board list, search, status filter, details and confirmed deletion. */
public final class GuiSeniorCoachingBoard extends GuiScreen {
    private static final int ROW_HEIGHT = 14;
    private static final int LIST_TOP = 58;
    private final SeniorCoachingBoardModule module;
    private final CoachingRecordFormatter formatter = new CoachingRecordFormatter();
    private final GuiTextField search = null;
    private CoachingRecord.Status filter;
    private String selectedId;
    private String message;
    private int scroll;
    private boolean confirmDelete;
    private GuiTextField searchField;

    public GuiSeniorCoachingBoard(SeniorCoachingBoardModule module) { this.module = module; }

    @Override public void initGui() {
        message = module.load();
        buttonList.clear();
        searchField = new GuiTextField(10, fontRendererObj, width / 2 - 150, 34, 200, 18);
        int x = width / 2 - 150;
        buttonList.add(new GuiButton(0, x + 204, 33, 96, 20, filterLabel()));
        buttonList.add(new GuiButton(1, x, height - 26, 68, 20, "New"));
        buttonList.add(new GuiButton(2, x + 72, height - 26, 68, 20, "Edit"));
        buttonList.add(new GuiButton(3, x + 144, height - 26, 68, 20, "Delete"));
        buttonList.add(new GuiButton(4, x + 216, height - 26, 84, 20, "Close"));
        refresh();
    }

    private String filterLabel() { return filter == null ? "Status: All" : filter.getLabel(); }
    private CoachingRecordQuery query() {
        return new CoachingRecordQuery(filter, searchField == null ? "" : searchField.getText());
    }
    private CoachingRecord selected() {
        for (CoachingRecord record : module.getRecords(query()))
            if (record.getId().equals(selectedId)) return record;
        return null;
    }
    private int visibleRows() { return Math.max(1, (height - 180 - LIST_TOP) / ROW_HEIGHT); }

    private void refresh() {
        buttonList.get(0).displayString = filterLabel();
        buttonList.get(1).enabled = module.isLoaded();
        buttonList.get(2).enabled = selected() != null;
        buttonList.get(3).enabled = selected() != null;
        buttonList.get(3).displayString = confirmDelete ? "Confirm?" : "Delete";
    }

    @Override public void updateScreen() {
        if (!module.isUsable()) { mc.displayGuiScreen(null); return; }
        if (searchField != null) searchField.updateCursorCounter();
    }

    @Override protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id != 3) confirmDelete = false;
        if (button.id == 0) {
            filter = filter == null ? CoachingRecord.Status.OPEN
                    : filter == CoachingRecord.Status.COMPLETED ? null : filter.next();
            selectedId = null; scroll = 0;
        } else if (button.id == 1) {
            mc.displayGuiScreen(new GuiCoachingEditor(this, module, null)); return;
        } else if (button.id == 2 && selected() != null) {
            mc.displayGuiScreen(new GuiCoachingEditor(this, module, selected())); return;
        } else if (button.id == 3 && selected() != null) {
            if (confirmDelete) { message = module.delete(selectedId); selectedId = null; }
            confirmDelete = !confirmDelete;
        } else if (button.id == 4) {
            mc.displayGuiScreen(null); return;
        }
        refresh();
    }

    @Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (searchField != null && searchField.textboxKeyTyped(typedChar, keyCode)) {
            scroll = 0; selectedId = null; confirmDelete = false; refresh(); return;
        }
        super.keyTyped(typedChar, keyCode);
    }

    @Override protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        if (searchField != null) searchField.mouseClicked(mouseX, mouseY, mouseButton);
        int x = width / 2 - 150;
        if (mouseButton != 0 || mouseX < x || mouseX >= x + 300
                || mouseY < LIST_TOP || mouseY >= LIST_TOP + visibleRows() * ROW_HEIGHT) return;
        List<CoachingRecord> records = module.getRecords(query());
        int index = scroll + (mouseY - LIST_TOP) / ROW_HEIGHT;
        if (index >= 0 && index < records.size()) selectedId = records.get(index).getId();
        confirmDelete = false; refresh();
    }

    @Override public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int wheel = Mouse.getEventDWheel();
        if (wheel != 0) {
            int max = Math.max(0, module.getRecords(query()).size() - visibleRows());
            scroll = Math.max(0, Math.min(max, scroll + (wheel < 0 ? 1 : -1)));
        }
    }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        int x = width / 2 - 150;
        drawString(fontRendererObj, "Senior Coaching Board", x, 12, 0xFFFFFF);
        if (searchField != null) searchField.drawTextBox();
        CoachingBoardSnapshot snapshot = module.snapshot(query());
        CoachingRecordSummary summary = snapshot.getSummary();
        drawString(fontRendererObj, "Open " + summary.getOpen() + "  Follow-up "
                + summary.getFollowUp() + "  Completed " + summary.getCompleted()
                + "  Overdue " + summary.getOverdue(), x, 76, 0xBBBBBB);
        List<CoachingRecord> records = snapshot.getRecords();
        for (int i = scroll; i < records.size() && i < scroll + visibleRows(); i++) {
            CoachingRecord record = records.get(i);
            int y = LIST_TOP + (i - scroll) * ROW_HEIGHT;
            drawRect(x, y, x + 300, y + ROW_HEIGHT - 1,
                    record.getId().equals(selectedId) ? 0xA0505080 : 0x80000000);
            String line = fontRendererObj.trimStringToWidth(formatter.listLine(record), 294);
            int color = record.isOverdue(java.time.LocalDate.now()) ? 0xFFFF7070 : 0xFFE0E0E0;
            fontRendererObj.drawString(line, x + 3, y + 3, color);
        }
        if (records.isEmpty() && module.isLoaded())
            drawCenteredString(fontRendererObj, "No coaching records", width / 2, LIST_TOP + 10, 0xAAAAAA);
        CoachingRecord record = selected();
        if (record != null) {
            drawString(fontRendererObj, "Coach: " + record.getCoach(), x, height - 105, 0xCCCCCC);
            drawString(fontRendererObj, "Observation: " + fontRendererObj.trimStringToWidth(record.getObservation(), 220),
                    x, height - 91, 0xCCCCCC);
            drawString(fontRendererObj, "Plan: " + fontRendererObj.trimStringToWidth(record.getActionPlan(), 240),
                    x, height - 77, 0xCCCCCC);
            drawString(fontRendererObj, "Outcome: " + fontRendererObj.trimStringToWidth(record.getOutcome(), 240),
                    x, height - 63, 0xCCCCCC);
        }
        if (message != null) drawCenteredString(fontRendererObj, message, width / 2, height - 43, 0xFFFF7070);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override public boolean doesGuiPauseGame() { return false; }
}
