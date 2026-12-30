# AmneziaWG engine integration notes

Status: research checkpoint; this document does not claim that AmneziaWG is already integrated.

## Required engine

The current Ultimate build is based on WG Tunnel Android and its existing WireGuard backend. That backend must not be presented as AmneziaWG support until an AmneziaWG-capable userspace engine is actually built into the APK and exercised with a real AmneziaWG profile.

A verified Android implementation reference is Windscribe's Android app:
- Repository: https://github.com/Windscribe/Android-App
- Reference revision inspected: fc3a0a61ce5e32d5eda0b24968a26f4b55cd478a
- Engine/backend files:
  - wgtunnel/src/main/java/com/wireguard/android/backend/GoBackend.java
  - wgtunnel/src/main/java/com/wireguard/android/engine/WireGuardEngine.java
- Its Go backend imports the Amnezia fork's Go packages and passes a custom-TUN flag through JNI to the Go engine.

## Important integration constraints

1. Keep the existing WG Tunnel UI, tunnel database, import/export flow, VPN service lifecycle, and recovery behavior where possible.
2. Do not silently route AmneziaWG profiles through a stock WireGuard engine. The engine must explicitly identify and support AmneziaWG parameters.
3. Preserve descriptor ownership rules. The inspected reference documents that wg-go takes ownership of the handed-off file descriptor and closes it; duplicate-close and descriptor-leak bugs must be prevented.
4. Keep VPN socket protection (VpnService.protect) connected to the engine's socket callbacks.
5. Build native libraries for the Android ABIs supported by the project and verify that the APK actually packages them.
6. Treat config parsing separately from engine support. Importing a .conf file is not proof that the engine understands AmneziaWG-specific parameters.
7. Do not claim compatibility until a real profile containing AmneziaWG parameters connects successfully.

## Next implementation stages

- Inspect the exact WG Tunnel backend, service, and native-library build pipeline.
- Select and pin a compatible AmneziaWG Go/JNI implementation and its license/revision.
- Integrate it behind the existing backend boundary with safe descriptor ownership and socket protection.
- Extend config parsing/serialization for AmneziaWG-specific fields without breaking ordinary WireGuard profiles.
- Add parser tests, engine startup tests, ABI packaging checks, then build and device-test the APK.

## Current verified state

- Ultimate dashboard UI patch exists in this branch.
- Dashboard connect/disconnect actions call the existing SharedAppViewModel tunnel methods.
- The current build workflow still builds the WG Tunnel base. Native AmneziaWG engine integration and real-profile testing are not complete.
- The Actions workflow has been reported active by GitHub, but previous runs registered push events without creating jobs. Build success remains unverified.
