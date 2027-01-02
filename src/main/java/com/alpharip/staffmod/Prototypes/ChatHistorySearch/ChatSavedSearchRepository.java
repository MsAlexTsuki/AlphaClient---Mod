package com.alpharip.staffmod.chathistorysearch;
import java.util.List;
/** Saved-query storage contract. */
public interface ChatSavedSearchRepository  {
    boolean save(ChatSavedSearch s);
    ChatSavedSearch find(String id);
    boolean remove(String id);
    List<ChatSavedSearch> snapshot();
}
