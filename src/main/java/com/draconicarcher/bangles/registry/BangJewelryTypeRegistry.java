package com.draconicarcher.bangles.registry;


import com.draconicarcher.bangles.Bangles;
import com.draconicarcher.bangles.items.BangItems;
import io.redspace.ironsjewelry.core.data.JewelryType;
import io.redspace.ironsjewelry.registry.IronsJewelryRegistries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class BangJewelryTypeRegistry {
    private static final DeferredRegister<JewelryType> JEWELRY_TYPES =
            DeferredRegister.create(IronsJewelryRegistries.JEWELRY_TYPE_REGISTRY, Bangles.MODID);

    public static final Supplier<JewelryType> BRACELET = JEWELRY_TYPES.register("bracelet", () -> new JewelryType(BangItems.BRACELET));
    public static final Supplier<JewelryType> ANKLET = JEWELRY_TYPES.register("anklet", () -> new JewelryType(BangItems.ANKLET));

    public static void register(IEventBus modEventBus) {
        JEWELRY_TYPES.register(modEventBus);
    }
}