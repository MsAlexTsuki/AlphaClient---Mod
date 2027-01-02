package com.alpharip.staffmod.chattabs;
import java.util.*;
import java.util.regex.Pattern;
public final class ChatTabRouter {
    public ChatTabRouteResult route(ChatTabMessage m,
    List<ChatTabRoutingRule> rules,
    String fallback,
    boolean multi){
        List<ChatTabRoutingRule> ordered=new ArrayList<ChatTabRoutingRule>(rules);
        Collections.sort(ordered,
        new Comparator<ChatTabRoutingRule>(){
            public int compare(ChatTabRoutingRule a,
            ChatTabRoutingRule b){
                int n=Integer.compare(b.getPriority(),
                a.getPriority());return n!=0?n:a.getId().compareTo(b.getId());
            }
        });
        List<String> ids=new ArrayList<String>();
        String matched=null;
        for(ChatTabRoutingRule r:ordered){
            if(!r.isEnabled()||!matches(m.getText(),
            r))continue;
            if(!ids.contains(r.getTabId()))ids.add(r.getTabId());
            if(matched==null)matched=r.getId();
            if(!multi)break;
        }
        if(ids.isEmpty()&&fallback!=null)ids.add(fallback);
        return new ChatTabRouteResult(ids,
        matched);
    }
    private boolean matches(String text,
    ChatTabRoutingRule r){
        if(r.getMode()==ChatTabMatchMode.ANY)return true;
        String a=r.isCaseSensitive()?text:text.toLowerCase(Locale.ROOT),b=r.isCaseSensitive()?r.getPattern():r.getPattern().toLowerCase(Locale.ROOT);
        try{
            switch(r.getMode()){
                case CONTAINS:return a.contains(b);
                case EXACT:return a.equals(b);
                case PREFIX:return a.startsWith(b);
                case REGEX:return Pattern.compile(r.getPattern(),
                r.isCaseSensitive()?0:Pattern.CASE_INSENSITIVE).matcher(text).find();
                default:return false;
            }
        }
        catch(RuntimeException e){
            return false;
        }
    }
}
