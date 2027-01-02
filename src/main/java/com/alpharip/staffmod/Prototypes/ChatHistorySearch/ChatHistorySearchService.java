package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
import java.util.regex.PatternSyntaxException;
/** Executes bounded Boolean searches against caller-provided transcript snapshots. */
public final class ChatHistorySearchService  {
    private final ChatSearchMatcher matcher=new ChatSearchMatcher();
    public ChatSearchResult search(List<ChatSearchEntry> entries,ChatSearchQuery q,ChatSearchSettings s) {
        if(entries==null||q==null||s==null)return result(ChatSearchStatus.INVALID_INPUT,"Entries, query and settings are required.",Collections.<ChatSearchMatch>emptyList(),0);
        if(!s.isEnabled())return result(ChatSearchStatus.DISABLED,"Search is disabled.",Collections.<ChatSearchMatch>emptyList(),0);
        if(q.isEmpty())return result(ChatSearchStatus.EMPTY_QUERY,"Query is empty.",Collections.<ChatSearchMatch>emptyList(),0);
        if(q.getTerms().size()>s.getMaxTerms()||q.getLimit()>s.getMaxResults())return result(ChatSearchStatus.LIMIT_REACHED,"Configured search limit exceeded.",Collections.<ChatSearchMatch>emptyList(),0);
        List<ChatSearchMatch> found=new ArrayList<ChatSearchMatch>();
        try {
            for(ChatSearchEntry e:entries) {
                if(e.getTimestamp()<q.getFrom()||e.getTimestamp()>q.getTo()||(q.isPinnedOnly()&&!e.isPinned()))continue;
                ChatSearchMatcher.Evaluation x=matcher.evaluate(e,q);
                if(x.matched)found.add(new ChatSearchMatch(e,x.score,x.highlights));
            }
        }
        catch(PatternSyntaxException ex) {
            return result(ChatSearchStatus.INVALID_REGEX,"Invalid regular-expression term.",Collections.<ChatSearchMatch>emptyList(),0);
        }
        int total=found.size();
        if(found.size()>q.getLimit())found=new ArrayList<ChatSearchMatch>(found.subList(0,q.getLimit()));
        return result(ChatSearchStatus.SUCCESS,"Search completed.",found,total);
    }
    private ChatSearchResult result(ChatSearchStatus s,String m,List<ChatSearchMatch> v,int n) {
        return new ChatSearchResult(s,m,v,n);
    }
}
