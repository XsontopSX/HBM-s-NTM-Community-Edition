# HBM's NTM: Community Edition (Minecraft 1.21.1 — NeoForge)

Unofficial open-source community port of **HBM's Nuclear Tech Mod** (originally created by **HbmMods / The Bobcat** for Minecraft 1.7.10) rebuilt from scratch for **Minecraft 1.21.1 (NeoForge 21.1.269, Java 21)**.

> **License:** Distributed under the **GNU General Public License v3.0 (GPL-3.0)** in compliance with the original HBM's Nuclear Tech Mod repository (`HbmMods/Hbm-s-Nuclear-Tech-GIT`). See [LICENSE](LICENSE).

---

## Features (v0.5.1-alpha)

### Core Infrastructure
- **64-bit HE Energy System** with safe bridge to NeoForge FE (`Capabilities.EnergyStorage.BLOCK`).
- **Fluid System Foundation** with HBM traits (`COMBUSTIBLE`, `CORROSIVE`, `RADIOACTIVE`, `TOXIC`, `GASEOUS`, `ANTIMATTER`, `HOT`, `CRYOGENIC`).
- **Multiblock Framework** (`BlockDummyable` + `DummyBlock`).
- **Per-Chunk & Player Radiation Engine** backed by NeoForge Data Attachments with active-chunk diffusion, decay, inventory radioactivity, radiation sickness tiers, and **client-side HUD overlay**.

### Resources, Worldgen & Early-Game Industry
- **8 Overworld Ores** with full worldgen: Uranium, Titanium, Lead, Thorium, Tungsten, Sulfur, Niter, Fluorite.
- **Materials & Components**: ingots, powders, plates, wires, coils, storage blocks, Titanium & Tungsten shredder blades.
- **Transport Networks**: 6-way auto-connecting `Red Copper Cable` (HE) and `Fluid Duct`.
- **4 Machines with Custom GUIs**:
  - **Blast Furnace**: alloy smelting (`Steel`, `Red Copper`, uranium reduction).
  - **Coal Generator**: 25 HE/t with automatic 6-side push.
  - **Electric Furnace**: 2x speed smelting at 20 HE/t.
  - **Shredder**: ore doubling with dual replaceable blades (30 HE/t).
- **Energy Battery**: 1,000,000 HE storage.

### Nuclear Reactors & Safety
- **Modular RBMK Reactor Grid**:
  - `Fuel Channel` (`UEU`, `MEU`, `HEU-235`, `MOX` fuel rods, 4-direction neutron flux up to 4 blocks, depletion to `Nuclear Waste`).
  - `Control Rod` (0%–100% withdrawal, Redstone **automatic SCRAM**).
  - `Graphite Moderator` (1.5x neutron flux amplification).
  - `Neutron Reflector` (85% neutron reflection).
  - `Steam Channel (Boiler)` (water → steam 1:10 above 100°C with active cooling).
  - `Structural Column` (heat diffusion).
  - Meltdown threshold at **1500°C** (explosion + 500 RAD chunk contamination).
- **Industrial Steam Turbine**: converts up to 200 mB/t steam into **5,000 HE/t**.
- **Protection & Medical**: `Geiger Counter`, `Hazmat Suit` (95% resistance), `PAA Hazmat Suit` (99% resistance, endgame defense), `RadAway` & `Strong RadAway`.

### Weapons, Explosions & Missiles
- **MK5 Multi-Tick Nuclear Explosion Engine**: ellipsoidal crater carving at a bounded per-tick budget (no server freeze), shockwave damage/knockback, trinitite formation, fallout grass ring, multi-chunk radiation, and mushroom cloud particles.
- **4 Placeable Bombs**: `Nuclear Charge`, `N2 Thermobaric Mine`, `Fat Man Warhead`, `Tsar Bomba`.
- **Remote Detonator** & **Target Designator** (stored via NeoForge Data Components).
- **Ballistic Missile System**: `Launch Pad` (50,000 HE per launch, GUI, Redstone/Detonator trigger) + `HE`, `Incendiary`, and `Nuclear` missiles with parabolic flight path.

### In-Game Documentation
- **Craftable Guide Book** (`Book + Iron Ingot`): interactive manual with clickable Table of Contents and 7 chapters covering the entire progression (currently in Italian).

---

## Building from Source

Requires **Java 21**.

```powershell
# Run Data Generation
.\gradlew.bat runData --no-configuration-cache

# Build Mod JAR
.\gradlew.bat build --no-configuration-cache
```

(On this workspace, `.\run-gradle.ps1` keeps all Gradle caches inside `D:\Dev\.gradle`.)

---

## Credits
- **Original Mod**: [HbmMods / The Bobcat](https://github.com/HbmMods/Hbm-s-Nuclear-Tech-GIT) (textures, mechanics, concepts — GPL-3.0).
- **Community Edition Port (1.21.1 NeoForge)**: Community Port Team.
