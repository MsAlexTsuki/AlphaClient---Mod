package com.alpharip.staffmod.Prototypes.SearchableItems;
import java.io.*; import java.util.*; import net.minecraft.item.ItemStack;
/** Local-only favourite registry keyed by item id and metadata. */
public final class SIFavoritesStore {
 private final Set<String> values=new HashSet<String>();
 public boolean contains(String id,ItemStack s){return s!=null&&values.contains(key(id,s));}
 public void toggle(String id,ItemStack s){if(s==null)return;String k=key(id,s);if(!values.add(k))values.remove(k);}
 public void load(File f){values.clear();if(f==null||!f.isFile())return;Properties p=new Properties();try(FileInputStream in=new FileInputStream(f)){p.load(in);for(String s:p.getProperty("items","").split(","))if(!s.trim().isEmpty())values.add(s.trim());}catch(IOException ignored){}}
 public void save(File f){if(f==null)return;File d=f.getParentFile();if(d!=null&&!d.exists()&&!d.mkdirs())return;Properties p=new Properties();p.setProperty("version","1");p.setProperty("items",join());try(FileOutputStream out=new FileOutputStream(f)){p.store(out,"SI favourites");}catch(IOException ignored){}}
 private String join(){StringBuilder b=new StringBuilder();for(String s:values){if(b.length()>0)b.append(',');b.append(s);}return b.toString();}
 private String key(String id,ItemStack s){return (id==null?"":id)+"#"+s.getItemDamage();}
}