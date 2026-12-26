package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickCapabilitiesKtKt {
    /* JADX INFO: renamed from: -initializequickCapabilities, reason: not valid java name */
    public static final InitializationRequestOuterClass.QuickCapabilities m292initializequickCapabilities(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        QuickCapabilitiesKt.Dsl.Companion companion = QuickCapabilitiesKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        QuickCapabilitiesKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationRequestOuterClass.QuickCapabilities copy(InitializationRequestOuterClass.QuickCapabilities quickCapabilities, kg.c block) {
        kotlin.jvm.internal.m.f(quickCapabilities, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        QuickCapabilitiesKt.Dsl.Companion companion = QuickCapabilitiesKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Builder builder = quickCapabilities.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        QuickCapabilitiesKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationRequestOuterClass.QuickCapabilities.Android getAndroidOrNull(InitializationRequestOuterClass.QuickCapabilitiesOrBuilder quickCapabilitiesOrBuilder) {
        kotlin.jvm.internal.m.f(quickCapabilitiesOrBuilder, "<this>");
        if (quickCapabilitiesOrBuilder.hasAndroid()) {
            return quickCapabilitiesOrBuilder.getAndroid();
        }
        return null;
    }

    public static final InitializationRequestOuterClass.QuickCapabilities.Ios getIosOrNull(InitializationRequestOuterClass.QuickCapabilitiesOrBuilder quickCapabilitiesOrBuilder) {
        kotlin.jvm.internal.m.f(quickCapabilitiesOrBuilder, "<this>");
        if (quickCapabilitiesOrBuilder.hasIos()) {
            return quickCapabilitiesOrBuilder.getIos();
        }
        return null;
    }

    public static final InitializationRequestOuterClass.QuickCapabilities.Android copy(InitializationRequestOuterClass.QuickCapabilities.Android android2, kg.c block) {
        kotlin.jvm.internal.m.f(android2, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        QuickCapabilitiesKt.AndroidKt.Dsl.Companion companion = QuickCapabilitiesKt.AndroidKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder = android2.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        QuickCapabilitiesKt.AndroidKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationRequestOuterClass.QuickCapabilities.Ios copy(InitializationRequestOuterClass.QuickCapabilities.Ios ios, kg.c block) {
        kotlin.jvm.internal.m.f(ios, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        QuickCapabilitiesKt.IosKt.Dsl.Companion companion = QuickCapabilitiesKt.IosKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder = ios.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        QuickCapabilitiesKt.IosKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
