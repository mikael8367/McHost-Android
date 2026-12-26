package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RewardedOffersRequestKtKt {
    /* JADX INFO: renamed from: -initializerewardedOffersRequest, reason: not valid java name */
    public static final RewardedOffersRequestOuterClass.RewardedOffersRequest m297initializerewardedOffersRequest(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        RewardedOffersRequestKt.Dsl.Companion companion = RewardedOffersRequestKt.Dsl.Companion;
        RewardedOffersRequestOuterClass.RewardedOffersRequest.Builder builderNewBuilder = RewardedOffersRequestOuterClass.RewardedOffersRequest.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        RewardedOffersRequestKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final RewardedOffersRequestOuterClass.RewardedOffersRequest copy(RewardedOffersRequestOuterClass.RewardedOffersRequest rewardedOffersRequest, kg.c block) {
        kotlin.jvm.internal.m.f(rewardedOffersRequest, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        RewardedOffersRequestKt.Dsl.Companion companion = RewardedOffersRequestKt.Dsl.Companion;
        RewardedOffersRequestOuterClass.RewardedOffersRequest.Builder builder = rewardedOffersRequest.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        RewardedOffersRequestKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
