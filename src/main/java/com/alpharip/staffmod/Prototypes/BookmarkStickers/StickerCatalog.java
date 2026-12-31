package com.alpharip.staffmod.prototypes.bookmarkstickers;

import java.util.*;

public final class StickerCatalog {
 private final Map<String,StickerDefinition> definitions=new LinkedHashMap<String,StickerDefinition>();
 public synchronized void register(StickerDefinition d){if(d==null)throw new IllegalArgumentException("definition required");if(definitions.containsKey(d.getId()))throw new IllegalArgumentException("duplicate sticker: "+d.getId());definitions.put(d.getId(),d);}
 public synchronized StickerDefinition get(String id){return id==null?null:definitions.get(id);}
 public synchronized boolean contains(String id){return get(id)!=null;}
 public synchronized List<StickerDefinition> all(){return Collections.unmodifiableList(new ArrayList<StickerDefinition>(definitions.values()));}
 public synchronized List<StickerDefinition> enabled(){List<StickerDefinition> out=new ArrayList<StickerDefinition>();for(StickerDefinition d:definitions.values())if(d.isEnabled())out.add(d);return Collections.unmodifiableList(out);}
}