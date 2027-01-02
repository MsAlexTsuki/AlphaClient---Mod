package com.alpharip.staffmod.chathistorysearch;
import java.text.*;
import java.util.*;
/** Formats hits as plain text without file or clipboard access. */
public final class ChatSearchResultFormatter  {
    public String format(List<ChatSearchMatch> hits,boolean timestamps,boolean senders) {
        StringBuilder b=new StringBuilder();
        SimpleDateFormat f=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss",Locale.ROOT);
        for(ChatSearchMatch h:hits) {
            if(b.length()>0)b.append('\n');
            ChatSearchEntry e=h.getEntry();
            if(timestamps)b.append('[').append(f.format(new Date(e.getTimestamp()))).append("] ");
            if(senders&&!e.getSender().isEmpty())b.append('<').append(e.getSender()).append("> ");
            b.append(e.getText());
        }
        return b.toString();
    }
}
