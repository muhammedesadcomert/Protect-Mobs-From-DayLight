## [2.0.0]

### Added
- **Minecraft `1.21.1` – `1.21.11` & `26.1` – `26.4+` Support:** Updated for both Fabric and NeoForge (Java 21 for `1.21.x`, Java 25 unobfuscated for `26.x`).
- **Blacklist / Whitelist Filtering:** Configure `mode` as `BLACKLIST` (protect all mobs except listed ones) or `WHITELIST` (protect only listed mobs) in `config/protectmobsfromdaylight.json`.
- **In-Game Config Screen (Cloth Config):** Switch between Blacklist and Whitelist and add/remove entity IDs (e.g. `minecraft:zombie` or `zombie`) with live entity ID validation via **Mod Menu** (Fabric) or **Mods -> Config** (NeoForge).
- **Live Config Reload & Localization:** Manual edits to `protectmobsfromdaylight.json` (including case-insensitive `mode`) reload automatically; added `en_us` and `tr_tr` translations.
- **Automated Multi-Platform Publishing:** Added GitHub Actions release workflow (`mod-publish-plugin`) for GitHub Releases, CurseForge, and Modrinth.

### Changed
- Replaced legacy Forge target with **NeoForge** and restructured the project around a shared `common` codebase.
- Removed unnecessary `fabric-api` runtime dependency on Fabric so the mod works across new game drops immediately.
