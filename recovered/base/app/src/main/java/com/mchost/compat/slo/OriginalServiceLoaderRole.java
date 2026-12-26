package com.mchost.compat.slo;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/original-service-discovery.jar:com/mchost/compat/slo/OriginalServiceLoaderRole.class */
public final class OriginalServiceLoaderRole {
    public static final String OWNER = "telepathicgrunt/structure_layout_optimizer/utils/GeneralUtils";
    public static final String CLASS = "5361e4d85bcc2b442111469aa3a9ecbecebfbc6a15bff14d535d4f4cd5abd8fe";
    public static final String JAR = "1b46be2fa5f60a8275384e82c352b50709e5afcd1a637e1c99bea3333fa98efd";

    static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed original service discovery contract");
        }
    }

    public static String hash(byte[] bArr) {
        try {
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : MessageDigest.getInstance("SHA-256").digest(bArr)) {
                sb2.append(String.format("%02x", Integer.valueOf(b10 & 255)));
            }
            return sb2.toString();
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static byte[] canonical(ClassNode classNode) {
        ClassWriter classWriter = new ClassWriter(0);
        ClassNode classNode2 = new ClassNode();
        classNode.accept(classNode2);
        for (MethodNode methodNode : classNode2.methods) {
            for (AbstractInsnNode abstractInsnNode : methodNode.instructions.toArray()) {
                if (abstractInsnNode instanceof FrameNode) {
                    methodNode.instructions.remove(abstractInsnNode);
                }
            }
        }
        classNode2.accept(classWriter);
        return classWriter.toByteArray();
    }

    public static void apply(ClassNode classNode, byte[] bArr) {
        require(CLASS.equals(hash(bArr)));
        ClassNode classNode2 = new ClassNode();
        new ClassReader(bArr).accept(classNode2, 0);
        require(OWNER.equals(classNode.name) && Arrays.equals(canonical(classNode2), canonical(classNode)));
        ArrayList arrayList = new ArrayList();
        for (MethodNode methodNode : classNode.methods) {
            if (methodNode.name.equals("loadService")) {
                arrayList.add(methodNode);
            }
        }
        require(arrayList.size() == 1);
        MethodNode methodNode2 = (MethodNode) arrayList.get(0);
        require(methodNode2.access == 9 && methodNode2.desc.equals("(Ljava/lang/Class;)Ljava/lang/Object;") && methodNode2.tryCatchBlocks.isEmpty() && methodNode2.maxStack >= 2);
        ArrayList arrayList2 = new ArrayList();
        for (MethodInsnNode methodInsnNode : methodNode2.instructions.toArray()) {
            if ((methodInsnNode instanceof MethodInsnNode) && methodInsnNode.owner.equals("java/util/ServiceLoader") && methodInsnNode.name.equals("load")) {
                arrayList2.add(methodInsnNode);
            }
        }
        require(arrayList2.size() == 1);
        MethodInsnNode methodInsnNode2 = (MethodInsnNode) arrayList2.get(0);
        require(methodInsnNode2.getOpcode() == 184 && !methodInsnNode2.itf && methodInsnNode2.desc.equals("(Ljava/lang/Class;)Ljava/util/ServiceLoader;"));
        InsnList insnList = new InsnList();
        insnList.add(new VarInsnNode(25, 0));
        insnList.add(new MethodInsnNode(182, "java/lang/Class", "getClassLoader", "()Ljava/lang/ClassLoader;", false));
        methodNode2.instructions.insertBefore(methodInsnNode2, insnList);
        methodInsnNode2.desc = "(Ljava/lang/Class;Ljava/lang/ClassLoader;)Ljava/util/ServiceLoader;";
    }
}
