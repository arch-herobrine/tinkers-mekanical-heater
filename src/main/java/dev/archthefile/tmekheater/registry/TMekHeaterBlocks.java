package dev.archthefile.tmekheater.registry;

import dev.archthefile.tmekheater.TinkersMekanicalHeater;
import dev.archthefile.tmekheater.tile.TileEntityMechanicalHeater;
import mekanism.common.block.prefab.BlockTile.BlockTileModel;
import mekanism.common.content.blocktype.Machine;
import mekanism.common.item.block.machine.ItemBlockMachine;
import mekanism.common.registration.impl.BlockDeferredRegister;
import mekanism.common.registration.impl.BlockRegistryObject;
import mekanism.common.resource.BlockResourceInfo;

public class TMekHeaterBlocks {
    public static final BlockDeferredRegister BLOCKS = new BlockDeferredRegister(TinkersMekanicalHeater.MODID);
    public static final BlockRegistryObject<BlockTileModel<TileEntityMechanicalHeater, Machine<TileEntityMechanicalHeater>>,ItemBlockMachine> MECHANICAL_HEATER = BLOCKS.register("mechanical_heater", () -> new BlockTileModel<>(TMekHeaterBlockTypes.MECHANICAL_HEATER, properties -> properties.mapColor(BlockResourceInfo.STEEL.getMapColor()).strength(0.2F)),ItemBlockMachine::new);
}