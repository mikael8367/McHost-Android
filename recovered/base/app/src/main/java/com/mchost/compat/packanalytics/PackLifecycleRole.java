package com.mchost.compat.packanalytics;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.ListIterator;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TypeInsnNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/pack-scheduler-1211.jar:com/mchost/compat/packanalytics/PackLifecycleRole.class */
public final class PackLifecycleRole {
    public static final String TARGET = "toni/packanalytics/PackAnalytics";
    public static final String ORIGINAL_CLASS_SHA256 = "bb868601247062ad8194a66f7aa273415d0e99675a609a3257f4cf8cb5dd1d9a";
    public static final String HELPER = "com/mchost/compat/packanalytics/ScheduledTaskLifecycle";

    private static String hex(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x", Integer.valueOf(b10 & 255)));
        }
        return sb2.toString();
    }

    public static void apply(ClassNode classNode, byte[] bArr) throws Exception {
        if (bArr.length > 65536 || !ORIGINAL_CLASS_SHA256.equals(hex(MessageDigest.getInstance("SHA-256").digest(bArr)))) {
            throw new IllegalStateException("Unreviewed original scheduler class");
        }
        ClassNode classNode2 = new ClassNode();
        new ClassReader(bArr).accept(classNode2, 0);
        if (!TARGET.equals(classNode.name) || !classNode2.superName.equals(classNode.superName) || !classNode2.interfaces.equals(classNode.interfaces) || classNode.methods.size() != classNode2.methods.size() || classNode.fields.size() != classNode2.fields.size()) {
            throw new IllegalStateException("Unexpected scheduler class shape");
        }
        MethodNode methodNodeMethod = method(classNode, "startKeepAliveTask", "()V");
        MethodNode methodNodeMethod2 = method(classNode, "sendKeepAliveRequest", "(Z)V");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ListIterator it = methodNodeMethod.instructions.iterator();
        while (it.hasNext()) {
            MethodInsnNode methodInsnNode = (AbstractInsnNode) it.next();
            if (methodInsnNode instanceof MethodInsnNode) {
                MethodInsnNode methodInsnNode2 = methodInsnNode;
                if (methodInsnNode2.getOpcode() == 184 && methodInsnNode2.owner.equals("java/util/concurrent/Executors") && methodInsnNode2.name.equals("newScheduledThreadPool") && methodInsnNode2.desc.equals("(I)Ljava/util/concurrent/ScheduledExecutorService;")) {
                    arrayList.add(methodInsnNode2);
                }
            }
        }
        ListIterator it2 = methodNodeMethod2.instructions.iterator();
        while (it2.hasNext()) {
            TypeInsnNode typeInsnNode = (AbstractInsnNode) it2.next();
            if ((typeInsnNode instanceof TypeInsnNode) && typeInsnNode.getOpcode() == 192 && typeInsnNode.desc.equals("java/net/HttpURLConnection")) {
                arrayList2.add(typeInsnNode);
            }
        }
        if (arrayList.size() != 1 || arrayList2.size() != 1) {
            throw new IllegalStateException("Reviewed scheduler call sites changed");
        }
        methodNodeMethod.instructions.insert((AbstractInsnNode) arrayList.get(0), new MethodInsnNode(184, HELPER, "track", "(Ljava/util/concurrent/ScheduledExecutorService;)Ljava/util/concurrent/ScheduledExecutorService;", false));
        methodNodeMethod2.instructions.insert((AbstractInsnNode) arrayList2.get(0), new MethodInsnNode(184, HELPER, "boundedConnection", "(Ljava/net/HttpURLConnection;)Ljava/net/HttpURLConnection;", false));
    }

    private static MethodNode method(ClassNode classNode, String str, String str2) {
        MethodNode methodNode = null;
        for (MethodNode methodNode2 : classNode.methods) {
            if (methodNode2.name.equals(str) && methodNode2.desc.equals(str2)) {
                if (methodNode != null) {
                    throw new IllegalStateException("Ambiguous scheduler method");
                }
                methodNode = methodNode2;
            }
        }
        if (methodNode == null) {
            throw new IllegalStateException("Missing scheduler method");
        }
        return methodNode;
    }
}
