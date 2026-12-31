package com.alpharip.staffmod.Prototypes.SeniorCoachingBoard;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ChatComponentText;
import net.minecraftforge.common.MinecraftForge;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * Standalone prototype controller. It is not registered in AlphaClient Core.
 * The caller must supply the approved access adapter and local file location.
 */
public final class SeniorCoachingBoardModule {
    public static final String ID = "senior_coaching_board";

    private final SeniorCoachingBoard board = new SeniorCoachingBoard();
    private final CoachingAccess access;
    private final CoachingRecordManager manager;
    private CoachingKeyHandler keyHandler;

    public SeniorCoachingBoardModule(File storageFile, CoachingAccess access) {
        this.access = access == null ? CoachingAccess.DENY_ALL : access;
        this.manager = new CoachingRecordManager(new CoachingStorage(storageFile));
    }

    public boolean isUsable() {
        return board.isEnabled() && access.isModuleEnabled() && access.hasPermission();
    }

    public boolean isLoaded() { return manager.isLoaded(); }
    public void setEnabled(boolean enabled) { board.setEnabled(enabled); }

    /** Explicit optional key registration; construction alone has no side effects. */
    public synchronized void registerKeyBinding() {
        if (keyHandler == null) {
            keyHandler = new CoachingKeyHandler(this);
            keyHandler.register();
            MinecraftForge.EVENT_BUS.register(keyHandler);
        }
    }

    public void open() {
        Minecraft mc = Minecraft.getMinecraft();
        if (!isUsable()) {
            if (mc.thePlayer != null) mc.thePlayer.addChatMessage(
                    new ChatComponentText("Senior Coaching Board is disabled or access is denied."));
            return;
        }
        mc.displayGuiScreen(new GuiSeniorCoachingBoard(this));
    }

    /** Returns null on success, otherwise a displayable error. */
    public String load() {
        if (!isUsable()) return "Access denied";
        try { manager.load(); return null; }
        catch (IOException ex) { return "Could not load data. The source file was left untouched."; }
    }

    public List<CoachingRecord> getRecords(CoachingRecordQuery query) {
        return isUsable() && manager.isLoaded()
                ? manager.list(query) : Collections.<CoachingRecord>emptyList();
    }

    public CoachingBoardSnapshot snapshot(CoachingRecordQuery query) {
        if (!isUsable() || !manager.isLoaded())
            return new CoachingBoardSnapshot(Collections.<CoachingRecord>emptyList(),
                    new CoachingRecordSummary(Collections.<CoachingRecord>emptyList(),
                            java.time.LocalDate.now()));
        return manager.snapshot(query);
    }

    public String save(CoachingRecord record) {
        if (!isUsable()) return "Access denied";
        try { manager.put(record); return null; }
        catch (IOException ex) { return "Save failed; memory was not changed"; }
        catch (IllegalArgumentException ex) { return ex.getMessage(); }
    }

    public String delete(String id) {
        if (!isUsable()) return "Access denied";
        try { manager.delete(id); return null; }
        catch (IOException ex) { return "Delete failed; memory was not changed"; }
        catch (IllegalArgumentException ex) { return ex.getMessage(); }
    }
}
