package com.mchost.compat.tick;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/mixed-tick-1201.jar:com/mchost/compat/tick/MixedTickRole.class */
public final class MixedTickRole {
    public static final String TARGET = "opekope2/lilac/impl/tick/TickNotifier";
    public static final String CLASS_HASH = "8b7a6a1b526397049a30def55285b16dd067c583c9d9564b20dad8cdac6b5915";
    private static final String CLIENT = "net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents";
    private static final String SERVER = "net/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents";
    private static final String EVENT = "net/fabricmc/fabric/api/event/Event";

    public static void apply(ClassNode classNode, byte[] bArr) throws Exception {
        if (bArr.length > 65536 || !CLASS_HASH.equals(hex(MessageDigest.getInstance("SHA-256").digest(bArr)))) {
            throw new IllegalStateException("Unreviewed original tick class");
        }
        if (!TARGET.equals(classNode.name) || !"java/lang/Object".equals(classNode.superName) || classNode.methods.size() != 7 || classNode.fields.size() != 2) {
            throw new IllegalStateException("Unexpected tick class shape");
        }
        if (!classNode.interfaces.equals(Arrays.asList("net/fabricmc/api/ModInitializer", "opekope2/lilac/api/tick/ITickNotifier", "net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents$EndWorldTick", "net/fabricmc/fabric/api/event/lifecycle/v1/ServerTickEvents$EndWorldTick"))) {
            throw new IllegalStateException("Unexpected tick interfaces");
        }
        MethodNode methodNodeMethod = method(classNode, "onInitialize", "()V");
        MethodNode methodNodeMethod2 = method(classNode, "onEndTick", "(Lnet/minecraft/class_638;)V");
        method(classNode, "onEndTick", "(Lnet/minecraft/class_3218;)V");
        method(classNode, "tick", "(Lnet/minecraft/class_1937;)V");
        method(classNode, "addHandler", "(Lopekope2/lilac/api/tick/ITickHandler;)V");
        ArrayList arrayList = new ArrayList();
        AbstractInsnNode first = methodNodeMethod.instructions.getFirst();
        while (true) {
            AbstractInsnNode abstractInsnNode = first;
            if (abstractInsnNode == null) {
                break;
            }
            if (abstractInsnNode.getOpcode() >= 0) {
                arrayList.add(abstractInsnNode);
            }
            first = abstractInsnNode.getNext();
        }
        if (arrayList.size() != 7 || !field((AbstractInsnNode) arrayList.get(0), CLIENT) || !aloadThis((AbstractInsnNode) arrayList.get(1)) || !register((AbstractInsnNode) arrayList.get(2)) || !field((AbstractInsnNode) arrayList.get(3), SERVER) || !aloadThis((AbstractInsnNode) arrayList.get(4)) || !register((AbstractInsnNode) arrayList.get(5)) || ((AbstractInsnNode) arrayList.get(6)).getOpcode() != 177 || !methodNodeMethod.tryCatchBlocks.isEmpty()) {
            throw new IllegalStateException("Unreviewed tick registration body");
        }
        classNode.interfaces.remove("net/fabricmc/fabric/api/client/event/lifecycle/v1/ClientTickEvents$EndWorldTick");
        classNode.methods.remove(methodNodeMethod2);
        for (int i4 = 0; i4 < 3; i4++) {
            methodNodeMethod.instructions.remove((AbstractInsnNode) arrayList.get(i4));
        }
    }

    private static MethodNode method(ClassNode classNode, String str, String str2) {
        MethodNode methodNode = null;
        for (MethodNode methodNode2 : classNode.methods) {
            if (str.equals(methodNode2.name) && str2.equals(methodNode2.desc)) {
                if (methodNode != null) {
                    throw new IllegalStateException("Ambiguous callback");
                }
                methodNode = methodNode2;
            }
        }
        if (methodNode == null) {
            throw new IllegalStateException("Required original callback missing");
        }
        return methodNode;
    }

    private static boolean field(AbstractInsnNode abstractInsnNode, String str) {
        return (abstractInsnNode instanceof FieldInsnNode) && abstractInsnNode.getOpcode() == 178 && str.equals(((FieldInsnNode) abstractInsnNode).owner) && "END_WORLD_TICK".equals(((FieldInsnNode) abstractInsnNode).name) && "Lnet/fabricmc/fabric/api/event/Event;".equals(((FieldInsnNode) abstractInsnNode).desc);
    }

    private static boolean aloadThis(AbstractInsnNode abstractInsnNode) {
        return (abstractInsnNode instanceof VarInsnNode) && abstractInsnNode.getOpcode() == 25 && ((VarInsnNode) abstractInsnNode).var == 0;
    }

    private static boolean register(AbstractInsnNode abstractInsnNode) {
        return (abstractInsnNode instanceof MethodInsnNode) && abstractInsnNode.getOpcode() == 182 && EVENT.equals(((MethodInsnNode) abstractInsnNode).owner) && "register".equals(((MethodInsnNode) abstractInsnNode).name) && "(Ljava/lang/Object;)V".equals(((MethodInsnNode) abstractInsnNode).desc);
    }

    static String hex(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x", Integer.valueOf(b10 & 255)));
        }
        return sb2.toString();
    }
}
