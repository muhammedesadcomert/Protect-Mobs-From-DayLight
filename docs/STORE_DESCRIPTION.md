# Protect Mobs From Daylight

Prevent mobs from burning under the sun—cleanly, with zero per-tick fire-clearing overhead.

Unlike mods that repeatedly extinguish mobs every tick while Minecraft keeps setting them on fire, **Protect Mobs From Daylight** hooks directly into `Mob#isSunBurnTick` via Mixin so daylight burning is skipped at the source.

## Features

- **High Tick Performance:** Zero per-tick entity loops or fire-extinguishing overhead.
- **Blacklist & Whitelist Modes:**
  - **Blacklist (Default):** All mobs are protected from sunlight *except* the entity IDs you list.
  - **Whitelist:** *Only* the entity IDs you list are protected from sunlight.
- **In-Game Config Screen:** Install **Cloth Config** (and **Mod Menu** on Fabric) to toggle Blacklist/Whitelist and add or remove mobs right inside Minecraft with live entity ID validation.
- **Server-Side Friendly:** Works on dedicated servers without requiring clients to install the mod (or Cloth Config / Mod Menu). Edits to `config/protectmobsfromdaylight.json` reload automatically.
- **Multi-Loader & Multi-Version:** Supports **Fabric** and **NeoForge** across **Minecraft `1.21.1` – `1.21.11`** and **`26.1` – `26.4+`**.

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

- `mode`: `"BLACKLIST"` or `"WHITELIST"` (case-insensitive).
- `mobs`: List of entity IDs (e.g. `"minecraft:zombie"` or `"zombie"`).
