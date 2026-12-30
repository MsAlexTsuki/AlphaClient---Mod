package com.alpharip.staffmod.Prototypes.Back;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** Non-mutating case-insensitive record search. */
public final class BackFilter {
 public List<BackRecord> apply(List<BackRecord> records,BackQuery query){List<BackRecord> out=new ArrayList<BackRecord>();if(records==null||query==null)return Collections.unmodifiableList(out);for(BackRecord r:records){if(r!=null&&(query.getText().isEmpty()||r.getText().toLowerCase(java.util.Locale.ROOT).contains(query.getText()))){out.add(r);if(out.size()>=query.getLimit())break;}}return Collections.unmodifiableList(out);}
}