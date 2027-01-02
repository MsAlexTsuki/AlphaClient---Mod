package com.alpharip.staffmod.chatmanager;

import java.util.List;

/** UI-neutral facade intended for a future settings screen, command or adapter. */
public final class ChatManagerController {
    private final ChatManagerService service;
    private final ChatManagerEventSearchService search = new ChatManagerEventSearchService();
    private final ChatManagerEventFormatter formatter = new ChatManagerEventFormatter();
    public ChatManagerController(ChatManagerService service) {
        if (service == null) throw new IllegalArgumentException("Service is required.");
        this.service = service;
    }
    public ChatManagerResult register(ChatModule module) { return service.register(module); }
    public ChatManagerResult unregister(String id) { return service.unregister(id); }
    public ChatManagerResult setModuleEnabled(String id, boolean enabled) { return service.setModuleEnabled(id, enabled); }
    public ChatPipelineResult process(ChatMessageContext context) { return service.process(context); }
    public List<ChatManagedModule> modules() { return service.modules(); }
    public List<ChatManagerEvent> events() { return service.events(); }
    public List<ChatManagerEvent> search(ChatManagerEventQuery query) { return search.search(events(), query); }
    public String exportEvents(ChatManagerEventQuery query) { return formatter.format(search(query)); }
    public ChatManagerDiagnostics diagnostics() { return service.diagnostics(); }
    public void clearEvents() { service.clearEvents(); }
    public void setEnabled(boolean enabled) { service.setEnabled(enabled); }
}