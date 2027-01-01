package com.alpharip.staffmod.staffops.ideas;
import com.alpharip.staffmod.chatemojishortcodes.ChatEmojiShortcodeController;
import com.alpharip.staffmod.chatemojishortcodes.ChatEmojiShortcodeService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Compatibility facade preserving the original manual record API. */
public final class ChatEmojiShortcodes {
    private boolean enabled;
    private final List<String> records = new ArrayList<String>();
    private final ChatEmojiShortcodeService service = new ChatEmojiShortcodeService();
    private final ChatEmojiShortcodeController controller = new ChatEmojiShortcodeController(service);
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; service.setEnabled(enabled); }
    /** Ignores null/blank values and retains every accepted string exactly. */
    public void addRecord(String record) {
        if (record != null && !record.trim().isEmpty()) records.add(record);
    }
    /** Returns the original live, unmodifiable view. */
    public List<String> getRecords() { return Collections.unmodifiableList(records); }
    public void clearRecords() { records.clear(); }
    public ChatEmojiShortcodeService getService() { return service; }
    public ChatEmojiShortcodeController getController() { return controller; }
    /** Explicitly parses supplied text; it never inserts or sends chat. */
    public EmojiShortcodeParseResult parse(String text) { return service.parse(text); }
}