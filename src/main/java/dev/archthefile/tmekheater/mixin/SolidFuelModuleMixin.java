package dev.archthefile.tmekheater.mixin;

import dev.archthefile.tmekheater.integration.ExternalFuelModule;
import dev.archthefile.tmekheater.integration.ExternalHeatFuel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slimeknights.tconstruct.smeltery.block.entity.module.FuelModule;
import slimeknights.tconstruct.smeltery.block.entity.module.SolidFuelModule;

import java.util.List;

@Mixin(value = SolidFuelModule.class, remap = false)
public abstract class SolidFuelModuleMixin {
    @Inject(method = "findFuel", at = @At("HEAD"), cancellable = true, remap = false)
    private void tmekheater$tryMechanicalHeater(boolean consume, CallbackInfoReturnable<Integer> cir) {
        FuelModule fuelModule = (FuelModule) (Object) this;
        BlockEntity parent = ((ExternalFuelModule) (Object) this).tmekheater$getParent();
        BlockPos heaterPos = parent.getBlockPos().below();
        int temperature = ExternalHeatFuel.find(fuelModule, List.of(heaterPos), consume);
        if (temperature > 0) {
            cir.setReturnValue(temperature);
        }
    }
}
