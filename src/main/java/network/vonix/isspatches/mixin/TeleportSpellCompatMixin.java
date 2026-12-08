package network.vonix.isspatches.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.spells.CastSource;
import io.redspace.ironsspellbooks.api.spells.ICastData;
import io.redspace.ironsspellbooks.spells.ender.TeleportSpell;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;

/** Clears incompatible additional cast data at Iron's Spellbooks' TeleportSpell boundary. */
@Mixin(value = TeleportSpell.class, remap = false)
public abstract class TeleportSpellCompatMixin {
    @Inject(method = "onCast", at = @At("HEAD"), remap = false, require = 1)
    private void vonix$clearIncompatibleCastData(final Level level, final int spellLevel,
                                                   final LivingEntity entity, final CastSource source,
                                                   final MagicData magicData, final CallbackInfo callback) {
        final ICastData data = magicData.getAdditionalCastData();
        if (data != null && !(data instanceof TeleportSpell.TeleportData)) {
            magicData.resetAdditionalCastData();
            System.out.println("[VonixIssPatches] Cleared incompatible TeleportSpell cast data: "
                    + data.getClass().getName());
        }
    }
}
