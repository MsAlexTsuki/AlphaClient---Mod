package com.alpharip.staffmod.chatwordfilter;
import java.util.ArrayList; import java.util.Collections; import java.util.Comparator; import java.util.List;
public final class WordFilterService {
    private final WordFilterRepository rules; private final WordFilterRecordRepository records; private WordFilterSettings settings;
    private final WordFilterMatcher matcher=new WordFilterMatcher(); private final WordFilterRuleValidator validator=new WordFilterRuleValidator();
    public WordFilterService(WordFilterSettings settings,WordFilterRepository rules,WordFilterRecordRepository records){
        if(settings==null||rules==null||records==null)throw new IllegalArgumentException("Settings and repositories are required.");
        WordFilterSettingsValidation v=new WordFilterSettingsValidator().validate(settings);if(!v.isValid())throw new IllegalArgumentException(v.getErrors().toString());
        this.settings=settings;this.rules=rules;this.records=records;
    }
    public synchronized WordFilterResultCode addRule(WordFilterRule rule){
        String error=validator.validate(rule);if(error!=null)return WordFilterResultCode.INVALID_RULE;
        if(rules.size()>=settings.getMaxRules())return WordFilterResultCode.RULE_LIMIT;
        return rules.add(rule)?WordFilterResultCode.PROCESSED:WordFilterResultCode.DUPLICATE_RULE;
    }
    public synchronized boolean removeRule(String id){return rules.remove(id);}
    public synchronized WordFilterDecision process(WordFilterRequest request){
        if(request==null||request.getText()==null||request.getText().length()>settings.getMaxInputLength())return decision(WordFilterResultCode.INVALID_REQUEST,"",false,Collections.<WordFilterMatch>emptyList());
        String original=request.getText();
        if(!settings.isEnabled())return decision(WordFilterResultCode.DISABLED,original,true,Collections.<WordFilterMatch>emptyList());
        List<WordFilterRule> ordered=new ArrayList<WordFilterRule>(rules.getAll());
        Collections.sort(ordered,new Comparator<WordFilterRule>(){public int compare(WordFilterRule a,WordFilterRule b){return Integer.compare(b.getPriority(),a.getPriority());}});
        for(WordFilterRule rule:ordered){if(!rule.isEnabled())continue;WordFilterMatch match=matcher.find(original,rule);if(match==null)continue;
            List<WordFilterMatch> found=Collections.singletonList(match); String output=original; boolean display=true; WordFilterResultCode code;
            switch(rule.getAction()){
                case BLOCK: display=false;code=WordFilterResultCode.BLOCKED;break;
                case FLAG: code=WordFilterResultCode.FLAGGED;break;
                case ALLOW: code=WordFilterResultCode.ALLOWED;break;
                case REPLACE:
                    output=original.substring(0,match.getStart())+rule.getReplacement()+original.substring(match.getEnd());
                    code=WordFilterResultCode.REPLACED;break;
                default: code=WordFilterResultCode.NO_MATCH;
            }
            records.add(new WordFilterRecord(request.getTimestamp(),request.getSender(),request.getSource(),original,rule.getId(),rule.getAction().name()),settings.getMaxRecords());
            return new WordFilterDecision(code,original,output,"Matched rule "+rule.getId(),found,display);
        }
        return decision(WordFilterResultCode.NO_MATCH,original,true,Collections.<WordFilterMatch>emptyList());
    }
    private WordFilterDecision decision(WordFilterResultCode code,String text,boolean display,List<WordFilterMatch> matches){return new WordFilterDecision(code,text,text,code.name(),matches,display);}
    public synchronized void setEnabled(boolean enabled){settings=new WordFilterSettings(enabled,settings.getMaxRules(),settings.getMaxInputLength(),settings.getMaxRecords());}
    public synchronized WordFilterSettings getSettings(){return settings;}
    public synchronized WordFilterSnapshot snapshot(){return new WordFilterSnapshot(settings,rules.getAll(),records.getAll());}
    public synchronized List<WordFilterRecord> search(WordFilterRecordQuery q){return new WordFilterRecordSearchService().search(records.getAll(),q);}
    public synchronized void clearRecords(){records.clear();}
    public synchronized void clearRules(){rules.clear();}
}