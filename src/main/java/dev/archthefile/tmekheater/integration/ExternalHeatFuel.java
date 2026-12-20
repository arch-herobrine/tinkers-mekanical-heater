package dev.archthefile.tmekheater.integration;

import dev.archthefile.tmekheater.tile.TileEntityMechanicalHeater;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import slimeknights.tconstruct.smeltery.block.entity.module.FuelModule;

public final class ExternalHeatFuel {
    private static final double MEKANISM_AMBIENT_TEMPERATURE = 300D;

    private ExternalHeatFuel() {
    }

    public static int find(FuelModule fuelModule, Iterable<BlockPos> positions, boolean consume) {
        ExternalFuelModule access = (ExternalFuelModule) (Object) fuelModule;
        BlockEntity parent = access.tmekheater$getParent();
        Level level = parent.getLevel();
        if (level == null || level.isClientSide) {
            return 0;
        }

        for (BlockPos pos : positions) {
            BlockEntity blockEntity = level.getBlockEntity(pos);
            if (blockEntity instanceof TileEntityMechanicalHeater heater) {
                double temperature = heater.getTemperature();
                if (Double.isFinite(temperature) && temperature > 1300D) {
                    int fuelTemperature = (int) Math.min(temperature - 300D, Integer.MAX_VALUE);
                    if (consume) {
                        access.tmekheater$applyExternalFuel(fuelTemperature);
                    }
                    return fuelTemperature;
                }
            }
        }
        return 0;
    }
}
