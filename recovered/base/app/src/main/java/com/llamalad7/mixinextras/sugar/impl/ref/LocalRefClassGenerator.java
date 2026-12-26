package com.llamalad7.mixinextras.sugar.impl.ref;

import com.llamalad7.mixinextras.utils.PackageUtils;
import java.util.HashMap;
import java.util.Map;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.mixin.transformer.ext.IClassGenerator;
import org.spongepowered.asm.service.ISyntheticClassInfo;
import org.spongepowered.asm.util.IConsumer;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/terraform-wood-api-v1-7.0.1.jar:META-INF/jars/mixinextras-fabric-0.2.0-beta.5.jar:com/llamalad7/mixinextras/sugar/impl/ref/LocalRefClassGenerator.class */
public class LocalRefClassGenerator implements IClassGenerator {
    private static LocalRefClassGenerator INSTANCE;
    private final IConsumer<ISyntheticClassInfo> registry;
    private final Map<Class<?>, LocalRefClassInfo> interfaceToInfo = new HashMap();
    private final Map<String, LocalRefClassInfo> nameToInfo = new HashMap();

    public LocalRefClassGenerator(IConsumer<ISyntheticClassInfo> registry) {
        this.registry = registry;
        INSTANCE = this;
    }

    public String getName() {
        return "MixinExtras LocalRefImpl";
    }

    public boolean generate(String name, ClassNode classNode) {
        LocalRefClassInfo info = this.nameToInfo.get(name);
        if (info == null) {
            return false;
        }
        classNode.visit(52, 33, info.getName(), (String) null, Type.getInternalName(Object.class), (String[]) null);
        generateClass(classNode, info);
        classNode.visitEnd();
        info.markAsLoaded();
        return true;
    }

    public String getForType(IMixinInfo mixin, Type type) {
        Class<?> refInterface = LocalRefUtils.getInterfaceFor(type);
        LocalRefClassInfo info = this.interfaceToInfo.get(refInterface);
        if (info != null) {
            return info.getName();
        }
        String desc = type.getDescriptor();
        LocalRefClassInfo info2 = new LocalRefClassInfo(mixin, refInterface, desc.length() == 1 ? desc : Type.getDescriptor(Object.class));
        this.interfaceToInfo.put(refInterface, info2);
        this.nameToInfo.put(info2.getClassName(), info2);
        this.registry.accept(info2);
        return info2.getName();
    }

    private void generateClass(ClassNode node, LocalRefClassInfo info) {
        for (String name : PackageUtils.getAllClassNames(info.getInterfaceName())) {
            node.interfaces.add(name.replace('.', '/'));
        }
        node.visitField(2, "value", info.getDesc(), (String) null, (Object) null);
        MethodVisitor ctor = node.visitMethod(1, "<init>", "(" + info.getDesc() + ")V", (String) null, (String[]) null);
        ctor.visitCode();
        ctor.visitVarInsn(25, 0);
        ctor.visitMethodInsn(183, Type.getInternalName(Object.class), "<init>", "()V", false);
        ctor.visitVarInsn(25, 0);
        ctor.visitVarInsn(Type.getType(info.getDesc()).getOpcode(21), 1);
        ctor.visitFieldInsn(181, info.getName(), "value", info.getDesc());
        ctor.visitInsn(177);
        ctor.visitMaxs(3, 3);
        ctor.visitEnd();
        MethodVisitor getter = node.visitMethod(1, "get", "()" + info.getDesc(), (String) null, (String[]) null);
        getter.visitCode();
        getter.visitVarInsn(25, 0);
        getter.visitFieldInsn(180, info.getName(), "value", info.getDesc());
        getter.visitInsn(Type.getType(info.getDesc()).getOpcode(172));
        getter.visitMaxs(2, 1);
        getter.visitEnd();
        MethodVisitor setter = node.visitMethod(1, "set", "(" + info.getDesc() + ")V", (String) null, (String[]) null);
        setter.visitCode();
        setter.visitVarInsn(25, 0);
        setter.visitVarInsn(Type.getType(info.getDesc()).getOpcode(21), 1);
        setter.visitFieldInsn(181, info.getName(), "value", info.getDesc());
        setter.visitInsn(177);
        setter.visitMaxs(3, 3);
        setter.visitEnd();
    }

    public static LocalRefClassGenerator getInstance() {
        return INSTANCE;
    }
}
