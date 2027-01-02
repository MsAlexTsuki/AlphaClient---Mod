package com.alpharip.staffmod.chatmentionalerts;

import java.util.List;

/** Storage boundary for generated mention alerts. */
public interface MentionAlertRepository {
    void add(MentionAlert alert);
    List<MentionAlert> list();
    void clear();
    void setCapacity(int capacity);
}