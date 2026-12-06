package com.vladmarica.bopIntegration.content.efr;

import biomesoplenty.api.content.BOPCBlocks;
import ganymedes01.etfuturum.api.BeePlantRegistry;
import net.minecraftforge.oredict.OreDictionary;

public class BeeAffective {
    /**
     * Registers BOP's flower blocks with Et Futurum's bee pollination registry.
     */
    public static void setBeeAffectedWith() {
        BeePlantRegistry.addFlower(BOPCBlocks.flowers, OreDictionary.WILDCARD_VALUE);
        BeePlantRegistry.addFlower(BOPCBlocks.flowers2, OreDictionary.WILDCARD_VALUE);
    }
}
