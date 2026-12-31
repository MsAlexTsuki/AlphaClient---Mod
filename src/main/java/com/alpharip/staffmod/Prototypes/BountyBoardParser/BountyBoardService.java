package com.alpharip.staffmod.prototypes.bountyboard;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/** Coordinates bounty updates, history, manual removal, filtering and sorting. */
public final class BountyBoardService {
 private final BountyBoardStore store;private final BountyBoardSettings settings;private final java.util.function.LongSupplier clock;
 public BountyBoardService(BountyBoardStore store,BountyBoardSettings settings,java.util.function.LongSupplier clock){if(store==null||settings==null||clock==null)throw new IllegalArgumentException("Dependencies required.");this.store=store;this.settings=settings;this.clock=clock;}
 public synchronized String apply(BountyParseResult match){
  if(match==null||!match.isMatched()||!settings.isEnabled())return "REJECTED";String key=BountyEntry.normalize(match.getPlayer());long now=clock.getAsLong();
  String source=match.getSource();if(source.length()>settings.getSourceLimit())source=source.substring(0,settings.getSourceLimit());BountyEntry old=store.get(key);
  if(old!=null&&old.getAmount().getRaw().equals(match.getAmount().getRaw()))return "UNCHANGED";if(old!=null&&!settings.replacesExisting())return "REJECTED";
  BountyEntry next=old==null?new BountyEntry(match.getPlayer(),match.getAmount(),source,match.getPatternId(),now,now,1):old.update(match.getAmount(),source,match.getPatternId(),now);
  store.put(next);record(old==null?"DETECTED":"UPDATED",next,old==null?"":old.getAmount().getRaw(),next.getAmount().getRaw(),now);return old==null?"ADDED":"UPDATED";
 }
 public synchronized boolean remove(String player){String key=BountyEntry.normalize(player);BountyEntry old=store.get(key);if(old==null||!store.remove(key))return false;record("REMOVED",old,old.getAmount().getRaw(),"",clock.getAsLong());return true;}
 public synchronized void clear(){int count=store.snapshot().size();store.clear();if(count>0&&settings.recordsHistory())store.record(new BountyBoardStore.HistoryEvent("CLEARED","",String.valueOf(count),"0","Board cleared",clock.getAsLong()));}
 private void record(String type,BountyEntry e,String before,String after,long now){if(settings.recordsHistory())store.record(new BountyBoardStore.HistoryEvent(type,e.getPlayer(),before,after,e.getSource(),now));}
 public List<BountyEntry> query(String player,BigDecimal min,BigDecimal max,boolean highFirst){String q=player==null?"":player.trim().toLowerCase(java.util.Locale.ROOT);List<BountyEntry> out=new ArrayList<BountyEntry>();for(BountyEntry e:store.snapshot()){if(!e.getKey().contains(q))continue;BigDecimal n=e.getAmount().getNumeric();if((min!=null||max!=null)&&n==null)continue;if(min!=null&&n.compareTo(min)<0)continue;if(max!=null&&n.compareTo(max)>0)continue;out.add(e);}Collections.sort(out,new Comparator<BountyEntry>(){public int compare(BountyEntry a,BountyEntry b){if(highFirst){BigDecimal x=a.getAmount().getNumeric(),y=b.getAmount().getNumeric();if(x==null)return y==null?0:1;if(y==null)return -1;return y.compareTo(x);}return Long.compare(b.getUpdated(),a.getUpdated());}});return Collections.unmodifiableList(out);}
}