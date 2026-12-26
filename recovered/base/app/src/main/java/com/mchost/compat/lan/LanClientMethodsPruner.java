package com.mchost.compat.lan;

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

/* JADX INFO: loaded from: base.apk:mchost-compat/lan-client-methods-176.jar:com/mchost/compat/lan/LanClientMethodsPruner.class */
public final class LanClientMethodsPruner {
    public static final String OWNER = "io/github/satxm/mcwifipnp/MCWiFiPnPUnit";
    private static final String CLIENT_ARGS = "(Lio/github/satxm/mcwifipnp/MCWiFiPnPUnit$Config;Lnet/minecraft/class_310;)V";
    private static final Map<String, String> HASHES;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("OpenToLan", "7f852623107bc4e78f221e1091065dfc9372887c154b8ad41cfdeabbd165e94e");
        linkedHashMap.put("UseUPnP", "933d6c9f0f0fb6fba833b961067f275eae3beddab59e551efebe3121f693cc89");
        linkedHashMap.put("CopyToClipboard", "9ecdbe8541c07ea786a675ed12525a9f3bef21a8427e9be0ceca81aceac52fef");
        linkedHashMap.put("lambda$OpenToLan$0", "919e02c4f5ed27e719f39bff39bf2cc0a84c5007abe40e006a47069413b0622e");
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
                    require((str2.equals("net/minecraft/class_310") || str2.equals("net/minecraft/class_1132")) ? false : true);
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
