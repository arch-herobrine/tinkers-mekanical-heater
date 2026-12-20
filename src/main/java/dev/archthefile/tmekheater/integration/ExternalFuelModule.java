package dev.archthefile.tmekheater.integration;

import net.minecraft.world.level.block.entity.BlockEntity;

public interface ExternalFuelModule {
    BlockEntity tmekheater$getParent();

    void tmekheater$applyExternalFuel(int temperature);
}
