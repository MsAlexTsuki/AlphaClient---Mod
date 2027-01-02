package com.alpharip.staffmod.chattimerhud;
import java.util.List;
/** Adapter boundary; implementations read existing timer systems without owning them. */
public interface ChatTimerHudDataSource {
    List<ChatTimerHudTimerData> getTimers();
}
