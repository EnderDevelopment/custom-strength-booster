# Strength Arsenal — A Minecraft Fabric Mod

Strength Arsenal is a lightweight Minecraft mod for the Fabric loader that expands vanilla combat with a custom consumable item and hidden perks on standard melee weapons. It adds a new Strength Potion that grants the Strength II status effect when used, and it gives the diamond sword, netherite sword, and trident automatic on-hit abilities such as ignition, a speed boost, and a glowing target marker. The mod adds content without replacing any vanilla items, recipes, or mechanics, so it fits cleanly into survival worlds and modpacks, and it works in both singleplayer and multiplayer.

## Install

1. Install Fabric Loader 0.20.1 or newer for Minecraft 26.3.
2. Install the matching Fabric API build for Minecraft 26.3.
3. Make sure your launcher runs Minecraft with Java 25 or newer (required by the mod).
4. Place the built `strength_arsenal` jar into your Minecraft `mods` folder.
5. Launch Minecraft with the Fabric profile. For multiplayer, install the same jar and Fabric API on the server.

## Use

### Strength Potion

1. Open the creative inventory and find the Strength Potion in the Food & Drinks tab, or run `/give @s strength_arsenal:strength_potion`.
2. Hold the potion and right-click to use it. You receive Strength II for 3 minutes (3600 ticks).
3. The potion is consumed on use in Survival mode, stacks up to 16, and is not consumed in Creative mode.

### Weapon abilities

All abilities trigger automatically on melee hits and run on the server side, so no commands, keybinds, or configuration are needed:

- **Diamond Sword:** hitting a living target sets it on fire for 5 seconds (100 ticks) on top of the normal damage.
- **Netherite Sword:** hitting a living target grants you Speed I for 5 seconds (100 ticks).
- **Trident:** hitting a living target in melee applies Glowing for 5 seconds (100 ticks), so the target's outline stays visible even through blocks.

Every qualifying hit reapplies or extends the matching effect, so you can keep the bonus active by continuing to attack.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/e1c11888-6512-4c8d-9b62-dafb6412bee4?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=e1c11888-6512-4c8d-9b62-dafb6412bee4
