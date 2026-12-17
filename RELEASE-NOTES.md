# Vonix: Iron's Spells 'n Spellbooks Patches 1.0.0

Server-side compatibility companion for Iron's Spells 'n Spellbooks 1.20.1-3.16.3 on
Minecraft 1.20.1 / Forge 47.4.20.

## Fixed

- `TeleportSpell` incompatible additional-cast-data crash: clears incompatible cast data at the TeleportSpell consumer boundary before the upstream unchecked cast.
- Mob-cast block-protection backport for 1.20.1-3.16.3: supplies Forge's synthetic player context for mob-cast Spectral Hammer and applies the corresponding protection check to mob-cast Touch Dig (the upstream fix landed in 3.16.4).

## Requirements

- Minecraft 1.20.1, Forge 47.4.20, Java 17+
- Iron's Spells 'n Spellbooks 1.20.1-3.16.3 exactly (this deployed artifact's target)
- Server-side only; clients do not install this jar

## Deployed

Live on **Linggango [True Chaos]** and **Linggango [Veteram]** since 2026-12-08.

## Artifact

`vonix_iss_patches-1.20.1-3.16.3-vonix-issp-v1-1.0.0.jar`

SHA-256: `687f72eceb71ac34194077fbe12fe6246613e3972922191022a2ca7f8a7e2007`
