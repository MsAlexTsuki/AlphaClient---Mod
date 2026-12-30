package com.alpharip.staffmod.alphacombatcore;

public final class CombatRecordQuery { private final String text,category; private final Long from,to; private final Integer limit; public CombatRecordQuery(String text,String category,Long from,Long to,Integer limit){this.text=text;this.category=category;this.from=from;this.to=to;this.limit=limit;} public String getText(){return text;} public String getCategory(){return category;} public Long getFrom(){return from;} public Long getTo(){return to;} public Integer getLimit(){return limit;} }
