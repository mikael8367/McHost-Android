package gatewayprotocol.v1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CampaignAssetKtKt {
    /* JADX INFO: renamed from: -initializecampaignAsset, reason: not valid java name */
    public static final CampaignMetadataOuterClass.CampaignAsset m247initializecampaignAsset(kg.c block) {
        kotlin.jvm.internal.m.f(block, "block");
        CampaignAssetKt.Dsl.Companion companion = CampaignAssetKt.Dsl.Companion;
        CampaignMetadataOuterClass.CampaignAsset.Builder builderNewBuilder = CampaignMetadataOuterClass.CampaignAsset.newBuilder();
        kotlin.jvm.internal.m.e(builderNewBuilder, "newBuilder(...)");
        CampaignAssetKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final CampaignMetadataOuterClass.CampaignAsset copy(CampaignMetadataOuterClass.CampaignAsset campaignAsset, kg.c block) {
        kotlin.jvm.internal.m.f(campaignAsset, "<this>");
        kotlin.jvm.internal.m.f(block, "block");
        CampaignAssetKt.Dsl.Companion companion = CampaignAssetKt.Dsl.Companion;
        CampaignMetadataOuterClass.CampaignAsset.Builder builder = campaignAsset.toBuilder();
        kotlin.jvm.internal.m.e(builder, "toBuilder(...)");
        CampaignAssetKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
