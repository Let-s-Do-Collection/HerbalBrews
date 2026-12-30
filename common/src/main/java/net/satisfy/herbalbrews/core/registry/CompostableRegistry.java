package net.satisfy.herbalbrews.core.registry;

import net.satisfy.foundation.compostable.FoundationCompostables;

public class CompostableRegistry {
    public static void registerCompostable() {
        FoundationCompostables.register(2.5F, ObjectRegistry.TEA_LEAF_CRATE);
        FoundationCompostables.register(0.8F, ObjectRegistry.GREEN_TEA_LEAF_BLOCK);
        FoundationCompostables.register(0.8F, ObjectRegistry.BLACK_TEA_LEAF_BLOCK);
        FoundationCompostables.register(0.8F, ObjectRegistry.MIXED_TEA_LEAF_BLOCK);
        FoundationCompostables.register(0.8F, ObjectRegistry.OOLONG_TEA_LEAF_BLOCK);
        FoundationCompostables.register(0.8F, ObjectRegistry.DRIED_OUT_GREEN_TEA_LEAF_BLOCK);
        FoundationCompostables.register(0.2F, ObjectRegistry.DRIED_GREEN_TEA);
        FoundationCompostables.register(0.2F, ObjectRegistry.GREEN_TEA_LEAF);
        FoundationCompostables.register(0.3F, ObjectRegistry.YERBA_MATE_LEAF);
        FoundationCompostables.register(0.3F, ObjectRegistry.COFFEE_BEANS);
        FoundationCompostables.register(0.3F, ObjectRegistry.TEA_BLOSSOM);
        FoundationCompostables.register(0.3F, ObjectRegistry.ROOIBOS_LEAF);
        FoundationCompostables.register(0.3F, ObjectRegistry.WILD_COFFEE_PLANT);
        FoundationCompostables.register(0.3F, ObjectRegistry.WILD_ROOIBOS_PLANT);
        FoundationCompostables.register(0.3F, ObjectRegistry.WILD_YERBA_MATE_PLANT);
        FoundationCompostables.register(0.3F, ObjectRegistry.HIBISCUS);
        FoundationCompostables.register(0.3F, ObjectRegistry.LAVENDER);
        FoundationCompostables.register(0.3F, ObjectRegistry.LAVENDER_BLOSSOM);
        FoundationCompostables.register(0.5F, ObjectRegistry.DRIED_OOLONG_TEA);
        FoundationCompostables.register(0.5F, ObjectRegistry.DRIED_BLACK_TEA);
    }
}
