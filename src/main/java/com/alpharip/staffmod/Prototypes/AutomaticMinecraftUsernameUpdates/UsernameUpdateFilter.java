package com.alpharip.staffmod.automaticminecraftusernameupdates;

import java.util.ArrayList;import java.util.Collections;import java.util.List;import java.util.Locale;
/** Filters records by account, text and inclusive time bounds. */
public final class UsernameUpdateFilter {
 public List<UsernameUpdateRecord> apply(List<UsernameUpdateRecord> records,UsernameUpdateQuery q){List<UsernameUpdateRecord> out=new ArrayList<UsernameUpdateRecord>();if(records==null)return Collections.unmodifiableList(out);String text=q==null||q.getText()==null?null:q.getText().trim().toLowerCase(Locale.ROOT);for(UsernameUpdateRecord r:records){if(r==null)continue;if(q!=null&&q.getAccountKey()!=null&&!q.getAccountKey().equals(r.getAccountKey()))continue;if(q!=null&&q.getFromInclusive()!=null&&r.getChangedAt()<q.getFromInclusive())continue;if(q!=null&&q.getToInclusive()!=null&&r.getChangedAt()>q.getToInclusive())continue;if(text!=null&&!text.isEmpty()&&!(r.getPreviousUsername()+" "+r.getCurrentUsername()+" "+r.getAccountKey()).toLowerCase(Locale.ROOT).contains(text))continue;out.add(r);}return Collections.unmodifiableList(out);}
}
