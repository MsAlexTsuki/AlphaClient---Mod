package com.alpharip.staffmod.Prototypes.AlphaFriends;

import java.util.ArrayList;
import java.util.List;
public final class FriendNotificationService {
    private final List<FriendOnlineListener> listeners=new ArrayList<FriendOnlineListener>();
    public synchronized void subscribe(FriendOnlineListener listener){if(listener!=null&&!listeners.contains(listener))listeners.add(listener);}
    public synchronized void unsubscribe(FriendOnlineListener listener){listeners.remove(listener);}
    public void publish(Friend friend,FriendPresence presence){if(friend==null||presence==null)return;List<FriendOnlineListener> copy;synchronized(this){copy=new ArrayList<FriendOnlineListener>(listeners);}for(FriendOnlineListener l:copy)l.onFriendOnline(friend,presence);}
}
