package com.alpharip.staffmod.chateventtimersexpansion;

import java.util.List;

/** Storage contract for case-insensitive named timers. */
public interface ChatEventTimersRepository {
    void put(ChatEventTimersTimer timer);
    ChatEventTimersTimer get(String name);
    boolean remove(String name);
    List<ChatEventTimersTimer> snapshot();
}
