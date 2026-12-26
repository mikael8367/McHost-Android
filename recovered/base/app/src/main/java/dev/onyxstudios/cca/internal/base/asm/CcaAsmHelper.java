package dev.onyxstudios.cca.internal.base.asm;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentContainer;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.tick.ClientTickingComponent;
import dev.onyxstudios.cca.api.v3.component.tick.ServerTickingComponent;
import dev.onyxstudios.cca.internal.base.AbstractComponentContainer;
import dev.onyxstudios.cca.internal.base.QualifiedComponentFactory;
import it.unimi.dsi.fastutil.objects.ReferenceArraySet;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.launch.common.FabricLauncherBase;
import net.minecraft.class_2960;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.util.CheckClassAdapter;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaAsmHelper.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaAsmHelper.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaAsmHelper.class */
public final class CcaAsmHelper {
    public static final int ASM_VERSION = 393216;
    public static final String IDENTIFIER;
    public static final String EVENT;
    public static final String STATIC_COMPONENT_CONTAINER = "dev/onyxstudios/cca/_generated_/GeneratedComponentContainer";
    public static final String STATIC_CONTAINER_GETTER_DESC;
    public static final String STATIC_COMPONENT_TYPE = "dev/onyxstudios/cca/_generated_/ComponentType";
    public static final String STATIC_CONTAINER_FACTORY = "dev/onyxstudios/cca/_generated_/GeneratedContainerFactory";
    public static final String ABSTRACT_COMPONENT_CONTAINER_CTOR_DESC;
    public static final boolean DEBUG_CLASSES = Boolean.getBoolean("cca.debug.asm");
    public static final String COMPONENT = Type.getInternalName(Component.class);
    public static final String COMPONENT_CONTAINER = Type.getInternalName(ComponentContainer.class);
    public static final String COMPONENT_TYPE = Type.getInternalName(ComponentKey.class);
    public static final String DYNAMIC_COMPONENT_CONTAINER_IMPL = Type.getInternalName(AbstractComponentContainer.class);

    static {
        IDENTIFIER = (FabricLauncherBase.getLauncher() == null ? class_2960.class.getName() : FabricLoader.getInstance().getMappingResolver().mapClassName("intermediary", "net.minecraft.class_2960")).replace('.', '/');
        EVENT = Type.getInternalName(Event.class);
        STATIC_CONTAINER_GETTER_DESC = "()L" + COMPONENT + ";";
        try {
            ABSTRACT_COMPONENT_CONTAINER_CTOR_DESC = Type.getConstructorDescriptor(AbstractComponentContainer.class.getConstructor(new Class[0]));
        } catch (NoSuchMethodException e10) {
            throw new IllegalStateException("Failed to find one or more method descriptors", e10);
        }
    }

    public static Class<?> generateClass(ClassNode classNode) throws IOException {
        ClassWriter writer = new ClassWriter(2);
        classNode.accept(writer);
        return generateClass(writer, classNode.name);
    }

    private static Class<?> generateClass(ClassWriter classWriter, String className) throws IOException {
        try {
            byte[] bytes = classWriter.toByteArray();
            if (DEBUG_CLASSES) {
                ClassReader classReader = new ClassReader(bytes);
                classReader.accept(new CheckClassAdapter((ClassVisitor) null), 0);
                Path path = Paths.get(classReader.getClassName() + ".class", new String[0]);
                Files.createDirectories(path.getParent(), new FileAttribute[0]);
                Files.write(path, bytes, new OpenOption[0]);
            }
            return CcaClassLoader.INSTANCE.define(className.replace('/', '.'), bytes);
        } catch (IOException | IllegalArgumentException | IllegalStateException e10) {
            throw new IOException("Failed to generate class " + className, e10);
        }
    }

    public static String getComponentTypeName(class_2960 identifier) {
        return "dev/onyxstudios/cca/_generated_/ComponentType$" + getJavaIdentifierName(identifier);
    }

    public static String getJavaIdentifierName(class_2960 identifier) {
        return identifier.toString().replace(':', '$').replace('/', '$').replace('.', (char) 164).replace('-', (char) 163);
    }

    public static String getStaticStorageGetterName(class_2960 identifier) {
        return "get$" + getJavaIdentifierName(identifier);
    }

