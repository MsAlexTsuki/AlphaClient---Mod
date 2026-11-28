package com.alpharip.staffmod.SafePointPointer;
import java.io.*; import java.nio.file.Files; import java.nio.file.StandardCopyOption; import java.util.Properties;
/** Versioned local-only persistence. The caller supplies the file location explicitly. */
public final class SafePointStorage {
 private static final String VERSION="1";
 public void save(File file,SafePoint point)throws IOException{
  if(file==null||point==null)throw new IllegalArgumentException("file and point are required");
  File parent=file.getAbsoluteFile().getParentFile();if(parent!=null&&!parent.exists()&&!parent.mkdirs()&&!parent.isDirectory())throw new IOException("Could not create safe-point directory");
  Properties p=new Properties();p.setProperty("version",VERSION);p.setProperty("world",point.getWorld());p.setProperty("x",Integer.toString(point.getX()));p.setProperty("y",Integer.toString(point.getY()));p.setProperty("z",Integer.toString(point.getZ()));
  File temp=new File(file.getAbsolutePath()+".tmp");try(FileOutputStream out=new FileOutputStream(temp)){p.store(out,"Alpha Safe Point Pointer");}
  try{Files.move(temp.toPath(),file.toPath(),StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(IOException atomic){try{Files.move(temp.toPath(),file.toPath(),StandardCopyOption.REPLACE_EXISTING);}catch(IOException fallback){fallback.addSuppressed(atomic);throw fallback;}}
 }
 public SafePoint load(File file)throws IOException{
  if(file==null||!file.isFile())return null;Properties p=new Properties();try(FileInputStream in=new FileInputStream(file)){p.load(in);}
  if(!VERSION.equals(p.getProperty("version")))throw new IOException("Unsupported safe-point data version");
  try{return new SafePoint(p.getProperty("world"),Integer.parseInt(p.getProperty("x")),Integer.parseInt(p.getProperty("y")),Integer.parseInt(p.getProperty("z")));}catch(RuntimeException bad){throw new IOException("Invalid safe-point data",bad);}
 }
 public void delete(File file)throws IOException{if(file!=null&&file.exists()&&!file.delete())throw new IOException("Could not delete safe-point data");}
}
