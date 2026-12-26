package com.unity3d.ads.core.data.model;

import android.app.Activity;
import com.google.android.recaptcha.internal.a;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.LoadConfiguration;
import com.unity3d.ads.ShowConfiguration;
import com.unity3d.ads.UnityAdsLoadOptions;
import com.unity3d.ads.adplayer.AdPlayer;
import gatewayprotocol.v1.AdResponseOuterClass;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import s.f0;
import ug.c0;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class AdObject {
    private WeakReference<Activity> activity;
    private final AdPlayer adPlayer;
    private final c0 adScope;
    private final DiagnosticEventRequestOuterClass.DiagnosticAdType adType;
    private final boolean isHeaderBidding;
    private boolean isOfferwallAd;
    private LoadConfiguration loadConfiguration;
    private final UnityAdsLoadOptions loadOptions;
    private String offerwallPlacementName;
    private final ByteString opportunityId;
    private final String placementId;
    private String playerServerId;
    private ShowConfiguration showConfiguration;
    private q0 state;
    private ByteString trackingToken;
    private q0 ttl;
    private WebViewLessLoadingRequiredData webViewLessLoadingRequiredData;

    public AdObject(c0 adScope, ByteString opportunityId, String placementId, ByteString trackingToken, boolean z2, String str, AdPlayer adPlayer, String str2, UnityAdsLoadOptions loadOptions, boolean z8, DiagnosticEventRequestOuterClass.DiagnosticAdType adType, q0 ttl, q0 state, LoadConfiguration loadConfiguration, ShowConfiguration showConfiguration, WeakReference<Activity> weakReference, WebViewLessLoadingRequiredData webViewLessLoadingRequiredData) {
        m.f(adScope, "adScope");
        m.f(opportunityId, "opportunityId");
        m.f(placementId, "placementId");
        m.f(trackingToken, "trackingToken");
        m.f(loadOptions, "loadOptions");
        m.f(adType, "adType");
        m.f(ttl, "ttl");
        m.f(state, "state");
        this.adScope = adScope;
        this.opportunityId = opportunityId;
        this.placementId = placementId;
        this.trackingToken = trackingToken;
        this.isOfferwallAd = z2;
        this.offerwallPlacementName = str;
        this.adPlayer = adPlayer;
        this.playerServerId = str2;
        this.loadOptions = loadOptions;
        this.isHeaderBidding = z8;
        this.adType = adType;
        this.ttl = ttl;
        this.state = state;
        this.loadConfiguration = loadConfiguration;
        this.showConfiguration = showConfiguration;
        this.activity = weakReference;
        this.webViewLessLoadingRequiredData = webViewLessLoadingRequiredData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdObject copy$default(AdObject adObject, c0 c0Var, ByteString byteString, String str, ByteString byteString2, boolean z2, String str2, AdPlayer adPlayer, String str3, UnityAdsLoadOptions unityAdsLoadOptions, boolean z8, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, q0 q0Var, q0 q0Var2, LoadConfiguration loadConfiguration, ShowConfiguration showConfiguration, WeakReference weakReference, WebViewLessLoadingRequiredData webViewLessLoadingRequiredData, int i4, Object obj) {
        WebViewLessLoadingRequiredData webViewLessLoadingRequiredData2;
        WeakReference weakReference2;
        c0 c0Var2 = (i4 & 1) != 0 ? adObject.adScope : c0Var;
        ByteString byteString3 = (i4 & 2) != 0 ? adObject.opportunityId : byteString;
        String str4 = (i4 & 4) != 0 ? adObject.placementId : str;
        ByteString byteString4 = (i4 & 8) != 0 ? adObject.trackingToken : byteString2;
        boolean z10 = (i4 & 16) != 0 ? adObject.isOfferwallAd : z2;
        String str5 = (i4 & 32) != 0 ? adObject.offerwallPlacementName : str2;
        AdPlayer adPlayer2 = (i4 & 64) != 0 ? adObject.adPlayer : adPlayer;
        String str6 = (i4 & 128) != 0 ? adObject.playerServerId : str3;
        UnityAdsLoadOptions unityAdsLoadOptions2 = (i4 & 256) != 0 ? adObject.loadOptions : unityAdsLoadOptions;
        boolean z11 = (i4 & 512) != 0 ? adObject.isHeaderBidding : z8;
        DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType2 = (i4 & 1024) != 0 ? adObject.adType : diagnosticAdType;
        q0 q0Var3 = (i4 & 2048) != 0 ? adObject.ttl : q0Var;
        q0 q0Var4 = (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? adObject.state : q0Var2;
        LoadConfiguration loadConfiguration2 = (i4 & 8192) != 0 ? adObject.loadConfiguration : loadConfiguration;
        c0 c0Var3 = c0Var2;
        ShowConfiguration showConfiguration2 = (i4 & 16384) != 0 ? adObject.showConfiguration : showConfiguration;
        WeakReference weakReference3 = (i4 & 32768) != 0 ? adObject.activity : weakReference;
        if ((i4 & 65536) != 0) {
            weakReference2 = weakReference3;
            webViewLessLoadingRequiredData2 = adObject.webViewLessLoadingRequiredData;
        } else {
            webViewLessLoadingRequiredData2 = webViewLessLoadingRequiredData;
            weakReference2 = weakReference3;
        }
        return adObject.copy(c0Var3, byteString3, str4, byteString4, z10, str5, adPlayer2, str6, unityAdsLoadOptions2, z11, diagnosticAdType2, q0Var3, q0Var4, loadConfiguration2, showConfiguration2, weakReference2, webViewLessLoadingRequiredData2);
    }

    public final c0 component1() {
        return this.adScope;
    }

    public final boolean component10() {
        return this.isHeaderBidding;
    }

    public final DiagnosticEventRequestOuterClass.DiagnosticAdType component11() {
        return this.adType;
    }

    public final q0 component12() {
        return this.ttl;
    }

    public final q0 component13() {
        return this.state;
    }

    public final LoadConfiguration component14() {
        return this.loadConfiguration;
    }

    public final ShowConfiguration component15() {
        return this.showConfiguration;
    }

    public final WeakReference<Activity> component16() {
        return this.activity;
    }

    public final WebViewLessLoadingRequiredData component17() {
        return this.webViewLessLoadingRequiredData;
    }

    public final ByteString component2() {
        return this.opportunityId;
    }

    public final String component3() {
        return this.placementId;
    }

    public final ByteString component4() {
        return this.trackingToken;
    }

    public final boolean component5() {
        return this.isOfferwallAd;
    }

    public final String component6() {
        return this.offerwallPlacementName;
    }

    public final AdPlayer component7() {
        return this.adPlayer;
    }

    public final String component8() {
        return this.playerServerId;
    }

    public final UnityAdsLoadOptions component9() {
        return this.loadOptions;
    }

    public final AdObject copy(c0 adScope, ByteString opportunityId, String placementId, ByteString trackingToken, boolean z2, String str, AdPlayer adPlayer, String str2, UnityAdsLoadOptions loadOptions, boolean z8, DiagnosticEventRequestOuterClass.DiagnosticAdType adType, q0 ttl, q0 state, LoadConfiguration loadConfiguration, ShowConfiguration showConfiguration, WeakReference<Activity> weakReference, WebViewLessLoadingRequiredData webViewLessLoadingRequiredData) {
        m.f(adScope, "adScope");
        m.f(opportunityId, "opportunityId");
        m.f(placementId, "placementId");
        m.f(trackingToken, "trackingToken");
        m.f(loadOptions, "loadOptions");
        m.f(adType, "adType");
        m.f(ttl, "ttl");
        m.f(state, "state");
        return new AdObject(adScope, opportunityId, placementId, trackingToken, z2, str, adPlayer, str2, loadOptions, z8, adType, ttl, state, loadConfiguration, showConfiguration, weakReference, webViewLessLoadingRequiredData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdObject)) {
            return false;
        }
        AdObject adObject = (AdObject) obj;
        return m.a(this.adScope, adObject.adScope) && m.a(this.opportunityId, adObject.opportunityId) && m.a(this.placementId, adObject.placementId) && m.a(this.trackingToken, adObject.trackingToken) && this.isOfferwallAd == adObject.isOfferwallAd && m.a(this.offerwallPlacementName, adObject.offerwallPlacementName) && m.a(this.adPlayer, adObject.adPlayer) && m.a(this.playerServerId, adObject.playerServerId) && m.a(this.loadOptions, adObject.loadOptions) && this.isHeaderBidding == adObject.isHeaderBidding && this.adType == adObject.adType && m.a(this.ttl, adObject.ttl) && m.a(this.state, adObject.state) && m.a(this.loadConfiguration, adObject.loadConfiguration) && m.a(this.showConfiguration, adObject.showConfiguration) && m.a(this.activity, adObject.activity) && m.a(this.webViewLessLoadingRequiredData, adObject.webViewLessLoadingRequiredData);
    }

    public final WeakReference<Activity> getActivity() {
        return this.activity;
    }

    public final AdPlayer getAdPlayer() {
        return this.adPlayer;
    }

    public final c0 getAdScope() {
        return this.adScope;
    }

    public final DiagnosticEventRequestOuterClass.DiagnosticAdType getAdType() {
        return this.adType;
    }

    public final LoadConfiguration getLoadConfiguration() {
        return this.loadConfiguration;
    }

    public final UnityAdsLoadOptions getLoadOptions() {
        return this.loadOptions;
    }

    public final String getOfferwallPlacementName() {
        return this.offerwallPlacementName;
    }

    public final ByteString getOpportunityId() {
        return this.opportunityId;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final String getPlayerServerId() {
        return this.playerServerId;
    }

    public final ShowConfiguration getShowConfiguration() {
        return this.showConfiguration;
    }

    public final q0 getState() {
        return this.state;
    }

    public final ByteString getTrackingToken() {
        return this.trackingToken;
    }

    public final q0 getTtl() {
        return this.ttl;
    }

    public final WebViewLessLoadingRequiredData getWebViewLessLoadingRequiredData() {
        return this.webViewLessLoadingRequiredData;
    }

    public int hashCode() {
        int iF = f0.f((this.trackingToken.hashCode() + a.d((this.opportunityId.hashCode() + (this.adScope.hashCode() * 31)) * 31, 31, this.placementId)) * 31, 31, this.isOfferwallAd);
        String str = this.offerwallPlacementName;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        AdPlayer adPlayer = this.adPlayer;
        int iHashCode2 = (iHashCode + (adPlayer == null ? 0 : adPlayer.hashCode())) * 31;
        String str2 = this.playerServerId;
        int iHashCode3 = (this.state.hashCode() + ((this.ttl.hashCode() + ((this.adType.hashCode() + f0.f((this.loadOptions.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31, 31, this.isHeaderBidding)) * 31)) * 31)) * 31;
        LoadConfiguration loadConfiguration = this.loadConfiguration;
        int iHashCode4 = (iHashCode3 + (loadConfiguration == null ? 0 : loadConfiguration.hashCode())) * 31;
        ShowConfiguration showConfiguration = this.showConfiguration;
        int iHashCode5 = (iHashCode4 + (showConfiguration == null ? 0 : showConfiguration.hashCode())) * 31;
        WeakReference<Activity> weakReference = this.activity;
        int iHashCode6 = (iHashCode5 + (weakReference == null ? 0 : weakReference.hashCode())) * 31;
        WebViewLessLoadingRequiredData webViewLessLoadingRequiredData = this.webViewLessLoadingRequiredData;
        return iHashCode6 + (webViewLessLoadingRequiredData != null ? webViewLessLoadingRequiredData.hashCode() : 0);
    }

    public final boolean isHeaderBidding() {
        return this.isHeaderBidding;
    }

    public final boolean isOfferwallAd() {
        return this.isOfferwallAd;
    }

    public final void setActivity(WeakReference<Activity> weakReference) {
        this.activity = weakReference;
    }

    public final void setLoadConfiguration(LoadConfiguration loadConfiguration) {
        this.loadConfiguration = loadConfiguration;
    }

    public final void setOfferwallAd(boolean z2) {
        this.isOfferwallAd = z2;
    }

    public final void setOfferwallPlacementName(String str) {
        this.offerwallPlacementName = str;
    }

    public final void setPlayerServerId(String str) {
        this.playerServerId = str;
    }

    public final void setShowConfiguration(ShowConfiguration showConfiguration) {
        this.showConfiguration = showConfiguration;
    }

    public final void setState(q0 q0Var) {
        m.f(q0Var, "<set-?>");
        this.state = q0Var;
    }

    public final void setTrackingToken(ByteString byteString) {
        m.f(byteString, "<set-?>");
        this.trackingToken = byteString;
    }

    public final void setTtl(q0 q0Var) {
        m.f(q0Var, "<set-?>");
        this.ttl = q0Var;
    }

    public final void setWebViewLessLoadingRequiredData(WebViewLessLoadingRequiredData webViewLessLoadingRequiredData) {
        this.webViewLessLoadingRequiredData = webViewLessLoadingRequiredData;
    }

    public String toString() {
        return "AdObject(adScope=" + this.adScope + ", opportunityId=" + this.opportunityId + ", placementId=" + this.placementId + ", trackingToken=" + this.trackingToken + ", isOfferwallAd=" + this.isOfferwallAd + ", offerwallPlacementName=" + this.offerwallPlacementName + ", adPlayer=" + this.adPlayer + ", playerServerId=" + this.playerServerId + ", loadOptions=" + this.loadOptions + ", isHeaderBidding=" + this.isHeaderBidding + ", adType=" + this.adType + ", ttl=" + this.ttl + ", state=" + this.state + ", loadConfiguration=" + this.loadConfiguration + ", showConfiguration=" + this.showConfiguration + ", activity=" + this.activity + ", webViewLessLoadingRequiredData=" + this.webViewLessLoadingRequiredData + ')';
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class WebViewLessLoadingRequiredData {
        private AdRefreshState adRefreshState;
        private AdResponseOuterClass.AdResponse adResponse;
        private final String webviewUrl;

        public WebViewLessLoadingRequiredData(String webviewUrl, AdResponseOuterClass.AdResponse adResponse, AdRefreshState adRefreshState) {
            m.f(webviewUrl, "webviewUrl");
            m.f(adResponse, "adResponse");
            this.webviewUrl = webviewUrl;
            this.adResponse = adResponse;
            this.adRefreshState = adRefreshState;
        }

        public static /* synthetic */ WebViewLessLoadingRequiredData copy$default(WebViewLessLoadingRequiredData webViewLessLoadingRequiredData, String str, AdResponseOuterClass.AdResponse adResponse, AdRefreshState adRefreshState, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                str = webViewLessLoadingRequiredData.webviewUrl;
            }
            if ((i4 & 2) != 0) {
                adResponse = webViewLessLoadingRequiredData.adResponse;
            }
            if ((i4 & 4) != 0) {
                adRefreshState = webViewLessLoadingRequiredData.adRefreshState;
            }
            return webViewLessLoadingRequiredData.copy(str, adResponse, adRefreshState);
        }

        public final String component1() {
            return this.webviewUrl;
        }

        public final AdResponseOuterClass.AdResponse component2() {
            return this.adResponse;
        }

        public final AdRefreshState component3() {
            return this.adRefreshState;
        }

        public final WebViewLessLoadingRequiredData copy(String webviewUrl, AdResponseOuterClass.AdResponse adResponse, AdRefreshState adRefreshState) {
            m.f(webviewUrl, "webviewUrl");
            m.f(adResponse, "adResponse");
            return new WebViewLessLoadingRequiredData(webviewUrl, adResponse, adRefreshState);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WebViewLessLoadingRequiredData)) {
                return false;
            }
            WebViewLessLoadingRequiredData webViewLessLoadingRequiredData = (WebViewLessLoadingRequiredData) obj;
            return m.a(this.webviewUrl, webViewLessLoadingRequiredData.webviewUrl) && m.a(this.adResponse, webViewLessLoadingRequiredData.adResponse) && this.adRefreshState == webViewLessLoadingRequiredData.adRefreshState;
        }

        public final AdRefreshState getAdRefreshState() {
            return this.adRefreshState;
        }

        public final AdResponseOuterClass.AdResponse getAdResponse() {
            return this.adResponse;
        }

        public final String getWebviewUrl() {
            return this.webviewUrl;
        }

        public int hashCode() {
            int iHashCode = (this.adResponse.hashCode() + (this.webviewUrl.hashCode() * 31)) * 31;
            AdRefreshState adRefreshState = this.adRefreshState;
            return iHashCode + (adRefreshState == null ? 0 : adRefreshState.hashCode());
        }

        public final void setAdRefreshState(AdRefreshState adRefreshState) {
            this.adRefreshState = adRefreshState;
        }

        public final void setAdResponse(AdResponseOuterClass.AdResponse adResponse) {
            m.f(adResponse, "<set-?>");
            this.adResponse = adResponse;
        }

        public String toString() {
            return "WebViewLessLoadingRequiredData(webviewUrl=" + this.webviewUrl + ", adResponse=" + this.adResponse + ", adRefreshState=" + this.adRefreshState + ')';
        }

        public /* synthetic */ WebViewLessLoadingRequiredData(String str, AdResponseOuterClass.AdResponse adResponse, AdRefreshState adRefreshState, int i4, g gVar) {
            this(str, adResponse, (i4 & 4) != 0 ? null : adRefreshState);
        }
    }

    public /* synthetic */ AdObject(c0 c0Var, ByteString byteString, String str, ByteString byteString2, boolean z2, String str2, AdPlayer adPlayer, String str3, UnityAdsLoadOptions unityAdsLoadOptions, boolean z8, DiagnosticEventRequestOuterClass.DiagnosticAdType diagnosticAdType, q0 q0Var, q0 q0Var2, LoadConfiguration loadConfiguration, ShowConfiguration showConfiguration, WeakReference weakReference, WebViewLessLoadingRequiredData webViewLessLoadingRequiredData, int i4, g gVar) {
        this(c0Var, byteString, str, byteString2, (i4 & 16) != 0 ? false : z2, (i4 & 32) != 0 ? null : str2, (i4 & 64) != 0 ? null : adPlayer, (i4 & 128) != 0 ? null : str3, unityAdsLoadOptions, z8, diagnosticAdType, (i4 & 2048) != 0 ? k.c(null) : q0Var, (i4 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 ? k.c(AdObjectState.INIT) : q0Var2, (i4 & 8192) != 0 ? null : loadConfiguration, (i4 & 16384) != 0 ? null : showConfiguration, (32768 & i4) != 0 ? null : weakReference, (i4 & 65536) != 0 ? null : webViewLessLoadingRequiredData);
    }
}
