package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MediaCollection {
 private final String id,name,description,owner;private final List<String> mediaIds;private final long createdAt;
 public MediaCollection(String id,String name,String description,String owner,List<String> mediaIds,long createdAt){this.id=MediaValidator.required(id,"collection id");this.name=MediaValidator.required(name,"collection name");this.description=MediaValidator.optional(description);this.owner=MediaValidator.optional(owner);this.mediaIds=Collections.unmodifiableList(new ArrayList<String>(mediaIds==null?Collections.<String>emptyList():mediaIds));MediaValidator.timestamp(createdAt);this.createdAt=createdAt;}
 public String getId(){return id;}public String getName(){return name;}public String getDescription(){return description;}public String getOwner(){return owner;}public List<String> getMediaIds(){return mediaIds;}public long getCreatedAt(){return createdAt;}
}
