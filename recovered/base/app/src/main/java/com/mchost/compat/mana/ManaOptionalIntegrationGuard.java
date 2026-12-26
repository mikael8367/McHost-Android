package com.mchost.compat.mana;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/mana-optional-integration-103.jar:com/mchost/compat/mana/ManaOptionalIntegrationGuard.class */
public final class ManaOptionalIntegrationGuard {
    public static final String OWNER = "com/nyfaria/manaunification/event/CommonForgeEvents";
    public static final String METHOD_SHA256 = "7e3093f898d0b5f185a1da11de3b741a5ff6cec895623b4a9fce843d1906293e";
    public static final String DESC = "(Lnet/minecraftforge/event/ItemAttributeModifierEvent;)V";

    private static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed optional mana integration shape");
        }
    }

    public static byte[] canonical(MethodNode methodNode) {
        MethodNode methodNode2 = new MethodNode(methodNode.access, methodNode.name, methodNode.desc, methodNode.signature, (String[]) methodNode.exceptions.toArray(new String[0]));
        methodNode.accept(methodNode2);
        for (AbstractInsnNode abstractInsnNode : methodNode2.instructions.toArray()) {
            if (abstractInsnNode instanceof FrameNode) {
                methodNode2.instructions.remove(abstractInsnNode);
            }
        }
        ClassWriter classWriter = new ClassWriter(0);
        classWriter.visit(52, 1, "McHostDataOnly", (String) null, "java/lang/Object", (String[]) null);
        methodNode2.accept(classWriter);
        classWriter.visitEnd();
        return classWriter.toByteArray();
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
        require(OWNER.equals(classNode.name) && "java/lang/Object".equals(classNode.superName) && classNode.interfaces.isEmpty() && classNode.fields.isEmpty() && classNode.methods.size() == 4);
        MethodNode methodNode = null;
        for (MethodNode methodNode2 : classNode.methods) {
            if (methodNode2.name.equals("onAttributeModify")) {
                require(methodNode == null && DESC.equals(methodNode2.desc) && methodNode2.access == 9);
                methodNode = methodNode2;
            }
        }
        require(methodNode != null && METHOD_SHA256.equals(hash(canonical(methodNode))));
        LabelNode labelNode = new LabelNode();
        InsnList insnList = new InsnList();
        insnList.add(new MethodInsnNode(184, "net/minecraftforge/fml/ModList", "get", "()Lnet/minecraftforge/fml/ModList;", false));
        insnList.add(new LdcInsnNode("irons_spellbooks"));
        insnList.add(new MethodInsnNode(182, "net/minecraftforge/fml/ModList", "isLoaded", "(Ljava/lang/String;)Z", false));
        insnList.add(new JumpInsnNode(154, labelNode));
        insnList.add(new InsnNode(177));
        insnList.add(labelNode);
        insnList.add(new FrameNode(3, 0, (Object[]) null, 0, (Object[]) null));
        methodNode.instructions.insert(insnList);
        methodNode.maxStack = Math.max(2, methodNode.maxStack);
    }
}
