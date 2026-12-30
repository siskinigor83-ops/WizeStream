# AmneziaWG engine integration

Status: the selected Android base already contains a real AmneziaWG userspace backend. The Ultimate build uses that backend in the same APK as the customized WG Tunnel interface; it does not build the separate official AmneziaWG app and pretend that the two APKs are integrated.

## Selected Android base

- Project: https://github.com/wgtunnel/android
- Pinned source revision: `ef71478425071b0c7b23d336f11857b8fa3e0a78`
- The upstream app identifies itself as a WireGuard and AmneziaWG Android client.
- Its Gradle dependency bundle includes the WG Tunnel parser, backend and Android JNI artifacts.
- The upstream core project documents `com.wgtunnel:backend-android-jni` as the AmneziaWG userspace + JNI module.
- The Android JNI module builds `libam-go.so`, `libam.so` and `libam-quick.so` for Android ABIs.
- The upstream app contains Amnezia-specific config editing and serialization, including the Amnezia 2.x fields and newer 3.x fields.

## How Ultimate uses it

1. GitHub Actions checks out the pinned WG Tunnel Android source.
2. The workflow applies Ultimate branding, the purple theme and the Ultimate dashboard patch.
3. Gradle builds the standalone debug variant with the upstream parser, backend and AmneziaWG JNI dependencies.
4. The workflow inspects the generated APK and fails unless the AmneziaWG native engine libraries are actually packaged for both `arm64-v8a` and `armeabi-v7a`.
5. The APK artifact is uploaded only after the native-library check passes.

The separate `.github/workflows/build-amneziawg.yml` workflow was removed because it built the stock official AmneziaWG app as a second, unrelated APK. That is not the Ultimate product.

## Config and protocol handling

The upstream app model explicitly carries the Amnezia options through its editable config model. The fields include:

- AWG 2.x: `Jc`, `Jmin`, `Jmax`, `S1`–`S4`, `H1`–`H4`, `I1`–`I5`.
- AWG 3.x: `HeaderProtectionKey`, `ContentPaddingAddition`, rekey/timeout options, `RandomTrailers` and `DisableCookies`.

Unknown or unsupported protocol fields must never be silently discarded. A successful import alone is not proof of protocol compatibility.

## What is and is not verified

- Verified from source: the selected WG Tunnel Android base depends on the AmneziaWG-capable backend/JNI modules and carries Amnezia config fields.
- Verified by workflow design: the APK build now checks for the native AmneziaWG libraries before publishing the artifact.
- Not yet verified: a successful Actions build, the final APK's installability, or a real provider profile connecting and passing traffic on a physical Android device.
- The dashboard patch currently represents only the first Ultimate home-screen layer. The remaining saved visual concepts (connection details, settings, menus, icons, decorative elements and animations) still need implementation; do not mark the design complete based on recoloring alone.

## Next implementation stages

- Get a successful pinned-source APK build and inspect the artifact.
- Test import, connect/disconnect, handshake and traffic using a real AmneziaWG profile.
- Complete the remaining saved Ultimate visual concepts without replacing the upstream VPN lifecycle or backend.
- Run ABI and device checks before calling the APK ready.
