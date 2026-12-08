package com.draconicarcher.bangles;

import com.draconicarcher.bangles.datagen.BangItemTagProvider;
import com.draconicarcher.bangles.items.BangCreative;
import com.draconicarcher.bangles.items.BangItems;
import com.draconicarcher.bangles.registry.BangJewelryTypeRegistry;
import com.mojang.logging.LogUtils;
import io.redspace.ironsjewelry.ServerConfig;
import io.redspace.ironsjewelry.core.MaterialModifierDataHandler;
import io.redspace.ironsjewelry.item.PatternRecipeItem;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;


@Mod(Bangles.MODID)
public class Bangles {

    public static final String MODID = "bangles";

    private static final Logger LOGGER = LogUtils.getLogger();


        public Bangles(IEventBus modEventBus, ModContainer modContainer) {

            NeoForge.EVENT_BUS.addListener(Bangles::registerReloadListeners);



        NeoForge.EVENT_BUS.register(this);


        BangItems.register(modEventBus);
            BangJewelryTypeRegistry.register(modEventBus);
        BangCreative.register(modEventBus);
            BangItemTagProvider.register(modEventBus);


            modContainer.registerConfig(ModConfig.Type.SERVER, ServerConfig.SPEC);
        }

    public static void registerReloadListeners(AddReloadListenerEvent event) {
        event.addListener(new MaterialModifierDataHandler());
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("Walk like an Egyptian");
    }

    @EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Bangles.MODID, path);
    }

}
