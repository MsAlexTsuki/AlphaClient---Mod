package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Sorts defensive result copies by time, relevance or sender. */
public final class ChatSearchSorter  {
    public List<ChatSearchMatch> sort(List<ChatSearchMatch> input,String order) {
        List<ChatSearchMatch> v=new ArrayList<ChatSearchMatch>(input);
        if("oldest".equalsIgnoreCase(order))v.sort((a,b)->Long.compare(a.getEntry().getTimestamp(),b.getEntry().getTimestamp()));
        else if("relevance".equalsIgnoreCase(order))v.sort((a,b)-> {
            int c=Integer.compare(b.getScore(),a.getScore());return c!=0?c:Long.compare(b.getEntry().getTimestamp(),a.getEntry().getTimestamp());
        });
        else if("sender".equalsIgnoreCase(order))v.sort((a,b)-> {
            int c=a.getEntry().getSender().compareToIgnoreCase(b.getEntry().getSender());return c!=0?c:Long.compare(b.getEntry().getTimestamp(),a.getEntry().getTimestamp());
        });
        else v.sort((a,b)->Long.compare(b.getEntry().getTimestamp(),a.getEntry().getTimestamp()));
        return Collections.unmodifiableList(v);
    }
}