    public static Method findSam(Class<?> callbackClass) {
        if (!callbackClass.isInterface()) {
            throw badFunctionalInterface(callbackClass);
        }
        Method ret = null;
        for (Method m8 : callbackClass.getMethods()) {
            if (Modifier.isAbstract(m8.getModifiers())) {
                if (ret != null) {
                    throw badFunctionalInterface(callbackClass);
                }
                ret = m8;
            }
        }
        if (ret == null) {
            throw badFunctionalInterface(callbackClass);
        }
        return ret;
    }

    private static IllegalArgumentException badFunctionalInterface(Class<?> callbackClass) {
        return new IllegalArgumentException(callbackClass + " is not a functional interface!");
    }

    @Deprecated(forRemoval = true)
    public static <I> Class<? extends ComponentContainer> spinComponentContainer(Class<? super I> componentFactoryType, Map<ComponentKey<?>, I> componentFactories, Map<ComponentKey<?>, Class<? extends Component>> componentImpls, String implNameSuffix) throws IOException {
        Map<ComponentKey<?>, QualifiedComponentFactory<I>> merged = new LinkedHashMap<>();
        for (Map.Entry<ComponentKey<?>, I> entry : componentFactories.entrySet()) {
            merged.put(entry.getKey(), new QualifiedComponentFactory<>(entry.getValue(), componentImpls.get(entry.getKey()), Set.of()));
        }
        return spinComponentContainer(componentFactoryType, merged, implNameSuffix);
    }

