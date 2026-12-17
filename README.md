# Vonix: Iron's Spells 'n Spellbooks Patches

A server-side compatibility companion for **Iron's Spells 'n Spellbooks on Minecraft 1.20.1 Forge**.

This release has two targeted parts:

- **TeleportSpell compatibility:** clears incompatible additional cast data at the TeleportSpell consumer boundary for upstream `1.20.1-3.15.6`, `1.20.1-3.16.3`, and `1.20.1-3.16.4`.
- **3.16.3 block-protection backport:** supplies Forge's synthetic player context for mob-cast **Spectral Hammer** and applies the corresponding protection check to mob-cast **Touch Dig**. This part is enabled only for upstream `1.20.1-3.16.3`, where the upstream fix is absent.

CurseForge should receive one file per upstream target version from the same project. Each file is built with an exact host-version dependency and refuses to apply to a different Iron's Spells 'n Spellbooks build.

Iron's Spells 'n Spellbooks 3.16.4 does not fix the original TeleportSpell incompatible-cast-data issue. Its TeleportSpell changes address destination collision handling; the Vonix TeleportSpell compatibility guard remains useful for that issue.

## Download

- **GitHub release:** https://github.com/Vonix-Network/irons-spellbooks-patches/releases/tag/v1.0.0
- **Deployed artifact (Iron's Spells 1.20.1-3.16.3):** `vonix_iss_patches-1.20.1-3.16.3-vonix-issp-v1-1.0.0.jar`
- **SHA-256:** `687f72eceb71ac34194077fbe12fe6246613e3972922191022a2ca7f8a7e2007`

Source code, full details and checksums are on the GitHub release page.

## Deployed

Already running on **Linggango [True Chaos]** and **Linggango [Veteram]** (server-side only).

## Installation

1. Keep the original Iron's Spells 'n Spellbooks JAR installed.
2. Place the artifact matching the installed upstream version in the server's `mods/` directory:
   - `vonix_iss_patches-1.20.1-3.15.6-vonix-issp-v1-1.0.0.jar`
   - `vonix_iss_patches-1.20.1-3.16.3-vonix-issp-v1-1.0.0.jar`
   - `vonix_iss_patches-1.20.1-3.16.4-vonix-issp-v1-1.0.0.jar`
3. Do not install this companion on clients.
4. Restart the server and check the log for the `[VonixIssPatches]` mixin decisions.

The companion gates each mixin by the exact upstream version it was inspected against. It will not apply to unverified upstream versions. Servers that can update should still use upstream Iron's Spells 'n Spellbooks 1.20.1-3.16.4, while retaining this companion if the TeleportSpell issue is present.

This project is an unofficial Vonix compatibility patch and is not affiliated with the upstream authors.

## Scope

This companion does not replace Iron's Spells 'n Spellbooks or modify the upstream JAR. It contains the TeleportSpell consumer guard and the narrow 3.16.3 block-protection backport only; it does not claim to fix unrelated spells or integrations.

## Build

Requires Java 17 and a network connection for the ForgeGradle dependencies. For a source build, place the inspected upstream host JARs in `libs/`:

- `irons_spellbooks-1.20.1-3.15.6.jar`
- `irons_spellbooks-1.20.1-3.16.3.jar`
- `irons_spellbooks-1.20.1-3.16.4.jar`

Compilation verifies their SHA-256 values. Build each CurseForge target with the matching property:

```bash
JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 ./gradlew clean build -Piss_target_version=1.20.1-3.15.6
JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 ./gradlew clean build -Piss_target_version=1.20.1-3.16.3
JAVA_HOME=/usr/lib/jvm/java-17-openjdk-amd64 ./gradlew clean build -Piss_target_version=1.20.1-3.16.4
```

The CurseForge file labels are `3.15.6-vonix-issp-v1`, `3.16.3-vonix-issp-v1`, and `3.16.4-vonix-issp-v1`. The artifact name includes the same target label plus the embedded patch version. Do not install more than one target artifact on a server.

The distributable artifact is the reobfuscated JAR in `build/libs/`; `*-sources.jar` is not a server install artifact.

## License

The patch code is MIT licensed. Iron's Spells 'n Spellbooks remains the property of its upstream authors and is not redistributed by this repository.
