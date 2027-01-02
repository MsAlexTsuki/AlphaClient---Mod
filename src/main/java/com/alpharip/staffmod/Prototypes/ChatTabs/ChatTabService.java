package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class ChatTabService {
    private final ChatTabSettings settings;
    private final ChatTabRepository tabs=new InMemoryChatTabRepository();
    private final ChatTabMessageRepository messages=new InMemoryChatTabMessageRepository();
    private final ChatTabRuleRepository rules=new InMemoryChatTabRuleRepository();
    private final ChatTabUnreadTracker unread=new ChatTabUnreadTracker();
    private final ChatTabSearchService search=new ChatTabSearchService(messages);
    private final ChatTabRouter router=new ChatTabRouter();
    private String active;
    public ChatTabService(){
        this(ChatTabSettings.defaults());
    }
    public ChatTabService(ChatTabSettings s){
        settings=s;
        createTab("all",
        "All",
        0);
    }
    public synchronized ChatTabResult createTab(String id,
    String name,
    int order){
        if(blank(id)||blank(name)||name.length()>settings.getMaxNameLength())return res(ChatTabStatus.INVALID_INPUT,
        "Invalid tab ID or name");
        if(tabs.get(id)!=null)return res(ChatTabStatus.DUPLICATE,
        "Tab exists");
        if(tabs.snapshot().size()>=settings.getMaxTabs())return res(ChatTabStatus.LIMIT_REACHED,
        "Tab limit reached");
        tabs.put(new ChatTab(id,
        name,
        order,
        settings.getDefaultCapacity(),
        true,
        true));
        if(active==null)active=id;
        return res(ChatTabStatus.SUCCESS,
        "Tab created");
    }
    public synchronized ChatTabResult renameTab(String id,
    String name){
        ChatTab t=tabs.get(id);
        if(t==null)return res(ChatTabStatus.NOT_FOUND,
        "Tab not found");
        if(blank(name)||name.length()>settings.getMaxNameLength())return res(ChatTabStatus.INVALID_INPUT,
        "Invalid name");
        tabs.put(t.withName(name));
        return res(ChatTabStatus.SUCCESS,
        "Renamed");
    }
    public synchronized ChatTabResult removeTab(String id){
        if(tabs.get(id)==null)return res(ChatTabStatus.NOT_FOUND,
        "Tab not found");
        if(tabs.snapshot().size()==1)return res(ChatTabStatus.INVALID_INPUT,
        "At least one tab must remain");
        tabs.remove(id);
        messages.clear(id);
        unread.remove(id);
        if(id.equals(active))active=tabs.snapshot().get(0).getId();
        return res(ChatTabStatus.SUCCESS,
        "Removed");
    }
    public synchronized ChatTabResult activate(String id){
        if(tabs.get(id)==null)return res(ChatTabStatus.NOT_FOUND,
        "Tab not found");
        active=id;
        unread.markRead(id);
        return res(ChatTabStatus.SUCCESS,
        "Activated");
    }
    public synchronized ChatTabResult addRule(ChatTabRoutingRule r){
        if(r==null||tabs.get(r.getTabId())==null)return res(ChatTabStatus.INVALID_INPUT,
        "Invalid destination");
        rules.put(r);
        return res(ChatTabStatus.SUCCESS,
        "Rule saved");
    }
    public synchronized ChatTabResult removeRule(String id){
        return res(rules.remove(id)?ChatTabStatus.SUCCESS:ChatTabStatus.NOT_FOUND,
        "Rule removal");
    }
    public synchronized ChatTabResult accept(ChatTabMessage m){
        if(!settings.isEnabled())return res(ChatTabStatus.DISABLED,
        "Disabled");
        if(m==null||m.getText().length()>settings.getMaxMessageLength())return res(ChatTabStatus.INVALID_INPUT,
        "Invalid message");
        ChatTabRouteResult route=router.route(m,
        rules.snapshot(),
        "all",
        settings.isAllowMultipleRoutes());
        int count=0;
        for(String id:route.getTabIds()){
            ChatTab t=tabs.get(id);
            if(t==null||!t.isEnabled())continue;
            messages.append(id,
            m,
            t.getCapacity());
            if(!id.equals(active)&&t.isRetainUnread())unread.markUnread(id);
            count++;
        }
        return res(count==0?ChatTabStatus.NO_ROUTE:ChatTabStatus.SUCCESS,
        count==0?"No enabled destination":"Routed");
    }
    public synchronized List<ChatTabMessage> getMessages(String id){
        return messages.get(id);
    }
    public synchronized List<ChatTabSearchMatch> search(ChatTabSearchQuery q){
        return search.search(q,
        tabs.snapshot());
    }
    public synchronized ChatTabSnapshot snapshot(){
        List<ChatTab> list=tabs.snapshot();
        Collections.sort(list,
        new Comparator<ChatTab>(){
            public int compare(ChatTab a,
            ChatTab b){
                int n=Integer.compare(a.getOrder(),
                b.getOrder());return n!=0?n:a.getId().compareTo(b.getId());
            }
        });
        return new ChatTabSnapshot(list,
        unread.snapshot(),
        active);
    }
    private ChatTabResult res(ChatTabStatus s,
    String m){
        return new ChatTabResult(s,
        m);
    }
    private boolean blank(String s){
        return s==null||s.trim().isEmpty();
    }
}
