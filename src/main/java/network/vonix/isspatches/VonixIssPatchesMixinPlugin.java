package network.vonix.isspatches;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import net.minecraftforge.forgespi.language.IModInfo;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.LoadingModList;

/** Applies each patch only to an upstream build whose bytecode was inspected. */
public final class VonixIssPatchesMixinPlugin implements IMixinConfigPlugin {
    private static final String HOST_ID = "irons_spellbooks";
    private static final Set<String> SUPPORTED_TELEPORT_HOST_VERSIONS = Set.of(
            "1.20.1-3.15.6", "1.20.1-3.16.3", "1.20.1-3.16.4"
    );
    private static String hostVersion = "<unknown>";
    private static String targetVersion = "<unknown>";

    @Override
    public void onLoad(final String mixinPackage) {
        targetVersion = readTargetVersion();
        hostVersion = readLoadingHostVersion();
    }

    private static String readLoadingHostVersion() {
        final LoadingModList loadingModList = FMLLoader.getLoadingModList();
        if (loadingModList == null) {
            return "<loading-list-absent>";
        }
        final var modFile = loadingModList.getModFileById(HOST_ID);
        if (modFile == null) {
            return "<absent>";
        }
        for (IModInfo modInfo : modFile.getMods()) {
            if (HOST_ID.equals(modInfo.getModId())) {
                return modInfo.getVersion().toString();
            }
        }
        return "<absent>";
    }

    private static String readTargetVersion() {
        final Properties properties = new Properties();
        try (InputStream stream = VonixIssPatchesMixinPlugin.class.getClassLoader()
                .getResourceAsStream("vonix_iss_patches.properties")) {
            if (stream == null) {
                return "<missing>";
            }
            properties.load(stream);
            return properties.getProperty("target_version", "<missing>");
        } catch (IOException exception) {
            return "<unreadable>";
        }
    }

    @Override
    public String getRefMapperConfig() { return null; }

    @Override
    public boolean shouldApplyMixin(final String targetClassName, final String mixinClassName) {
        final boolean exactHost = hostVersion.equals(targetVersion);
        final boolean isTeleport = mixinClassName.endsWith("TeleportSpellCompatMixin");
        final boolean isBlockProtection = mixinClassName.endsWith("SpectralHammerProtectionMixin")
                || mixinClassName.endsWith("TouchDigProtectionMixin");
        final boolean apply = exactHost
                && ((isTeleport && SUPPORTED_TELEPORT_HOST_VERSIONS.contains(targetVersion))
                || (isBlockProtection && "1.20.1-3.16.3".equals(targetVersion)));
        System.out.println("[VonixIssPatches] target=" + targetClassName
                + " mixin=" + mixinClassName + " host=" + hostVersion
                + " artifact_target=" + targetVersion + " apply=" + apply);
        return apply;
    }

    @Override public void acceptTargets(final Set<String> myTargets, final Set<String> otherTargets) { }
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(final String targetClassName, final ClassNode targetClass,
                                   final String mixinClassName, final IMixinInfo mixinInfo) { }
    @Override public void postApply(final String targetClassName, final ClassNode targetClass,
                                    final String mixinClassName, final IMixinInfo mixinInfo) { }
}
