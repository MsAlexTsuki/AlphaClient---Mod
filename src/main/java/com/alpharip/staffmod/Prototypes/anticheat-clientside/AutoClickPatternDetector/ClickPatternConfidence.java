package com.alpharip.staffmod.autoclickpatterndetector;
/** Sample sufficiency only; never a probability that a player is cheating. */
public final class ClickPatternConfidence{
 private final int score;private final String explanation;
 public ClickPatternConfidence(int score,String explanation){this.score=Math.max(0,Math.min(100,score));this.explanation=explanation;}
 public int getScore(){return score;}public String getExplanation(){return explanation;}
 public static ClickPatternConfidence fromSamples(int samples,int minimum){if(minimum<=0)return new ClickPatternConfidence(0,"Invalid minimum sample requirement.");return new ClickPatternConfidence((int)Math.min(100L,(long)samples*100L/minimum),samples<minimum?"More timestamps are required.":"Configured minimum sample count reached.");}
}