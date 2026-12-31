package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import org.lwjgl.input.Keyboard;

import java.io.IOException;
import java.util.Arrays;

/** Create/edit form with validation and an unsaved-change confirmation. */
public final class GuiCoachingEditor extends GuiScreen {
    private static final String[] LABELS = {
            "Staff member", "Coach", "Observation", "Action plan", "Follow-up date", "Outcome"
    };
    private static final int[] LIMITS = {
            CoachingRecord.MAX_NAME, CoachingRecord.MAX_NAME, CoachingRecord.MAX_TEXT,
            CoachingRecord.MAX_TEXT, 10, CoachingRecord.MAX_TEXT
    };
    private final GuiScreen parent;
    private final SeniorCoachingBoardModule module;
    private final CoachingRecord original;
    private final String[] values = new String[LABELS.length];
    private final String[] initial;
    private final GuiTextField[] fields = new GuiTextField[LABELS.length];
    private CoachingRecord.Topic topic = CoachingRecord.Topic.MODERATION;
    private CoachingRecord.Status status = CoachingRecord.Status.OPEN;
    private String error;
    private boolean confirmDiscard;

    public GuiCoachingEditor(GuiScreen parent, SeniorCoachingBoardModule module, CoachingRecord original) {
        this.parent = parent; this.module = module; this.original = original;
        Arrays.fill(values, "");
        if (original != null) {
            values[0] = original.getStaffMember(); values[1] = original.getCoach();
            values[2] = original.getObservation(); values[3] = original.getActionPlan();
            values[4] = original.getFollowUpDate(); values[5] = original.getOutcome();
            topic = original.getTopic(); status = original.getStatus();
        }
        initial = values.clone();
    }

    @Override public void initGui() {
        copyValues();
        Keyboard.enableRepeatEvents(true);
        if (original == null && values[1].isEmpty()) {
            values[1] = mc.getSession().getUsername(); initial[1] = values[1];
        }
        int x = width / 2 - 150;
        for (int i = 0; i < fields.length; i++) {
            fields[i] = new GuiTextField(i, fontRendererObj, x + 88, 25 + i * 22, 210, 18);
            fields[i].setMaxStringLength(LIMITS[i]); fields[i].setText(values[i]);
        }
        fields[0].setFocused(true);
        buttonList.clear();
        buttonList.add(new GuiButton(0, x, 160, 148, 20, "Topic: " + topic.getLabel()));
        buttonList.add(new GuiButton(1, x + 152, 160, 148, 20, "Status: " + status.getLabel()));
        buttonList.add(new GuiButton(2, x, 188, 148, 20, "Save"));
        buttonList.add(new GuiButton(3, x + 152, 188, 148, 20, "Cancel"));
    }

    @Override protected void actionPerformed(GuiButton button) throws IOException {
        if (button.id == 0) { topic = topic.next(); button.displayString = "Topic: " + topic.getLabel(); }
        else if (button.id == 1) { status = status.next(); button.displayString = "Status: " + status.getLabel(); }
        else if (button.id == 2) save();
        else if (button.id == 3) cancel();
    }

    private void save() {
        copyValues();
        try {
            CoachingRecordFactory factory = new CoachingRecordFactory();
            long now = System.currentTimeMillis();
            CoachingRecord record = original == null
                    ? factory.create(values[0], values[1], topic, values[2], values[3],
                            values[4], values[5], status, now)
                    : factory.update(original, values[0], values[1], topic, values[2], values[3],
                            values[4], values[5], status, now);
            error = module.save(record);
            if (error == null) mc.displayGuiScreen(parent);
        } catch (IllegalArgumentException ex) { error = ex.getMessage(); }
    }

    private void cancel() {
        copyValues();
        boolean changed = !Arrays.equals(values, initial)
                || original != null && (topic != original.getTopic() || status != original.getStatus());
        if (changed && !confirmDiscard) {
            confirmDiscard = true; error = "Unsaved changes. Cancel again to discard.";
        } else mc.displayGuiScreen(parent);
    }

    private void copyValues() {
        for (int i = 0; i < fields.length; i++) if (fields[i] != null) values[i] = fields[i].getText();
    }

    @Override protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == Keyboard.KEY_ESCAPE) { cancel(); return; }
        if (keyCode == Keyboard.KEY_TAB) {
            int next = 0;
            for (int i = 0; i < fields.length; i++) {
                if (fields[i].isFocused()) next = (i + 1) % fields.length;
                fields[i].setFocused(false);
            }
            fields[next].setFocused(true); return;
        }
        for (GuiTextField field : fields) if (field.textboxKeyTyped(typedChar, keyCode)) confirmDiscard = false;
    }

    @Override protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        super.mouseClicked(mouseX, mouseY, mouseButton);
        for (GuiTextField field : fields) field.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override public void updateScreen() {
        if (!module.isUsable()) { mc.displayGuiScreen(null); return; }
        for (GuiTextField field : fields) field.updateCursorCounter();
    }

    @Override public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, original == null ? "New coaching record" : "Edit coaching record",
                width / 2, 10, 0xFFFFFF);
        for (int i = 0; i < fields.length; i++) {
            drawString(fontRendererObj, LABELS[i], width / 2 - 150, 30 + i * 22, 0xCCCCCC);
            fields[i].drawTextBox();
        }
        if (error != null) drawCenteredString(fontRendererObj, error, width / 2, 218, 0xFFFF7070);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override public void onGuiClosed() { copyValues(); Keyboard.enableRepeatEvents(false); }
    @Override public boolean doesGuiPauseGame() { return false; }
}
