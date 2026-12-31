package com.alpharip.staffmod.prototypes.bountyboard;
import java.util.regex.Matcher;
/** Parses chat lines using only explicitly configured patterns. */
public final class BountyChatParser {
 private final BountyPatternRegistry registry;public BountyChatParser(BountyPatternRegistry r){if(r==null)throw new IllegalArgumentException("Registry required.");registry=r;}
 public BountyParseResult parse(String line){if(line==null||line.trim().isEmpty())return BountyParseResult.of("INVALID_INPUT","Chat line is empty.");for(BountyPattern p:registry.snapshot()){if(!p.isEnabled())continue;Matcher m=p.compiled().matcher(line);if(!m.find())continue;String player=m.group(1).trim(),amount=m.group(2).trim();if(player.isEmpty()||amount.isEmpty())continue;try{return BountyParseResult.matched(p.getId(),player,new BountyAmount(amount),line);}catch(IllegalArgumentException ex){return BountyParseResult.of("INVALID_INPUT",ex.getMessage());}}return BountyParseResult.of("NO_MATCH","No configured pattern matched.");}
}