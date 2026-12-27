package com.alpharip.staffmod.Prototypes.AlphaMediaCore;

public final class MediaLibraryOverviewService {
 private final MediaLibraryService library;private final MediaFavoriteService favorites;
 public MediaLibraryOverviewService(MediaLibraryService library,MediaFavoriteService favorites){if(library==null||favorites==null)throw new IllegalArgumentException("dependencies required");this.library=library;this.favorites=favorites;}
 public MediaLibraryStatistics snapshot(){return new MediaLibraryStatistics(library.list(),favorites.list().size());}
}
