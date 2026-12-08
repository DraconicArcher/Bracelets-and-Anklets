package com.draconicarcher.bangles.items;

import com.draconicarcher.bangles.Bangles;
import io.redspace.ironsjewelry.core.data.*;
import io.redspace.ironsjewelry.item.PatternRecipeItem;
import io.redspace.ironsjewelry.registry.IronsJewelryRegistries;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class BangCreative {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Bangles.MODID);

    public static final Supplier<CreativeModeTab> PLAIN_BANGLE = CREATIVE_MODE_TABS.register("bangle_items",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(BangItems.PLAIN_BANGLE.get()))
                    .title(Component.translatable("creativetab.bangles.bangle_items"))
                    .displayItems((params, output) -> {


                        var holders = params.holders();
                        var patterns = holders.lookup(IronsJewelryRegistries.Keys.PATTERN_REGISTRY_KEY);
                        var materials = holders.lookup(IronsJewelryRegistries.Keys.MATERIAL_REGISTRY_KEY);
                        if (patterns.isEmpty() || materials.isEmpty()) return;

                        patterns.get().listElements()
                                .filter(p -> p.isBound() && p.key().location().getNamespace().equals(Bangles.MODID))
                                .forEach(p -> {

                                    if (!p.value().unlockedByDefault()) {
                                        output.accept(PatternRecipeItem.of(p));
                                    }

                                    Item item = p.key().location().getPath().contains("anklet")
                                            ? BangItems.ANKLET.get() : BangItems.BRACELET.get();
                                    ItemStack stack = defaultJewelry(item, p, materials.get());
                                    if (!stack.isEmpty()) output.accept(stack);
                                });
                    }).build());




    private static ItemStack defaultJewelry(Item item, Holder<PatternDefinition> pattern,
                                            HolderLookup<MaterialDefinition> materials) {
        Map<Holder<PartDefinition>, Holder<MaterialDefinition>> parts = new HashMap<>();
        for (PartIngredient ingredient : pattern.value().partTemplate()) {
            Holder<PartDefinition> part = ingredient.part();
            var material = materials.listElements()
                    .filter(m -> m.isBound() && part.value().canUseMaterial(m))
                    .findFirst();
            if (material.isEmpty()) return ItemStack.EMPTY;
            parts.put(part, material.get());
        }
        ItemStack stack = new ItemStack(item);
        JewelryData.set(stack, new JewelryData(pattern, parts));
        return stack;
    }

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }

}
