# Ultimate UI implementation map — based only on the three approved PNGs

The approved source artwork is exactly:
- `AmneziaWG_01.png`
- `AmneziaWG_02.png`
- `AmneziaWG_03.png`

Do not add substitute artwork. The original PNGs remain the authoritative visual sources in the user's Library. Their binary payloads still need to be added to the repository before the Android build can package them; the previous asset registry commit did not upload binary images.

## Screen map

### Home — primary composition from AmneziaWG_03.png
- Full-bleed moonlit purple background and character artwork from the PNG.
- Amnezia WG title at upper left; settings action upper right.
- Large glowing circular power control in the center.
- Connection state and short instruction directly below the control.
- Server selector card with selected region and live ping.
- Connection-quality indicator.
- Per-app VPN row.
- Shortcuts to Servers, Appearance and About.
- Bottom navigation: Home, Servers, Profile.

### Home — alternate composition from AmneziaWG_02.png
- Branded Ultimate header and settings action.
- Character artwork integrated on the right side of the hero area.
- Large purple power control and clear connected/disconnected state.
- Protection/IP status card.
- Tunnel list with recent-use information.
- Add tunnel and Manage tunnels actions.
- Bottom navigation: Home, Appearance, Apps, About.

### Servers, profile, settings and splash — AmneziaWG_01.png
- Servers: category chips, search, country rows, ping, signal and selected-state indicator.
- Profile: avatar treatment, account/status card, settings, notifications and about entries.
- Settings: auto-connect, protocol selection, theme, language, cache and reset controls.
- Splash: supplied Amnezia WG logo treatment and character art.

## Functional requirements

- The power control must call the existing backend start/stop functions; do not simulate connection state.
- Ping, server selection, connection quality, public-IP/protection status and traffic indicators must show real data or an honest unavailable state. Never hardcode sample values from the concept image.
- Per-app VPN must use the existing Android package-selection / allow-list capability and persist through the existing configuration model.
- Server rows must represent imported/available tunnel configurations. Do not invent a commercial server catalogue.
- Preserve import/export and all existing tunnel lifecycle behaviour.
- Use accessible content descriptions and adequate contrast over the artwork.
- Avoid expensive continuous blur or animation that can harm low-memory devices; prefer lightweight Compose drawing and short state transitions.

## Build integration gate

Before adding image resources to Android source, upload the three original PNG binaries unchanged into the repository under a dedicated asset directory, then add a build step that verifies all three exact filenames and copies them into the Android drawable resources. Do not claim the images are in Git until that binary upload is confirmed.

## Current implementation gap

The current `DashboardHero.kt` is only a generic first-pass power card with static rings. It does not yet reproduce either approved home composition and must not be treated as the final home screen.
