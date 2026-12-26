package com.unity3d.ads.core.domain.adload;

import bg.a;
import cf.n5;
import cg.c;
import cg.e;
import com.google.protobuf.ByteString;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.LoadResult;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AdRefresh;
import com.unity3d.ads.core.domain.CacheAssets;
import com.unity3d.ads.core.domain.CacheAssetsEvent;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import java.util.List;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import sg.k;
import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidWebViewLessLoadStrategy implements WebViewLessLoadStrategy {
    private final AdRefresh adRefresh;
    private final AdRepository adRepository;
    private final CacheAssets cacheAssets;
    private final CampaignRepository campaignRepository;
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.adload.AndroidWebViewLessLoadStrategy$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @e(c = "com.unity3d.ads.core.domain.adload.AndroidWebViewLessLoadStrategy", f = "AndroidWebViewLessLoadStrategy.kt", l = {DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE}, m = "invoke")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidWebViewLessLoadStrategy.this.invoke(null, null, null, null, null, null, null, false, this);
        }
    }

    public AndroidWebViewLessLoadStrategy(AdRepository adRepository, CampaignRepository campaignRepository, CacheAssets cacheAssets, AdRefresh adRefresh, SessionRepository sessionRepository) {
        m.f(adRepository, "adRepository");
        m.f(campaignRepository, "campaignRepository");
        m.f(cacheAssets, "cacheAssets");
        m.f(adRefresh, "adRefresh");
        m.f(sessionRepository, "sessionRepository");
        this.adRepository = adRepository;
        this.campaignRepository = campaignRepository;
        this.cacheAssets = cacheAssets;
        this.adRefresh = adRefresh;
        this.sessionRepository = sessionRepository;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0117  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.adload.WebViewLessLoadStrategy
    public Object invoke(c0 c0Var, String str, UnityAdsLoadOptions unityAdsLoadOptions, ByteString byteString, AdResponseOuterClass.AdResponse adResponse, String str2, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, boolean z2, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        String str3;
        UnityAdsLoadOptions unityAdsLoadOptions2;
        boolean z8;
        AdObject adObject;
        ByteString byteString2;
        String message;
        boolean z10;
        AdObject adObject2;
        UnityAdsLoadOptions unityAdsLoadOptions3;
        ByteString byteString3;
        String str4;
        String objectId;
        JSONObject data;
        if (cVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) cVar;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(cVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(cVar);
        }
        Object objInvoke = anonymousClass1.result;
        a aVar = a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objInvoke);
            ByteString trackingToken = adResponse.getTrackingToken();
            m.e(trackingToken, "getTrackingToken(...)");
            str3 = str2;
            AdObject adObject3 = new AdObject(c0Var, byteString, str3, trackingToken, false, null, null, null, unityAdsLoadOptions, z2, diagnosticAdType, null, null, null, null, null, new AdObject.WebViewLessLoadingRequiredData(str, adResponse, null, 4, null), 63728, null);
            CacheAssets cacheAssets = this.cacheAssets;
            List<CampaignMetadataOuterClass.CampaignAsset> assetsToCacheList = adResponse.getCampaignMetadata().getAssetsToCacheList();
            m.e(assetsToCacheList, "getAssetsToCacheList(...)");
            unityAdsLoadOptions2 = unityAdsLoadOptions;
            anonymousClass1.L$0 = unityAdsLoadOptions2;
            anonymousClass1.L$1 = byteString;
            anonymousClass1.L$2 = str3;
            anonymousClass1.L$3 = adObject3;
            anonymousClass1.Z$0 = z2;
            anonymousClass1.label = 1;
            objInvoke = cacheAssets.invoke(adObject3, assetsToCacheList, anonymousClass1);
            if (objInvoke != aVar) {
                z8 = z2;
                adObject = adObject3;
                byteString2 = byteString;
            }
            return aVar;
        }
        if (i10 == 1) {
            z8 = anonymousClass1.Z$0;
            adObject = (AdObject) anonymousClass1.L$3;
            String str5 = (String) anonymousClass1.L$2;
            byteString2 = (ByteString) anonymousClass1.L$1;
            UnityAdsLoadOptions unityAdsLoadOptions4 = (UnityAdsLoadOptions) anonymousClass1.L$0;
            n5.y(objInvoke);
            str3 = str5;
            unityAdsLoadOptions2 = unityAdsLoadOptions4;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = anonymousClass1.Z$0;
            adObject2 = (AdObject) anonymousClass1.L$3;
            str4 = (String) anonymousClass1.L$2;
            byteString3 = (ByteString) anonymousClass1.L$1;
            unityAdsLoadOptions3 = (UnityAdsLoadOptions) anonymousClass1.L$0;
            n5.y(objInvoke);
        }
        objectId = unityAdsLoadOptions3.getObjectId();
        if ((objectId != null || k.s0(objectId)) && (data = unityAdsLoadOptions3.getData()) != null && !data.has(LegacyLoadUseCase.KEY_AD_MARKUP)) {
            this.adRepository.enqueueOpportunityForPlacement(str4, byteString3);
        }
        if (z10) {
            this.sessionRepository.incrementTokenWinsCount();
        }
        return new LoadResult.Success(adObject2);
        CacheAssetsEvent cacheAssetsEvent = (CacheAssetsEvent) objInvoke;
        if (!(cacheAssetsEvent instanceof CacheAssetsEvent.Success)) {
            ErrorOuterClass.PublicErrorCode publicErrorCode = ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_FILE_SYSTEM;
            CacheAssetsEvent.Failure failure = cacheAssetsEvent instanceof CacheAssetsEvent.Failure ? (CacheAssetsEvent.Failure) cacheAssetsEvent : null;
            if (failure == null || (message = failure.getMessage()) == null) {
                message = "";
            }
            return new LoadResult.Failure(publicErrorCode, null, null, message, null, null, 54, null);
        }
        this.campaignRepository.setLoadTimestamp(byteString2);
        this.adRepository.addAd(byteString2, adObject);
        AdRefresh adRefresh = this.adRefresh;
        anonymousClass1.L$0 = unityAdsLoadOptions2;
        anonymousClass1.L$1 = byteString2;
        anonymousClass1.L$2 = str3;
        anonymousClass1.L$3 = adObject;
        anonymousClass1.Z$0 = z8;
        anonymousClass1.label = 2;
        if (adRefresh.invoke(adObject, anonymousClass1) != aVar) {
            z10 = z8;
            adObject2 = adObject;
            unityAdsLoadOptions3 = unityAdsLoadOptions2;
            byteString3 = byteString2;
            str4 = str3;
            objectId = unityAdsLoadOptions3.getObjectId();
            if (objectId != null) {
                this.adRepository.enqueueOpportunityForPlacement(str4, byteString3);
            } else {
                this.adRepository.enqueueOpportunityForPlacement(str4, byteString3);
            }
            if (z10) {
                this.sessionRepository.incrementTokenWinsCount();
            }
            return new LoadResult.Success(adObject2);
        }
        return aVar;
    }
}
