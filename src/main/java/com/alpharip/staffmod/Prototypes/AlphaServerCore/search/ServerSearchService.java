package com.alpharip.staffmod.Prototypes.AlphaServerCore.search;
import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerRecord;import java.util.ArrayList;import java.util.Collections;import java.util.Comparator;import java.util.List;
public final class ServerSearchService {
 public List<ServerRecord> search(List<ServerRecord> source,ServerQuery query,ServerSortOrder sort){
  if(source==null||query==null)throw new IllegalArgumentException("source and query required");
  List<ServerRecord> out=new ArrayList<ServerRecord>();
  for(ServerRecord s:source){if(s==null)continue;if(query.getEnabledOnly()!=null&&s.isEnabled()!=query.getEnabledOnly())continue;
   if(!query.getTag().isEmpty()&&!s.getTags().contains(query.getTag()))continue;
   String hay=(s.getName()+" "+s.getAddress()+" "+s.getDescription()).toLowerCase(java.util.Locale.ROOT);
   if(query.getText().isEmpty()||hay.contains(query.getText()))out.add(s);
  }
  final ServerSortOrder order=sort==null?ServerSortOrder.NAME_ASC:sort;
  Collections.sort(out,new Comparator<ServerRecord>(){public int compare(ServerRecord a,ServerRecord b){
   if(order==ServerSortOrder.ADDRESS_ASC)return a.getAddress().compareToIgnoreCase(b.getAddress());
   int c=a.getName().compareToIgnoreCase(b.getName());return order==ServerSortOrder.NAME_DESC?-c:c;
  }});
  return Collections.unmodifiableList(out);
 }
}
