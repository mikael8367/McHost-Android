package com.unity3d.ads.core.data.model;

import com.unity3d.ads.MediationInfo;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import l.c;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadConfigurationInternal {
    private final String adMarkup;
    private final LoadAdType adType;
    private final Map<String, String> extras;
    private final String mediationAdUnitId;
    private final MediationInfo mediationInfo;
    private final String placementId;

    public LoadConfigurationInternal(String placementId, String str, String str2, MediationInfo mediationInfo, Map<String, String> extras, LoadAdType adType) {
        m.f(placementId, "placementId");
        m.f(extras, "extras");
        m.f(adType, "adType");
        this.placementId = placementId;
        this.adMarkup = str;
        this.mediationAdUnitId = str2;
        this.mediationInfo = mediationInfo;
        this.extras = extras;
        this.adType = adType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LoadConfigurationInternal copy$default(LoadConfigurationInternal loadConfigurationInternal, String str, String str2, String str3, MediationInfo mediationInfo, Map map, LoadAdType loadAdType, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = loadConfigurationInternal.placementId;
        }
        if ((i4 & 2) != 0) {
            str2 = loadConfigurationInternal.adMarkup;
        }
        if ((i4 & 4) != 0) {
            str3 = loadConfigurationInternal.mediationAdUnitId;
        }
        if ((i4 & 8) != 0) {
            mediationInfo = loadConfigurationInternal.mediationInfo;
        }
        if ((i4 & 16) != 0) {
            map = loadConfigurationInternal.extras;
        }
        if ((i4 & 32) != 0) {
            loadAdType = loadConfigurationInternal.adType;
        }
        Map map2 = map;
        LoadAdType loadAdType2 = loadAdType;
        return loadConfigurationInternal.copy(str, str2, str3, mediationInfo, map2, loadAdType2);
    }

    public final String component1() {
        return this.placementId;
    }

    public final String component2() {
        return this.adMarkup;
    }

    public final String component3() {
        return this.mediationAdUnitId;
    }

    public final MediationInfo component4() {
        return this.mediationInfo;
    }

    public final Map<String, String> component5() {
        return this.extras;
    }

    public final LoadAdType component6() {
        return this.adType;
    }

    public final LoadConfigurationInternal copy(String placementId, String str, String str2, MediationInfo mediationInfo, Map<String, String> extras, LoadAdType adType) {
        m.f(placementId, "placementId");
        m.f(extras, "extras");
        m.f(adType, "adType");
        return new LoadConfigurationInternal(placementId, str, str2, mediationInfo, extras, adType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoadConfigurationInternal)) {
            return false;
        }
        LoadConfigurationInternal loadConfigurationInternal = (LoadConfigurationInternal) obj;
        return m.a(this.placementId, loadConfigurationInternal.placementId) && m.a(this.adMarkup, loadConfigurationInternal.adMarkup) && m.a(this.mediationAdUnitId, loadConfigurationInternal.mediationAdUnitId) && m.a(this.mediationInfo, loadConfigurationInternal.mediationInfo) && m.a(this.extras, loadConfigurationInternal.extras) && this.adType == loadConfigurationInternal.adType;
    }

    public final String getAdMarkup() {
        return this.adMarkup;
    }

    public final LoadAdType getAdType() {
        return this.adType;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getMediationAdUnitId() {
        return this.mediationAdUnitId;
    }

    public final MediationInfo getMediationInfo() {
        return this.mediationInfo;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public int hashCode() {
        int iHashCode = this.placementId.hashCode() * 31;
        String str = this.adMarkup;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mediationAdUnitId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        MediationInfo mediationInfo = this.mediationInfo;
        return this.adType.hashCode() + c.c((iHashCode3 + (mediationInfo != null ? mediationInfo.hashCode() : 0)) * 31, 31, this.extras);
    }

    public String toString() {
        return "LoadConfigurationInternal(placementId=" + this.placementId + ", adMarkup=" + this.adMarkup + ", mediationAdUnitId=" + this.mediationAdUnitId + ", mediationInfo=" + this.mediationInfo + ", extras=" + this.extras + ", adType=" + this.adType + ')';
    }

    public /* synthetic */ LoadConfigurationInternal(String str, String str2, String str3, MediationInfo mediationInfo, Map map, LoadAdType loadAdType, int i4, g gVar) {
        this(str, str2, (i4 & 4) != 0 ? null : str3, (i4 & 8) != 0 ? null : mediationInfo, (i4 & 16) != 0 ? u.f35061a : map, (i4 & 32) != 0 ? LoadAdType.FULLSCREEN : loadAdType);
    }
}
