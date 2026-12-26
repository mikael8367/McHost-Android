package com.mchost.compat.armor;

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

/* JADX INFO: loaded from: base.apk:mchost-compat/original-armor-contract.jar:com/mchost/compat/armor/OriginalArmorNamePlugin.class */
public final class OriginalArmorNamePlugin implements IMixinConfigPlugin {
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
        OriginalArmorNameRole.require(fabricLoader.getEnvironmentType() == EnvType.SERVER);
        OriginalArmorNameRole.require(((ModContainer) fabricLoader.getModContainer("minecraft").orElseThrow()).getMetadata().getVersion().getFriendlyString().equals("1.20.1"));
        OriginalArmorNameRole.require(((ModContainer) fabricLoader.getModContainer("fabricloader").orElseThrow()).getMetadata().getVersion().getFriendlyString().equals("0.15.6"));
        ModContainer modContainer = (ModContainer) fabricLoader.getModContainer("arachnids").orElseThrow();
        OriginalArmorNameRole.require(modContainer.getMetadata().getVersion().getFriendlyString().equals("0.0.33"));
        List paths = modContainer.getOrigin().getPaths();
        OriginalArmorNameRole.require(paths.size() == 1);
        Path path = (Path) paths.get(0);
        OriginalArmorNameRole.require(!Files.isSymbolicLink(path) && Files.isRegularFile(path, new LinkOption[0]) && Files.size(path) == 960107);
        OriginalArmorNameRole.require(OriginalArmorNameRole.JAR.equals(OriginalArmorNameRole.hash(Files.readAllBytes(path))));
        ZipFile zipFile = new ZipFile(path.toFile());
        try {
            OriginalArmorNameRole.require(Collections.list(zipFile.entries()).stream().filter(zipEntry -> {
                return zipEntry.getName().equals("mod/azure/arachnids/armor/MIArmorMateral.class");
            }).count() == 1);
            ZipEntry entry = zipFile.getEntry("mod/azure/arachnids/armor/MIArmorMateral.class");
            OriginalArmorNameRole.require(entry.getSize() > 0 && entry.getSize() < 65536);
            InputStream inputStream = zipFile.getInputStream(entry);
            try {
                byte[] nBytes = inputStream.readNBytes(65537);
                OriginalArmorNameRole.require(((long) nBytes.length) == entry.getSize());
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
        OriginalArmorNameRole.require(OriginalArmorNameRole.OWNER.equals(classNode.name));
        try {
            OriginalArmorNameRole.apply(classNode, source());
            System.out.println("[McHost] Original armor material name getter restored on dedicated server; source JAR and gameplay preserved.");
        } catch (IOException e10) {
            throw new IllegalStateException("Original armor source could not be verified", e10);
        }
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
