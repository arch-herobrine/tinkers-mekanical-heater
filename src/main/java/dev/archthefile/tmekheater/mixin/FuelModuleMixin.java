package dev.archthefile.tmekheater.mixin;

import dev.archthefile.tmekheater.integration.ExternalFuelModule;
import net.minecraft.world.level.block.entity.BlockEntity;
import slimeknights.mantle.block.entity.MantleBlockEntity;
import slimeknights.tconstruct.smeltery.block.entity.module.FuelModule;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin(FuelModule.class)
public abstract class FuelModuleMixin implements ExternalFuelModule {
    @Shadow
    @Final
    protected MantleBlockEntity parent;

    @Shadow
    protected int fuel;

    @Shadow
    protected int fuelQuality;

    @Shadow
    protected int temperature;

    @Shadow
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
        rate = 1;
        parent.setChangedFast();
    }
}
