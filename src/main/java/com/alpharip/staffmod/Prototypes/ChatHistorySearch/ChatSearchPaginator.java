package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Creates bounded zero-based pages from immutable search hits. */
public final class ChatSearchPaginator  {
    public ChatSearchPage page(List<ChatSearchMatch> v,int page,int size) {
        if(v==null||page<0||size<1)throw new IllegalArgumentException();
        long start=(long)page*size;
        int from=(int)Math.min(start,v.size()),to=Math.min(v.size(),from+size);
        return new ChatSearchPage(v.subList(from,to),page,size,v.size());
    }
}
