package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ModuleInitParamsKtKt {
    /* JADX INFO: renamed from: -initializemoduleInitParams, reason: not valid java name */
    public static final ModuleInitParamsOuterClass.ModuleInitParams m277initializemoduleInitParams(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        ModuleInitParamsKt.Dsl.Companion companion = ModuleInitParamsKt.Dsl.Companion;
        ModuleInitParamsOuterClass.ModuleInitParams.Builder builderNewBuilder = ModuleInitParamsOuterClass.ModuleInitParams.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        ModuleInitParamsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ModuleInitParamsOuterClass.ModuleInitParams copy(ModuleInitParamsOuterClass.ModuleInitParams moduleInitParams, kg.c block) {
        kotlin.jvm.internal.m.f(moduleInitParams, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        ModuleInitParamsKt.Dsl.Companion companion = ModuleInitParamsKt.Dsl.Companion;
        ModuleInitParamsOuterClass.ModuleInitParams.Builder builder = moduleInitParams.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        ModuleInitParamsKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
