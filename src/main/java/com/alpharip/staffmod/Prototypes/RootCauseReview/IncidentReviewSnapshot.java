package com.alpharip.staffmod.prototypes.rootcausereview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class IncidentReviewSnapshot {
    private final List<IncidentRecord> records;
    private final int open, investigating, closed;
    IncidentReviewSnapshot(List<IncidentRecord> source){List<IncidentRecord> copy=new ArrayList<IncidentRecord>(source);records=Collections.unmodifiableList(copy);int o=0,i=0,c=0;for(IncidentRecord r:copy){if(r.getStatus()==IncidentStatus.CLOSED||r.getStatus()==IncidentStatus.RESOLVED)c++;else if(r.getStatus()==IncidentStatus.INVESTIGATING)i++;else o++;}open=o;investigating=i;closed=c;}
    public List<IncidentRecord> getRecords(){return records;} public int getTotal(){return records.size();} public int getOpen(){return open;} public int getInvestigating(){return investigating;} public int getClosedOrResolved(){return closed;}
}
