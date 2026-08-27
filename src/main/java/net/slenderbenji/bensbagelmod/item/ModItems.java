package net.slenderbenji.bensbagelmod.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.slenderbenji.bensbagelmod.BensBagelMod;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(BensBagelMod.MODID);



    public static final DeferredItem<Item> BAGEL = ITEMS.register("bagel",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SEEDED_BAGEL = ITEMS.register("seeded_bagel",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
