package com.vladmarica.bopIntegration.content.efr;

import biomesoplenty.api.content.BOPCBlocks;
import biomesoplenty.api.content.BOPCItems;
import com.vladmarica.bopIntegration.BOPIntegrationMod;
import ganymedes01.etfuturum.api.BeePlantRegistry;
import ganymedes01.etfuturum.api.CompostingRegistry;
import net.minecraftforge.oredict.OreDictionary;

import java.util.Arrays;

public class ModernCompat {

    public static ModernCompat INSTANCE = new ModernCompat();

    public static void init() {
        if (BOPIntegrationMod.config.beeAffectedWithBOPFlowers) INSTANCE.setBeeAffectedWith();
        if (BOPIntegrationMod.config.composableBOPThing && BOPIntegrationMod.config.compostableBOPLeavesChance > 0) INSTANCE.registerBopLeavesAsCompostable();
        if (BOPIntegrationMod.config.composableBOPThing && BOPIntegrationMod.config.compostableBOPMiscsChance > 0) INSTANCE.registerBopMiscsAsCompostable();
    }
    /**
     * Registers BOP's flower blocks with Et Futurum's bee pollination registry.
     */
    public void setBeeAffectedWith() {
        BeePlantRegistry.addFlower(BOPCBlocks.flowers, OreDictionary.WILDCARD_VALUE);
        BeePlantRegistry.addFlower(BOPCBlocks.flowers2, OreDictionary.WILDCARD_VALUE);
    }

    /**
     * Registers every BOP tree leaf block with Et Futurum's composter.
     * The registry creates wildcard metadata entries, and 30 matches the vanilla leaf composting chance.
     */
    public void registerBopLeavesAsCompostable() {
        CompostingRegistry.registerCompostable(Arrays.asList(
                BOPCBlocks.colorizedLeaves1,
                BOPCBlocks.colorizedLeaves2,
                BOPCBlocks.leaves1,
                BOPCBlocks.leaves2,
                BOPCBlocks.leaves3,
                BOPCBlocks.leaves4,
                BOPCBlocks.appleLeaves,
                BOPCBlocks.persimmonLeaves
        ), BOPIntegrationMod.config.compostableBOPLeavesChance);
    }

    public void registerBopMiscsAsCompostable() {
        CompostingRegistry.registerCompostable(Arrays.asList(
                BOPCBlocks.colorizedSaplings,
                BOPCBlocks.flesh,
                BOPCBlocks.treeMoss,
                BOPCBlocks.flowerVine,
                BOPCBlocks.wisteria,
                BOPCBlocks.ivy,
                BOPCItems.food
        ), BOPIntegrationMod.config.compostableBOPMiscsChance);
    }
}
