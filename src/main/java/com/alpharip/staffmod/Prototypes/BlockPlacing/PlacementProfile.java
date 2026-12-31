package com.alpharip.staffmod.prototypes.blockplacing;
/** Named immutable collection of placement rules. */
public final class PlacementProfile  {
    private final String id;
    private final java.util.List<PlacementRule> rules;
    public PlacementProfile(String id,java.util.List<PlacementRule> rules) {
        if(id==null||id.trim().isEmpty())throw new IllegalArgumentException("id");
        this.id=id;
        this.rules=java.util.Collections.unmodifiableList(new java.util.ArrayList<PlacementRule>(rules));

    }
    public String getId() {
        return id;

    }
    public java.util.List<PlacementRule> getRules() {
        return rules;

    }

}
