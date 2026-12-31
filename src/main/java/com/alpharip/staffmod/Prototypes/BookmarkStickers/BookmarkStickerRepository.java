package com.alpharip.staffmod.prototypes.bookmarkstickers;

import java.util.Map;

public interface BookmarkStickerRepository {
 String getStickerId(String bookmarkId);
 boolean assign(StickerAssignment assignment);
 StickerAssignment remove(String bookmarkId,long removedAt);
 Map<String,StickerAssignment> snapshot();
}