package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;import java.util.Collections;import java.util.List;
public final class MovementSampleWindow {
 public List<MovementAnalyzer.Sample> between(MovementSnapshot snapshot,long startInclusive,long endInclusive){List<MovementAnalyzer.Sample> out=new ArrayList<MovementAnalyzer.Sample>();if(snapshot==null||endInclusive<startInclusive)return Collections.unmodifiableList(out);
  for(MovementAnalyzer.Sample s:snapshot.getSamples())if(s!=null&&s.getTimestampMillis()>=startInclusive&&s.getTimestampMillis()<=endInclusive)out.add(s);return Collections.unmodifiableList(out);}
}