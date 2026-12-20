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
    private static final int TCON_TANK_CAPACITY_PER_BLOCK = 1080;
    private static final int MAX_STRUCTURE_BLOCKS = 14 * 14 * 63;
    private static final double MIN_SIZE_COOLING_MULTIPLIER = 2D;
    private static final double MAX_COOLING_MULTIPLIER = 5D;
    private static final double COOLING_MULTIPLIER_PER_MB = 0.001D;
    private static final double COOLING_MULTIPLIER_SCALE = 10D;

    private ExternalHeatFuel() {
    }

    private static TankContents getOutputTankContents(BlockEntity parent) {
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
            return new TankContents(0, 0);
        }
        return new TankContents(amount, capacity);
    }

    private static double getCoolingMultiplier(BlockEntity parent, TankContents tankContents) {
        double sizeMultiplier = MIN_SIZE_COOLING_MULTIPLIER;
        if (parent instanceof HeatingStructureBlockEntity && tankContents.capacity() > 0) {
            double blockCount = tankContents.capacity() / (double) TCON_TANK_CAPACITY_PER_BLOCK;
            double sizeRatio = (blockCount - 1D) / (MAX_STRUCTURE_BLOCKS - 1D);
            sizeMultiplier += (MAX_COOLING_MULTIPLIER - MIN_SIZE_COOLING_MULTIPLIER)
                  * Math.max(0D, Math.min(1D, sizeRatio));
        }
        return (sizeMultiplier + Math.max(0, tankContents.amount()) * COOLING_MULTIPLIER_PER_MB)
              * COOLING_MULTIPLIER_SCALE;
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
                TankContents tankContents = getOutputTankContents(parent);
                heater.setExternalCoolingMultiplier(getCoolingMultiplier(parent, tankContents));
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

    private record TankContents(int amount, int capacity) {
    }
}
