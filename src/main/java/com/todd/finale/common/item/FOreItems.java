package com.todd.finale.common.item;

import com.todd.finale.Finale;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FOreItems {
    public static final DeferredRegister.Items OREITEM = DeferredRegister.createItems(Finale.MOD_ID);

    public static final DeferredItem<Item> RAW_PERCUSSIONITE = OREITEM.register(
            "raw_percussionite",
            () -> new Item(new Item.Properties())
    );


    public static void register(IEventBus eventBus) {
        OREITEM.register(eventBus);
    }
}
