package dev.archthefile.tmekheater.registry;

import dev.archthefile.tmekheater.tile.TileEntityMechanicalHeater;
import mekanism.common.MekanismLang;
import mekanism.common.block.attribute.AttributeCustomSelectionBox;
import mekanism.common.content.blocktype.Machine;

public class TMekHeaterBlockTypes {
    public static final Machine<TileEntityMechanicalHeater> MECHANICAL_HEATER = Machine.MachineBuilder
            .createMachine(() -> TMekHeaterTileEntityTypes.MECHANICAL_HEATER, MekanismLang.NONE)
            .withGui(()->TMekHeaterContainerTypes.MECHANICAL_HEATER)
            .with(AttributeCustomSelectionBox.JSON)
            .withComputerSupport("mechanical_heater")
            .build();
}
