package com.alpharip.staffmod.staffops.ideas;

/** Compatibility facade and entry point for the chat/sign formatting reference prototype. */
public final class ChatAndSignFormattingCheatSheet {
    public boolean enabled = true;
    public String searchQuery = "";

    private final FormattingCheatSheetService service;
    private final ChatFormattingContext chatContext;
    private final SignFormattingContext signContext;

    public ChatAndSignFormattingCheatSheet() {
        this.service = new FormattingCheatSheetService(CheatSheetSettings.defaults());
        this.chatContext = new ChatFormattingContext();
        this.signContext = new SignFormattingContext();
    }

    public FormattingCheatSheetService getService() { return service; }
    public ChatFormattingContext getChatContext() { return chatContext; }
    public SignFormattingContext getSignContext() { return signContext; }

    public CheatSheetSnapshot getSnapshot(String previewText) {
        CheatSheetSettings current = service.getSettings();
        if (current.isEnabled() != enabled) {
            service.updateSettings(new CheatSheetSettings(enabled,
                    current.isAllowAmpersandPrefix(), current.isShowExamples(),
                    current.getMaximumInputLength()));
        }
        return service.snapshot(searchQuery, null, previewText);
    }
}
