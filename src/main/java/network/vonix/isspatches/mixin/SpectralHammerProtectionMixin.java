package network.vonix.isspatches.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import io.redspace.ironsspellbooks.entity.spells.spectral_hammer.SpectralHammer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.FakePlayerFactory;

/** Supplies Forge's synthetic player when Spectral Hammer has no player owner. */
@Mixin(value = SpectralHammer.class, remap = false)
public abstract class SpectralHammerProtectionMixin {
    @ModifyArg(
            method = "lambda$tick$0",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraftforge/event/level/BlockEvent$BreakEvent;<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/entity/player/Player;)V",
                    remap = false
            ),
            index = 3,
            remap = false,
            require = 1
    )
    private Player vonix$ensureBreakPlayer(final Player owner) {
        if (owner != null) {
            return owner;
        }
        final Level level = ((Entity) (Object) this).level();
        return level instanceof ServerLevel serverLevel
                ? FakePlayerFactory.getMinecraft(serverLevel)
                : null;
    }
}
