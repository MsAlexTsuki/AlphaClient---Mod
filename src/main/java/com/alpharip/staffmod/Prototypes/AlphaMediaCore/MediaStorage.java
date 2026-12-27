package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.List;
public interface MediaStorage {void save(MediaItem item);MediaItem find(String id);List<MediaItem> findAll();boolean delete(String id);}
