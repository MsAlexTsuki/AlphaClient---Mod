package com.alpharip.staffmod.chatemojishortcodes;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/** Single-pass parser; replacement values are literal and never recursively parsed. */
public final class EmojiShortcodeParser {
    public EmojiShortcodeParseResult parse(String input,Map<String,EmojiShortcode> definitions,EmojiShortcodeSettings settings){
        if(settings==null)throw new IllegalArgumentException("settings cannot be null");
        if(!settings.isEnabled())return result(EmojiShortcodeResultCode.DISABLED,input,input,new ArrayList<EmojiShortcodeMatch>(),"Shortcodes are disabled");
        if(input==null||input.trim().isEmpty())return result(EmojiShortcodeResultCode.INVALID_INPUT,input,input,new ArrayList<EmojiShortcodeMatch>(),"Input cannot be blank");
        if(input.length()>settings.getMaximumInputLength())return result(EmojiShortcodeResultCode.INPUT_TOO_LONG,input,input,new ArrayList<EmojiShortcodeMatch>(),"Input exceeds the configured limit");
        if(definitions==null||definitions.isEmpty())return result(EmojiShortcodeResultCode.NO_REPLACEMENTS,input,input,new ArrayList<EmojiShortcodeMatch>(),"The shortcode catalogue is empty");
        StringBuilder output=new StringBuilder(input.length());
        List<EmojiShortcodeMatch> matches=new ArrayList<EmojiShortcodeMatch>();
        int cursor=0;
        while(cursor<input.length()){
            int start=input.indexOf(':',cursor);
            if(start<0){output.append(input.substring(cursor));break;}
            output.append(input.substring(cursor,start));
            int end=input.indexOf(':',start+1);
            if(end<0){output.append(input.substring(start));break;}
            String raw=input.substring(start+1,end);
            String key=EmojiShortcode.normalizeKey(raw);
            if(key==null||(settings.isRequireBoundaries()&&!hasBoundaries(input,start,end+1))){
                output.append(input.substring(start,end+1));cursor=end+1;continue;
            }
            EmojiShortcode definition=find(definitions,key,raw,settings.isCaseSensitive());
            if(definition==null){if(settings.isPreserveUnknown())output.append(input.substring(start,end+1));}
            else{output.append(definition.getValue());matches.add(new EmojiShortcodeMatch(definition,start,end+1));}
            cursor=end+1;
        }
        String converted=output.toString();
        return result(matches.isEmpty()?EmojiShortcodeResultCode.NO_REPLACEMENTS:EmojiShortcodeResultCode.SUCCESS,
                input,converted,matches,matches.size()+" shortcode(s) replaced");
    }
    private static EmojiShortcode find(Map<String,EmojiShortcode> definitions,String key,String raw,boolean caseSensitive){
        if(!caseSensitive)return definitions.get(key);
        for(EmojiShortcode value:definitions.values())if(value.getKey().equals(raw))return value;
        return null;
    }
    private static boolean hasBoundaries(String text,int start,int end){
        boolean left=start==0||!word(text.charAt(start-1));
        boolean right=end==text.length()||!word(text.charAt(end));
        return left&&right;
    }
    private static boolean word(char value){return Character.isLetterOrDigit(value)||value=='_';}
    private static EmojiShortcodeParseResult result(EmojiShortcodeResultCode code,String in,String out,List<EmojiShortcodeMatch> matches,String message){
        return new EmojiShortcodeParseResult(code,in,out,matches,message);
    }
}