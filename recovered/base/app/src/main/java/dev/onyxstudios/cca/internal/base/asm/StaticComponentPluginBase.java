package dev.onyxstudios.cca.internal.base.asm;

import dev.onyxstudios.cca.api.v3.component.Component;
import dev.onyxstudios.cca.api.v3.component.ComponentContainer;
import dev.onyxstudios.cca.api.v3.component.ComponentFactory;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.internal.base.ComponentRegistrationInitializer;
import dev.onyxstudios.cca.internal.base.LazyDispatcher;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/StaticComponentPluginBase.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/StaticComponentPluginBase.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/StaticComponentPluginBase.class */
public abstract class StaticComponentPluginBase<T, I> extends LazyDispatcher {
    private final ComponentContainer.Factory.Builder<T> containerFactoryBuilder;

    protected abstract Collection<EntrypointContainer<I>> getEntrypoints();

    protected abstract void dispatchRegistration(I i4);

    protected StaticComponentPluginBase(String likelyInitTrigger, Class<T> providerClass) {
        super(likelyInitTrigger);
        this.containerFactoryBuilder = ComponentContainer.Factory.builder(providerClass);
    }

    public static <I> Class<? extends I> spinContainerFactory(String str, Class<? super I> cls, Class<? extends ComponentContainer> cls2, List<Class<?>> list) throws IOException {
        CcaBootstrap.INSTANCE.ensureInitialized();
        CcaAsmHelper.checkValidJavaIdentifier(str);
        Constructor<?>[] constructors = cls2.getConstructors();
        if (constructors.length != 1) {
            throw new IllegalStateException("Ambiguous constructor declarations in " + cls2 + ": " + Arrays.toString(constructors));
        }
        Method methodFindSam = CcaAsmHelper.findSam(cls);
        if (methodFindSam.getParameterCount() != list.size()) {
            throw new IllegalArgumentException("Actual argument list length mismatches with factory SAM: " + list + " and " + methodFindSam);
        }
        if (constructors[0].getParameterCount() != methodFindSam.getParameterCount()) {
            throw new IllegalArgumentException("Factory SAM parameter count should be the same as container constructor (found " + methodFindSam + " for " + constructors[0] + ")");
        }
        Class<?>[] parameterTypes = methodFindSam.getParameterTypes();
        Type[] typeArr = new Type[parameterTypes.length];
        for (int i4 = 0; i4 < parameterTypes.length; i4++) {
            if (!parameterTypes[i4].isAssignableFrom(list.get(i4))) {
                throw new IllegalArgumentException("Container factory parameter %s is not assignable from specified actual parameter %s(%s, %s)".formatted(parameterTypes[i4].getSimpleName(), list.get(i4).getSimpleName(), methodFindSam, list));
            }
            typeArr[i4] = Type.getType(parameterTypes[i4]);
        }
        String constructorDescriptor = Type.getConstructorDescriptor(constructors[0]);
        String internalName = Type.getInternalName(cls2);
        ClassNode classNode = new ClassNode(CcaAsmHelper.ASM_VERSION);
        classNode.visit(52, 17, "dev/onyxstudios/cca/_generated_/GeneratedContainerFactory_" + str, (String) null, "java/lang/Object", new String[]{Type.getInternalName(cls)});
        MethodVisitor methodVisitorVisitMethod = classNode.visitMethod(1, "<init>", "()V", (String) null, (String[]) null);
        methodVisitorVisitMethod.visitVarInsn(25, 0);
        methodVisitorVisitMethod.visitMethodInsn(183, "java/lang/Object", "<init>", "()V", false);
        methodVisitorVisitMethod.visitInsn(177);
        methodVisitorVisitMethod.visitEnd();
        MethodVisitor methodVisitorVisitMethod2 = classNode.visitMethod(1, methodFindSam.getName(), Type.getMethodDescriptor(methodFindSam), (String) null, (String[]) null);
        methodVisitorVisitMethod2.visitTypeInsn(187, internalName);
        methodVisitorVisitMethod2.visitInsn(89);
        for (int i10 = 0; i10 < list.size(); i10++) {
            methodVisitorVisitMethod2.visitVarInsn(typeArr[i10].getOpcode(21), i10 + 1);
            if (typeArr[i10].getSort() == 10 || typeArr[i10].getSort() == 9) {
                methodVisitorVisitMethod2.visitTypeInsn(192, Type.getInternalName(list.get(i10)));
            }
        }
        methodVisitorVisitMethod2.visitMethodInsn(183, internalName, "<init>", constructorDescriptor, false);
        methodVisitorVisitMethod2.visitInsn(176);
        methodVisitorVisitMethod2.visitEnd();
        classNode.visitEnd();
        return (Class<? extends I>) CcaAsmHelper.generateClass(classNode);
    }

    public static ComponentContainer createEmptyContainer() {
        try {
            Class<? extends ComponentContainer> containerCls = CcaAsmHelper.spinComponentContainer(Runnable.class, Collections.emptyMap(), "Empty");
            return containerCls.getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (IOException | ReflectiveOperationException e10) {
            throw new StaticComponentLoadingException("Failed to generate empty component container", e10);
        }
    }

    protected ComponentContainer.Factory<T> buildContainerFactory() {
        ensureInitialized();
        return this.containerFactoryBuilder.build();
    }

    @Override // dev.onyxstudios.cca.internal.base.LazyDispatcher
    protected void init() {
        processInitializers(getEntrypoints(), this::dispatchRegistration);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <I> void processInitializers(Collection<EntrypointContainer<I>> entrypoints, Consumer<I> action) {
        for (EntrypointContainer<I> entrypoint : entrypoints) {
            try {
                action.accept(entrypoint.getEntrypoint());
            } catch (Throwable e10) {
                ModMetadata metadata = entrypoint.getProvider().getMetadata();
                throw new StaticComponentLoadingException(String.format("Exception while registering static component factories for %s (%s)", metadata.getName(), metadata.getId()), e10);
            }
        }
    }

    public static <I extends ComponentRegistrationInitializer> Collection<EntrypointContainer<I>> getComponentEntrypoints(String key, Class<I> type) {
        Collection<EntrypointContainer<ComponentRegistrationInitializer>> generic = FabricLoader.getInstance().getEntrypointContainers("cardinal-components", ComponentRegistrationInitializer.class);
        Collection<EntrypointContainer<I>> specific = new ArrayList<>(FabricLoader.getInstance().getEntrypointContainers(key, type));
        for (EntrypointContainer<ComponentRegistrationInitializer> container : generic) {
            if (type.isInstance(container.getEntrypoint())) {
                specific.add(container);
            }
        }
        return specific;
    }

    protected <C extends Component> void register(ComponentKey<C> key, ComponentFactory<T, ? extends C> factory) {
        this.containerFactoryBuilder.component(key, factory);
    }

    protected <C extends Component> void register(ComponentKey<? super C> key, Class<C> impl, ComponentFactory<T, ? extends C> factory) {
        this.containerFactoryBuilder.component(key, impl, factory);
    }
}
