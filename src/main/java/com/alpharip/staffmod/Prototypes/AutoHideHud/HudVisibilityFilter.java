package com.alpharip.staffmod.autohidehud;

import java.util.ArrayList; import java.util.Collections; import java.util.List; import java.util.Locale;

public final class HudVisibilityFilter {
    public List<HudVisibilityRule> filter(List<HudVisibilityRule> rules,HudVisibilityQuery q){List<HudVisibilityRule> out=new ArrayList<HudVisibilityRule>();if(rules==null)return out;for(HudVisibilityRule r:rules){if(r==null)continue;if(q!=null&&q.getEnabled()!=null&&q.getEnabled().booleanValue()!=r.isEnabled())continue;if(q!=null&&q.getSignalKey()!=null&&!q.getSignalKey().equals(r.getSignalKey()))continue;if(q!=null&&q.getText()!=null){String hay=(r.getId()+" "+r.getDescription()).toLowerCase(Locale.ROOT);if(!hay.contains(q.getText().toLowerCase(Locale.ROOT)))continue;}out.add(r);}return Collections.unmodifiableList(out);}
}
