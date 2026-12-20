package dev.archthefile.tmekheater.client.gui;

import dev.archthefile.tmekheater.tile.TileEntityMechanicalHeater;
import mekanism.client.gui.GuiConfigurableTile;
import mekanism.client.gui.element.tab.GuiHeatTab;
import mekanism.common.MekanismLang;
import mekanism.common.inventory.container.tile.MekanismTileContainer;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.UnitDisplayUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

import java.util.Collections;
import java.util.List;

public class GuiMechanicalHeater extends GuiConfigurableTile<TileEntityMechanicalHeater, MekanismTileContainer<TileEntityMechanicalHeater>> {
    public GuiMechanicalHeater(MekanismTileContainer<TileEntityMechanicalHeater> container, Inventory inv, Component title) {
        super(container, inv, title);
    }

    @Override
    protected void addGuiElements() {
        super.addGuiElements();
        addRenderableWidget(new GuiHeatTab(this, () -> {
            Component temp = MekanismUtils.getTemperatureDisplay(tile.getTemperature(), UnitDisplayUtils.TemperatureUnit.KELVIN, true);
            Component environment = MekanismUtils.getTemperatureDisplay(tile.lastEnvironmentLoss, UnitDisplayUtils.TemperatureUnit.KELVIN, false);
            return List.of(MekanismLang.TEMPERATURE.translate(temp), MekanismLang.DISSIPATED_RATE.translate(environment));
        }));
    }
}
