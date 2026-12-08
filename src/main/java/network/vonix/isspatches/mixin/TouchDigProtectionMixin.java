package network.vonix.isspatches.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.redspace.ironsspellbooks.spells.nature.TouchDigSpell;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;

/** Applies Forge block protection to Touch Dig casts made by non-player entities. */
@Mixin(value = TouchDigSpell.class, remap = false)
public abstract class TouchDigProtectionMixin {
    @Inject(method = "doDestroyBlock", at = @At("HEAD"), cancellable = true, remap = false, require = 1)
    private void vonix$checkMobBreakProtection(final Level level, final BlockPos pos,
                                                final LivingEntity entity, final CallbackInfo callback) {
        if (!(entity instanceof ServerPlayer) && level instanceof ServerLevel serverLevel) {
            final FakePlayer fakePlayer = FakePlayerFactory.getMinecraft(serverLevel);
            final int result = ForgeHooks.onBlockBreakEvent(
                    serverLevel,
                    fakePlayer.gameMode.getGameModeForPlayer(),
                    fakePlayer,
                    pos
            );
            if (result == -1) {
                callback.cancel();
            }
        }
    }
}
