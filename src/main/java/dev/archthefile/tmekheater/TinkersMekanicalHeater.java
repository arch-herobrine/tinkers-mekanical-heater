package dev.archthefile.tmekheater;

import com.mojang.logging.LogUtils;
import dev.archthefile.tmekheater.registry.TMekHeaterBlockTypes;
import dev.archthefile.tmekheater.registry.TMekHeaterBlocks;
import dev.archthefile.tmekheater.registry.TMekHeaterContainerTypes;
import dev.archthefile.tmekheater.registry.TMekHeaterTileEntityTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.slf4j.Logger;

@SuppressWarnings("removal")
@Mod(TinkersMekanicalHeater.MODID)
public class TinkersMekanicalHeater {

    // Define mod id in a common place for everything to reference
    public static final String MODID = "tmekheater";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public TinkersMekanicalHeater() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        TMekHeaterBlocks.BLOCKS.register(modEventBus);
        TMekHeaterContainerTypes.CONTAINER_TYPES.register(modEventBus);
        TMekHeaterTileEntityTypes.TILE_ENTITY_TYPES.register(modEventBus);

        MinecraftForge.EVENT_BUS.register(this);
    }
}