    public static <I> Class<? extends ComponentContainer> spinComponentContainer(Class<? super I> componentFactoryType, Map<ComponentKey<?>, QualifiedComponentFactory<I>> componentFactories, String implNameSuffix) throws IOException {
        CcaBootstrap.INSTANCE.ensureInitialized();
        QualifiedComponentFactory.checkDependenciesSatisfied(componentFactories);
        Map<ComponentKey<?>, QualifiedComponentFactory<I>> sorted = QualifiedComponentFactory.sort(componentFactories);
        checkValidJavaIdentifier(implNameSuffix);
        String containerImplName = "dev/onyxstudios/cca/_generated_/GeneratedComponentContainer_" + implNameSuffix;
        String componentFactoryName = Type.getInternalName(componentFactoryType);
        Method sam = findSam(componentFactoryType);
        String samDescriptor = Type.getMethodDescriptor(sam);
        Class<?>[] factoryArgs = sam.getParameterTypes();
        Type[] actualCtorArgs = new Type[factoryArgs.length];
        for (int i4 = 0; i4 < factoryArgs.length; i4++) {
            actualCtorArgs[i4] = Type.getType(factoryArgs[i4]);
        }
        String ctorDesc = Type.getMethodDescriptor(Type.VOID_TYPE, actualCtorArgs);
        ClassNode classNode = new ClassNode(ASM_VERSION);
        classNode.visit(52, 17, containerImplName, (String) null, STATIC_COMPONENT_CONTAINER, (String[]) null);
        String factoryFieldDescriptor = Type.getDescriptor(componentFactoryType);
        classNode.visitField(10, "componentKeys", "Ljava/util/Set;", "Ljava/util/Set<Ldev/onyxstudios/cca/api/v3/component/ComponentKey<*>;>;", (Object) null);
        MethodVisitor keys = classNode.visitMethod(1, "keys", "()Ljava/util/Set;", "()Ljava/util/Set<Ldev/onyxstudios/cca/api/v3/component/ComponentKey<*>;>;", (String[]) null);
        keys.visitFieldInsn(178, containerImplName, "componentKeys", "Ljava/util/Set;");
        keys.visitInsn(176);
        keys.visitEnd();
        MethodVisitor hasComponents = classNode.visitMethod(1, "hasComponents", "()Z", (String) null, (String[]) null);
        hasComponents.visitCode();
        hasComponents.visitInsn(sorted.isEmpty() ? 3 : 4);
        hasComponents.visitInsn(172);
        hasComponents.visitEnd();
        MethodVisitor init = classNode.visitMethod(1, "<init>", ctorDesc, (String) null, (String[]) null);
        init.visitCode();
        init.visitVarInsn(25, 0);
        init.visitMethodInsn(183, STATIC_COMPONENT_CONTAINER, "<init>", ABSTRACT_COMPONENT_CONTAINER_CTOR_DESC, false);
        MethodVisitor serverTick = classNode.visitMethod(1, "tickServerComponents", "()V", (String) null, (String[]) null);
        serverTick.visitCode();
        MethodVisitor clientTick = classNode.visitMethod(1, "tickClientComponents", "()V", (String) null, (String[]) null);
        clientTick.visitCode();
        for (Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>> entry : sorted.entrySet()) {
            class_2960 identifier = entry.getKey().getId();
            String componentFieldName = getJavaIdentifierName(identifier);
            Class<? extends Component> impl = entry.getValue().impl();
            String componentFieldDescriptor = Type.getDescriptor(impl);
            String factoryFieldName = getFactoryFieldName(identifier);
            classNode.visitField(10, factoryFieldName, factoryFieldDescriptor, (String) null, (Object) null).visitEnd();
            classNode.visitField(18, componentFieldName, componentFieldDescriptor, (String) null, (Object) null).visitEnd();
            init.visitFieldInsn(178, containerImplName, factoryFieldName, factoryFieldDescriptor);
            for (int i10 = 0; i10 < factoryArgs.length; i10++) {
                init.visitVarInsn(25, i10 + 1);
            }
            init.visitMethodInsn(ModuleDescriptor.MODULE_VERSION, componentFactoryName, sam.getName(), samDescriptor, true);
            init.visitLdcInsn("Component factory " + entry.getValue().factory().getClass() + " for " + identifier + " produced a null component");
            init.visitMethodInsn(184, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", false);
            init.visitTypeInsn(192, Type.getInternalName(impl));
            init.visitVarInsn(25, 0);
            init.visitInsn(95);
            init.visitFieldInsn(181, containerImplName, componentFieldName, componentFieldDescriptor);
            MethodVisitor getter = classNode.visitMethod(1, getStaticStorageGetterName(identifier), STATIC_CONTAINER_GETTER_DESC, (String) null, (String[]) null);
            getter.visitVarInsn(25, 0);
            getter.visitFieldInsn(180, containerImplName, componentFieldName, componentFieldDescriptor);
            getter.visitInsn(176);
            getter.visitEnd();
            if (ServerTickingComponent.class.isAssignableFrom(impl)) {
                generateTickImpl(containerImplName, serverTick, componentFieldName, impl, componentFieldDescriptor, "serverTick");
            }
            if (ClientTickingComponent.class.isAssignableFrom(impl)) {
                generateTickImpl(containerImplName, clientTick, componentFieldName, impl, componentFieldDescriptor, "clientTick");
            }
        }
        init.visitInsn(177);
        init.visitEnd();
        serverTick.visitInsn(177);
        serverTick.visitEnd();
        clientTick.visitInsn(177);
        clientTick.visitEnd();
        Class clsAsSubclass = generateClass(classNode).asSubclass(ComponentContainer.class);
        try {
            Field keySet = clsAsSubclass.getDeclaredField("componentKeys");
            keySet.setAccessible(true);
            keySet.set(null, Collections.unmodifiableSet(new ReferenceArraySet(sorted.keySet())));
            for (Map.Entry<ComponentKey<?>, QualifiedComponentFactory<I>> entry2 : sorted.entrySet()) {
                try {
                    Field factoryField = clsAsSubclass.getDeclaredField(getFactoryFieldName(entry2.getKey().getId()));
                    factoryField.setAccessible(true);
                    factoryField.set(null, entry2.getValue().factory());
                } catch (IllegalAccessException | NoSuchFieldException e10) {
                    throw new StaticComponentLoadingException("Failed to initialize factory field for component type " + entry2.getKey(), e10);
                }
            }
            return clsAsSubclass;
        } catch (IllegalAccessException | NoSuchFieldException e11) {
            throw new StaticComponentLoadingException("Failed to initialize the set of component keys for " + clsAsSubclass, e11);
        }
    }

    private static void generateTickImpl(String containerImplName, MethodVisitor tick, String componentFieldName, Class<? extends Component> impl, String componentFieldDescriptor, String target) {
        tick.visitVarInsn(25, 0);
        tick.visitFieldInsn(180, containerImplName, componentFieldName, componentFieldDescriptor);
        if (impl.isInterface()) {
            tick.visitMethodInsn(ModuleDescriptor.MODULE_VERSION, Type.getInternalName(impl), target, "()V", true);
        } else {
            tick.visitMethodInsn(182, Type.getInternalName(impl), target, "()V", false);
        }
    }

    private static String getFactoryFieldName(class_2960 identifier) {
        return getJavaIdentifierName(identifier) + "$factory";
    }

    public static void checkValidJavaIdentifier(String implNameSuffix) {
        for (int i4 = 0; i4 < implNameSuffix.length(); i4++) {
            if (!Character.isJavaIdentifierPart(implNameSuffix.charAt(i4))) {
                throw new IllegalArgumentException(implNameSuffix + " is not a valid suffix for a java identifier");
            }
        }
    }
}
