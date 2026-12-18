package dev.archthefile.tmekheater.registry;

import dev.archthefile.tmekheater.TinkersMekanicalHeater;
import dev.archthefile.tmekheater.tile.TileEntityMechanicalHeater;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.registration.impl.ContainerTypeDeferredRegister;
import mekanism.common.registration.impl.ContainerTypeRegistryObject;

public class TMekHeaterContainerTypes {
    public static final ContainerTypeDeferredRegister CONTAINER_TYPES = new ContainerTypeDeferredRegister(TinkersMekanicalHeater.MODID);

    public static final ContainerTypeRegistryObject<MekanismTileContainer<TileEntityMechanicalHeater>> MECHANICAL_HEATER = CONTAINER_TYPES.register(TMekHeaterBlocks.MECHANICAL_HEATER, TileEntityMechanicalHeater.class);
}
