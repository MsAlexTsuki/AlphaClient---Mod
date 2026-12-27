package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class MediaExportService {
 public List<MediaExportRecord> createSnapshot(List<MediaItem> items){List<MediaExportRecord> out=new ArrayList<MediaExportRecord>();if(items!=null)for(MediaItem item:items)if(item!=null)out.add(new MediaExportRecord(item));return Collections.unmodifiableList(out);}
}
