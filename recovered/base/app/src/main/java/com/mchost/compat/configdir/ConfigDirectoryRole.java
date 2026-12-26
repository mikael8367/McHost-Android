package com.mchost.compat.configdir;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/skeleton-server-config-path-101.jar:com/mchost/compat/configdir/ConfigDirectoryRole.class */
public final class ConfigDirectoryRole {
    public static final String OWNER = "net/trueHorse/config_skeleton/config/ConfigurableSkeletonConfig";
    public static final String BINDING = "com/mchost/compat/configdir/ServerDirectoryBinding";

    static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed Configurable Skeleton directory binding");
        }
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
        require(OWNER.equals(classNode.name) && "java/lang/Object".equals(classNode.superName) && classNode.interfaces.isEmpty() && classNode.fields.size() == 3 && classNode.methods.size() == 8);
        MethodNode methodNode = null;
        MethodInsnNode methodInsnNode = null;
        FieldInsnNode fieldInsnNode = null;
        int i4 = 0;
        for (MethodNode methodNode2 : classNode.methods) {
            if (methodNode2.name.equals("<clinit>")) {
                require(methodNode == null);
                methodNode = methodNode2;
                require(methodNode2.desc.equals("()V") && methodNode2.access == 8 && hash(canonical(methodNode2)).equals("0985d2a408c583d82f34758961be0f5c88477be630d6afe2bb06b23eb8131206"));
            }
            for (MethodInsnNode methodInsnNode2 : methodNode2.instructions.toArray()) {
                if ((methodInsnNode2 instanceof MethodInsnNode) && methodInsnNode2.owner.equals("net/minecraft/client/Minecraft")) {
                    MethodInsnNode methodInsnNode3 = methodInsnNode2;
                    i4++;
                    require(methodNode2.name.equals("<clinit>") && methodInsnNode == null && methodInsnNode3.getOpcode() == 184 && !methodInsnNode3.itf && methodInsnNode3.name.equals("m_91087_") && methodInsnNode3.desc.equals("()Lnet/minecraft/client/Minecraft;"));
                    methodInsnNode = methodInsnNode3;
                }
                if ((methodInsnNode2 instanceof FieldInsnNode) && ((FieldInsnNode) methodInsnNode2).owner.equals("net/minecraft/client/Minecraft")) {
                    FieldInsnNode fieldInsnNode2 = (FieldInsnNode) methodInsnNode2;
                    i4++;
                    require(methodNode2.name.equals("<clinit>") && fieldInsnNode == null && fieldInsnNode2.getOpcode() == 180 && fieldInsnNode2.name.equals("f_91069_") && fieldInsnNode2.desc.equals("Ljava/io/File;"));
                    fieldInsnNode = fieldInsnNode2;
                }
            }
        }
        require((methodNode == null || methodInsnNode == null || fieldInsnNode == null || i4 != 2 || methodInsnNode.getNext() != fieldInsnNode) ? false : true);
        methodNode.instructions.set(methodInsnNode, new MethodInsnNode(184, BINDING, "directory", "()Ljava/io/File;", false));
        methodNode.instructions.remove(fieldInsnNode);
    }
}
