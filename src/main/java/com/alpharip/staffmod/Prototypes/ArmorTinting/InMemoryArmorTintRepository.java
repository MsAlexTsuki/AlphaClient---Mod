package com.alpharip.staffmod.armortinting;
import java.util.ArrayList;import java.util.Collections;import java.util.LinkedHashMap;import java.util.List;import java.util.Map;
public final class InMemoryArmorTintRepository implements ArmorTintRepository {
 private final Map<String,ArmorTintProfile> profiles=new LinkedHashMap<String,ArmorTintProfile>();private final int capacity;
 public InMemoryArmorTintRepository(){this(32);}public InMemoryArmorTintRepository(int c){if(c<1)throw new IllegalArgumentException("Capacity must be positive.");capacity=c;}
 public synchronized void save(ArmorTintProfile p){if(p==null)throw new IllegalArgumentException("Profile is required.");if(!profiles.containsKey(p.getId())&&profiles.size()>=capacity)throw new IllegalStateException("Profile capacity reached.");profiles.put(p.getId(),p);}
 public synchronized ArmorTintProfile find(String id){return profiles.get(id);}public synchronized boolean remove(String id){return profiles.remove(id)!=null;}
 public synchronized List<ArmorTintProfile> findAll(){return Collections.unmodifiableList(new ArrayList<ArmorTintProfile>(profiles.values()));}
}