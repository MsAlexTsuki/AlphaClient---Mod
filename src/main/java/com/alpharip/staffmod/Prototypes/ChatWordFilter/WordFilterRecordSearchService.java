package com.alpharip.staffmod.chatwordfilter;
import java.util.ArrayList; import java.util.Collections; import java.util.List; import java.util.Locale;
public final class WordFilterRecordSearchService {
    public List<WordFilterRecord> search(List<WordFilterRecord> input,WordFilterRecordQuery q){
        List<WordFilterRecord> out=new ArrayList<WordFilterRecord>(); if(input==null||q==null||q.getLimit()<1||q.getFrom()>q.getTo())return out;
        for(int i=input.size()-1;i>=0;i--){WordFilterRecord r=input.get(i);if(r.getTimestamp()<q.getFrom()||r.getTimestamp()>q.getTo())continue;
            if(!contains(r.getText(),q.getText())||!contains(r.getSender(),q.getSender())||!contains(r.getSource(),q.getSource()))continue;
            out.add(r);if(out.size()>=q.getLimit())break;
        } return Collections.unmodifiableList(out);
    }
    private boolean contains(String value,String query){return query==null||query.trim().isEmpty()||(value!=null&&value.toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)));}
}