package com.unity3d.ads.core.domain;

import cf.n5;
import cf.th;
import com.google.protobuf.ByteString;
import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.data.model.AdRefreshState;
import com.unity3d.ads.core.data.repository.AdRepository;
import gatewayprotocol.v1.AdDataRefreshResponseOuterClass;
import gatewayprotocol.v1.AdResponseKt;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.CampaignMetadataOuterClass;
import gatewayprotocol.v1.ErrorOuterClass;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.m;
import ug.b0;
import ug.c0;
import ug.e0;
import ug.i0;
import vf.r;
import wf.l;
import xg.h1;
import xg.k;
import xg.p0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidAdRefresh implements AdRefresh {
    private static final Companion Companion = new Companion(null);
    private static final Set<AdObjectState> NON_UPDATABLE_STATES = l.W(new AdObjectState[]{AdObjectState.SHOWING, AdObjectState.COMPLETED, AdObjectState.EXPIRED});
    private final AdRepository adRepository;
    private final CacheAssets cacheAssets;
    private final Refresh refresh;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final Set<AdObjectState> getNON_UPDATABLE_STATES() {
            return AndroidAdRefresh.NON_UPDATABLE_STATES;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3", f = "AndroidAdRefresh.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends cg.i implements kg.e {
        final /* synthetic */ AdObject $adObject;
        final /* synthetic */ c0 $refreshScope;
        int label;
        final /* synthetic */ AndroidAdRefresh this$0;

        /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        @cg.e(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1", f = "AndroidAdRefresh.kt", l = {126}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends cg.i implements kg.e {
            final /* synthetic */ AdObject $adObject;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AndroidAdRefresh this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AdObject adObject, AndroidAdRefresh androidAdRefresh, ag.c cVar) {
                super(2, cVar);
                this.$adObject = adObject;
                this.this$0 = androidAdRefresh;
            }

            @Override // cg.a
            public final ag.c create(Object obj, ag.c cVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, cVar);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // cg.a
            public final Object invokeSuspend(Object obj) {
                bg.a aVar = bg.a.f2840a;
                int i4 = this.label;
                if (i4 == 0) {
                    n5.y(obj);
                    c0 c0Var = (c0) this.L$0;
                    i0 i0VarG = e0.g(c0Var, null, new AndroidAdRefresh$invoke$3$1$showing$1(this.$adObject, null), 3);
                    i0 i0VarG2 = e0.g(c0Var, null, new AndroidAdRefresh$invoke$3$1$refreshTask$1(this.this$0, this.$adObject, null), 3);
                    AdObject adObject = this.$adObject;
                    ch.e eVar = new ch.e(getContext());
                    eVar.f(i0VarG.y(), new AndroidAdRefresh$invoke$3$1$1$1(i0VarG2, adObject, null));
                    eVar.f(i0VarG2.y(), new AndroidAdRefresh$invoke$3$1$1$2(i0VarG, null));
                    this.label = 1;
                    if ((ch.e.f5483f.get(eVar) instanceof ch.c ? eVar.c(this) : eVar.d(this)) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return r.f34459a;
            }

            @Override // kg.e
            public final Object invoke(c0 c0Var, ag.c cVar) {
                return ((AnonymousClass1) create(c0Var, cVar)).invokeSuspend(r.f34459a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c0 c0Var, AdObject adObject, AndroidAdRefresh androidAdRefresh, ag.c cVar) {
            super(2, cVar);
            this.$refreshScope = c0Var;
            this.$adObject = adObject;
            this.this$0 = androidAdRefresh;
        }

        @Override // cg.a
        public final ag.c create(Object obj, ag.c cVar) {
            return new AnonymousClass3(this.$refreshScope, this.$adObject, this.this$0, cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            bg.a aVar = bg.a.f2840a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            e0.D(this.$refreshScope, null, null, new AnonymousClass1(this.$adObject, this.this$0, null), 3);
            return r.f34459a;
        }

        @Override // kg.e
        public final Object invoke(String str, ag.c cVar) {
            return ((AnonymousClass3) create(str, cVar)).invokeSuspend(r.f34459a);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$performRefresh$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidAdRefresh", f = "AndroidAdRefresh.kt", l = {75, 79, 95}, m = "performRefresh")
    public static final class AnonymousClass1 extends cg.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidAdRefresh.this.performRefresh(null, this);
        }
    }

    public AndroidAdRefresh(AdRepository adRepository, CacheAssets cacheAssets, Refresh refresh) {
        m.f(adRepository, "adRepository");
        m.f(cacheAssets, "cacheAssets");
        m.f(refresh, "refresh");
        this.adRepository = adRepository;
        this.cacheAssets = cacheAssets;
        this.refresh = refresh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canUpdateRefreshData(AdObjectState adObjectState) {
        return !NON_UPDATABLE_STATES.contains(adObjectState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object performRefresh(ByteString byteString, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData;
        AdResponseOuterClass.AdResponse adResponse;
        ByteString adDataRefreshToken;
        AdObject adObject;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData2;
        AdObject adObject2;
        AdDataRefreshResponseOuterClass.AdDataRefreshResponse adDataRefreshResponse;
        AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData3;
        AdDataRefreshResponseOuterClass.AdDataRefreshResponse adDataRefreshResponse2;
        AdObject adObject3;
        AdRefreshState adRefreshState;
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
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        r rVar = r.f34459a;
        if (i10 == 0) {
            n5.y(objInvoke);
            AdObject ad2 = this.adRepository.getAd(byteString);
            if (ad2 == null) {
                throw new IllegalStateException(("No adObject for opportunityId: " + byteString).toString());
            }
            webViewLessLoadingRequiredData = ad2.getWebViewLessLoadingRequiredData();
            if (webViewLessLoadingRequiredData != null && (adResponse = webViewLessLoadingRequiredData.getAdResponse()) != null && (adDataRefreshToken = adResponse.getAdDataRefreshToken()) != null && !adDataRefreshToken.isEmpty()) {
                tg.g gVar = tg.a.f33001b;
                long jO = th.O(adResponse.getCampaignMetadata().getAdDataRefreshDelayMs(), tg.c.MILLISECONDS);
                anonymousClass1.L$0 = byteString;
                anonymousClass1.L$1 = ad2;
                anonymousClass1.L$2 = webViewLessLoadingRequiredData;
                anonymousClass1.L$3 = adDataRefreshToken;
                anonymousClass1.label = 1;
                Object objN = e0.n(e0.M(jO), anonymousClass1);
                if (objN != aVar) {
                    objN = rVar;
                }
                if (objN != aVar) {
                    adObject = ad2;
                }
                return aVar;
            }
            return rVar;
        }
        if (i10 == 1) {
            ByteString byteString2 = (ByteString) anonymousClass1.L$3;
            webViewLessLoadingRequiredData = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$2;
            adObject = (AdObject) anonymousClass1.L$1;
            ByteString byteString3 = (ByteString) anonymousClass1.L$0;
            n5.y(objInvoke);
            adDataRefreshToken = byteString2;
            byteString = byteString3;
        } else {
            if (i10 == 2) {
                webViewLessLoadingRequiredData2 = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$1;
                adObject2 = (AdObject) anonymousClass1.L$0;
                n5.y(objInvoke);
                adDataRefreshResponse = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) objInvoke;
                if (adDataRefreshResponse.hasError()) {
                    if (adDataRefreshResponse.getError().getErrorCode() == ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NO_FILL) {
                        adRefreshState = AdRefreshState.REUSE_NO_FILL;
                    } else {
                        adRefreshState = AdRefreshState.REUSE_ERROR;
                    }
                    webViewLessLoadingRequiredData2.setAdRefreshState(adRefreshState);
                    return rVar;
                }
                if (!adDataRefreshResponse.hasCampaignMetadata() && !adDataRefreshResponse.getCampaignMetadata().getAssetsToCacheList().isEmpty()) {
                    CacheAssets cacheAssets = this.cacheAssets;
                    List<CampaignMetadataOuterClass.CampaignAsset> assetsToCacheList = adDataRefreshResponse.getCampaignMetadata().getAssetsToCacheList();
                    m.e(assetsToCacheList, "getAssetsToCacheList(...)");
                    anonymousClass1.L$0 = adObject2;
                    anonymousClass1.L$1 = webViewLessLoadingRequiredData2;
                    anonymousClass1.L$2 = adDataRefreshResponse;
                    anonymousClass1.label = 3;
                    Object objInvoke2 = cacheAssets.invoke(adObject2, assetsToCacheList, anonymousClass1);
                    if (objInvoke2 != aVar) {
                        webViewLessLoadingRequiredData3 = webViewLessLoadingRequiredData2;
                        adDataRefreshResponse2 = adDataRefreshResponse;
                        objInvoke = objInvoke2;
                        adObject3 = adObject2;
                    }
                    return aVar;
                }
                webViewLessLoadingRequiredData2.setAdRefreshState(AdRefreshState.REUSE_NO_FILL);
                return rVar;
            }
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adDataRefreshResponse2 = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) anonymousClass1.L$2;
            webViewLessLoadingRequiredData3 = (AdObject.WebViewLessLoadingRequiredData) anonymousClass1.L$1;
            adObject3 = (AdObject) anonymousClass1.L$0;
            n5.y(objInvoke);
        }
        if (!(((CacheAssetsEvent) objInvoke) instanceof CacheAssetsEvent.Success)) {
            AdObject.WebViewLessLoadingRequiredData webViewLessLoadingRequiredData4 = adObject3.getWebViewLessLoadingRequiredData();
            if (webViewLessLoadingRequiredData4 != null) {
                webViewLessLoadingRequiredData4.setAdRefreshState(AdRefreshState.REUSE_ERROR);
                return rVar;
            }
        } else if (canUpdateRefreshData((AdObjectState) ((h1) adObject3.getState()).getValue())) {
            webViewLessLoadingRequiredData3.setAdRefreshState(AdRefreshState.REUSE_RELOADED);
            ByteString trackingToken = adDataRefreshResponse2.getTrackingToken();
            m.e(trackingToken, "getTrackingToken(...)");
            adObject3.setTrackingToken(trackingToken);
            AdResponseOuterClass.AdResponse adResponse2 = webViewLessLoadingRequiredData3.getAdResponse();
            AdResponseKt.Dsl.Companion companion = AdResponseKt.Dsl.Companion;
            AdResponseOuterClass.AdResponse.Builder builder = adResponse2.toBuilder();
            m.e(builder, "toBuilder(...)");
            AdResponseKt.Dsl dsl_create = companion._create(builder);
            ByteString adData = adDataRefreshResponse2.getAdData();
            m.e(adData, "getAdData(...)");
            dsl_create.setAdData(adData);
            ByteString adDataRefreshToken2 = adDataRefreshResponse2.getAdDataRefreshToken();
            m.e(adDataRefreshToken2, "getAdDataRefreshToken(...)");
            dsl_create.setAdDataRefreshToken(adDataRefreshToken2);
            ByteString trackingToken2 = adDataRefreshResponse2.getTrackingToken();
            m.e(trackingToken2, "getTrackingToken(...)");
            dsl_create.setTrackingToken(trackingToken2);
            CampaignMetadataOuterClass.CampaignMetadata campaignMetadata = adDataRefreshResponse2.getCampaignMetadata();
            m.e(campaignMetadata, "getCampaignMetadata(...)");
            dsl_create.setCampaignMetadata(campaignMetadata);
            webViewLessLoadingRequiredData3.setAdResponse(dsl_create._build());
            return rVar;
        }
        return rVar;
        if (canUpdateRefreshData((AdObjectState) ((h1) adObject.getState()).getValue())) {
            Refresh refresh = this.refresh;
            anonymousClass1.L$0 = adObject;
            anonymousClass1.L$1 = webViewLessLoadingRequiredData;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.label = 2;
            objInvoke = refresh.invoke(byteString, adDataRefreshToken, anonymousClass1);
            if (objInvoke != aVar) {
                webViewLessLoadingRequiredData2 = webViewLessLoadingRequiredData;
                adObject2 = adObject;
                adDataRefreshResponse = (AdDataRefreshResponseOuterClass.AdDataRefreshResponse) objInvoke;
                if (adDataRefreshResponse.hasError()) {
                    if (adDataRefreshResponse.getError().getErrorCode() == ErrorOuterClass.PublicErrorCode.PUBLIC_ERROR_CODE_LOAD_NO_FILL) {
                        adRefreshState = AdRefreshState.REUSE_NO_FILL;
                    } else {
                        adRefreshState = AdRefreshState.REUSE_ERROR;
                    }
                    webViewLessLoadingRequiredData2.setAdRefreshState(adRefreshState);
                    return rVar;
                }
                if (!adDataRefreshResponse.hasCampaignMetadata()) {
                }
                webViewLessLoadingRequiredData2.setAdRefreshState(AdRefreshState.REUSE_NO_FILL);
            }
            return aVar;
        }
        return rVar;
    }

    @Override // com.unity3d.ads.core.domain.AdRefresh
    public Object invoke(AdObject adObject, ag.c cVar) {
        zg.d dVarB = e0.b(adObject.getAdScope().getCoroutineContext().plus(new b0("Ad_Refresh")));
        final p0 broadcastEventChannel = AdPlayer.Companion.getBroadcastEventChannel();
        final String str = "AD_REFRESH";
        k.s(new androidx.room.m(6, new xg.g() { // from class: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1

            /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
            public static final class AnonymousClass2<T> implements xg.h {
                final /* synthetic */ xg.h $this_unsafeFlow;
                final /* synthetic */ String receiver$inlined;

                /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2$1, reason: invalid class name */
                @cg.e(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$$inlined$filter$1$2", f = "AndroidAdRefresh.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends cg.c {
                    Object L$0;
                    Object L$1;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(ag.c cVar) {
                        super(cVar);
                    }

                    @Override // cg.a
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(xg.h hVar, String str) {
                    this.$this_unsafeFlow = hVar;
                    this.receiver$inlined = str;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // xg.h
                public final Object emit(Object obj, ag.c cVar) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    bg.a aVar = bg.a.f2840a;
                    int i10 = anonymousClass1.label;
                    if (i10 == 0) {
                        n5.y(obj2);
                        xg.h hVar = this.$this_unsafeFlow;
                        if (this.receiver$inlined.equals(obj)) {
                            anonymousClass1.label = 1;
                            if (hVar.emit(obj, anonymousClass1) == aVar) {
                                return aVar;
                            }
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj2);
                    }
                    return r.f34459a;
                }
            }

            @Override // xg.g
            public Object collect(xg.h hVar, ag.c cVar2) {
                Object objCollect = broadcastEventChannel.collect(new AnonymousClass2(hVar, str), cVar2);
                return objCollect == bg.a.f2840a ? objCollect : r.f34459a;
            }
        }, new AnonymousClass3(dVarB, adObject, this, null)), dVarB);
        return r.f34459a;
    }
}
