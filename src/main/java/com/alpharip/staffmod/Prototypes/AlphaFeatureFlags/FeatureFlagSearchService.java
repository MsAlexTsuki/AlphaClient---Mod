package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.ArrayList;
import java.util.List;
public final class FeatureFlagSearchService {
    public List<FeatureFlag> search(FeatureFlagRegistry registry,FeatureFlagService service,FeatureFlagSearchQuery query){
        if(registry==null||service==null||query==null)throw new IllegalArgumentException("search inputs required");
        List<FeatureFlag> out=new ArrayList<FeatureFlag>();
        for(FeatureFlag f:registry.all()){
            boolean match=query.getText().isEmpty()||f.getKey().toLowerCase(java.util.Locale.ROOT).contains(query.getText())||f.getName().toLowerCase(java.util.Locale.ROOT).contains(query.getText())||f.getDescription().toLowerCase(java.util.Locale.ROOT).contains(query.getText());
            if(match&&query.getCategory()!=null&&f.getCategory()!=query.getCategory())match=false;
            if(match&&query.getState()!=null&&service.isEnabled(f.getKey())!=(query.getState()==FeatureFlagState.ENABLED))match=false;
            if(match)out.add(f);
        } return out;
    }
}
