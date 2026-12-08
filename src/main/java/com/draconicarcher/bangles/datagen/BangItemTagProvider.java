package com.draconicarcher.bangles.datagen;

import com.draconicarcher.bangles.Bangles;
import com.draconicarcher.bangles.items.BangItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.minecraft.data.tags.ItemTagsProvider;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class BangItemTagProvider extends ItemTagsProvider {
    public static final TagKey<Item> CURIOS_BRACELET = curiosTag("bracelet");
    public static final TagKey<Item> CURIOS_ANKLET = curiosTag("anklet");

    public BangItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
                               CompletableFuture<TagsProvider.TagLookup<Block>> blockTags,
                               @Nullable ExistingFileHelper helper) {
        super(output, lookup, blockTags, Bangles.MODID, helper);
    }

    private static TagKey<Item> curiosTag(String slot) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", slot));
    }

    public static void register(IEventBus modEventBus) {
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(CURIOS_BRACELET).add(BangItems.BRACELET.get());
        tag(CURIOS_ANKLET).add(BangItems.ANKLET.get());
    }
}