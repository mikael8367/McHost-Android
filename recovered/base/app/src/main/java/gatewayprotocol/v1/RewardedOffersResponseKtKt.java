package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RewardedOffersResponseKtKt {
    /* JADX INFO: renamed from: -initializerewardedOffersResponse, reason: not valid java name */
    public static final RewardedOffersResponseOuterClass.RewardedOffersResponse m298initializerewardedOffersResponse(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        RewardedOffersResponseKt.Dsl.Companion companion = RewardedOffersResponseKt.Dsl.Companion;
        RewardedOffersResponseOuterClass.RewardedOffersResponse.Builder builderNewBuilder = RewardedOffersResponseOuterClass.RewardedOffersResponse.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        RewardedOffersResponseKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final RewardedOffersResponseOuterClass.RewardedOffersResponse copy(RewardedOffersResponseOuterClass.RewardedOffersResponse rewardedOffersResponse, kg.c block) {
        kotlin.jvm.internal.m.f(rewardedOffersResponse, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        RewardedOffersResponseKt.Dsl.Companion companion = RewardedOffersResponseKt.Dsl.Companion;
        RewardedOffersResponseOuterClass.RewardedOffersResponse.Builder builder = rewardedOffersResponse.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        RewardedOffersResponseKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ErrorOuterClass.Error getErrorOrNull(RewardedOffersResponseOuterClass.RewardedOffersResponseOrBuilder rewardedOffersResponseOrBuilder) {
        kotlin.jvm.internal.m.f(rewardedOffersResponseOrBuilder, "<this>");
        if (rewardedOffersResponseOrBuilder.hasError()) {
            return rewardedOffersResponseOrBuilder.getError();
        }
        return null;
    }
}
