package com.mchost.compat.minemenu;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/minemenu-client-keys-1123.jar:com/mchost/compat/minemenu/MineMenuClientKeysRole.class */
public final class MineMenuClientKeysRole {
    public static final String OWNER = "dmillerw/menu/MineMenu";
    public static final String HELPER = "dmillerw/menu/helper/KeyReflectionHelper";
    private static final String METHOD = "setupCommon";
    private static final String HASH = "3eaad5c898ec0920336fe4a255edd7d73d66e7b903d2fbf1d8b8552fb97c7326";

    static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed MineMenu client key reflection shape");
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
        require(OWNER.equals(classNode.name) && "java/lang/Object".equals(classNode.superName) && classNode.interfaces.isEmpty() && classNode.fields.size() == 4 && classNode.methods.size() == 5);
        MethodNode methodNode = null;
        MethodInsnNode methodInsnNode = null;
        int i4 = 0;
        int i10 = 0;
        for (MethodNode methodNode2 : classNode.methods) {
            if (METHOD.equals(methodNode2.name)) {
                require(methodNode == null);
                methodNode = methodNode2;
                require(methodNode2.access == 2 && methodNode2.desc.equals("(Lnet/minecraftforge/fml/event/lifecycle/FMLCommonSetupEvent;)V") && HASH.equals(hash(canonical(methodNode2))));
            }
            for (MethodInsnNode methodInsnNode2 : methodNode2.instructions.toArray()) {
                if (methodInsnNode2 instanceof MethodInsnNode) {
                    MethodInsnNode methodInsnNode3 = methodInsnNode2;
                    if (methodInsnNode3.owner.equals(HELPER)) {
                        require(METHOD.equals(methodNode2.name) && methodInsnNode3.name.equals("gatherFields") && methodInsnNode3.desc.equals("()V") && methodInsnNode3.getOpcode() == 184 && !methodInsnNode3.itf);
                        i10++;
                        methodInsnNode = methodInsnNode3;
                    }
                    if (METHOD.equals(methodNode2.name) && methodInsnNode3.owner.equals("dmillerw/menu/network/PacketHandler") && methodInsnNode3.name.equals("initialize")) {
                        require(methodInsnNode3.getOpcode() == 184);
                        i4++;
                    }
                }
            }
        }
        require(methodNode != null && methodInsnNode != null && i10 == 1 && i4 == 1);
        methodNode.instructions.set(methodInsnNode, new InsnNode(0));
    }
}
