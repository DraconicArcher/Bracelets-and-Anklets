package com.draconicarcher.bangles.datagen;

import com.draconicarcher.bangles.Bangles;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class BangItemModelDataGenerator extends ItemModelProvider {

    public static List<Consumer<BangItemModelDataGenerator>> toRegister = new ArrayList<>();

    public BangItemModelDataGenerator(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Bangles.MODID, exFileHelper);
    }

    @Override
    protected void registerModels() {
        toRegister.forEach(c -> c.accept(this));
    }

    public ItemModelBuilder simpleItem(DeferredHolder<Item, ? extends Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.withDefaultNamespace("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(Bangles.MODID, "item/" + item.getId().getPath()));
    }
}