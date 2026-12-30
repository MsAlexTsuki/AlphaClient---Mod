package com.alpharip.staffmod.clickintervalanalyzer;
import java.util.Locale;
public final class ClickIntervalQuery {
 private final String idContains;
 public ClickIntervalQuery(String idContains){this.idContains=idContains==null?"":idContains.trim().toLowerCase(Locale.ROOT);}
 public String getIdContains(){return idContains;}
}