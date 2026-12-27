package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

public final class MediaCatalogService {
 private final MediaLibraryService library;
 public MediaCatalogService(MediaLibraryService library){if(library==null)throw new IllegalArgumentException("library required");this.library=library;}
 public MediaCatalogSnapshot snapshot(){return new MediaCatalogSnapshot(library.list());}
}
