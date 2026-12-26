package com.mchost.compat.calc;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/calc-server-role-261.jar:com/mchost/compat/calc/CalcServerRole.class */
public final class CalcServerRole {
    public static String hash(byte[] bArr) throws Exception {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArrDigest) {
            sb2.append(String.format(Locale.ROOT, "%02x", Integer.valueOf(b10 & 255)));
        }
        return sb2.toString();
    }

    static byte[] methodBytes(MethodNode methodNode) {
        ClassWriter classWriter = new ClassWriter(0);
        classWriter.visit(69, 1, "McHostStaticMethodFingerprint", (String) null, "java/lang/Object", (String[]) null);
        methodNode.accept(classWriter);
        classWriter.visitEnd();
        return classWriter.toByteArray();
    }

    static String key(MethodNode methodNode) {
        return methodNode.name + methodNode.desc;
    }

    static boolean client(String str) {
        return str != null && (str.contains("net/minecraft/client/") || str.contains("net/fabricmc/fabric/api/client/"));
    }

    static boolean explicitlyClient(MethodNode methodNode) {
        ArrayList<AnnotationNode> arrayList = new ArrayList();
        if (methodNode.visibleAnnotations != null) {
            arrayList.addAll(methodNode.visibleAnnotations);
        }
        if (methodNode.invisibleAnnotations != null) {
            arrayList.addAll(methodNode.invisibleAnnotations);
        }
        for (AnnotationNode annotationNode : arrayList) {
            if (annotationNode.desc.equals("Lnet/fabricmc/api/Environment;") && annotationNode.values != null) {
                for (int i4 = 0; i4 + 1 < annotationNode.values.size(); i4 += 2) {
                    if (annotationNode.values.get(i4).equals("value") && (annotationNode.values.get(i4 + 1) instanceof String[])) {
                        String[] strArr = (String[]) annotationNode.values.get(i4 + 1);
                        if (strArr.length == 2 && strArr[0].equals("Lnet/fabricmc/api/EnvType;") && strArr[1].equals("CLIENT")) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static int apply(ClassNode classNode, byte[] bArr, String str, Set<String> set) throws Exception {
        if (!hash(bArr).equals(str)) {
            throw new IllegalStateException("Unreviewed class bytes");
        }
        ClassNode classNode2 = new ClassNode();
        new ClassReader(bArr).accept(classNode2, 0);
        if (!classNode2.name.equals(classNode.name) || !classNode2.superName.equals(classNode.superName) || !classNode2.interfaces.equals(classNode.interfaces)) {
            throw new IllegalStateException("Class hierarchy changed");
        }
        if (client(classNode.superName)) {
            throw new IllegalStateException("Client-only hierarchy");
        }
        if (classNode2.fields.size() != classNode.fields.size()) {
            throw new IllegalStateException("Fields changed");
        }
        for (int i4 = 0; i4 < classNode2.fields.size(); i4++) {
            FieldNode fieldNode = (FieldNode) classNode2.fields.get(i4);
            FieldNode fieldNode2 = (FieldNode) classNode.fields.get(i4);
            if (!fieldNode.name.equals(fieldNode2.name) || !fieldNode.desc.equals(fieldNode2.desc) || fieldNode.access != fieldNode2.access || client(fieldNode2.desc)) {
                throw new IllegalStateException("Field shape changed or client field");
            }
        }
        TreeMap treeMap = new TreeMap();
        for (MethodNode methodNode : classNode2.methods) {
            treeMap.put(key(methodNode), methodBytes(methodNode));
        }
        TreeSet treeSet = new TreeSet();
        for (MethodNode methodNode2 : classNode.methods) {
            String strKey = key(methodNode2);
            if (!treeSet.add(strKey) || !Arrays.equals((byte[]) treeMap.get(strKey), methodBytes(methodNode2))) {
                throw new IllegalStateException("Method changed before role separation: " + strKey);
            }
        }
        if (!treeMap.keySet().containsAll(set) || set.isEmpty()) {
            throw new IllegalStateException("Unexpected removal plan");
        }
        TreeSet<String> treeSet2 = new TreeSet(treeMap.keySet());
        treeSet2.removeAll(treeSet);
        for (String str2 : treeSet2) {
            MethodNode methodNode3 = (MethodNode) classNode2.methods.stream().filter(methodNode4 -> {
                return key(methodNode4).equals(str2);
            }).findFirst().orElseThrow(() -> {
                return new IllegalStateException("Unknown missing method");
            });
            if (!set.contains(str2) || !explicitlyClient(methodNode3)) {
                throw new IllegalStateException("Missing server/common or unannotated method: " + str2);
            }
        }
        int size = classNode.methods.size();
        classNode.methods.removeIf(methodNode5 -> {
            return set.contains(key(methodNode5));
        });
        if (classNode.name.equals("net/jsa2025/calcmod/CalcMod") && (!classNode.interfaces.remove("net/fabricmc/api/ClientModInitializer") || !classNode.interfaces.contains("net/fabricmc/api/DedicatedServerModInitializer"))) {
            throw new IllegalStateException("Initializer roles changed");
        }
        for (MethodNode methodNode6 : classNode.methods) {
            if (!Arrays.equals((byte[]) treeMap.get(key(methodNode6)), methodBytes(methodNode6))) {
                throw new IllegalStateException("Server/common method mutated");
            }
        }
        return size - classNode.methods.size();
    }
}
