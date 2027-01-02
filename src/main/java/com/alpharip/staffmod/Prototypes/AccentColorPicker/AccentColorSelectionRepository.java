package com.alpharip.staffmod.accentcolorpicker;

import java.util.List;

public interface AccentColorSelectionRepository {
    String getSelectedId();
    void setSelectedId(String id);
    void addRecent(String id, int capacity);
    List<String> getRecentIds();
    void setFavorite(String id, boolean favorite);
    boolean isFavorite(String id);
    List<String> getFavoriteIds();
}