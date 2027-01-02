package com.alpharip.staffmod.chathistorysearch;

import java.util.*;
/** Synchronized insertion-ordered process-local saved-query repository. */
public final class InMemoryChatSavedSearchRepository implements ChatSavedSearchRepository {private final Map<String,ChatSavedSearch> map=new LinkedHashMap<String,ChatSavedSearch>();public synchronized boolean save(ChatSavedSearch s){if(s==null)return false;map.put(s.getId(),s);return true;}public synchronized ChatSavedSearch find(String id){return map.get(id);}public synchronized boolean remove(String id){return map.remove(id)!=null;}public synchronized List<ChatSavedSearch> snapshot(){return Collections.unmodifiableList(new ArrayList<ChatSavedSearch>(map.values()));}}
