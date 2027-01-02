package com.alpharip.staffmod.chatwordfilter;
import java.util.List;
public final class WordFilterExportFormatter {
    public String format(List<WordFilterRule> rules){
        StringBuilder out=new StringBuilder("id\\tterm\\tcategory\\tmode\\taction\\tpriority\\tenabled\\n");
        if(rules==null)return out.toString();
        for(WordFilterRule r:rules)out.append(escape(r.getId())).append('\\t').append(escape(r.getTerm())).append('\\t').append(r.getCategory()).append('\\t').append(r.getMode()).append('\\t').append(r.getAction()).append('\\t').append(r.getPriority()).append('\\t').append(r.isEnabled()).append('\\n');
        return out.toString();
    }
    private String escape(String s){return s==null?"":s.replace("\\\\","\\\\\\\\").replace("\\t","\\\\t").replace("\\n","\\\\n");}
}