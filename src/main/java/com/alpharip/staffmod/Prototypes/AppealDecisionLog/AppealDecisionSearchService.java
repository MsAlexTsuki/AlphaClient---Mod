package com.alpharip.staffmod.Prototypes.AppealDecisionLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
public final class AppealDecisionSearchService {
    private final AppealDecisionRepository repository; private final AppealDecisionSettings settings;
    public AppealDecisionSearchService(AppealDecisionRepository repository,AppealDecisionSettings settings){
        if(repository==null||settings==null)throw new IllegalArgumentException("Dependencies required");this.repository=repository;this.settings=settings;
    }
    public List<AppealDecisionEntry> search(AppealDecisionQuery query) {
        AppealDecisionQuery q=query==null?new AppealDecisionQuery(null,null,null,null,null,null):query;
        List<AppealDecisionEntry> matches=new ArrayList<AppealDecisionEntry>();
        for(AppealDecisionEntry e:repository.findAll()){
            if(!q.getAppealId().isEmpty()&&!e.getAppealId().equalsIgnoreCase(q.getAppealId()))continue;
            if(!q.getActorId().isEmpty()&&!e.getActorId().equalsIgnoreCase(q.getActorId()))continue;
            if(q.getType()!=null&&e.getDecision()!=q.getType())continue;
            if(q.getFrom()!=null&&e.getDecidedAt().isBefore(q.getFrom()))continue;
            if(q.getUntil()!=null&&e.getDecidedAt().isAfter(q.getUntil()))continue;
            if(!q.getText().isEmpty()&&!contains(e.getRationale(),q.getText()))continue;
            matches.add(e);
        }
        Collections.sort(matches,new Comparator<AppealDecisionEntry>(){
            public int compare(AppealDecisionEntry a,AppealDecisionEntry b){return b.getDecidedAt().compareTo(a.getDecidedAt());}
        });
        int limit=settings.getMaxSearchResults();
        if(matches.size()>limit)matches=new ArrayList<AppealDecisionEntry>(matches.subList(0,limit));
        return Collections.unmodifiableList(matches);
    }
    public List<AppealDecisionEntry> historyForAppeal(String appealId){
        if(appealId==null||appealId.trim().isEmpty())return Collections.emptyList();
        return search(new AppealDecisionQuery(appealId,null,null,null,null,null));
    }
    private boolean contains(String value,String query){return value.toLowerCase(Locale.ROOT).contains(query);}
}
