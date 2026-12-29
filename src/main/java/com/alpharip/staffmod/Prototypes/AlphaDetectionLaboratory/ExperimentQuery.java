package com.alpharip.staffmod.alphadetectionlaboratory;

public final class ExperimentQuery { private final String text; private final ExperimentStatus status; private final int limit; public ExperimentQuery(String text,ExperimentStatus status,int limit){this.text=text;this.status=status;this.limit=limit;} public String getText(){return text;} public ExperimentStatus getStatus(){return status;} public int getLimit(){return limit;} }
