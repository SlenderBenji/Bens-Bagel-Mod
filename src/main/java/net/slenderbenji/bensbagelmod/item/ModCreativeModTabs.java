package net.slenderbenji.bensbagelmod.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.slenderbenji.bensbagelmod.BensBagelMod;

import java.awt.*;
import java.util.function.Supplier;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BensBagelMod.MODID);

    public static final Supplier<CreativeModeTab> BAGELS = CREATIVE_MODE_TAB.register("bagels_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.SEEDED_BAGEL.get()))
                    .title(Component.translatable("creativetab.bensbagelmod.bagel_items"))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.BAGEL);
                        output.accept(ModItems.SEEDED_BAGEL);
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
