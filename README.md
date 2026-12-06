# Protect Mobs From DayLight

Prevents mobs from burning in daylight without per-tick fire-clearing overhead by hooking directly into `Mob#isSunBurnTick`.

## Features

- **High Tick Performance:** Disables daylight burning cleanly at the source instead of extinguishing mobs every tick.
- **Blacklist / Whitelist Mode:** Choose whether all mobs are protected except listed ones (`BLACKLIST`), or only listed mobs are protected (`WHITELIST`).
- **In-Game Config Screen:** Switch between Blacklist and Whitelist and add or remove mob IDs (e.g. `minecraft:zombie` or `zombie`) right inside the game with live entity ID validation.
  - **NeoForge:** Built-in *Mods -> Config* button (requires **Cloth Config** on the client).
  - **Fabric:** Accessible via **Mod Menu** (requires **Cloth Config** + **Mod Menu** on the client).
- **Server-Side Friendly:** Works on dedicated servers without requiring clients to install the mod (or Cloth Config / Mod Menu). Manual edits to `config/protectmobsfromdaylight.json` reload automatically.

## Configuration (`config/protectmobsfromdaylight.json`)

```json
{
  "mode": "BLACKLIST",
  "mobs": [
    "minecraft:skeleton",
    "minecraft:zombie"
  ]
}
```

- `mode`: `"BLACKLIST"` (default) or `"WHITELIST"` (case-insensitive).
- `mobs`: List of entity IDs such as `"minecraft:zombie"` or `"zombie"`.

## Supported Versions & Loaders

- **Minecraft `1.21.1` – `1.21.11`:** Fabric, NeoForge
- **Minecraft `26.1` – `26.4+`:** Fabric, NeoForge

## Downloads

- [CurseForge](https://www.curseforge.com/minecraft/mc-mods/protect-mobs-from-daylight)
- [Modrinth](https://modrinth.com/mod/protect-mobs-from-daylight)

## License

Licensed under the [GNU LGPLv3](LICENSE).
