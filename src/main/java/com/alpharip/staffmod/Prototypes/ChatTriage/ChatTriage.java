package com.alpharip.staffmod.staffops.ideas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
/**
* Compatibility facade preserving the original Lane, Message, add, getMessages and clear API.
* The expanded routing engine is available through getController().
*/
public final class ChatTriage {
    public enum Lane {
        FACTION, SYSTEM, KILLS, STAFF, OTHER
    }
    public static final class Message {
        public final Lane lane;
        public final String text;
        public Message(Lane lane,String text) {
            this.lane=lane==null?Lane.OTHER:lane;
            this.text=text==null?"":text;
        }
    }
    private final EnumMap<Lane,List<Message>> legacy=new EnumMap<Lane,List<Message>>(Lane.class);
    private final com.alpharip.staffmod.chattriage.TriageService service=
    com.alpharip.staffmod.chattriage.TriageService.createDefault();
    private final com.alpharip.staffmod.chattriage.TriageController controller=
    new com.alpharip.staffmod.chattriage.TriageController(service);
    private long sequence;
    public ChatTriage() {
        for(Lane lane:Lane.values())legacy.put(lane,new ArrayList<Message>());
    }
    public synchronized void add(Message message) {
        if(message==null)return;
        legacy.get(message.lane).add(message);
        controller.route("legacy-"+(++sequence),message.text,"","legacy",System.currentTimeMillis(),true);
    }
    public synchronized List<Message> getMessages(Lane lane) {
        return Collections.unmodifiableList(new ArrayList<Message>(legacy.get(lane==null?Lane.OTHER:lane)));
    }
    public synchronized void clear() {
        for(List<Message> values:legacy.values())values.clear();
        controller.clear();
    }
    public com.alpharip.staffmod.chattriage.TriageController getController() {
        return controller;
    }
}
