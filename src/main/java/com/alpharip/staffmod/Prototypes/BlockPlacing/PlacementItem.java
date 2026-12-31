package com.alpharip.staffmod.prototypes.blockplacing;
/** Normalized placed block identity. */
public final class PlacementItem  {
    
     private final String id,category;
     private final int metadata,amount;
    
     public PlacementItem(String id,String category,int metadata,int amount) {
        if(id==null||id.trim().isEmpty()||amount<1)throw new IllegalArgumentException("item");
        this.id=id;
        this.category=category==null?"":category;
        this.metadata=metadata;
        this.amount=amount;

    }
    
     public String getId() {
        return id;

    }
     public String getCategory() {
        return category;

    }
     public int getMetadata() {
        return metadata;

    }
     public int getAmount() {
        return amount;

    }
    

}
