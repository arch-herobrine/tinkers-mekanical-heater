package dev.archthefile.tmekheater.mixin;

import dev.archthefile.tmekheater.integration.ExternalHeatFuel;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slimeknights.tconstruct.smeltery.block.entity.module.FuelModule;
import slimeknights.tconstruct.smeltery.block.entity.module.MultitankFuelModule;

import java.util.List;
import java.util.function.Supplier;

@Mixin(value = MultitankFuelModule.class, remap = false)
public abstract class MultitankFuelModuleMixin {
    @Shadow(remap = false)
    @Final
    private Supplier<List<BlockPos>> tankSupplier;

    @Inject(method = "findFuel", at = @At("HEAD"), cancellable = true, remap = false)
    private void tmekheater$tryMechanicalHeater(boolean consume, CallbackInfoReturnable<Integer> cir) {
        FuelModule fuelModule = (FuelModule) (Object) this;
        int temperature = ExternalHeatFuel.find(fuelModule, tankSupplier.get(), consume);
        if (temperature > 0) {
            cir.setReturnValue(temperature);
        }
    }
}
