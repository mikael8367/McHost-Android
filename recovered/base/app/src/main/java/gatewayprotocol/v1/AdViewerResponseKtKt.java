package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AdViewerResponseKtKt {
    /* JADX INFO: renamed from: -initializeadViewerResponse, reason: not valid java name */
    public static final AdViewerResponseOuterClass.AdViewerResponse m241initializeadViewerResponse(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        AdViewerResponseKt.Dsl.Companion companion = AdViewerResponseKt.Dsl.Companion;
        AdViewerResponseOuterClass.AdViewerResponse.Builder builderNewBuilder = AdViewerResponseOuterClass.AdViewerResponse.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        AdViewerResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AdViewerResponseOuterClass.AdViewerResponse copy(AdViewerResponseOuterClass.AdViewerResponse adViewerResponse, kg.c block) {
        kotlin.jvm.internal.m.f(adViewerResponse, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        AdViewerResponseKt.Dsl.Companion companion = AdViewerResponseKt.Dsl.Companion;
        AdViewerResponseOuterClass.AdViewerResponse.Builder builder = adViewerResponse.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        AdViewerResponseKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ErrorOuterClass.Error getErrorOrNull(AdViewerResponseOuterClass.AdViewerResponseOrBuilder adViewerResponseOrBuilder) {
        kotlin.jvm.internal.m.f(adViewerResponseOrBuilder, "<this>");
        if (adViewerResponseOrBuilder.hasError()) {
            return adViewerResponseOrBuilder.getError();
        }
        return null;
    }
}
