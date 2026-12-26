package com.mchost.compat.calc;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: base.apk:mchost-compat/calc-server-role-261.jar:com/mchost/compat/calc/CalcRolePlugin.class */
public final class CalcRolePlugin implements IMixinConfigPlugin {
    private static final String ORIGINAL = "b942ea627211a39b9a0b5275bddafb57e7145bc4b124cc85c7fe1c017f157fd55e4d432a09d33ab9a1b53e74912bab0beb4893eb00b7316eb1bd5e79df4ad680";
    private final Map<String, byte[]> originals = new TreeMap();
    private final Map<String, String> hashes = new TreeMap();
    private final Map<String, String> mixins = new TreeMap();
    private final Map<String, Set<String>> removals = new TreeMap();
    private int applied;

    public void onLoad(String str) {
        try {
            FabricLoader fabricLoader = FabricLoader.getInstance();
            if (fabricLoader.getEnvironmentType() != EnvType.SERVER) {
                throw new IllegalStateException("Dedicated server only");
            }
            ModContainer modContainer = (ModContainer) fabricLoader.getModContainer("calcmod").orElseThrow(() -> {
                return new IllegalStateException("Original mod missing");
            });
            if (!"1.5.0+fabric.26.1".equals(modContainer.getMetadata().getVersion().getFriendlyString())) {
                throw new IllegalStateException("Unreviewed mod generation");
            }
            List paths = modContainer.getOrigin().getPaths();
            if (paths.size() != 1 || Files.isSymbolicLink((Path) paths.get(0)) || !Files.isRegularFile((Path) paths.get(0), new LinkOption[0]) || Files.size((Path) paths.get(0)) != 639149) {
                throw new IllegalStateException("Unreviewed origin");
            }
            byte[] bArrDigest = MessageDigest.getInstance("SHA-512").digest(Files.readAllBytes((Path) paths.get(0)));
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b10 & 255)));
            }
            if (!ORIGINAL.equals(sb2.toString())) {
                throw new IllegalStateException("Original artifact changed");
            }
            InputStream resourceAsStream = CalcRolePlugin.class.getResourceAsStream("/mchost-calc-role.tsv");
            try {
                if (resourceAsStream == null) {
                    throw new IllegalStateException("Plan missing");
                }
                byte[] allBytes = resourceAsStream.readAllBytes();
                if (allBytes.length > 65536) {
                    throw new IllegalStateException("Plan budget exceeded");
                }
                int i4 = 0;
                CalcRolePlan calcRolePlan = CalcRolePlan.parse(allBytes);
                for (String str2 : calcRolePlan.hashes.keySet()) {
                    this.hashes.put(str2, calcRolePlan.hashes.get(str2));
                    this.removals.put(str2, calcRolePlan.removals.get(str2));
                    int i10 = i4;
                    i4++;
                    this.mixins.put(str2, "com.mchost.compat.calc.mixin.CalcRole" + String.format(Locale.ROOT, "%02d", Integer.valueOf(i10)));
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                if (this.hashes.size() != 24) {
                    throw new IllegalStateException("Wrong target count");
                }
                for (String str3 : this.hashes.keySet()) {
                    Path path = (Path) modContainer.findPath(str3 + ".class").orElseThrow(() -> {
                        return new IllegalStateException("Original class missing");
                    });
                    if (Files.size(path) > 131072) {
                        throw new IllegalStateException("Class budget exceeded");
                    }
                    byte[] allBytes2 = Files.readAllBytes(path);
                    if (!CalcServerRole.hash(allBytes2).equals(this.hashes.get(str3))) {
                        throw new IllegalStateException("Original class changed");
                    }
                    this.originals.put(str3, allBytes2);
                }
            } catch (Throwable th2) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Exception e10) {
            throw new IllegalStateException("Calc server-role binding rejected", e10);
        }
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        try {
            String strReplace = str.replace('.', '/');
            if (!Objects.equals(this.mixins.get(strReplace), str2)) {
                throw new IllegalStateException("Unexpected target");
            }
            System.out.println("[McHost] CALC_SERVER_ROLE target=" + strReplace + " clientMethodsSeparated=" + CalcServerRole.apply(classNode, this.originals.get(strReplace), this.hashes.get(strReplace), this.removals.get(strReplace)) + " originalServerMethodsPreserved=true");
            this.applied++;
        } catch (Exception e10) {
            System.err.println("[McHost] CALC_ROLE_REJECTION target=" + str + " type=" + e10.getClass().getSimpleName() + " reason=" + e10.getMessage());
            throw new IllegalStateException("Calc class shape rejected", e10);
        }
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
        String strReplace = str.replace('.', '/');
        for (MethodNode methodNode : classNode.methods) {
            if (this.removals.get(strReplace).contains(methodNode.name + methodNode.desc)) {
                throw new IllegalStateException("Client method unexpectedly retained");
            }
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
}
