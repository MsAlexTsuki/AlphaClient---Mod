package com.alpharip.staffmod.craftabilitytooltip;
import java.io.*;import java.util.Properties;
/** Versioned local-only settings storage. */
public final class CraftabilitySettingsStorage {
 private static final int VERSION=1;
 public void load(File file,CraftabilitySettings s){
  if(file==null||s==null||!file.isFile())return; Properties p=new Properties();FileInputStream in=null;
  try{in=new FileInputStream(file);p.load(in);if(Integer.parseInt(p.getProperty("version","1"))>VERSION)return;
   s.setEnabled(Boolean.parseBoolean(p.getProperty("enabled","true")));
   s.setShowMissingIngredients(Boolean.parseBoolean(p.getProperty("showMissingIngredients","true")));
   s.setIncludeInventoryAndNearbyStorage(Boolean.parseBoolean(p.getProperty("includeInventoryAndNearbyStorage","false")));
   s.setMaximumRecipes(Integer.parseInt(p.getProperty("maximumRecipes","2")));
  }catch(Exception e){System.out.println("[AlphaClient] Could not load Craftability Tooltip settings: "+e.getMessage());}
  finally{if(in!=null)try{in.close();}catch(Exception ignored){}}
 }
 public boolean save(File file,CraftabilitySettings s){
  if(file==null||s==null)return false;File parent=file.getParentFile();if(parent!=null&&!parent.exists()&&!parent.mkdirs())return false;
  Properties p=new Properties();p.setProperty("version",String.valueOf(VERSION));p.setProperty("enabled",String.valueOf(s.isEnabled()));
  p.setProperty("showMissingIngredients",String.valueOf(s.isShowMissingIngredients()));
  p.setProperty("includeInventoryAndNearbyStorage",String.valueOf(s.isIncludeInventoryAndNearbyStorage()));
  p.setProperty("maximumRecipes",String.valueOf(s.getMaximumRecipes()));FileOutputStream out=null;
  try{out=new FileOutputStream(file);p.store(out,"AlphaClient Craftability Tooltip");return true;}
  catch(Exception e){System.out.println("[AlphaClient] Could not save Craftability Tooltip settings: "+e.getMessage());return false;}
  finally{if(out!=null)try{out.close();}catch(Exception ignored){}}
 }
}