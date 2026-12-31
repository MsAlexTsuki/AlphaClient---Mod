package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import java.io.*;import java.nio.file.*;import java.util.*;
/** Versioned local properties storage; caller supplies the exact path. */
public final class TeamRosterStorage {
 private static final String VERSION="1";
 public void save(Path path,List<TeamRosterMember> members)throws TeamRosterStorageException{
  if(path==null||members==null)throw new IllegalArgumentException("path and members required");
  Path target=path.toAbsolutePath(),parent=target.getParent(),temp=null;
  try{
   if(parent!=null)Files.createDirectories(parent);Properties p=new Properties();
   p.setProperty("version",VERSION);p.setProperty("count",String.valueOf(members.size()));
   for(int i=0;i<members.size();i++){TeamRosterMember m=members.get(i);String k="member."+i+".";
    p.setProperty(k+"id",enc(m.getId()));p.setProperty(k+"name",enc(m.getName()));
    p.setProperty(k+"team",enc(m.getTeam()));p.setProperty(k+"role",enc(m.getRole()));}
   String prefix=target.getFileName()==null?"team-roster":target.getFileName().toString();
   while(prefix.length()<3)prefix+="_";
   temp=Files.createTempFile(parent,prefix,".tmp");
   try(OutputStream out=Files.newOutputStream(temp)){p.store(out,"Alpha Team Roster - local data");}
   try{Files.move(temp,target,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}
   catch(AtomicMoveNotSupportedException ex){Files.move(temp,target,StandardCopyOption.REPLACE_EXISTING);}
  }catch(IOException ex){throw new TeamRosterStorageException("Could not save team roster",ex);}
  finally{if(temp!=null)try{Files.deleteIfExists(temp);}catch(IOException ignored){}}
 }
 public List<TeamRosterMember> load(Path path)throws TeamRosterStorageException{
  if(path==null)throw new IllegalArgumentException("path");if(!Files.exists(path))return new ArrayList<TeamRosterMember>();
  Properties p=new Properties();
  try(InputStream in=Files.newInputStream(path)){p.load(in);
   if(!VERSION.equals(p.getProperty("version")))throw new TeamRosterStorageException("Unsupported storage version");
   int count=Integer.parseInt(p.getProperty("count","0"));if(count<0||count>10000)throw new IllegalArgumentException("Invalid entry count");
   List<TeamRosterMember> result=new ArrayList<TeamRosterMember>();
   for(int i=0;i<count;i++){String k="member."+i+".";result.add(new TeamRosterMember(dec(p.getProperty(k+"id")),
    dec(p.getProperty(k+"name")),dec(p.getProperty(k+"team")),dec(p.getProperty(k+"role"))));}
   return result;
  }catch(IOException|IllegalArgumentException ex){throw new TeamRosterStorageException("Could not load team roster",ex);}
 }
 private static String enc(String s){return Base64.getUrlEncoder().withoutPadding().encodeToString(s.getBytes(java.nio.charset.StandardCharsets.UTF_8));}
 private static String dec(String s){if(s==null)throw new IllegalArgumentException("Missing roster field");return new String(Base64.getUrlDecoder().decode(s),java.nio.charset.StandardCharsets.UTF_8);}
}
