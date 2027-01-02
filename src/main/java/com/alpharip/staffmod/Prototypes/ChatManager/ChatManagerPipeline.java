package com.alpharip.staffmod.chatmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Runs enabled modules in stable order and isolates exceptions between modules. */
public final class ChatManagerPipeline {
    public ChatPipelineResult process(ChatMessageContext context, List<ChatManagedModule> registered,
                                      ChatManagerSettings settings, ChatManagerClock clock,
                                      ChatManagerEventRepository events, ChatManagerEventIdSequence ids) {
        List<ChatModuleExecution> executions = new ArrayList<ChatModuleExecution>();
        String effectiveText = context.getMessage().getText();
        boolean consumed = false;
        List<ChatManagedModule> ordered = new ArrayList<ChatManagedModule>(registered);
        Collections.sort(ordered, new Comparator<ChatManagedModule>() {
            @Override public int compare(ChatManagedModule a, ChatManagedModule b) {
                int order = Integer.compare(a.getModule().getOrder(), b.getModule().getOrder());
                return order != 0 ? order : a.getModule().getId().compareTo(b.getModule().getId());
            }
        });
        for (ChatManagedModule managed : ordered) {
            if (managed.getState() != ChatModuleState.ENABLED) continue;
            if (consumed && settings.isStopAfterConsume()) break;
            long started = clock.currentTimeMillis();
            ChatModuleResult result;
            try {
                result = managed.getModule().process(new ChatMessageContext(
                        new ChatMessage(context.getMessage().getId(), effectiveText,
                                context.getMessage().getSender(), context.getMessage().getSource(),
                                context.getMessage().getTimestamp()), context.getAttributes()));
                if (result == null) result = new ChatModuleResult(ChatModuleAction.ERROR, "Module returned null.", null);
            } catch (Exception exception) {
                result = new ChatModuleResult(ChatModuleAction.ERROR,
                        exception.getClass().getSimpleName() + ": " + safeMessage(exception), null);
            }
            long elapsed = Math.max(0L, clock.currentTimeMillis() - started);
            executions.add(new ChatModuleExecution(managed.getModule().getId(),
                    result.getAction(), result.getMessage(), elapsed));
            if (result.getAction() == ChatModuleAction.TRANSFORM) effectiveText = result.getReplacementText();
            if (result.getAction() == ChatModuleAction.CONSUME) consumed = true;
            if (events != null) events.add(new ChatManagerEvent(ids.next(), clock.currentTimeMillis(),
                    context.getMessage().getId(), managed.getModule().getId(),
                    result.getAction(), result.getMessage()));
        }
        return new ChatPipelineResult(context.getMessage(), executions, effectiveText, consumed);
    }
    private String safeMessage(Exception exception) {
        String message = exception.getMessage();
        return message == null ? "No exception message." : message;
    }
}