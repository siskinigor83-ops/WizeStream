# AmneziaWG engine integration notes

Status: implementation research checkpoint. The APK does **not** yet contain the AmneziaWG engine.

## Selected upstream engine candidate

- Project: https://github.com/amnezia-vpn/amneziawg-go
- License reported by GitHub repository metadata: MIT
- Repository default branch: master
- Revision inspected for this checkpoint: `1015ffbe5c7c17b1911521bdd9c8f63b8bfc5c11`
- This is a Go protocol engine forked from WireGuard's userspace implementation. It is not, by itself, a ready-to-drop Android AAR or JNI wrapper.

The revision is pinned here as a research reference only. Before building it into the app, inspect its Android-specific build requirements, exported JNI entry points, dependencies, and ABI support. Do not silently track a moving master branch in production.

## Android integration reference

Windscribe's Android app provides a concrete Android-side integration example:
- Repository: https://github.com/Windscribe/Android-App
- Reference revision inspected: `fc3a0a61ce5e32d5eda0b24968a26f4b55cd478a`
- Files: `wgtunnel/src/main/java/com/wireguard/android/backend/GoBackend.java` and `wgtunnel/src/main/java/com/wireguard/android/engine/WireGuardEngine.java`
- Its backend uses an Amnezia fork of the Go engine and passes a custom-TUN flag through JNI.

This is an architectural reference, not code that can safely be copied without adapting package names, service lifecycle, tunnel APIs, and build tooling to WG Tunnel.

## Integration constraints

1. Preserve WG Tunnel's UI, tunnel database, import/export flow, VPN service lifecycle, split tunneling, auto-tunneling, kill switch, DNS, and recovery behavior wherever possible.
2. Never send an AmneziaWG profile to the stock WireGuard engine and label it supported.
3. Preserve file-descriptor ownership exactly. The Android-to-Go handoff must close each descriptor once, including error paths.
4. Keep `VpnService.protect(socketFd)` wired to the engine's socket callback.
5. Build and package native libraries for every supported Android ABI; verify the APK contents rather than assuming Gradle did it.
6. Parse config separately from engine support. A successful import is not proof of protocol compatibility.
7. Do not claim compatibility until a real AmneziaWG profile connects and traffic passes.

## Required config coverage

The parser/serializer and engine handoff must explicitly account for the AmneziaWG options used by real provider profiles, including the commonly encountered `Jc`, `Jmin`, `Jmax`, `S1`, `S2`, and `H1`–`H4` fields. Additional options must be checked against the selected engine revision and provider format; do not silently discard unknown protocol fields.

## Next implementation stages

- Inspect the exact WG Tunnel backend, service, and native-library pipeline.
- Verify the selected Go revision's Android/JNI build entry points and dependencies.
- Add a dedicated Android JNI/native module behind the existing backend boundary.
- Extend config parsing/serialization and add tests for ordinary WireGuard plus AmneziaWG profiles.
- Add ABI packaging checks, build the APK, then test on-device with a real provider profile.

## Current verified state

- Ultimate dashboard UI patch exists in this branch.
- Dashboard connect/disconnect actions call the existing SharedAppViewModel tunnel methods.
- The current workflow still builds the WG Tunnel base with its stock backend.
- AmneziaWG native engine integration, AmneziaWG config parsing, and real-profile testing are not complete.
- Previous Actions runs registered push events but created no jobs; build success remains unverified.
