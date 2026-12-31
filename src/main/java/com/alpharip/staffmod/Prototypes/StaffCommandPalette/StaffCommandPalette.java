package com.alpharip.staffmod.StaffCommandPalette;import java.util.*;
/** Compatibility facade preserving the original enabled flag and string-record API. */
public final class StaffCommandPalette {
 public static final String NAME="Staff Command Palette",CATEGORY="StaffMods",STATUS="PROTOTYPE";private boolean enabled=true;private final List<String> records=new ArrayList<String>();
 private final PaletteCommandRegistry registry=new PaletteCommandRegistry();private final PaletteFavoriteStore favorites=new PaletteFavoriteStore();private final PaletteHistoryStore history=new PaletteHistoryStore(20);private final PaletteConfig config=new PaletteConfig();private final PaletteSearchEngine search=new PaletteSearchEngine();
 public synchronized boolean isEnabled(){return enabled;}public synchronized void setEnabled(boolean v){enabled=v;config.setEnabled(v);}public synchronized void addRecord(String v){if(v!=null&&!v.trim().isEmpty())records.add(v);}
 public synchronized List<String> getRecords(){return Collections.unmodifiableList(new ArrayList<String>(records));}public synchronized void clearRecords(){records.clear();}
 public PaletteCommandRegistry getRegistry(){return registry;}public PaletteFavoriteStore getFavorites(){return favorites;}public PaletteHistoryStore getHistory(){return history;}public PaletteConfig getConfig(){return config;}public PaletteSearchEngine getSearchEngine(){return search;}
 public PaletteController createController(PaletteCommandAccess access,PaletteCommandContext context){return new PaletteController(registry,access,search,favorites,history,config,context);}
}