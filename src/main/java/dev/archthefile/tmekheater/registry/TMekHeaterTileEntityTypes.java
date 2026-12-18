package dev.archthefile.tmekheater.registry;

import dev.archthefile.tmekheater.TinkersMekanicalHeater;
import dev.archthefile.tmekheater.tile.TileEntityMechanicalHeater;
import mekanism.common.registration.impl.TileEntityTypeDeferredRegister;
import mekanism.common.registration.impl.TileEntityTypeRegistryObject;
import mekanism.common.tile.base.TileEntityMekanism;

public class TMekHeaterTileEntityTypes {
    public static final TileEntityTypeDeferredRegister TILE_ENTITY_TYPES = new TileEntityTypeDeferredRegister(TinkersMekanicalHeater.MODID);

    public static final TileEntityTypeRegistryObject<TileEntityMechanicalHeater> MECHANICAL_HEATER = TILE_ENTITY_TYPES.register(TMekHeaterBlocks.MECHANICAL_HEATER, TileEntityMechanicalHeater::new, TileEntityMekanism::tickServer, TileEntityMekanism::tickClient);
}
