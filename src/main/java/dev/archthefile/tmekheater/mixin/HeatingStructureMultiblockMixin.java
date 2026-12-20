package dev.archthefile.tmekheater.mixin;

import dev.archthefile.tmekheater.tile.TileEntityMechanicalHeater;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import slimeknights.tconstruct.smeltery.block.entity.multiblock.HeatingStructureMultiblock;
import slimeknights.tconstruct.smeltery.block.entity.multiblock.MultiblockCuboid;

import java.util.List;

@Mixin(value = HeatingStructureMultiblock.class, remap = false)
public abstract class HeatingStructureMultiblockMixin {
    @Shadow(remap = false)
    @Final
    protected List<BlockPos> tanks;

    @Inject(
          method = "isValidBlock(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lslimeknights/tconstruct/smeltery/block/entity/multiblock/MultiblockCuboid$CuboidSide;Z)Z",
          at = @At("HEAD"),
          cancellable = true,
          remap = false
    )
    private void tmekheater$acceptMechanicalHeater(
          Level level, BlockPos pos, MultiblockCuboid.CuboidSide side, boolean isFrame,
          CallbackInfoReturnable<Boolean> cir
    ) {
        if (side == MultiblockCuboid.CuboidSide.FLOOR && !isFrame) {
            return;
        }
        if (level.getBlockEntity(pos) instanceof TileEntityMechanicalHeater) {
            if (!tanks.contains(pos)) {
                tanks.add(pos.immutable());
            }
            cir.setReturnValue(true);
        }
    }
}
