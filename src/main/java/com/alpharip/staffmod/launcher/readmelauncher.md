# Alpha Launcher — Ideas and Prototype Inventory

This document records the launcher-related prototype material currently present in the `launcher/` directory on the `mod-ideas` branch. It describes the checked-in source files and their current boundaries. It does **not** describe production Alpha Launcher functionality.

## Scope and current status

The directory currently contains two independent prototype groups:

1. `alphagames-ideas/` — ten standalone browser mini-game concepts.
2. `screenshots/` — one standalone browser UI concept for a future native Screenshots page.

These are idea-branch assets. They are not integrated into the production Alpha Launcher (Tauri/Rust/React application), and the presence of a prototype does not establish that it has been built into, registered in, or tested inside the Launcher.

## 1. Alpha Games

**Location:** `src/main/java/com/alpharip/staffmod/launcher/alphagames-ideas/`

Each game is a separate `index.html` file and can be opened directly in a modern browser. The games are UI/gameplay experiments, not native Launcher pages.

| Prototype | Existing gameplay in the checked-in source | Local data / persistence |
|---|---|---|
| **Alpha Clash** | Rank-card battle against a CPU opponent. The player and CPU start with 30 HP; the player selects from a four-card hand, and card power plus a random amount determines damage. The rank-card pool includes the Alpha rank names represented in the prototype. | No saved progress is present in the inspected source. |
| **Alpha Fishing** | Timed fishing loop: cast, wait for a bite, then press the hook action before the bite window expires. Includes six fish entries with rarity/chance values, caught count, and a Fish Book collection view. | Fish collection and total caught count are stored in browser `localStorage`. |
| **Alpha Heist** | Code-breaking vault game. Generates a four-digit code with unique digits and allows up to eight attempts. Each guess reports exact-position and correct-but-misplaced digit counts. | Round state and attempt history are held in page memory; no persistent save was found in the inspected source. |
| **Alpha Memory** | Memory matching game with eight symbol pairs. Tracks moves and matched pairs; the displayed reward decreases as the move count rises. | Round state is held in page memory; no persistent save was found in the inspected source. |
| **Alpha Miner** | 6×6 mining grid with coin tiles and TNT hazards. The player can cash out accumulated round points; hitting TNT ends the round and loses unbanked points. | Best score is stored in browser `localStorage`; the active grid and round are page state. |
| **Alpha Quiz** | Daily five-question multiple-choice round. The checked-in question bank includes Alpha rank order, Minecraft version, and questions about the other mini-games. The source includes a perfect-round bonus. | Daily completion/result is keyed by date in browser `localStorage`. |
| **Alpha Race** | Two modes: a four-racer betting race and a player-controlled driving course. Betting validates the stake against a demo wallet; the selected winner receives a 3× stake payout. The driving mode supports left/right steering, obstacles, crashes, and a finish reward. | The demo wallet uses browser `localStorage` key `alphaGamesDemoCoins`, initially 500. This is prototype-only currency. |
| **Alpha Reflex** | Reaction-time challenge with a randomized wait before the target becomes clickable. The source defines five attempts per daily challenge and records reaction timing. | Daily best is stored in browser `localStorage`, keyed by date. |
| **Alpha Tower** | Timing/stacking game. A moving block travels across the screen and the player drops it onto the tower; overlap determines the remaining block width and the tower score/floor count. Supports a keyboard drop action and restart. | Current tower state is held in page memory; no persistent save was found in the inspected source. |
| **Alpha Tycoon** | Idle shop-management concept. Purchase six storefront upgrades to increase coins-per-second, collect accumulated earnings, and calculate capped offline earnings on return. | Shop balance, purchased upgrades, and timing data are stored in browser `localStorage` key `alphaTycoonSave`. |

### Alpha Games file layout

