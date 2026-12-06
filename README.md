Biomes O' Plenty Integration — Catified
<img align="right" alt="Logo" width="128" height="128" src="src/main/resources/assets/bopintegration/BopIntegration128x.png">
====

A Minecraft 1.7.10 mod for making Biomes O' Plenty work better with other mods, as well as adding some personal tweaks.  
These interactions may be fixed in newer versions of Biomes O' Plenty, but not for 1.7.10.  
Every change can be enabled or disabled in the config file.

---

## **Changes**

- General Tweaks
    - Removed Gravestones from spawning in the Nether.
    - Made Biome Essence Ore spawn in the End.
    - Made Celestial Crystals spawn in the End.
    - Could remove the Enderporter recipe.
    - Made the Biome Finder recipe harder by making it require Celestial Crystals and Ghastly Souls. (Disabled by default.)
    - Added a recipe to craft Rotten Flesh out of Chunks of Flesh and Eyebulbs. (Disabled by default.)
    - Added an option to lower the spawn rate of nether wasp hives.
    - Modifiable Koru Rarity.
    - Ender Amethyst ore now IS spawned in the end and disappeared from the overworld. (Disabled by default, set by diffirent configuration options)
    - Bone meal can grow BOP foliage: whitelisted variants advance one stage (short grass grows taller, bushes grow their berries back). (Disabled by default.)
    - Configurable BOP biome fog: disableBopFog removes it entirely (fog color and shortened render distance); minFogDistance keeps the view clear of fog within that many chunks (e.g. 5) by pushing the fog further out. (Disabled by default.)
- Modern Things
    - Bees are affected with the more flowers in BOP.
    - Flesh are able to be composable.
- Thaumcraft
    - Allow Silverwood trees to spawn all BOP biomes that are forests or plains.
    - Add Aspects to some BOP items that were missing them.
- Industrialcraft 2
    - The former Industrialcraft 2 integration module is removed between 1.0.1 to 1.0.6 for the reason that can't be compatible in the modern 1.7.10 mixins environment. After 1.1.0 the fuction of fixing the spawning behavior of Rubber Trees, no more hundreds of floating Rubber Trees in marsh biomes. (disabled by default)
- HardcoreEnder Expansion
    - Replacing of Glowstone blocks in the Dungeon Tower with Celestial Crystals.
- Honey Mechanics
    - Honey Blocks melt into Liquid Honey when placed above a hot block (configurable hot block list, e.g. lava and fire).
    - Cauldrons standing on a hot block can melt Honey Blocks into liquid honey, which is collected into Honey Jars using an Empty Jar.
    - Crystallization: world Liquid Honey exposed to air slowly turns back into Honey Blocks; liquid honey in a cauldron crystallizes into a solid honey block once its heat source is removed (faster when open to air, slower when covered) and melts back into liquid when heated again.

---

## **Requirements**

* [Biomes O' Plenty for 1.7.10](https://www.curseforge.com/minecraft/mc-mods/biomes-o-plenty)
* [Minecraft Forge](http://files.minecraftforge.net/maven/net/minecraftforge/forge/index_1.7.10.html) (whatever version BOP requires)
* [UniMixins](https://github.com/LegacyModdingMC/UniMixins)
* [CatFrame](https://github.com/song682/CatFrame)

## **Optional**

* [Thaumcraft](https://www.curseforge.com/minecraft/mc-mods/thaumcraft)
* [IndustrialCraft2](https://www.curseforge.com/minecraft/mc-mods/industrial-craft)
* [Hardcore Ender Expansion](https://modrinth.com/mod/hardcore-ender-expansion)

---

## Credit

[This website](https://www.pianshen.com/ask/513714028906/) helped me to fix the problem of removing recipes.   
[vladmarica](https://github.com/vladmarica), who created the origianl mods.    
[ZapSplat](https://www.zapsplat.com/) for the sound effects.    

---

## Licence
- Code - [MIT Licence](LICENSE)
- Binary Jars - [Redistribute License](LICENSE-OF-MC_Mod-REDISTRIBUTION)