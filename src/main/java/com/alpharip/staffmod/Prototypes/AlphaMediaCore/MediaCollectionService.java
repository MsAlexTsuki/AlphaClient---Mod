package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
public final class MediaCollectionService {
 private final Map<String,MediaCollection> collections=new LinkedHashMap<String,MediaCollection>();
 public synchronized void create(MediaCollection c){if(c==null)throw new IllegalArgumentException("collection required");if(collections.containsKey(c.getId()))throw new IllegalArgumentException("duplicate collection id");collections.put(c.getId(),c);}
 public synchronized MediaCollection get(String id){return collections.get(id);}
 public synchronized List<MediaCollection> list(){return Collections.unmodifiableList(new ArrayList<MediaCollection>(collections.values()));}
 public synchronized boolean delete(String id){return collections.remove(id)!=null;}
 public synchronized void addMedia(String collectionId,String mediaId,long now){MediaCollection c=require(collectionId);List<String> ids=new ArrayList<String>(c.getMediaIds());if(!ids.contains(MediaValidator.required(mediaId,"mediaId")))ids.add(mediaId);collections.put(collectionId,new MediaCollection(c.getId(),c.getName(),c.getDescription(),c.getOwner(),ids,c.getCreatedAt()));}
 public synchronized boolean removeMedia(String collectionId,String mediaId){MediaCollection c=collections.get(collectionId);if(c==null)return false;List<String> ids=new ArrayList<String>(c.getMediaIds());boolean removed=ids.remove(mediaId);if(removed)collections.put(collectionId,new MediaCollection(c.getId(),c.getName(),c.getDescription(),c.getOwner(),ids,c.getCreatedAt()));return removed;}
 private MediaCollection require(String id){MediaCollection c=collections.get(id);if(c==null)throw new IllegalArgumentException("unknown collection");return c;}
}
