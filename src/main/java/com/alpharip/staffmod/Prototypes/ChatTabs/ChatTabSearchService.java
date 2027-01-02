package com.alpharip.staffmod.chattabs;
import java.util.*;
public final class ChatTabSearchService {
    private final ChatTabMessageRepository repo;
    public ChatTabSearchService(ChatTabMessageRepository r){
        repo=r;
    }
    public List<ChatTabSearchMatch> search(ChatTabSearchQuery q,
    List<ChatTab> tabs){
        List<ChatTabSearchMatch> out=new ArrayList<ChatTabSearchMatch>();
        String needle=q.isCaseSensitive()?q.getText():q.getText().toLowerCase(Locale.ROOT);
        for(ChatTab t:tabs){
            if(q.getTabId()!=null&&!q.getTabId().equals(t.getId()))continue;
            List<ChatTabMessage> rows=repo.get(t.getId());
            for(int i=rows.size()-1;i>=0;i--){
                ChatTabMessage m=rows.get(i);
                String hay=q.isCaseSensitive()?m.getText():m.getText().toLowerCase(Locale.ROOT);
                if(hay.contains(needle)){
                    out.add(new ChatTabSearchMatch(t.getId(),
                    m));
                    if(out.size()>=q.getLimit())return Collections.unmodifiableList(out);
                }
            }
        }
        return Collections.unmodifiableList(out);
    }
}
