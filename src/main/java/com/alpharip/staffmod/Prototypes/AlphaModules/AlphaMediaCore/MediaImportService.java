package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

import java.util.ArrayList;
import java.util.List;
/** Converts export-shaped records into catalog items; no filesystem parsing is performed. */
public final class MediaImportService {
 public List<MediaItem> validateAndConvert(List<MediaExportRecord> records,long importedAt){List<MediaItem> out=new ArrayList<MediaItem>();if(records==null)return out;for(MediaExportRecord r:records){if(r==null)continue;MediaType type;MediaVisibility visibility;try{type=MediaType.valueOf(r.getType());visibility=MediaVisibility.valueOf(r.getVisibility());}catch(Exception ex){throw new IllegalArgumentException("invalid media type or visibility for "+r.getId());}out.add(new MediaItem(r.getId(),r.getTitle(),r.getDescription(),r.getAuthor(),r.getSource(),type,visibility,r.getTags(),importedAt,importedAt));}return out;}
}
