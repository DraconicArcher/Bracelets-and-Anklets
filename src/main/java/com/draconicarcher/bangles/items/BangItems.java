package com.draconicarcher.bangles.items;

import com.draconicarcher.bangles.Bangles;
import io.redspace.ironsjewelry.item.CurioBaseItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BangItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Bangles.MODID);


    public static final DeferredItem<CurioBaseItem> BRACELET = ITEMS.registerItem("bracelet",
            props -> new CurioBaseItem(props.stacksTo(1), "bracelet"));
    public static final DeferredItem<CurioBaseItem> ANKLET = ITEMS.registerItem("anklet",
            props -> new CurioBaseItem(props.stacksTo(1), "anklet"));

    public static final DeferredItem<Item> PLAIN_BANGLE = ITEMS.registerSimpleItem("plain_bangle");
    public static final DeferredItem<Item> PLAIN_ANKLET = ITEMS.registerSimpleItem("plain_anklet");
    public static final DeferredItem<Item> PLAIN_BRACER = ITEMS.registerSimpleItem("plain_bracer");
    public static final DeferredItem<Item> BEADED_BRACELET = ITEMS.registerSimpleItem("beaded_bracelet");
    public static final DeferredItem<Item> GAUDY_BRACELET = ITEMS.registerSimpleItem("gaudy_bracelet");
    public static final DeferredItem<Item> JEWELED_ANKLET = ITEMS.registerSimpleItem("jeweled_anklet");
    public static final DeferredItem<Item> JEWELED_BANGLE = ITEMS.registerSimpleItem("jeweled_bangle");
    public static final DeferredItem<Item> JEWELED_BRACER = ITEMS.registerSimpleItem("jeweled_bracer");




    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
