package com.mchost.compat.ryo;

import com.mchost.compat.armor.OriginalArmorNameRole;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/* JADX INFO: loaded from: base.apk:mchost-compat/ryo-server-side-023.jar:com/mchost/compat/ryo/RyoServerUiPruner.class */
public final class RyoServerUiPruner {
    private static final String OWNER = "org/thinkingstudio/ryoamiclights/forge/RyoamicLightsForge";
    private static final Map<String, String> METHODS;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("<init>", "()V");
        linkedHashMap.put("onInitializeClient", "()V");
        linkedHashMap.put("lambda$onInitializeClient$4", "()Lnet/minecraftforge/client/ConfigScreenHandler$ConfigScreenFactory;");
        linkedHashMap.put("lambda$onInitializeClient$3", "(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/gui/screens/Screen;)Lnet/minecraft/client/gui/screens/Screen;");
        linkedHashMap.put("lambda$onInitializeClient$2", "()Lnet/minecraftforge/fml/IExtensionPoint$DisplayTest;");
        linkedHashMap.put("lambda$onInitializeClient$1", "(Ljava/lang/String;Ljava/lang/Boolean;)Z");
        linkedHashMap.put("lambda$onInitializeClient$0", OriginalArmorNameRole.DESC);
        METHODS = Collections.unmodifiableMap(linkedHashMap);
    }

    private static void require(boolean z2) {
        if (!z2) {
            throw new IllegalStateException("Unreviewed Ryoamic client linkage shape");
        }
    }

    public static void apply(ClassNode classNode) {
        AbstractInsnNode abstractInsnNode;
        require(classNode.name.equals(OWNER) && classNode.superName.equals("java/lang/Object") && classNode.interfaces.isEmpty() && classNode.fields.isEmpty() && classNode.methods.size() == 7);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MethodNode methodNode : classNode.methods) {
            require(METHODS.containsKey(methodNode.name) && METHODS.get(methodNode.name).equals(methodNode.desc) && linkedHashMap.put(methodNode.name, methodNode) == null);
        }
        MethodNode methodNode2 = (MethodNode) linkedHashMap.get("<init>");
        ArrayList arrayList = new ArrayList();
        AbstractInsnNode first = methodNode2.instructions.getFirst();
        while (true) {
            AbstractInsnNode abstractInsnNode2 = first;
            if (abstractInsnNode2 == null) {
                break;
            }
            if (abstractInsnNode2.getOpcode() >= 0) {
                arrayList.add(abstractInsnNode2);
            }
            first = abstractInsnNode2.getNext();
        }
        int[] iArr = {25, 183, 184, 182, 153, 25, 182, 177};
        require(arrayList.size() == iArr.length);
        for (int i4 = 0; i4 < iArr.length; i4++) {
            require(((AbstractInsnNode) arrayList.get(i4)).getOpcode() == iArr[i4]);
        }
        call((AbstractInsnNode) arrayList.get(1), "java/lang/Object", "<init>", "()V");
        call((AbstractInsnNode) arrayList.get(2), "net/minecraftforge/fml/loading/FMLLoader", "getDist", "()Lnet/minecraftforge/api/distmarker/Dist;");
        call((AbstractInsnNode) arrayList.get(3), "net/minecraftforge/api/distmarker/Dist", "isClient", "()Z");
        call((AbstractInsnNode) arrayList.get(6), OWNER, "onInitializeClient", "()V");
        require(((VarInsnNode) arrayList.get(0)).var == 0 && ((VarInsnNode) arrayList.get(5)).var == 0);
        AbstractInsnNode next = ((JumpInsnNode) arrayList.get(4)).label;
        while (true) {
            abstractInsnNode = next;
            if (abstractInsnNode == null || abstractInsnNode.getOpcode() >= 0) {
                break;
            } else {
                next = abstractInsnNode.getNext();
            }
        }
        require(abstractInsnNode == arrayList.get(7));
        Iterator it = Arrays.asList("lambda$onInitializeClient$4", "lambda$onInitializeClient$3").iterator();
        while (it.hasNext()) {
            require((((MethodNode) linkedHashMap.get((String) it.next())).access & 4106) == 4106);
        }
        MethodNode methodNode3 = (MethodNode) linkedHashMap.get("onInitializeClient");
        require(methodNode3.access == 1);
        methodNode3.instructions.clear();
        methodNode3.instructions.add(new InsnNode(177));
        methodNode3.tryCatchBlocks.clear();
        methodNode3.localVariables = null;
        methodNode3.visibleLocalVariableAnnotations = null;
        methodNode3.invisibleLocalVariableAnnotations = null;
        methodNode3.maxStack = 0;
        methodNode3.maxLocals = 1;
        classNode.methods.remove(linkedHashMap.get("lambda$onInitializeClient$4"));
        classNode.methods.remove(linkedHashMap.get("lambda$onInitializeClient$3"));
    }

    private static void call(AbstractInsnNode abstractInsnNode, String str, String str2, String str3) {
        require(abstractInsnNode instanceof MethodInsnNode);
        MethodInsnNode methodInsnNode = (MethodInsnNode) abstractInsnNode;
        require(methodInsnNode.owner.equals(str) && methodInsnNode.name.equals(str2) && methodInsnNode.desc.equals(str3));
    }
}
