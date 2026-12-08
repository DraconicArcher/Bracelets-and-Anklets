package com.draconicarcher.bangles.datagen;

import com.draconicarcher.bangles.Bangles;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import top.theillusivec4.curios.api.CuriosDataProvider;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.concurrent.CompletableFuture;

public class BangCuriosSlotProvider extends CuriosDataProvider {

    public BangCuriosSlotProvider(String modId, PackOutput output,
                              ExistingFileHelper fileHelper,
                              CompletableFuture<HolderLookup.Provider> registries) {
        super(modId, output, fileHelper, registries);
    }

        @Override
        public void generate(HolderLookup.Provider registries, ExistingFileHelper fileHelper) {
            this.createSlot("anklet")
                    .size(2)
                    .icon(Bangles.id("slot/anklet"))
                    .dropRule(ICurio.DropRule.ALWAYS_KEEP)
                    .addCosmetic(false);
            this.createEntities("anklet_entities")
                    .addPlayer()
                    .addSlots("anklet");



        this.createSlot("bracelet")
                .size(2)
                .dropRule(ICurio.DropRule.ALWAYS_KEEP)
                .addCosmetic(false);
        this.createEntities("bracelet_entities")
                .addPlayer()
                .addSlots("bracelet");
    }

}