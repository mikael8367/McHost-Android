package dev.onyxstudios.cca.internal.base.asm;

import com.google.common.annotations.VisibleForTesting;
import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.StaticComponentInitializer;
import dev.onyxstudios.cca.internal.base.LazyDispatcher;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.annotation.Nullable;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import net.fabricmc.loader.api.metadata.CustomValue;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.minecraft.class_151;
import net.minecraft.class_2960;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;

/* JADX WARN: Classes with same name are omitted, all sources:
  base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaBootstrap.class
  base.apk:mchost-compat/stacc-153-original-field-annotation.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaBootstrap.class
 */
/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:META-INF/jars/cardinal-components-base-5.2.1.jar:dev/onyxstudios/cca/internal/base/asm/CcaBootstrap.class */
public final class CcaBootstrap extends LazyDispatcher {
    public static final String COMPONENT_TYPE_INIT_DESC;
    public static final String COMPONENT_TYPE_GET0_DESC;
    public static final String STATIC_INIT_ENTRYPOINT = "cardinal-components:static-init";
    public static final CcaBootstrap INSTANCE;
    private final List<EntrypointContainer<StaticComponentInitializer>> staticComponentInitializers;

    @VisibleForTesting
    Collection<class_2960> additionalComponentIds;
    private Map<class_2960, Class<? extends ComponentKey<?>>> generatedComponentTypes;
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !CcaBootstrap.class.desiredAssertionStatus();
        COMPONENT_TYPE_INIT_DESC = Type.getMethodDescriptor(Type.VOID_TYPE, new Type[]{Type.getObjectType(CcaAsmHelper.IDENTIFIER), Type.getType(Class.class)});
        COMPONENT_TYPE_GET0_DESC = "(L" + CcaAsmHelper.COMPONENT_CONTAINER + ";)L" + CcaAsmHelper.COMPONENT + ";";
        INSTANCE = new CcaBootstrap();
    }

    public CcaBootstrap() {
        super("registering a ComponentType");
        this.staticComponentInitializers = FabricLoader.getInstance().getEntrypointContainers(STATIC_INIT_ENTRYPOINT, StaticComponentInitializer.class);
        this.additionalComponentIds = new ArrayList();
        this.generatedComponentTypes = new HashMap();
    }

    public boolean isGenerated(Class<?> keyClass) {
        if (requiresInitialization()) {
            return false;
        }
        return this.generatedComponentTypes.containsValue(keyClass);
    }

    @Nullable
    public Class<? extends ComponentKey<?>> getGeneratedComponentTypeClass(class_2960 componentId) {
        ensureInitialized();
        if ($assertionsDisabled || this.generatedComponentTypes != null) {
            return this.generatedComponentTypes.get(componentId);
        }
        throw new AssertionError();
    }

    @Override // dev.onyxstudios.cca.internal.base.LazyDispatcher
    protected void init() {
        try {
            Set<class_2960> staticComponentTypes = new TreeSet<>((Comparator<? super class_2960>) Comparator.comparing((v0) -> {
                return v0.toString();
            }));
            for (ModContainer mod : FabricLoader.getInstance().getAllMods()) {
                ModMetadata metadata = mod.getMetadata();
                if (metadata.containsCustomValue("cardinal-components")) {
                    try {
                        for (CustomValue value : metadata.getCustomValue("cardinal-components").getAsArray()) {
                            staticComponentTypes.add(new class_2960(value.getAsString()));
                        }
                    } catch (ClassCastException | class_151 e10) {
                        throw new StaticComponentLoadingException("Failed to load component ids declared by " + metadata.getName() + "(" + metadata.getId() + ")", e10);
                    }
                }
            }
            for (EntrypointContainer<StaticComponentInitializer> staticInitializer : this.staticComponentInitializers) {
                try {
                    staticComponentTypes.addAll(((StaticComponentInitializer) staticInitializer.getEntrypoint()).getSupportedComponentKeys());
                } catch (Throwable e11) {
                    ModMetadata badMod = staticInitializer.getProvider().getMetadata();
                    throw new StaticComponentLoadingException(String.format("Exception while querying %s (%s) for supported static component types", badMod.getName(), badMod.getId()), e11);
                }
            }
            staticComponentTypes.addAll(this.additionalComponentIds);
            spinStaticContainerItf(staticComponentTypes);
            this.generatedComponentTypes = spinStaticComponentKeys(staticComponentTypes);
        } catch (IOException | UncheckedIOException e12) {
            throw new StaticComponentLoadingException("Failed to load statically defined components", e12);
        }
    }

    @Override // dev.onyxstudios.cca.internal.base.LazyDispatcher
    protected void postInit() {
        for (EntrypointContainer<StaticComponentInitializer> staticInitializer : this.staticComponentInitializers) {
            ((StaticComponentInitializer) staticInitializer.getEntrypoint()).finalizeStaticBootstrap();
        }
    }

    private Map<class_2960, Class<? extends ComponentKey<?>>> spinStaticComponentKeys(Set<class_2960> staticComponentKeys) throws IOException {
        HashMap map = new HashMap(staticComponentKeys.size());
        for (class_2960 componentId : staticComponentKeys) {
            ClassNode componentTypeWriter = new ClassNode(CcaAsmHelper.ASM_VERSION);
            String componentTypeName = CcaAsmHelper.getComponentTypeName(componentId);
            componentTypeWriter.visit(52, 17, componentTypeName, (String) null, CcaAsmHelper.COMPONENT_TYPE, (String[]) null);
            MethodVisitor init = componentTypeWriter.visitMethod(1, "<init>", COMPONENT_TYPE_INIT_DESC, (String) null, (String[]) null);
            init.visitCode();
            init.visitVarInsn(25, 0);
            init.visitVarInsn(25, 1);
            init.visitVarInsn(25, 2);
            init.visitMethodInsn(183, CcaAsmHelper.COMPONENT_TYPE, "<init>", COMPONENT_TYPE_INIT_DESC, false);
            init.visitInsn(177);
            init.visitEnd();
            MethodVisitor get = componentTypeWriter.visitMethod(4, "getInternal", COMPONENT_TYPE_GET0_DESC, (String) null, (String[]) null);
            get.visitCode();
            get.visitVarInsn(25, 1);
            get.visitTypeInsn(192, CcaAsmHelper.STATIC_COMPONENT_CONTAINER);
            get.visitMethodInsn(182, CcaAsmHelper.STATIC_COMPONENT_CONTAINER, CcaAsmHelper.getStaticStorageGetterName(componentId), CcaAsmHelper.STATIC_CONTAINER_GETTER_DESC, false);
            get.visitInsn(176);
            get.visitEnd();
            map.put(componentId, CcaAsmHelper.generateClass(componentTypeWriter));
        }
        return map;
    }

    private void spinStaticContainerItf(Set<class_2960> staticComponentTypes) throws IOException {
        ClassNode staticContainerWriter = new ClassNode(CcaAsmHelper.ASM_VERSION);
        staticContainerWriter.visit(52, 1025, CcaAsmHelper.STATIC_COMPONENT_CONTAINER, (String) null, CcaAsmHelper.DYNAMIC_COMPONENT_CONTAINER_IMPL, (String[]) null);
        MethodVisitor init = staticContainerWriter.visitMethod(1, "<init>", CcaAsmHelper.ABSTRACT_COMPONENT_CONTAINER_CTOR_DESC, (String) null, (String[]) null);
        init.visitCode();
        init.visitVarInsn(25, 0);
        init.visitMethodInsn(183, CcaAsmHelper.DYNAMIC_COMPONENT_CONTAINER_IMPL, "<init>", CcaAsmHelper.ABSTRACT_COMPONENT_CONTAINER_CTOR_DESC, false);
        init.visitInsn(177);
        init.visitEnd();
        for (class_2960 componentId : staticComponentTypes) {
            MethodVisitor methodWriter = staticContainerWriter.visitMethod(1, CcaAsmHelper.getStaticStorageGetterName(componentId), CcaAsmHelper.STATIC_CONTAINER_GETTER_DESC, (String) null, (String[]) null);
            methodWriter.visitInsn(1);
            methodWriter.visitInsn(176);
            methodWriter.visitEnd();
        }
        staticContainerWriter.visitEnd();
        CcaAsmHelper.generateClass(staticContainerWriter);
    }
}
