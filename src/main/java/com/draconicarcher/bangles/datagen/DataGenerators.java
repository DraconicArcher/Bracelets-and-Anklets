package com.draconicarcher.bangles.datagen;

import com.draconicarcher.bangles.Bangles;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Set;

@EventBusSubscriber(modid = Bangles.MODID, bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        var lookup = event.getLookupProvider();

        // client generators
        generator.addProvider(event.includeClient(),
                new BangItemModelDataGenerator(packOutput, existingFileHelper));

        generator.addProvider(event.includeServer(),
                new BangCuriosSlotProvider(Bangles.MODID, packOutput, existingFileHelper, lookup));

        // server generators
        generator.addProvider(event.includeServer(),
                (DataProvider.Factory<DatapackBuiltinEntriesProvider>) output ->
                        new DatapackBuiltinEntriesProvider(
                                output,
                                lookup,
                                BangJewelryDataRegistryGenerator.builder,
                                Set.of(Bangles.MODID)));



    }
}