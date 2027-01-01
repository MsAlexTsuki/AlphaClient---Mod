package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.List;

/** Named timer storage contract. */
public interface ChatEventTimerRepository {
    void put(ChatEventTimer timer);
    ChatEventTimer get(String name);
    boolean contains(String name);
    boolean remove(String name);
    List<ChatEventTimer> snapshot();
}
