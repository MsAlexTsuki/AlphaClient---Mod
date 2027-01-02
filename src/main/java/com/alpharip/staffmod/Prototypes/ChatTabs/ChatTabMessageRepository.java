package com.alpharip.staffmod.chattabs;
import java.util.*;
public interface ChatTabMessageRepository {
    void append(String id,
    ChatTabMessage m,
    int cap);
    List<ChatTabMessage> get(String id);
    void clear(String id);
}
