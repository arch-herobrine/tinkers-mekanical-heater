package dev.archthefile.tmekheater.tile;

import dev.archthefile.tmekheater.registry.TMekHeaterBlocks;
import mekanism.api.IContentsListener;
import mekanism.api.RelativeSide;
import mekanism.api.Upgrade;
import mekanism.api.math.FloatingLong;
import mekanism.common.capabilities.heat.CachedAmbientTemperature;
import mekanism.common.capabilities.heat.VariableHeatCapacitor;
import mekanism.common.capabilities.holder.heat.HeatCapacitorHelper;
import mekanism.common.capabilities.holder.heat.IHeatCapacitorHolder;
import mekanism.common.integration.computer.annotation.ComputerMethod;
import mekanism.common.integration.computer.annotation.SyntheticComputerMethod;
import mekanism.common.inventory.container.sync.dynamic.ContainerSync;
import mekanism.common.lib.transmitter.TransmissionType;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tile.component.config.ConfigInfo;
import mekanism.common.tile.component.config.DataType;
import mekanism.common.tile.component.config.slot.HeatSlotInfo;
import mekanism.common.tile.prefab.TileEntityConfigurableMachine;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class TileEntityMechanicalHeater extends TileEntityConfigurableMachine {
    private static final double AMBIENT_TEMPERATURE = 300D;
    private static final double MAX_EXTERNAL_COOLING_PER_TICK = 0.9D;

    @ContainerSync
    public VariableHeatCapacitor heatCapacitor;
    @SyntheticComputerMethod(getter = "getEnvironmentalLoss")
    public double lastEnvironmentLoss;
    private double externalCoolingMultiplier = 1D;

    @NotNull
    @Override
    public Set<Upgrade> getSupportedUpgrade() {
        return EnumSet.noneOf(Upgrade.class);
    }

    public TileEntityMechanicalHeater(BlockPos pos, BlockState state) {
        super(TMekHeaterBlocks.MECHANICAL_HEATER, pos, state);
        configComponent = new TileComponentConfig(this, TransmissionType.HEAT);
        ConfigInfo heatConfig = configComponent.getConfig(TransmissionType.HEAT);
        if (heatConfig != null) {
            heatConfig.addSlotInfo(DataType.INPUT, new HeatSlotInfo(true, false, List.of(heatCapacitor)));
            heatConfig.setCanEject(false);
            for (RelativeSide side : RelativeSide.values()) {
                heatConfig.setDataType(DataType.INPUT, side);
            }
        }

        ejectorComponent = new TileComponentEjector(this, () -> Long.MAX_VALUE, () -> Integer.MAX_VALUE, () -> FloatingLong.create(Long.MAX_VALUE));
        ejectorComponent.setOutputData(configComponent, TransmissionType.HEAT).setCanEject(type -> false);
    }

    @ComputerMethod
    public double getTemperature() {
        return heatCapacitor.getTemperature();
    }

    public void setExternalCoolingMultiplier(double multiplier) {
        if (Double.isFinite(multiplier)) {
            externalCoolingMultiplier = Math.max(1D, multiplier);
        }
    }

    @NotNull
    @Override
    protected IHeatCapacitorHolder getInitialHeatCapacitors(IContentsListener listener, CachedAmbientTemperature ambientTemperature) {
        HeatCapacitorHelper builder = HeatCapacitorHelper.forSide(this::getDirection);
        builder.addCapacitor(heatCapacitor = VariableHeatCapacitor.create(FloatingLong.MAX_VALUE.doubleValue(), () -> 300D, this), RelativeSide.TOP, RelativeSide.BOTTOM, RelativeSide.LEFT, RelativeSide.RIGHT, RelativeSide.BACK, RelativeSide.FRONT);
        return builder.build();
    }

    @Override
    public void onUpdateServer() {
        super.onUpdateServer();
        double temperatureBeforeCooling = getTemperature();
        lastEnvironmentLoss = simulateEnvironment();
        updateHeatCapacitors(null);
        if (lastEnvironmentLoss > 0 && externalCoolingMultiplier > 1D) {
            double maximumTotalLoss = Math.max(0D, temperatureBeforeCooling - AMBIENT_TEMPERATURE)
                  * MAX_EXTERNAL_COOLING_PER_TICK;
            double normalLoss = Math.max(0D, temperatureBeforeCooling - getTemperature());
            double extraLoss = Math.min(
                  lastEnvironmentLoss * (externalCoolingMultiplier - 1D),
                  Math.max(0D, maximumTotalLoss - normalLoss)
            );
            if (extraLoss > 0) {
                heatCapacitor.handleHeat(-extraLoss * heatCapacitor.getHeatCapacity());
                updateHeatCapacitors(null);
                lastEnvironmentLoss += extraLoss;
            }
        }
    }
}