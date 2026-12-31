package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
public final class AppealAlertFormatter { private AppealAlertFormatter(){} public static String format(AppealAlert a,AppealAlertStatus s){if(a==null)return "";return "["+a.getPriority()+"] Appeal "+a.getCaseId()+": "+a.getSummary()+" ("+(s==null?"UNKNOWN":s.name())+")";} }
