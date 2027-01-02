package com.alpharip.staffmod.chattabs;
import java.util.*;
public interface ChatTabRepository {
    boolean put(ChatTab tab);
    ChatTab get(String id);
    boolean remove(String id);
    List<ChatTab> snapshot();
}
