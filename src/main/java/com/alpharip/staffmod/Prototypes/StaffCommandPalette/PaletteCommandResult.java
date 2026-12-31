package com.alpharip.staffmod.StaffCommandPalette;
public final class PaletteCommandResult {
 public enum Status { SUCCESS,REJECTED,FAILED }private final Status status;private final String message;
 private PaletteCommandResult(Status s,String m){status=s;message=m==null?"":m;}
 public static PaletteCommandResult success(String m){return new PaletteCommandResult(Status.SUCCESS,m);}public static PaletteCommandResult rejected(String m){return new PaletteCommandResult(Status.REJECTED,m);}public static PaletteCommandResult failed(String m){return new PaletteCommandResult(Status.FAILED,m);}
 public Status getStatus(){return status;}public String getMessage(){return message;}public boolean isSuccess(){return status==Status.SUCCESS;}
}