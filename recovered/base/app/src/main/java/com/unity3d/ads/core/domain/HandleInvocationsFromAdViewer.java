package com.unity3d.ads.core.domain;

import af.h3;
import af.w0;
import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.adplayer.ExposedFunctionLocation;
import com.unity3d.ads.core.data.model.AdData;
import com.unity3d.ads.core.data.model.AdDataRefreshToken;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.ImpressionConfig;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.attribution.AndroidAttribution;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import com.unity3d.ads.core.domain.offerwall.GetIsOfferwallAdReady;
import com.unity3d.ads.core.domain.offerwall.LoadOfferwallAd;
import com.unity3d.ads.core.domain.om.AndroidOmInteraction;
import com.unity3d.ads.core.domain.om.GetOmData;
import com.unity3d.ads.core.domain.om.IsOMActivated;
import com.unity3d.ads.core.domain.om.OmFinishSession;
import com.unity3d.ads.core.domain.om.OmImpressionOccurred;
import com.unity3d.services.core.di.IServiceComponent;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.network.model.RequestType;
import java.util.Map;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleInvocationsFromAdViewer implements IServiceComponent {
    public static final Companion Companion = new Companion(null);
    public static final String KEY_ACTION = "action";
    public static final String KEY_AD_DATA = "adData";
    public static final String KEY_AD_DATA_REFRESH_TOKEN = "adDataRefreshToken";
    public static final String KEY_AD_REFRESH_INVALIDATION_REASON = "invalidationReason";
    public static final String KEY_AD_STRING = "adString";
    public static final String KEY_AD_TYPE = "type";
    public static final String KEY_AD_UNIT_ID = "adUnitId";
    public static final String KEY_DOWNLOAD_PRIORITY = "priority";
    public static final String KEY_DOWNLOAD_URL = "url";
    public static final String KEY_EXTRAS = "extras";
    public static final String KEY_IMPRESSION_CONFIG = "impressionConfig";
    public static final String KEY_IMPRESSION_OPPORTUNITY_ID = "impressionOpportunityId";
    public static final String KEY_IS_HEADER_BIDDING = "isHeaderBidding";
    public static final String KEY_LOAD_OPTIONS = "loadOptions";
    public static final String KEY_NATIVE_CONTEXT = "nativeContext";
    public static final String KEY_OMID = "openMeasurement";
    public static final String KEY_OMJS_SERVICE = "serviceFilePath";
    public static final String KEY_OMJS_SESSION = "sessionFilePath";
    public static final String KEY_OM_PARTNER = "partnerName";
    public static final String KEY_OM_PARTNER_VERSION = "partnerVersion";
    public static final String KEY_OM_VERSION = "version";
    public static final String KEY_PACKAGE_NAME = "packageName";
    public static final String KEY_PAYLOAD = "payload";
    public static final String KEY_PAYLOAD_VERSION = "payloadVersion";
    public static final String KEY_PLACEMENT_ID = "placementId";
    public static final String KEY_PLACEMENT_NAME = "placementName";
    public static final String KEY_PRIVACY_UPDATE_CONTENT = "content";
    public static final String KEY_PRIVACY_UPDATE_VERSION = "version";
    public static final String KEY_QUERY_ID = "queryId";
    public static final String KEY_TRACKING_TOKEN = "trackingToken";
    public static final String KEY_USE_ACTIVITY_FOR_RESULT = "useActivityForResult";
    public static final String KEY_VIDEO_LENGTH = "videoLength";

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$0(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, String str, String str2, String str3, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.m158getAdContextyLuu4LI((AndroidGetAdPlayerContext) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(AndroidGetAdPlayerContext.class)), str, str2, str3, (IsOMActivated) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(IsOMActivated.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$1(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getConnectionType((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$10(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendOperativeEvent((GetOperativeEventApi) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(GetOperativeEventApi.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$18(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getPrivacyFsm((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$19(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setPrivacyFsm((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$2(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getDeviceVolume((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$20(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getPrivacy((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$21(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setPrivacy((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$22(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getAllowedPii((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$23(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.setAllowedPii((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$24(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getSessionToken((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$25(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.markCampaignStateShown((CampaignRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(CampaignRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$26(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.refreshAdData((Refresh) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(Refresh.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$27(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendAdViewerRequest((SendAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SendAdViewerRequest.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$28(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.updateCampaignState((CampaignRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(CampaignRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$3(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getDeviceMaxVolume((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$30(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.sendPrivacyUpdateRequest((SendPrivacyUpdateRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SendPrivacyUpdateRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$31(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.sendDiagnosticEvent((SendDiagnosticEvent) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SendDiagnosticEvent.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$32(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.incrementBannerImpressionCount((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$33(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.download((CacheFile) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(CacheFile.class)), adObject, (SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$34(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.downloadWithProgress((CacheFile) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(CacheFile.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$35(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isFileCached((GetIsFileCache) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(GetIsFileCache.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$36(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omStartSession((AndroidOmInteraction) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(AndroidOmInteraction.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$37(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omFinishSession((OmFinishSession) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(OmFinishSession.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$38(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.omImpression((OmImpressionOccurred) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(OmImpressionOccurred.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$39(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.omGetData((GetOmData) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(GetOmData.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$4(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getScreenHeight((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$40(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isAttributionAvailable((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(AndroidAttribution.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$41(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.attributionRegisterView((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(AndroidAttribution.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$42(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.attributionRegisterClick((AndroidAttribution) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(AndroidAttribution.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$43(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.hbTokenIncrementWins((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$44(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.hbTokenIncrementStarts((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$45(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.hbTokenReset((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$46(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.loadOfferwallAd((LoadOfferwallAd) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(LoadOfferwallAd.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$48(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.isOfferwallAdReady((GetIsOfferwallAdReady) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(GetIsOfferwallAdReady.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$49(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.GET, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$5(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.getScreenWidth((DeviceInfoRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(DeviceInfoRepository.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$50(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.POST, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$51(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.request(RequestType.HEAD, (ExecuteAdViewerRequest) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(ExecuteAdViewerRequest.class)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$53(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.getExtra((SessionRepository) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(SessionRepository.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$6(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.getBlackPixelPercentage((WebViewScreenCapture) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(WebViewScreenCapture.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$7(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject) {
        return CommonAdViewerExposedFunctionsKt.captureScreenshot((WebViewScreenCapture) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(WebViewScreenCapture.class)), adObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExposedFunction invoke$lambda$8(AdObject adObject, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        return CommonAdViewerExposedFunctionsKt.openUrl(adObject, (HandleOpenUrl) handleInvocationsFromAdViewer.getServiceProvider().getRegistry().getService("", d0.a(HandleOpenUrl.class)));
    }

    @Override // com.unity3d.services.core.di.IServiceComponent
    public IServiceProvider getServiceProvider() {
        return IServiceComponent.DefaultImpls.getServiceProvider(this);
    }

    public final Map<String, kg.a> invoke(String adData, String adDataRefreshToken, String impressionConfig, final AdObject adObject) {
        m.f(adData, "adData");
        m.f(adDataRefreshToken, "adDataRefreshToken");
        m.f(impressionConfig, "impressionConfig");
        m.f(adObject, "adObject");
        final int i4 = 1;
        final int i10 = 7;
        final int i11 = 12;
        final int i12 = 18;
        final int i13 = 21;
        final int i14 = 2;
        final int i15 = 22;
        final int i16 = 0;
        final int i17 = 2;
        final int i18 = 3;
        final int i19 = 4;
        final int i20 = 5;
        final int i21 = 6;
        final int i22 = 0;
        final int i23 = 8;
        final int i24 = 9;
        final int i25 = 10;
        final int i26 = 11;
        final int i27 = 13;
        final int i28 = 14;
        final int i29 = 15;
        final int i30 = 16;
        final int i31 = 17;
        final int i32 = 19;
        final int i33 = 20;
        final int i34 = 1;
        return z.p0(new vf.g(ExposedFunctionLocation.GET_AD_CONTEXT, new h3(this, AdData.m129constructorimpl(adData), ImpressionConfig.m150constructorimpl(impressionConfig), AdDataRefreshToken.m136constructorimpl(adDataRefreshToken), adObject, 1)), new vf.g(ExposedFunctionLocation.GET_CONNECTION_TYPE, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_DEVICE_VOLUME, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_DEVICE_MAX_VOLUME, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_SCREEN_HEIGHT, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_SCREEN_WIDTH, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i13) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_BLACK_PIXEL_PERCENTAGE, new f(this, adObject, 16)), new vf.g(ExposedFunctionLocation.CAPTURE_SCREENSHOT, new f(this, adObject, 17)), new vf.g(ExposedFunctionLocation.OPEN_URL, new f(adObject, this)), new vf.g(ExposedFunctionLocation.SET_ORIENTATION, new kg.a() { // from class: com.unity3d.ads.core.domain.g
            @Override // kg.a
            public final Object invoke() {
                switch (i14) {
                    case 0:
                        return CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject);
                    case 1:
                        return CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject);
                    default:
                        return CommonAdViewerExposedFunctionsKt.setOrientation(adObject);
                }
            }
        }), new vf.g(ExposedFunctionLocation.SEND_OPERATIVE_EVENT, new f(this, adObject, 3)), new vf.g(ExposedFunctionLocation.STORAGE_WRITE, new w0(17)), new vf.g(ExposedFunctionLocation.STORAGE_READ, new w0(18)), new vf.g(ExposedFunctionLocation.STORAGE_DELETE, new w0(20)), new vf.g(ExposedFunctionLocation.STORAGE_CLEAR, new w0(21)), new vf.g(ExposedFunctionLocation.STORAGE_GET_KEYS, new w0(22)), new vf.g(ExposedFunctionLocation.STORAGE_GET, new w0(23)), new vf.g(ExposedFunctionLocation.STORAGE_SET, new w0(24)), new vf.g(ExposedFunctionLocation.GET_PRIVACY_FSM, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i15) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.SET_PRIVACY_FSM, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i16) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_PRIVACY, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i17) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.SET_PRIVACY, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i18) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_ALLOWED_PII, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i19) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.SET_ALLOWED_PII, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i20) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_SESSION_TOKEN, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i21) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.MARK_CAMPAIGN_STATE_SHOWN, new f(this, adObject, 0)), new vf.g(ExposedFunctionLocation.REFRESH_AD_DATA, new f(this, adObject, 1)), new vf.g(ExposedFunctionLocation.SEND_AD_VIEWER_REQUEST, new f(this, adObject, 2)), new vf.g(ExposedFunctionLocation.UPDATE_CAMPAIGN_STATE, new f(this, adObject, 4)), new vf.g(ExposedFunctionLocation.UPDATE_TRACKING_TOKEN, new kg.a() { // from class: com.unity3d.ads.core.domain.g
            @Override // kg.a
            public final Object invoke() {
                switch (i22) {
                    case 0:
                        return CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject);
                    case 1:
                        return CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject);
                    default:
                        return CommonAdViewerExposedFunctionsKt.setOrientation(adObject);
                }
            }
        }), new vf.g(ExposedFunctionLocation.SEND_PRIVACY_UPDATE_REQUEST, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i23) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.SEND_DIAGNOSTIC_EVENT, new f(this, adObject, 5)), new vf.g(ExposedFunctionLocation.INCREMENT_BANNER_IMPRESSION_COUNT, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i24) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.DOWNLOAD, new f(this, adObject, 6)), new vf.g(ExposedFunctionLocation.DOWNLOAD_WITH_PROGRESS, new f(this, adObject, 7)), new vf.g(ExposedFunctionLocation.IS_FILE_CACHED, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i25) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.OM_START_SESSION, new f(this, adObject, 8)), new vf.g(ExposedFunctionLocation.OM_FINISH_SESSION, new f(this, adObject, 9)), new vf.g(ExposedFunctionLocation.OM_IMPRESSION, new f(this, adObject, 10)), new vf.g(ExposedFunctionLocation.OM_GET_DATA, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i26) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.IS_ATTRIBUTION_AVAILABLE, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i27) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.ATTRIBUTION_REGISTER_VIEW, new f(this, adObject, 11)), new vf.g(ExposedFunctionLocation.ATTRIBUTION_REGISTER_CLICK, new f(this, adObject, 12)), new vf.g(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_WINS, new f(this, adObject, 13)), new vf.g(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_INCREMENT_STARTS, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i28) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.HEADER_BIDDING_TOKEN_RESET, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i29) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.LOAD_OFFERWALL_AD, new f(this, adObject, 14)), new vf.g(ExposedFunctionLocation.SHOW_OFFERWALL_AD, new w0(19)), new vf.g(ExposedFunctionLocation.IS_OFFERWALL_AD_READY, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i30) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.REQUEST_GET, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i31) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.REQUEST_POST, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i32) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.REQUEST_HEAD, new kg.a(this) { // from class: com.unity3d.ads.core.domain.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ HandleInvocationsFromAdViewer f18837b;

            {
                this.f18837b = this;
            }

            @Override // kg.a
            public final Object invoke() {
                switch (i33) {
                    case 0:
                        return HandleInvocationsFromAdViewer.invoke$lambda$19(this.f18837b);
                    case 1:
                        return HandleInvocationsFromAdViewer.invoke$lambda$1(this.f18837b);
                    case 2:
                        return HandleInvocationsFromAdViewer.invoke$lambda$20(this.f18837b);
                    case 3:
                        return HandleInvocationsFromAdViewer.invoke$lambda$21(this.f18837b);
                    case 4:
                        return HandleInvocationsFromAdViewer.invoke$lambda$22(this.f18837b);
                    case 5:
                        return HandleInvocationsFromAdViewer.invoke$lambda$23(this.f18837b);
                    case 6:
                        return HandleInvocationsFromAdViewer.invoke$lambda$24(this.f18837b);
                    case 7:
                        return HandleInvocationsFromAdViewer.invoke$lambda$2(this.f18837b);
                    case 8:
                        return HandleInvocationsFromAdViewer.invoke$lambda$30(this.f18837b);
                    case 9:
                        return HandleInvocationsFromAdViewer.invoke$lambda$32(this.f18837b);
                    case 10:
                        return HandleInvocationsFromAdViewer.invoke$lambda$35(this.f18837b);
                    case 11:
                        return HandleInvocationsFromAdViewer.invoke$lambda$39(this.f18837b);
                    case 12:
                        return HandleInvocationsFromAdViewer.invoke$lambda$3(this.f18837b);
                    case 13:
                        return HandleInvocationsFromAdViewer.invoke$lambda$40(this.f18837b);
                    case 14:
                        return HandleInvocationsFromAdViewer.invoke$lambda$44(this.f18837b);
                    case 15:
                        return HandleInvocationsFromAdViewer.invoke$lambda$45(this.f18837b);
                    case 16:
                        return HandleInvocationsFromAdViewer.invoke$lambda$48(this.f18837b);
                    case 17:
                        return HandleInvocationsFromAdViewer.invoke$lambda$49(this.f18837b);
                    case 18:
                        return HandleInvocationsFromAdViewer.invoke$lambda$4(this.f18837b);
                    case 19:
                        return HandleInvocationsFromAdViewer.invoke$lambda$50(this.f18837b);
                    case 20:
                        return HandleInvocationsFromAdViewer.invoke$lambda$51(this.f18837b);
                    case 21:
                        return HandleInvocationsFromAdViewer.invoke$lambda$5(this.f18837b);
                    default:
                        return HandleInvocationsFromAdViewer.invoke$lambda$18(this.f18837b);
                }
            }
        }), new vf.g(ExposedFunctionLocation.SET_OPPORTUNITY_TTL, new kg.a() { // from class: com.unity3d.ads.core.domain.g
            @Override // kg.a
            public final Object invoke() {
                switch (i34) {
                    case 0:
                        return CommonAdViewerExposedFunctionsKt.updateTrackingToken(adObject);
                    case 1:
                        return CommonAdViewerExposedFunctionsKt.setOpportunityTTL(adObject);
                    default:
                        return CommonAdViewerExposedFunctionsKt.setOrientation(adObject);
                }
            }
        }), new vf.g(ExposedFunctionLocation.GET_EXTRA, new f(this, adObject, 15)));
    }
}
