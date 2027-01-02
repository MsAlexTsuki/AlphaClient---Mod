package com.alpharip.staffmod.chattriage;
import java.util.ArrayList;import java.util.Collections;import java.util.Comparator;import java.util.List;import java.util.Locale;
public final class TriageSearchService {
    public List<TriageSearchMatch> search(List<TriageMessage> messages,TriageSearchQuery query){
        if(messages==null||query==null)return Collections.emptyList();
        List<TriageSearchMatch> result=new ArrayList<TriageSearchMatch>();
        String needle=query.getText().toLowerCase(Locale.ROOT),sender=query.getSender().toLowerCase(Locale.ROOT);
        for(TriageMessage message:messages){
            if(query.getLane()!=null&&message.getLane()!=query.getLane())continue;
            if(message.getTimestamp()<query.getFrom()||message.getTimestamp()>query.getTo())continue;
            if(!sender.isEmpty()&&!message.getSender().toLowerCase(Locale.ROOT).contains(sender))continue;
            String text=message.getText().toLowerCase(Locale.ROOT);int at=needle.isEmpty()?0:text.indexOf(needle);
            if(at>=0)result.add(new TriageSearchMatch(message,at,at+needle.length()));
        }
        Collections.sort(result,new Comparator<TriageSearchMatch>(){
            @Override public int compare(TriageSearchMatch a,TriageSearchMatch b){return Long.compare(b.getMessage().getTimestamp(),a.getMessage().getTimestamp());}
        });
        if(result.size()>query.getLimit())result=new ArrayList<TriageSearchMatch>(result.subList(0,query.getLimit()));\n        return Collections.unmodifiableList(result);
    }
}
