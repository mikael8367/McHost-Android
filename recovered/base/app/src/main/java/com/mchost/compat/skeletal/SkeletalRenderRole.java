package com.mchost.compat.skeletal;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/skeletal-server-render-133.jar:com/mchost/compat/skeletal/SkeletalRenderRole.class */
public final class SkeletalRenderRole {
    public static final String OWNER = "net/lightglow/skeletalremains/SkeletalRemains";
    public static final String HELPER = "net/lightglow/skeletalremains/common/util/SKItemProperties";
    private static final String METHOD = "lambda$commonSetup$0";
    private static final String HASH = "b0060ca7311b59927890781405152f66ac98b3731ba51e799ccd03ebc333d652";

    static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed Skeletal Remains rendering shape");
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
        require(OWNER.equals(classNode.name) && "java/lang/Object".equals(classNode.superName) && classNode.interfaces.isEmpty() && classNode.fields.size() == 2 && classNode.methods.size() == 5);
        MethodNode methodNode = null;
        MethodInsnNode methodInsnNode = null;
        int i4 = 0;
        int i10 = 0;
        for (MethodNode methodNode2 : classNode.methods) {
            if (METHOD.equals(methodNode2.name)) {
                require(methodNode == null);
                methodNode = methodNode2;
                require(methodNode2.access == 4106 && methodNode2.desc.equals("()V") && HASH.equals(hash(canonical(methodNode2))));
            }
            for (MethodInsnNode methodInsnNode2 : methodNode2.instructions.toArray()) {
                if (methodInsnNode2 instanceof MethodInsnNode) {
                    MethodInsnNode methodInsnNode3 = methodInsnNode2;
                    if (methodInsnNode3.owner.equals(HELPER)) {
                        require(METHOD.equals(methodNode2.name) && methodInsnNode3.name.equals("addItemProperties") && methodInsnNode3.desc.equals("()V") && methodInsnNode3.getOpcode() == 184 && !methodInsnNode3.itf);
                        i10++;
                        methodInsnNode = methodInsnNode3;
                    }
                    if (METHOD.equals(methodNode2.name) && methodInsnNode3.owner.equals("net/minecraft/world/entity/SpawnPlacements") && methodInsnNode3.name.equals("m_21754_")) {
                        require(methodInsnNode3.getOpcode() == 184);
                        i4++;
                    }
                }
            }
        }
        require(methodNode != null && methodInsnNode != null && i10 == 1 && i4 == 4);
        methodNode.instructions.set(methodInsnNode, new InsnNode(0));
    }
}
