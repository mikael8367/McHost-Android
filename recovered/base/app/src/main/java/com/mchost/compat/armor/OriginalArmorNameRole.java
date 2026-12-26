package com.mchost.compat.armor;

import com.unity3d.ads.metadata.MediationMetaData;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.FrameNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/original-armor-contract.jar:com/mchost/compat/armor/OriginalArmorNameRole.class */
public final class OriginalArmorNameRole {
    public static final String OWNER = "mod/azure/arachnids/armor/MIArmorMateral";
    public static final String JAR = "a0e0067e776e0302ec7b8016c56819d5f89c5650671c720bdb0810b852b485f4";
    public static final String CLASS = "4e9527e4a6b4c9160a6505e28be30e53a561344aefa40663e8b0bdd088e670ec";
    public static final String NAME = "method_7694";
    public static final String DESC = "()Ljava/lang/String;";

    static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed original armor material contract");
        }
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

    public static byte[] canonical(MethodNode methodNode) {
        MethodNode methodNode2 = new MethodNode(methodNode.access, methodNode.name, methodNode.desc, methodNode.signature, (String[]) methodNode.exceptions.toArray(new String[0]));
        methodNode.accept(methodNode2);
        for (AbstractInsnNode abstractInsnNode : methodNode2.instructions.toArray()) {
            if (abstractInsnNode instanceof FrameNode) {
                methodNode2.instructions.remove(abstractInsnNode);
            }
        }
        ClassWriter classWriter = new ClassWriter(0);
        classWriter.visit(61, 1, "McHostDataOnly", (String) null, "java/lang/Object", (String[]) null);
        methodNode2.accept(classWriter);
        classWriter.visitEnd();
        return classWriter.toByteArray();
    }

    static byte[] fields(ClassNode classNode) {
        ClassWriter classWriter = new ClassWriter(0);
        classWriter.visit(classNode.version, classNode.access, classNode.name, classNode.signature, classNode.superName, (String[]) classNode.interfaces.toArray(new String[0]));
        Iterator it = classNode.fields.iterator();
        while (it.hasNext()) {
            ((FieldNode) it.next()).accept(classWriter);
        }
        classWriter.visitEnd();
        return classWriter.toByteArray();
    }

    private static MethodNode getter(ClassNode classNode) {
        ArrayList arrayList = new ArrayList();
        for (MethodNode methodNode : classNode.methods) {
            if (NAME.equals(methodNode.name)) {
                arrayList.add(methodNode);
            }
        }
        require(arrayList.size() == 1);
        return (MethodNode) arrayList.get(0);
    }

    public static MethodNode pristine(byte[] bArr) {
        require(CLASS.equals(hash(bArr)));
        ClassNode classNode = new ClassNode();
        new ClassReader(bArr).accept(classNode, 0);
        require(classNode.version == 61 && OWNER.equals(classNode.name) && "java/lang/Enum".equals(classNode.superName) && classNode.interfaces.equals(Collections.singletonList("net/minecraft/class_1741")) && classNode.fields.size() == 11 && classNode.methods.size() == 14);
        MethodNode methodNode = getter(classNode);
        require(methodNode.access == 1 && DESC.equals(methodNode.desc) && methodNode.tryCatchBlocks.isEmpty());
        ArrayList arrayList = new ArrayList();
        for (AbstractInsnNode abstractInsnNode : methodNode.instructions.toArray()) {
            if (abstractInsnNode.getOpcode() >= 0) {
                arrayList.add(abstractInsnNode);
            }
        }
        require(arrayList.size() == 3 && (arrayList.get(0) instanceof VarInsnNode) && ((AbstractInsnNode) arrayList.get(0)).getOpcode() == 25 && ((VarInsnNode) arrayList.get(0)).var == 0 && (arrayList.get(1) instanceof FieldInsnNode) && ((AbstractInsnNode) arrayList.get(2)).getOpcode() == 176);
        FieldInsnNode fieldInsnNode = (FieldInsnNode) arrayList.get(1);
        require(fieldInsnNode.getOpcode() == 180 && OWNER.equals(fieldInsnNode.owner) && MediationMetaData.KEY_NAME.equals(fieldInsnNode.name) && "Ljava/lang/String;".equals(fieldInsnNode.desc));
        require(classNode.fields.stream().filter(fieldNode -> {
            return fieldNode.name.equals(MediationMetaData.KEY_NAME) && fieldNode.desc.equals("Ljava/lang/String;") && fieldNode.access == 18;
        }).count() == 1);
        require(methodNode.invisibleAnnotations != null && methodNode.invisibleAnnotations.size() == 1);
        AnnotationNode annotationNode = (AnnotationNode) methodNode.invisibleAnnotations.get(0);
        require(annotationNode.desc.equals("Lnet/fabricmc/api/Environment;") && annotationNode.values.size() == 2 && annotationNode.values.get(0).equals("value") && (annotationNode.values.get(1) instanceof String[]));
        require(Arrays.equals((String[]) annotationNode.values.get(1), new String[]{"Lnet/fabricmc/api/EnvType;", "CLIENT"}));
        return methodNode;
    }

    public static void apply(ClassNode classNode, byte[] bArr) {
        MethodNode methodNodePristine = pristine(bArr);
        ClassNode classNode2 = new ClassNode();
        new ClassReader(bArr).accept(classNode2, 0);
        require(classNode.version == classNode2.version && classNode.access == classNode2.access && OWNER.equals(classNode.name) && Objects.equals(classNode.signature, classNode2.signature) && Objects.equals(classNode.superName, classNode2.superName) && classNode.interfaces.equals(classNode2.interfaces));
        require(Arrays.equals(fields(classNode), fields(classNode2)) && classNode.methods.size() == 13 && classNode.methods.stream().noneMatch(methodNode -> {
            return NAME.equals(methodNode.name);
        }));
        HashSet hashSet = new HashSet();
        for (MethodNode methodNode2 : classNode.methods) {
            require(hashSet.add(methodNode2.name + methodNode2.desc));
            ArrayList arrayList = new ArrayList();
            for (MethodNode methodNode3 : classNode2.methods) {
                if (methodNode3.name.equals(methodNode2.name) && methodNode3.desc.equals(methodNode2.desc)) {
                    arrayList.add(methodNode3);
                }
            }
            require(arrayList.size() == 1 && Arrays.equals(canonical(methodNode2), canonical((MethodNode) arrayList.get(0))));
        }
        MethodNode methodNode4 = new MethodNode(methodNodePristine.access, methodNodePristine.name, methodNodePristine.desc, methodNodePristine.signature, (String[]) methodNodePristine.exceptions.toArray(new String[0]));
        methodNodePristine.accept(methodNode4);
        methodNode4.invisibleAnnotations.removeIf(annotationNode -> {
            return annotationNode.desc.equals("Lnet/fabricmc/api/Environment;");
        });
        classNode.methods.add(methodNode4);
    }
}
