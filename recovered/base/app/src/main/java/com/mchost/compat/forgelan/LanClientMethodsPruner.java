package com.mchost.compat.forgelan;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/forge-lan-client-methods-176.jar:com/mchost/compat/forgelan/LanClientMethodsPruner.class */
public final class LanClientMethodsPruner {
    public static final String OWNER = "io/github/satxm/mcwifipnp/MCWiFiPnPUnit";
    private static final String CLIENT_ARGS = "(Lio/github/satxm/mcwifipnp/MCWiFiPnPUnit$Config;Lnet/minecraft/client/Minecraft;)V";
    private static final Map<String, String> HASHES;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("OpenToLan", "95a63da27aed2834966c9a7a6331ee60086884f1ce4d1554097dd9c957b882e4");
        linkedHashMap.put("UseUPnP", "7de92b9baf932a7acdf2ea6f3b2d0e946745c6001ae950737134cc497f744bff");
        linkedHashMap.put("CopyToClipboard", "62151f6968cf5af5e11ec12960955bc55f8486e069572e8935ed1707ffe0bf37");
        linkedHashMap.put("lambda$OpenToLan$0", "7a0c4c2b16b6ab82f89a6e2f524c059be031177c9c478086c793d4d016e8a75e");
        HASHES = Collections.unmodifiableMap(linkedHashMap);
    }

    private static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed LAN client-only method shape");
        }
    }

    public static boolean selected(String str) {
        return HASHES.containsKey(str);
    }

    public static byte[] methodBytes(MethodNode methodNode) {
        ClassWriter classWriter = new ClassWriter(0);
        classWriter.visit(52, 1, "McHostDataOnly", (String) null, "java/lang/Object", (String[]) null);
        methodNode.accept(classWriter);
        classWriter.visitEnd();
        return classWriter.toByteArray();
    }

    public static byte[] canonical(MethodNode methodNode) {
        MethodNode methodNode2 = new MethodNode(methodNode.access, methodNode.name, methodNode.desc, methodNode.signature, (String[]) methodNode.exceptions.toArray(new String[0]));
        methodNode.accept(methodNode2);
        for (AbstractInsnNode abstractInsnNode : methodNode2.instructions.toArray()) {
            if (abstractInsnNode instanceof FrameNode) {
                methodNode2.instructions.remove(abstractInsnNode);
            }
        }
        return methodBytes(methodNode2);
    }

    public static String hash(byte[] bArr) {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : MessageDigest.getInstance("SHA-256").digest(bArr)) {
                sb2.append(String.format("%02x", Integer.valueOf(b10 & 255)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static void apply(ClassNode classNode) {
        String str;
        require("io/github/satxm/mcwifipnp/MCWiFiPnPUnit".equals(classNode.name) && "java/lang/Object".equals(classNode.superName) && classNode.interfaces.isEmpty() && classNode.fields.size() == 3 && classNode.methods.size() == 18);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MethodNode methodNode : classNode.methods) {
            if (selected(methodNode.name)) {
                require(linkedHashMap.put(methodNode.name, methodNode) == null);
                require(methodNode.desc.equals(methodNode.name.equals("OpenToLan") ? "()V" : CLIENT_ARGS));
                require(methodNode.access == (methodNode.name.equals("lambda$OpenToLan$0") ? 4106 : 9));
                require(HASHES.get(methodNode.name).equals(hash(canonical(methodNode))));
            } else {
                for (MethodInsnNode methodInsnNode : methodNode.instructions.toArray()) {
                    if (methodInsnNode instanceof MethodInsnNode) {
                        str = methodInsnNode.owner;
                    } else if (methodInsnNode instanceof FieldInsnNode) {
                        str = ((FieldInsnNode) methodInsnNode).owner;
                    } else {
                        str = methodInsnNode instanceof TypeInsnNode ? ((TypeInsnNode) methodInsnNode).desc : "";
                    }
                    String str2 = str;
                    require((str2.equals("net/minecraft/client/Minecraft") || str2.equals("net/minecraft/client/server/IntegratedServer")) ? false : true);
                }
            }
        }
        require(linkedHashMap.keySet().equals(HASHES.keySet()));
        for (MethodNode methodNode2 : linkedHashMap.values()) {
            methodNode2.instructions.clear();
            methodNode2.instructions.add(new InsnNode(177));
            methodNode2.tryCatchBlocks.clear();
            methodNode2.localVariables = null;
            methodNode2.visibleLocalVariableAnnotations = null;
            methodNode2.invisibleLocalVariableAnnotations = null;
            methodNode2.maxStack = 0;
            methodNode2.maxLocals = 0;
            for (Type type : Type.getArgumentTypes(methodNode2.desc)) {
                methodNode2.maxLocals += type.getSize();
            }
        }
    }
}
