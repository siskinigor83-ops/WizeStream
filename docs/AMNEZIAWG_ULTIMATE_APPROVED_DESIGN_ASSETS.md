# AmneziaWG Ultimate — approved visual references

This project has exactly three approved visual reference images. Do not replace, supplement, regenerate, crop into substitutes, or use unrelated artwork.

| Source file | Approved role |
|---|---|
| `AmneziaWG_01.png` | Multi-screen reference: home, connected state, servers, profile, settings and splash/loading screen. |
| `AmneziaWG_02.png` | Main Ultimate dashboard reference: large VPN power control, anime background, protection status, tunnel list and bottom navigation. |
| `AmneziaWG_03.png` | Alternate main dashboard reference: moonlit anime background, large power control, server selection, ping, connection quality, per-app VPN and navigation. |

## Non-negotiable asset rule

Use only the three source PNGs above for the app's visual artwork, character imagery, backgrounds and icon artwork. UI symbols may be drawn as interface icons, but must not introduce additional character or background images.

The three originals are preserved in the user's ChatGPT Library under their exact filenames. This file records the approved source set in the repository; it does not claim that binary PNG files have already been uploaded to Git.

## Implementation direction

- Keep the existing AmneziaWG tunnel engine and VPN lifecycle intact.
- Build the home screen from the approved layouts, not from a generic VPN template.
- Implement the server, profile, settings, app-routing and theme screens shown in the approved references.
- Use the exact supplied artwork as the source; do not generate replacements.
- Verify layouts on-device and retain readable controls over image backgrounds.
