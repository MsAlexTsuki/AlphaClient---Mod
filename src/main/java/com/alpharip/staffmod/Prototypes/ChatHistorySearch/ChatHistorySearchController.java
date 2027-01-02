package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** UI-neutral advanced search, saved-query and recent-query controller. */
public final class ChatHistorySearchController  {
    private final ChatHistorySearchService service=new ChatHistorySearchService();
    private final ChatSearchQueryParser parser=new ChatSearchQueryParser();
    private final ChatSavedSearchRepository saved;
    private final ChatSearchHistory history=new ChatSearchHistory(50);
    private ChatSearchSettings settings;
    public ChatHistorySearchController(ChatSavedSearchRepository r,ChatSearchSettings s) {
        if(r==null||s==null||!new ChatSearchSettingsValidator().validate(s).isEmpty())throw new IllegalArgumentException("Valid repository and settings required.");
        saved=r;
        settings=s;
    }
    public synchronized ChatSearchResult search(List<ChatSearchEntry> entries,String expression) {
        if(expression==null||expression.length()>settings.getMaxQuery())return result(ChatSearchStatus.INVALID_QUERY,"Query is empty or too long.");
        try {
            ChatSearchQuery q=parser.parse(expression,settings.isCaseSensitive(),settings.getMaxResults());
            if(q.getTerms().size()>settings.getMaxTerms())return result(ChatSearchStatus.LIMIT_REACHED,"Too many terms.");
            ChatSearchResult r=service.search(entries,q,settings);
            if(r.isSuccessful())history.add(expression);
            return r;
        }
        catch(IllegalArgumentException ex) {
            return result(ChatSearchStatus.INVALID_QUERY,ex.getMessage());
        }
    }
    public synchronized boolean save(String id,String name,String query,long time) {
        if(saved.snapshot().size()>=settings.getMaxSaved()&&saved.find(id)==null)return false;
        try {
            parser.parse(query,settings.isCaseSensitive(),settings.getMaxResults());
            return saved.save(new ChatSavedSearch(id,name,query,time));
        }
        catch(RuntimeException ex) {
            return false;
        }
    }
    public synchronized boolean removeSaved(String id) {
        return saved.remove(id);
    }
    public synchronized List<ChatSavedSearch> saved() {
        return saved.snapshot();
    }
    public synchronized List<String> recent() {
        return history.newestFirst();
    }
    public synchronized ChatSearchSnapshot snapshot() {
        return new ChatSearchSnapshot(settings,saved.snapshot());
    }
    public synchronized void setEnabled(boolean v) {
        settings=settings.withEnabled(v);
    }
    private ChatSearchResult result(ChatSearchStatus s,String m) {
        return new ChatSearchResult(s,m,Collections.<ChatSearchMatch>emptyList(),0);
    }
}
