package com.mchost.compat.tick;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/mixed-tick-1201.jar:com/mchost/compat/tick/MixedTickPlugin.class */
public final class MixedTickPlugin implements IMixinConfigPlugin {
    private static final String ORIGINAL = "2e2c94fb9b349fc7b2de5e76c79f0199589d8b9ffc472c3cd8725d4ef6a67396d45b77606d6a5b114b318c759b3b1a834ee1603ca59155c5d141843a18d0ab66";
    private byte[] originalClass;

    public void onLoad(String str) {
        try {
            FabricLoader fabricLoader = FabricLoader.getInstance();
            if (fabricLoader.getEnvironmentType() != EnvType.SERVER) {
                throw new IllegalStateException("Dedicated server only");
            }
            ModContainer modContainer = (ModContainer) fabricLoader.getModContainer("lilac").orElseThrow(() -> {
                return new IllegalStateException("Original mixed-side library missing");
            });
            if (!"1.0.0-beta.3".equals(modContainer.getMetadata().getVersion().getFriendlyString())) {
                throw new IllegalStateException("Unreviewed mixed-side generation");
            }
            List paths = modContainer.getOrigin().getPaths();
            if (paths.size() != 1 || Files.isSymbolicLink((Path) paths.get(0)) || !Files.isRegularFile((Path) paths.get(0), new LinkOption[0]) || Files.size((Path) paths.get(0)) != 88101) {
                throw new IllegalStateException("Unreviewed mixed-side origin");
            }
            if (!ORIGINAL.equals(MixedTickRole.hex(MessageDigest.getInstance("SHA-512").digest(Files.readAllBytes((Path) paths.get(0)))))) {
                throw new IllegalStateException("Original mixed-side library changed");
            }
            Path path = (Path) modContainer.findPath("opekope2/lilac/impl/tick/TickNotifier.class").orElseThrow(() -> {
                return new IllegalStateException("Original tick class missing");
            });
            if (Files.size(path) > 65536) {
                throw new IllegalStateException("Tick class budget exceeded");
            }
            this.originalClass = Files.readAllBytes(path);
        } catch (Exception e10) {
            throw new IllegalStateException("Mixed-side binding rejected", e10);
        }
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        if (!MixedTickRole.TARGET.replace('/', '.').equals(str) || !"com.mchost.compat.tick.mixin.ServerTickRoleMixin".equals(str2)) {
            throw new IllegalStateException("Unexpected mixed-side target");
        }
        try {
            MixedTickRole.apply(classNode, this.originalClass);
            System.out.println("[McHost] MIXED_TICK_SERVER_BINDING original server callbacks retained");
        } catch (Exception e10) {
            throw new IllegalStateException("Mixed-side class shape rejected", e10);
        }
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return true;
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public List<String> getMixins() {
        return null;
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
