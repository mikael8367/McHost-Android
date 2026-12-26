package com.mchost.compat.cbc;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/cbc-server-visual-510.jar:com/mchost/compat/cbc/CbcEntityClientVisualPruner.class */
public final class CbcEntityClientVisualPruner {
    public static final String OWNER = "rbasamoyai/createbigcannons/index/CBCEntityTypes";
    public static final String METHOD_SHA256 = "5e14b537e41fcc0dede94cc2fcd2aad0045edd873cbaf4ebf438774d4b3df6c6";

    private static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed CBC client visual registration shape");
        }
    }

    public static byte[] methodBytes(MethodNode methodNode) {
        ClassWriter classWriter = new ClassWriter(0);
        classWriter.visit(52, 1, "McHostDataOnly", (String) null, "java/lang/Object", (String[]) null);
        methodNode.accept(classWriter);
        classWriter.visitEnd();
        return classWriter.toByteArray();
    }

    public static String hash(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(String.format("%02x", Integer.valueOf(b10 & 255)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static void apply(ClassNode classNode) {
        require(OWNER.equals(classNode.name) && "java/lang/Object".equals(classNode.superName) && classNode.interfaces.isEmpty() && classNode.fields.size() == 23 && classNode.methods.size() == 45);
        MethodNode methodNode = null;
        for (MethodNode methodNode2 : classNode.methods) {
            require(!methodNode2.desc.contains("dev/engine_room/flywheel/"));
            if (methodNode2.name.equals("registerVisuals")) {
                require(methodNode == null && methodNode2.desc.equals("()V") && methodNode2.access == 9);
                methodNode = methodNode2;
            } else {
                MethodInsnNode first = methodNode2.instructions.getFirst();
                while (true) {
                    MethodInsnNode methodInsnNode = first;
                    if (methodInsnNode != null) {
                        if (methodInsnNode instanceof MethodInsnNode) {
                            require(!methodInsnNode.owner.startsWith("dev/engine_room/flywheel/"));
                        }
                        first = methodInsnNode.getNext();
                    }
                }
            }
        }
        require(methodNode != null && METHOD_SHA256.equals(hash(methodBytes(methodNode))));
        methodNode.instructions.clear();
        methodNode.instructions.add(new InsnNode(177));
        methodNode.tryCatchBlocks.clear();
        methodNode.localVariables = null;
        methodNode.visibleLocalVariableAnnotations = null;
        methodNode.invisibleLocalVariableAnnotations = null;
        methodNode.maxStack = 0;
        methodNode.maxLocals = 0;
    }
}
