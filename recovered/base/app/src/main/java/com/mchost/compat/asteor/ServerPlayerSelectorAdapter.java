package com.mchost.compat.asteor;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/server-player-selector153.jar:com/mchost/compat/asteor/ServerPlayerSelectorAdapter.class */
public final class ServerPlayerSelectorAdapter {
    public static final String OWNER = "com/afoxxvi/asteorbar/network/NetworkHandler";
    public static final String CLASS_SHA256 = "1299a4923e2ec5dedc1e8184c3830bc8f0253a57c65d048faadcb8509ab8da0b";
    public static final String METHOD_SHA256 = "95fb6621bd152b227c39cb6a83f94a5f1458275d352580e5c8ad9374680e853f";
    public static final String CONTEXT = "net/minecraftforge/network/NetworkEvent$Context";
    public static final String DIRECTION = "net/minecraftforge/network/NetworkDirection";
    public static final String DESC = "(Lnet/minecraftforge/network/NetworkEvent$Context;)Lnet/minecraft/world/entity/player/Player;";

    private static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed server player selector layout");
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

    public static void apply(ClassNode classNode, boolean z2) {
        require(z2 && OWNER.equals(classNode.name) && "java/lang/Object".equals(classNode.superName) && classNode.interfaces.isEmpty() && classNode.fields.size() == 5 && classNode.methods.size() == 8);
        MethodNode methodNode = null;
        for (MethodNode methodNode2 : classNode.methods) {
            if (methodNode2.name.equals("getPlayer")) {
                require(methodNode == null && DESC.equals(methodNode2.desc) && methodNode2.access == 10);
                methodNode = methodNode2;
            }
        }
        require(methodNode != null && METHOD_SHA256.equals(hash(canonical(methodNode))));
        methodNode.instructions.clear();
        LabelNode labelNode = new LabelNode();
        methodNode.instructions.add(new VarInsnNode(25, 0));
        methodNode.instructions.add(new MethodInsnNode(182, CONTEXT, "getDirection", "()Lnet/minecraftforge/network/NetworkDirection;", false));
        methodNode.instructions.add(new FieldInsnNode(178, DIRECTION, "PLAY_TO_SERVER", "Lnet/minecraftforge/network/NetworkDirection;"));
        methodNode.instructions.add(new JumpInsnNode(166, labelNode));
        methodNode.instructions.add(new VarInsnNode(25, 0));
        methodNode.instructions.add(new MethodInsnNode(182, CONTEXT, "getSender", "()Lnet/minecraft/server/level/ServerPlayer;", false));
        methodNode.instructions.add(new InsnNode(176));
        methodNode.instructions.add(labelNode);
        methodNode.instructions.add(new FrameNode(3, 0, (Object[]) null, 0, (Object[]) null));
        methodNode.instructions.add(new InsnNode(1));
        methodNode.instructions.add(new InsnNode(176));
        methodNode.tryCatchBlocks.clear();
        methodNode.localVariables = null;
        methodNode.visibleLocalVariableAnnotations = null;
        methodNode.invisibleLocalVariableAnnotations = null;
        methodNode.maxStack = 2;
        methodNode.maxLocals = 1;
    }
}
