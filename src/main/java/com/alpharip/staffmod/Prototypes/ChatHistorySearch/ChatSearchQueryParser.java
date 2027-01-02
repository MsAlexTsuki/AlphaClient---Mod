package com.alpharip.staffmod.chathistorysearch;
import java.util.*;
/** Parses phrases, field prefixes, modifiers, negation and OR; AND is the default. */
public final class ChatSearchQueryParser  {
    public ChatSearchQuery parse(String input,boolean caseSensitive,int limit) {
        List<String> tokens=tokenize(input);
        List<ChatSearchTerm> terms=new ArrayList<ChatSearchTerm>();
        ChatSearchJoin join=ChatSearchJoin.AND;
        for(String raw:tokens) {
            if("OR".equalsIgnoreCase(raw)) {
                join=ChatSearchJoin.OR;
                continue;
            }
            boolean neg=raw.startsWith("-");
            if(neg)raw=raw.substring(1);
            ChatSearchField field=ChatSearchField.ANY;
            int colon=raw.indexOf(':');
            if(colon>0) {
                String f=raw.substring(0,colon).toLowerCase(Locale.ROOT);
                if("text".equals(f))field=ChatSearchField.TEXT;
                else if("source".equals(f))field=ChatSearchField.SOURCE;
                else if("sender".equals(f))field=ChatSearchField.SENDER;
                else throw new IllegalArgumentException("Unknown field: "+f);
                raw=raw.substring(colon+1);
            }
            ChatSearchMode mode=ChatSearchMode.CONTAINS;
            if(raw.startsWith("=")) {
                mode=ChatSearchMode.EXACT;
                raw=raw.substring(1);
            }
            else if(raw.startsWith("^")) {
                mode=ChatSearchMode.PREFIX;
                raw=raw.substring(1);
            }
            else if(raw.startsWith("~")) {
                mode=ChatSearchMode.REGEX;
                raw=raw.substring(1);
            }
            if(raw.isEmpty())throw new IllegalArgumentException("Empty search term.");
            terms.add(new ChatSearchTerm(raw,field,mode,join,neg,caseSensitive));
            join=ChatSearchJoin.AND;
        }
        if(terms.isEmpty())throw new IllegalArgumentException("Query has no terms.");
        return new ChatSearchQuery(terms,0,Long.MAX_VALUE,false,limit);
    }
    private List<String> tokenize(String input) {
        if(input==null||input.trim().isEmpty())return Collections.emptyList();
        List<String> out=new ArrayList<String>();
        StringBuilder b=new StringBuilder();
        boolean quote=false;
        for(int i=0;i<input.length();i++) {
            char c=input.charAt(i);
            if(c=='"') {
                quote=!quote;
            }
            else if(Character.isWhitespace(c)&&!quote) {
                if(b.length()>0) {
                    out.add(b.toString());
                    b.setLength(0);
                }
            }
            else b.append(c);
        }
        if(quote)throw new IllegalArgumentException("Unclosed quoted phrase.");
        if(b.length()>0)out.add(b.toString());
        return out;
    }
}
