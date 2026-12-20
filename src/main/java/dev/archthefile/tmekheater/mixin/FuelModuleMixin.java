package dev.archthefile.tmekheater.mixin;

import dev.archthefile.tmekheater.integration.ExternalFuelModule;
import net.minecraft.world.level.block.entity.BlockEntity;
import slimeknights.mantle.block.entity.MantleBlockEntity;
import slimeknights.tconstruct.smeltery.block.entity.module.FuelModule;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(value = FuelModule.class, remap = false)
public abstract class FuelModuleMixin implements ExternalFuelModule {
    @Shadow(remap = false)
    @Final
    protected MantleBlockEntity parent;

    @Shadow(remap = false)
    protected int fuel;

    @Shadow(remap = false)
    protected int fuelQuality;

    @Shadow(remap = false)
    protected int temperature;

    @Shadow(remap = false)
    protected int rate;

    @Override
    @Unique
    public BlockEntity tmekheater$getParent() {
        return parent;
    }

    @Override
    @Unique
    public void tmekheater$applyExternalFuel(int temperature) {
        fuel = Math.max(fuel, 1);
        fuelQuality = Math.max(fuelQuality, 1);
        this.temperature = temperature;
        rate = temperature / 100;
        parent.setChangedFast();
    }
}
