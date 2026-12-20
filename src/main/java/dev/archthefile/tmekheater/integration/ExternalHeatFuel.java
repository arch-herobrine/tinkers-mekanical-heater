package dev.archthefile.tmekheater.integration;

import dev.archthefile.tmekheater.tile.TileEntityMechanicalHeater;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.fluids.capability.IFluidHandler;
import slimeknights.tconstruct.smeltery.block.entity.controller.HeatingStructureBlockEntity;
import slimeknights.tconstruct.smeltery.block.entity.controller.MelterBlockEntity;
import slimeknights.tconstruct.smeltery.block.entity.module.FuelModule;

public final class ExternalHeatFuel {
    private static final double MAX_COOLING_MULTIPLIER = 5D;

    private ExternalHeatFuel() {
    }

    private static double getOutputTankFillRatio(BlockEntity parent) {
        int amount;
        int capacity;
        if (parent instanceof HeatingStructureBlockEntity heatingStructure) {
            amount = heatingStructure.getTank().getContained();
            capacity = heatingStructure.getTank().getCapacity();
        } else if (parent instanceof MelterBlockEntity melter) {
            IFluidHandler tank = melter.getTank();
            amount = tank.getFluidInTank(0).getAmount();
            capacity = tank.getTankCapacity(0);
        } else {
            return 0D;
        }
        if (capacity <= 0) {
            return 0D;
        }
        return Math.max(0D, Math.min(1D, amount / (double) capacity));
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
                double fillRatio = getOutputTankFillRatio(parent);
                heater.setExternalCoolingMultiplier(1D + (MAX_COOLING_MULTIPLIER - 1D) * fillRatio);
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
