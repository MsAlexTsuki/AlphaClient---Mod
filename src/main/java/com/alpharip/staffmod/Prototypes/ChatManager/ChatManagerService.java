package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.List;

/** Application service coordinating registry, pipeline, settings and event history. */
public final class ChatManagerService {
    private final ChatModuleRegistry registry;
    private final ChatManagerPipeline pipeline;
    private final ChatManagerEventRepository events;
    private final ChatManagerClock clock;
    private final ChatManagerEventIdSequence ids = new ChatManagerEventIdSequence();
    private ChatManagerSettings settings;

    public ChatManagerService(ChatModuleRegistry registry, ChatManagerPipeline pipeline,
                              ChatManagerEventRepository events, ChatManagerSettings settings,
                              ChatManagerClock clock) {
        if (registry == null || pipeline == null || events == null || clock == null)
            throw new IllegalArgumentException("Manager dependencies are required.");
        ChatManagerSettingsValidation validation = new ChatManagerSettingsValidator().validate(settings);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getErrors().toString());
        this.registry = registry;
        this.pipeline = pipeline;
        this.events = events;
        this.settings = settings;
        this.clock = clock;
        this.events.setCapacity(settings.getMaxEvents());
    }

    public static ChatManagerService createDefault(ChatManagerSettings settings) {
        ChatManagerSettingsValidation validation = new ChatManagerSettingsValidator().validate(settings);
        if (!validation.isValid()) throw new IllegalArgumentException(validation.getErrors().toString());
        return new ChatManagerService(new ChatModuleRegistry(settings.getMaxModules()),
                new ChatManagerPipeline(), new InMemoryChatManagerEventRepository(settings.getMaxEvents()),
                settings, new SystemChatManagerClock());
    }

    public synchronized ChatManagerResult register(ChatModule module) {
        return registry.register(module, clock.currentTimeMillis());
    }
    public synchronized ChatManagerResult unregister(String id) { return registry.unregister(id); }
    public synchronized ChatManagerResult setModuleEnabled(String id, boolean enabled) {
        return registry.setState(id, enabled ? ChatModuleState.ENABLED : ChatModuleState.DISABLED);
    }
    public synchronized ChatPipelineResult process(ChatMessageContext context) {
        if (context == null) throw new IllegalArgumentException("Message context is required.");
        if (!settings.isEnabled()) return new ChatPipelineResult(context.getMessage(),
                new ArrayList<ChatModuleExecution>(), context.getMessage().getText(), false);
        if (context.getMessage().getText().length() > settings.getMaxMessageLength())
            return new ChatPipelineResult(context.getMessage(), new ArrayList<ChatModuleExecution>(),
                    context.getMessage().getText(), false);
        return pipeline.process(context, registry.snapshot(), settings, clock,
                settings.isRetainEvents() ? events : null, ids);
    }
    public synchronized List<ChatManagedModule> modules() { return registry.snapshot(); }
    public synchronized List<ChatManagerEvent> events() { return events.snapshot(); }
    public synchronized void clearEvents() { events.clear(); }
    public synchronized void setEnabled(boolean enabled) { settings = settings.withEnabled(enabled); }
    public synchronized ChatManagerSettings getSettings() { return settings; }
    public synchronized ChatManagerDiagnostics diagnostics() {
        int enabled = 0;
        List<String> moduleIds = new ArrayList<String>();
        for (ChatManagedModule managed : registry.snapshot()) {
            moduleIds.add(managed.getModule().getId());
            if (managed.getState() == ChatModuleState.ENABLED) enabled++;
        }
        int total = moduleIds.size();
        return new ChatManagerDiagnostics(total, enabled, total - enabled, events.snapshot().size(), moduleIds);
    }
}