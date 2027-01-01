package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

/** Serializable-shaped DTO; actual file encoding is intentionally external. */
public final class MediaExportRecord {
 private final String id,title,description,author,source,type,visibility,tags;
 public MediaExportRecord(MediaItem m){if(m==null)throw new IllegalArgumentException("item required");id=m.getId();title=m.getTitle();description=m.getDescription();author=m.getAuthor();source=m.getSource();type=m.getType().name();visibility=m.getVisibility().name();tags=m.getTags();}
 public String getId(){return id;}public String getTitle(){return title;}public String getDescription(){return description;}public String getAuthor(){return author;}public String getSource(){return source;}public String getType(){return type;}public String getVisibility(){return visibility;}public String getTags(){return tags;}
}
