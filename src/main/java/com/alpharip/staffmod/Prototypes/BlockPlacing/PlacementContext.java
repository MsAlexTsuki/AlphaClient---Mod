package com.alpharip.staffmod.prototypes.blockplacing;
/** Validated normalized policy input. */
public final class PlacementContext  {
    
     private final String eventId;
     private final PlacementActor actor;
     private final PlacementItem item;
     private final PlacementLocation location;
     private final PlacementAction action;
     private final long timestamp;
    
     public PlacementContext(String id,PlacementActor a,PlacementItem i,PlacementLocation l,PlacementAction op,long time) {
        if(id==null||id.trim().isEmpty()||a==null||i==null||l==null||op==null||time<=0)throw new IllegalArgumentException("Invalid placement context.");
        eventId=id;
        actor=a;
        item=i;
        location=l;
        action=op;
        timestamp=time;

    }
    
     public String getEventId() {
        return eventId;

    }
     public PlacementActor getActor() {
        return actor;

    }
     public PlacementItem getItem() {
        return item;

    }
     public PlacementLocation getLocation() {
        return location;

    }
     public PlacementAction getAction() {
        return action;

    }
     public long getTimestamp() {
        return timestamp;

    }
    

}
