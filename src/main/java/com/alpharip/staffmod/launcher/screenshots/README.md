# Alpha Launcher — Screenshots prototype

This is a standalone UI prototype for a future native Alpha Launcher Screenshots page. It is intentionally stored beside `staffops` in the ideas branch and is not connected to Alpha Launcher production code.

## Prototype features
- Import local image files with the file picker or drag and drop.
- Search imported screenshots by filename.
- Sort by newest, oldest, or filename.
- Open a larger preview and remove an item from the current prototype session.
- Open the actual local image in a browser tab.

## Boundaries
- Uses browser file access only after the user selects files.
- Does not scan the Minecraft screenshots directory automatically.
- Does not write, rename, delete, or upload files on disk.
- Does not use Supabase or any backend.
- Imported files are held in memory for the current page session only.

## Future native Launcher integration
A production implementation would need a Tauri command to resolve the selected Minecraft/game directory, enumerate supported image files, return safe file metadata and thumbnail paths, and open files/folders through the operating system. Any delete or rename operation should require explicit user action and confirmation.
 
Open `index.html` in a browser to view the prototype.
