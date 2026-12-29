package com.alpharip.staffmod.alphacombatcore;

import java.util.ArrayList; import java.util.Collections; import java.util.List; import java.util.Locale;

public final class CombatRecordFilter { public List<CombatRecord> apply(List<CombatRecord> input,CombatRecordQuery q){List<CombatRecord> out=new ArrayList<CombatRecord>();if(input==null)return out;for(CombatRecord r:input){if(r==null)continue;if(q!=null&&q.getCategory()!=null&&!q.getCategory().equalsIgnoreCase(r.getCategory()))continue;if(q!=null&&q.getFrom()!=null&&r.getTimestamp()<q.getFrom())continue;if(q!=null&&q.getTo()!=null&&r.getTimestamp()>q.getTo())continue;String s=q==null||q.getText()==null?"":q.getText().toLowerCase(Locale.ROOT);if(!s.isEmpty()&&!r.getText().toLowerCase(Locale.ROOT).contains(s))continue;out.add(r);}if(q!=null&&q.getLimit()!=null&&q.getLimit()>0&&out.size()>q.getLimit())out=new ArrayList<CombatRecord>(out.subList(out.size()-q.getLimit(),out.size()));return Collections.unmodifiableList(out);} }
