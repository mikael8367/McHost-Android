package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ModuleKtKt {
    /* JADX INFO: renamed from: -initializemodule, reason: not valid java name */
    public static final ModuleOuterClass.Module m278initializemodule(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        ModuleKt.Dsl.Companion companion = ModuleKt.Dsl.Companion;
        ModuleOuterClass.Module.Builder builderNewBuilder = ModuleOuterClass.Module.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        ModuleKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ModuleOuterClass.Module copy(ModuleOuterClass.Module module, kg.c block) {
        kotlin.jvm.internal.m.f(module, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        ModuleKt.Dsl.Companion companion = ModuleKt.Dsl.Companion;
        ModuleOuterClass.Module.Builder builder = module.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        ModuleKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