```text
alphagames-ideas/
├── README.md
├── AlphaClash/index.html
├── AlphaFishing/index.html
├── AlphaHeist/index.html
├── AlphaMemory/index.html
├── AlphaMiner/index.html
├── AlphaQuiz/index.html
├── AlphaRace/index.html
├── AlphaReflex/index.html
├── AlphaTower/index.html
└── AlphaTycoon/index.html
```

### Alpha Games boundaries

- No Supabase connection or other backend/network integration is present in the documented prototype group.
- No production Launcher integration, Tauri command, native navigation registration, authentication flow, or payment flow is present in these standalone game files.
- All coin amounts and rewards are illustrative prototype points. They are not real AlphaCoins, cannot be redeemed, and do not change a user's AlphaCoins balance.
- Alpha Race's `alphaGamesDemoCoins` balance is a browser-local demo balance, not a shared wallet or the real AlphaCoins account balance.
- Browser `localStorage` data belongs to the browser profile and origin used to open the prototypes; it is not synchronized with the Launcher or between users.
- Opening a game directly in a browser is the documented way to view it. Native Launcher behavior has not been established by these files.

## 2. Screenshots page

**Location:** `src/main/java/com/alpharip/staffmod/launcher/screenshots/`

This is a standalone browser UI prototype for a possible native Alpha Launcher Screenshots page.

### Existing interface and behavior

- Dark Alpha Launcher-inspired layout with a library sidebar and Screenshots page.
- Import local image files using the file picker.
- Drag and drop image files onto the drop zone.
- Search imported items by filename.
- Sort by newest, oldest, or filename.
- Display a screenshot count and image gallery.
- Open a larger image preview, close it with the close control or Escape, and open the original image in a browser tab.
- Remove imported items from the current view only by ending the page session; there is no disk-delete control in the inspected UI.

### Screenshots file layout

```text
screenshots/
├── README.md
├── index.html
├── app.js
└── styles.css
```

### Screenshots boundaries

- The user must select or drop the image files; the prototype does not scan the Minecraft screenshots directory automatically.
- Imported images are represented with browser object URLs and held in memory for the current page session.
- It does not write, rename, delete, or upload files on disk.
- It does not use Supabase or another backend.
- It does not contain a native Tauri command to resolve the Minecraft/game directory, enumerate screenshot files, or provide native thumbnail paths.
- The prototype's `Open original` action opens the selected browser-local object URL in a new browser tab; it is not an operating-system file reveal action.

### Work required for a native Launcher implementation

The existing Screenshots README identifies the following native integration work as future work, not implemented functionality:

1. Add a Tauri command that resolves the selected Minecraft/game directory.
2. Enumerate supported image files in the screenshots directory.
3. Return safe file metadata and thumbnail paths to the UI.
4. Provide an operating-system action for opening files or folders.
5. Require explicit user action and confirmation before any future delete or rename operation.

## 3. Launcher integration status

| Area | Status based on the inspected `mod-ideas` files |
|---|---|
| Ten browser mini-game concepts | **Present** as standalone HTML prototypes. |
| Screenshots browser UI | **Present** as HTML/CSS/JavaScript prototype. |
| Native Alpha Launcher navigation/pages | **Not present** in this prototype directory. |
| Tauri/Rust commands for the games | **Not present** in this prototype directory. |
| Tauri/Rust filesystem commands for Screenshots | **Not present** in this prototype directory. |
| Real AlphaCoins wallet/payment integration | **Not present**; game coin values are demo-only. |
| Supabase/backend integration | **Not present** in these prototypes. |
| Production build and in-Launcher runtime verification | **Not verified** by this source inspection. |

## 4. Verification boundary

This README was prepared from the files currently present under `launcher/` on branch `mod-ideas`, including the ten game HTML files and the Screenshots HTML, JavaScript, CSS, and accompanying README files.

The inspection establishes what is represented in those source files. It does not establish that the prototypes compile as part of AlphaClient, run inside Alpha Launcher, are connected to production accounts, or are ready for release. No production Launcher files or other branches are changed by this documentation.
