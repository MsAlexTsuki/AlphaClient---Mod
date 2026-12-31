package com.alpharip.staffmod.Prototypes.Back;
/** Immutable record with a stable identifier and creation timestamp. */
public final class BackRecord {
 private final String id,text; private final long createdAt;
 public BackRecord(String id,String text,long createdAt){if(id==null||id.trim().isEmpty()||text==null||text.trim().isEmpty()||createdAt<0)throw new IllegalArgumentException("Invalid record");this.id=id;this.text=text;this.createdAt=createdAt;}
 public String getId(){return id;} public String getText(){return text;} public long getCreatedAt(){return createdAt;}
}