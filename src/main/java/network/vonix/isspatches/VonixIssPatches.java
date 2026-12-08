package network.vonix.isspatches;

import net.minecraftforge.fml.common.Mod;

/** Server-side companion that backports two targeted Iron's Spellbooks fixes. */
@Mod(VonixIssPatches.MOD_ID)
public final class VonixIssPatches {
    public static final String MOD_ID = "vonix_iss_patches";

    public VonixIssPatches() {
        // Mixin configuration is discovered from mods.toml.
    }
}
