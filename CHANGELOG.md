# Changelog

## 1.0.0 - 2026-12-08

- Added the server-side Vonix companion for Iron's Spells 'n Spellbooks on Minecraft 1.20.1 Forge.
- Added the TeleportSpell consumer guard for upstream 1.20.1-3.15.6, 1.20.1-3.16.3, and 1.20.1-3.16.4.
- Added the upstream 3.16.4 block-protection backport for mob-cast Spectral Hammer and Touch Dig when the server remains on 1.20.1-3.16.3.
- Added exact-target build variants for upstream 1.20.1-3.15.6, 1.20.1-3.16.3, and 1.20.1-3.16.4 so one CurseForge project can publish one matching file per upstream version.
- Added exact upstream-version gating so each mixin applies only to an inspected host build.
- Added reproducible packaging and SHA-256 pins for the supported upstream host artifacts.

Iron's Spells 'n Spellbooks 3.16.4 does not include the original TeleportSpell incompatible-cast-data fix; this companion remains relevant for that issue.

This release is an unofficial Vonix patch. Servers that can update should use upstream Iron's Spells 'n Spellbooks 1.20.1-3.16.4.
