package com.unity3d.ads.core.domain;

import cf.n5;
import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.core.data.datasource.WebviewConfigurationDataSource;
import com.unity3d.ads.core.data.model.LoadAdType;
import com.unity3d.ads.core.data.model.LoadConfigurationInternal;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.datastore.WebviewConfigurationStore;
import gatewayprotocol.v1.AdRequestKt;
import gatewayprotocol.v1.AdRequestOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;
import gatewayprotocol.v1.UniversalRequestKt;
import gatewayprotocol.v1.UniversalRequestOuterClass;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AndroidGetAdRequest implements GetAdRequest {
    private final CampaignRepository campaignRepository;
    private final DeviceInfoRepository deviceInfoRepository;
    private final GetUniversalRequestForPayLoad getUniversalRequestForPayLoad;
    private final SessionRepository sessionRepository;
    private final TcfRepository tcfRepository;
    private final WebviewConfigurationDataSource webViewConfigurationDataSource;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @cg.e(c = "com.unity3d.ads.core.domain.AndroidGetAdRequest", f = "AndroidGetAdRequest.kt", l = {37, 42, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME_VALUE}, m = "invoke")
    public static final class AnonymousClass1 extends cg.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ag.c cVar) {
            super(cVar);
        }

        @Override // cg.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidGetAdRequest.this.invoke(null, null, null, null, this);
        }
    }

    public AndroidGetAdRequest(GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, CampaignRepository campaignRepository, WebviewConfigurationDataSource webViewConfigurationDataSource, TcfRepository tcfRepository) {
        m.f(getUniversalRequestForPayLoad, "getUniversalRequestForPayLoad");
        m.f(sessionRepository, "sessionRepository");
        m.f(deviceInfoRepository, "deviceInfoRepository");
        m.f(campaignRepository, "campaignRepository");
        m.f(webViewConfigurationDataSource, "webViewConfigurationDataSource");
        m.f(tcfRepository, "tcfRepository");
        this.getUniversalRequestForPayLoad = getUniversalRequestForPayLoad;
        this.sessionRepository = sessionRepository;
        this.deviceInfoRepository = deviceInfoRepository;
        this.campaignRepository = campaignRepository;
        this.webViewConfigurationDataSource = webViewConfigurationDataSource;
        this.tcfRepository = tcfRepository;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0108  */
    /* JADX WARN: Code duplicated, block: B:30:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0113  */
    /* JADX WARN: Code duplicated, block: B:32:0x0118  */
    /* JADX WARN: Code duplicated, block: B:35:0x011d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0123  */
    /* JADX WARN: Code duplicated, block: B:39:0x0130  */
    /* JADX WARN: Code duplicated, block: B:41:0x0139  */
    /* JADX WARN: Code duplicated, block: B:42:0x013e  */
    /* JADX WARN: Code duplicated, block: B:49:0x014e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0154  */
    /* JADX WARN: Code duplicated, block: B:56:0x0196 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.unity3d.ads.core.domain.GetAdRequest
    public Object invoke(String str, ByteString byteString, AdRequestOuterClass.BannerSize bannerSize, LoadConfigurationInternal loadConfigurationInternal, ag.c cVar) {
        AnonymousClass1 anonymousClass1;
        AdRequestKt.Dsl dsl_create;
        String str2;
        ByteString byteString2;
        AdRequestOuterClass.BannerSize bannerSize2;
        LoadConfigurationInternal loadConfigurationInternal2;
        AdRequestKt.Dsl dsl;
        AdRequestKt.Dsl dsl2;
        AdRequestOuterClass.BannerSize bannerSize3;
        LoadConfigurationInternal loadConfigurationInternal3;
        AdRequestKt.Dsl dsl3;
        final AdRequestKt.Dsl dsl4;
        AdRequestKt.Dsl dsl5;
        LoadAdType adType;
        String tcfString;
        LoadAdType adType2;
        Object objInvoke;
        String mediationAdUnitId;
        String userIdentifier;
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
        Object objStaticDeviceInfo = anonymousClass1.result;
        bg.a aVar = bg.a.f2840a;
        int i10 = anonymousClass1.label;
        if (i10 == 0) {
            n5.y(objStaticDeviceInfo);
            AdRequestKt.Dsl.Companion companion = AdRequestKt.Dsl.Companion;
            AdRequestOuterClass.AdRequest.Builder builderNewBuilder = AdRequestOuterClass.AdRequest.newBuilder();
            m.e(builderNewBuilder, "newBuilder(...)");
            dsl_create = companion._create(builderNewBuilder);
            dsl_create.setSessionCounters(this.sessionRepository.getSessionCounters());
            DeviceInfoRepository deviceInfoRepository = this.deviceInfoRepository;
            str2 = str;
            anonymousClass1.L$0 = str2;
            byteString2 = byteString;
            anonymousClass1.L$1 = byteString2;
            bannerSize2 = bannerSize;
            anonymousClass1.L$2 = bannerSize2;
            loadConfigurationInternal2 = loadConfigurationInternal;
            anonymousClass1.L$3 = loadConfigurationInternal2;
            anonymousClass1.L$4 = dsl_create;
            anonymousClass1.L$5 = dsl_create;
            anonymousClass1.L$6 = dsl_create;
            anonymousClass1.label = 1;
            objStaticDeviceInfo = deviceInfoRepository.staticDeviceInfo(anonymousClass1);
            if (objStaticDeviceInfo != aVar) {
                dsl = dsl_create;
                dsl2 = dsl;
            }
            return aVar;
        }
        if (i10 == 1) {
            dsl_create = (AdRequestKt.Dsl) anonymousClass1.L$6;
            AdRequestKt.Dsl dsl6 = (AdRequestKt.Dsl) anonymousClass1.L$5;
            AdRequestKt.Dsl dsl7 = (AdRequestKt.Dsl) anonymousClass1.L$4;
            LoadConfigurationInternal loadConfigurationInternal4 = (LoadConfigurationInternal) anonymousClass1.L$3;
            AdRequestOuterClass.BannerSize bannerSize4 = (AdRequestOuterClass.BannerSize) anonymousClass1.L$2;
            ByteString byteString3 = (ByteString) anonymousClass1.L$1;
            String str3 = (String) anonymousClass1.L$0;
            n5.y(objStaticDeviceInfo);
            dsl = dsl6;
            str2 = str3;
            dsl2 = dsl7;
            byteString2 = byteString3;
            loadConfigurationInternal2 = loadConfigurationInternal4;
            bannerSize2 = bannerSize4;
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n5.y(objStaticDeviceInfo);
                return objStaticDeviceInfo;
            }
            dsl3 = (AdRequestKt.Dsl) anonymousClass1.L$4;
            dsl4 = (AdRequestKt.Dsl) anonymousClass1.L$3;
            dsl5 = (AdRequestKt.Dsl) anonymousClass1.L$2;
            loadConfigurationInternal3 = (LoadConfigurationInternal) anonymousClass1.L$1;
            bannerSize3 = (AdRequestOuterClass.BannerSize) anonymousClass1.L$0;
            n5.y(objStaticDeviceInfo);
        }
        dsl3.setWebviewVersion(((WebviewConfigurationStore.WebViewConfigurationStore) objStaticDeviceInfo).getVersion());
        dsl4.setCampaignState(this.campaignRepository.getCampaignState());
        if (bannerSize3 != null) {
            dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_BANNER);
            dsl4.setBannerSize(bannerSize3);
        } else {
            if (loadConfigurationInternal3 != null) {
                adType = loadConfigurationInternal3.getAdType();
            } else {
                adType = null;
            }
            if (adType == LoadAdType.REWARDED_OFFERS) {
                dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_REWARDED_OFFERS);
            } else {
                dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_FULLSCREEN);
            }
        }
        tcfString = this.tcfRepository.getTcfString();
        if (tcfString != null) {
            dsl4.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
        }
        if (loadConfigurationInternal3 != null) {
            adType2 = loadConfigurationInternal3.getAdType();
        } else {
            adType2 = null;
        }
        if (adType2 == LoadAdType.REWARDED_OFFERS && (userIdentifier = UnityAds.getUserIdentifier()) != null) {
            dsl4.setExternalUserIdentifier(userIdentifier);
        }
        if (loadConfigurationInternal3 != null) {
            mediationAdUnitId = loadConfigurationInternal3.getMediationAdUnitId();
            if (mediationAdUnitId != null) {
                new p(dsl4) { // from class: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$request$1$3$2
                    @Override // qg.l
                    public Object get() {
                        return ((AdRequestKt.Dsl) this.receiver).getMediationAdUnitId();
                    }

                    @Override // qg.h
                    public void set(Object obj) {
                        ((AdRequestKt.Dsl) this.receiver).setMediationAdUnitId((String) obj);
                    }
                }.set(mediationAdUnitId);
            }
            dsl4.putAllExtras(dsl4.getExtrasMap(), loadConfigurationInternal3.getExtras());
        }
        AdRequestOuterClass.AdRequest adRequest_build = dsl5._build();
        UniversalRequestKt universalRequestKt = UniversalRequestKt.INSTANCE;
        UniversalRequestKt.PayloadKt.Dsl.Companion companion2 = UniversalRequestKt.PayloadKt.Dsl.Companion;
        UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder2 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
        m.e(builderNewBuilder2, "newBuilder(...)");
        UniversalRequestKt.PayloadKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setAdRequest(adRequest_build);
        UniversalRequestOuterClass.UniversalRequest.Payload payload_build = dsl_create2._build();
        GetUniversalRequestForPayLoad getUniversalRequestForPayLoad = this.getUniversalRequestForPayLoad;
        anonymousClass1.L$0 = null;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.L$4 = null;
        anonymousClass1.label = 3;
        objInvoke = getUniversalRequestForPayLoad.invoke(payload_build, anonymousClass1);
        if (objInvoke != aVar) {
            return aVar;
        }
        return objInvoke;
        dsl_create.setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo) objStaticDeviceInfo);
        dsl.setDynamicDeviceInfo(this.deviceInfoRepository.getDynamicDeviceInfo());
        dsl.setImpressionOpportunityId(byteString2);
        dsl.setPlacementId(str2);
        dsl.setRequestImpressionConfiguration(true);
        WebviewConfigurationDataSource webviewConfigurationDataSource = this.webViewConfigurationDataSource;
        anonymousClass1.L$0 = bannerSize2;
        anonymousClass1.L$1 = loadConfigurationInternal2;
        anonymousClass1.L$2 = dsl2;
        anonymousClass1.L$3 = dsl;
        anonymousClass1.L$4 = dsl;
        anonymousClass1.L$5 = null;
        anonymousClass1.L$6 = null;
        anonymousClass1.label = 2;
        objStaticDeviceInfo = webviewConfigurationDataSource.get(anonymousClass1);
        if (objStaticDeviceInfo != aVar) {
            bannerSize3 = bannerSize2;
            loadConfigurationInternal3 = loadConfigurationInternal2;
            dsl3 = dsl;
            dsl4 = dsl3;
            dsl5 = dsl2;
            dsl3.setWebviewVersion(((WebviewConfigurationStore.WebViewConfigurationStore) objStaticDeviceInfo).getVersion());
            dsl4.setCampaignState(this.campaignRepository.getCampaignState());
            if (bannerSize3 != null) {
                dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_BANNER);
                dsl4.setBannerSize(bannerSize3);
            } else {
                if (loadConfigurationInternal3 != null) {
                    adType = loadConfigurationInternal3.getAdType();
                } else {
                    adType = null;
                }
                if (adType == LoadAdType.REWARDED_OFFERS) {
                    dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_REWARDED_OFFERS);
                } else {
                    dsl4.setAdRequestType(AdRequestOuterClass.AdRequestType.AD_REQUEST_TYPE_FULLSCREEN);
                }
            }
            tcfString = this.tcfRepository.getTcfString();
            if (tcfString != null) {
                dsl4.setTcf(ByteStringsKt.toByteStringUtf8(tcfString));
            }
            if (loadConfigurationInternal3 != null) {
                adType2 = loadConfigurationInternal3.getAdType();
            } else {
                adType2 = null;
            }
            if (adType2 == LoadAdType.REWARDED_OFFERS) {
                dsl4.setExternalUserIdentifier(userIdentifier);
            }
            if (loadConfigurationInternal3 != null) {
                mediationAdUnitId = loadConfigurationInternal3.getMediationAdUnitId();
                if (mediationAdUnitId != null) {
                    new p(dsl4) { // from class: com.unity3d.ads.core.domain.AndroidGetAdRequest$invoke$request$1$3$2
                        @Override // qg.l
                        public Object get() {
                            return ((AdRequestKt.Dsl) this.receiver).getMediationAdUnitId();
                        }

                        @Override // qg.h
                        public void set(Object obj) {
                            ((AdRequestKt.Dsl) this.receiver).setMediationAdUnitId((String) obj);
                        }
                    }.set(mediationAdUnitId);
                }
                dsl4.putAllExtras(dsl4.getExtrasMap(), loadConfigurationInternal3.getExtras());
            }
            AdRequestOuterClass.AdRequest adRequest_build2 = dsl5._build();
            UniversalRequestKt universalRequestKt2 = UniversalRequestKt.INSTANCE;
            UniversalRequestKt.PayloadKt.Dsl.Companion companion3 = UniversalRequestKt.PayloadKt.Dsl.Companion;
            UniversalRequestOuterClass.UniversalRequest.Payload.Builder builderNewBuilder3 = UniversalRequestOuterClass.UniversalRequest.Payload.newBuilder();
            m.e(builderNewBuilder3, "newBuilder(...)");
            UniversalRequestKt.PayloadKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
            dsl_create3.setAdRequest(adRequest_build2);
            UniversalRequestOuterClass.UniversalRequest.Payload payload_build2 = dsl_create3._build();
            GetUniversalRequestForPayLoad getUniversalRequestForPayLoad2 = this.getUniversalRequestForPayLoad;
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 3;
            objInvoke = getUniversalRequestForPayLoad2.invoke(payload_build2, anonymousClass1);
            if (objInvoke != aVar) {
                return objInvoke;
            }
        }
        return aVar;
    }
}
