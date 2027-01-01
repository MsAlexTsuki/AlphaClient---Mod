package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

public final class MediaItem {
 private final String id,title,description,author,source,tags; private final MediaType type; private final MediaVisibility visibility; private final long createdAt,updatedAt;
 public MediaItem(String id,String title,String description,String author,String source,MediaType type,MediaVisibility visibility,String tags,long createdAt,long updatedAt){
  this.id=MediaValidator.required(id,"id");this.title=MediaValidator.required(title,"title");this.description=MediaValidator.optional(description);this.author=MediaValidator.optional(author);this.source=MediaValidator.optional(source);this.type=type==null?MediaType.OTHER:type;this.visibility=visibility==null?MediaVisibility.PRIVATE:visibility;this.tags=MediaValidator.optional(tags);MediaValidator.timestamp(createdAt);MediaValidator.timestamp(updatedAt);this.createdAt=createdAt;this.updatedAt=updatedAt;
 }
 public String getId(){return id;}public String getTitle(){return title;}public String getDescription(){return description;}public String getAuthor(){return author;}public String getSource(){return source;}public MediaType getType(){return type;}public MediaVisibility getVisibility(){return visibility;}public String getTags(){return tags;}public long getCreatedAt(){return createdAt;}public long getUpdatedAt(){return updatedAt;}
 public MediaItem withDetails(String title,String description,String source,MediaType type,MediaVisibility visibility,String tags,long now){return new MediaItem(id,title,description,author,source,type,visibility,tags,createdAt,now);}
}
