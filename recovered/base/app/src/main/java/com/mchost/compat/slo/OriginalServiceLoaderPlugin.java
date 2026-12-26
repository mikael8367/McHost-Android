package com.mchost.compat.slo;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/original-service-discovery.jar:com/mchost/compat/slo/OriginalServiceLoaderPlugin.class */
public final class OriginalServiceLoaderPlugin implements IMixinConfigPlugin {
    public void onLoad(String str) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public List<String> getMixins() {
        return null;
    }

    public void acceptTargets(Set<String> set, Set<String> set2) {
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return FabricLoader.getInstance().getEnvironmentType() == EnvType.SERVER;
    }

    private static byte[] source() throws IOException {
        FabricLoader fabricLoader = FabricLoader.getInstance();
        OriginalServiceLoaderRole.require(fabricLoader.getEnvironmentType() == EnvType.SERVER);
        OriginalServiceLoaderRole.require(((ModContainer) fabricLoader.getModContainer("minecraft").orElseThrow()).getMetadata().getVersion().getFriendlyString().equals("1.20.1"));
        OriginalServiceLoaderRole.require(((ModContainer) fabricLoader.getModContainer("fabricloader").orElseThrow()).getMetadata().getVersion().getFriendlyString().equals("0.17.2"));
        ModContainer modContainer = (ModContainer) fabricLoader.getModContainer("structure_layout_optimizer").orElseThrow();
        OriginalServiceLoaderRole.require(modContainer.getMetadata().getVersion().getFriendlyString().equals("1.0.10"));
        List paths = modContainer.getOrigin().getPaths();
        OriginalServiceLoaderRole.require(paths.size() == 1);
        Path path = (Path) paths.get(0);
        OriginalServiceLoaderRole.require(!Files.isSymbolicLink(path) && Files.isRegularFile(path, new LinkOption[0]) && Files.size(path) == 61013);
        OriginalServiceLoaderRole.require(OriginalServiceLoaderRole.JAR.equals(OriginalServiceLoaderRole.hash(Files.readAllBytes(path))));
        ZipFile zipFile = new ZipFile(path.toFile());
        try {
            OriginalServiceLoaderRole.require(Collections.list(zipFile.entries()).stream().filter(zipEntry -> {
                return zipEntry.getName().equals("telepathicgrunt/structure_layout_optimizer/utils/GeneralUtils.class");
            }).count() == 1);
            ZipEntry entry = zipFile.getEntry("telepathicgrunt/structure_layout_optimizer/utils/GeneralUtils.class");
            OriginalServiceLoaderRole.require(entry.getSize() > 0 && entry.getSize() < 65536);
            InputStream inputStream = zipFile.getInputStream(entry);
            try {
                byte[] nBytes = inputStream.readNBytes(65537);
                OriginalServiceLoaderRole.require(((long) nBytes.length) == entry.getSize());
                if (inputStream != null) {
                    inputStream.close();
                }
                zipFile.close();
                return nBytes;
            } catch (Throwable th2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            try {
                zipFile.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        OriginalServiceLoaderRole.require(OriginalServiceLoaderRole.OWNER.equals(classNode.name));
        try {
            OriginalServiceLoaderRole.apply(classNode, source());
            System.out.println("[McHost] Original Structure Layout Optimizer uses genuine service-interface classloader; provider and world generation preserved.");
        } catch (IOException e10) {
            throw new IllegalStateException("Original service source could not be verified", e10);
        }
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
