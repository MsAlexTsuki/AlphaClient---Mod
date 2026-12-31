package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterAlertService {
    public List<BlockCounterAlert>evaluate(BlockCounterAggregate current, BlockCounterAggregate previous, BlockCounterSettings settings, long now) {
        List<BlockCounterAlert>out=new ArrayList<BlockCounterAlert>();
        if(current==null||previous==null||settings==null||!settings.showAlerts()||settings.getWarningThreshold()<=0)return out;
        for(Map.Entry<String, Integer>e:current.getByItem().entrySet()) {
            int old=previous.getByItem().containsKey(e.getKey())?previous.getByItem().get(e.getKey()):0;
            if(old>settings.getWarningThreshold()&&e.getValue()<=settings.getWarningThreshold())out.add(new BlockCounterAlert(e.getKey(), "Block count reached warning threshold.", e.getValue(), now));
        }
        return Collections.unmodifiableList(out);
    }
}
