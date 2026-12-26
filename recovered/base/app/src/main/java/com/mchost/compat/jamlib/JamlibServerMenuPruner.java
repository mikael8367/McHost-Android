package com.mchost.compat.jamlib;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/jamlib-server-menu-107.jar:com/mchost/compat/jamlib/JamlibServerMenuPruner.class */
public final class JamlibServerMenuPruner {
    public static final String OWNER = "io/github/jamalam360/jamlib/config/ConfigManager";
    public static final String METHOD_SHA256 = "42b8f1dbc89baf9b8df17ee733723ddd67a57bd982eb7baa3dfe491a3462c7be";

    private static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed JamLib client menu notification shape");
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
        require(OWNER.equals(classNode.name) && "java/lang/Object".equals(classNode.superName) && classNode.interfaces.isEmpty() && classNode.fields.size() == 7 && classNode.methods.size() == 16);
        MethodNode methodNode = null;
        for (MethodNode methodNode2 : classNode.methods) {
            if (methodNode2.name.equals("tryNotifyModMenuCompatibilityOfNewConfigManager")) {
                require(methodNode == null && methodNode2.desc.equals("()V") && methodNode2.access == 10);
                methodNode = methodNode2;
            }
        }
        require(methodNode != null && METHOD_SHA256.equals(hash(canonical(methodNode))));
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
