package com.alpharip.staffmod.SafePointPointer;
/** Default session-local repository. */
public final class InMemorySafePointRepository implements SafePointRepository {
 private SafePoint point;
 public synchronized SafePoint get(){return point;}
 public synchronized void set(SafePoint value){if(value==null)throw new IllegalArgumentException("point");point=value;}
 public synchronized void clear(){point=null;}
}
