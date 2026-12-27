package com.alpharip.staffmod.prototypes.rootcausereview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class IncidentReviewHistory {
    private final int limit;
    private final List<String> events=new ArrayList<String>();
    public IncidentReviewHistory(int limit){if(limit<1)throw new IllegalArgumentException("limit must be positive");this.limit=limit;}
    public synchronized void add(String event){if(event==null||event.trim().isEmpty())return;events.add(event.trim());while(events.size()>limit)events.remove(0);}
    public synchronized List<String> snapshot(){return Collections.unmodifiableList(new ArrayList<String>(events));}
    public synchronized void clear(){events.clear();}
}
