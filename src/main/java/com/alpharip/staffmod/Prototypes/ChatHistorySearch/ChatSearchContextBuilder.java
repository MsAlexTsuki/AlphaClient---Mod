package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Builds bounded neighboring context around a stable entry ID. */
public final class ChatSearchContextBuilder  {
    public ChatSearchContext build(List<ChatSearchEntry> all,ChatSearchMatch match,int before,int after) {
        if(all==null||match==null||before<0||after<0)throw new IllegalArgumentException();
        int at=-1;
        for(int i=0;i<all.size();i++)if(all.get(i).getId()==match.getEntry().getId()) {
            at=i;
            break;
        }
        if(at<0)return new ChatSearchContext(match,Collections.<ChatSearchEntry>emptyList(),Collections.<ChatSearchEntry>emptyList());
        return new ChatSearchContext(match,all.subList(Math.max(0,at-before),at),all.subList(at+1,Math.min(all.size(),at+after+1)));
    }
}
