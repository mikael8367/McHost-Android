package com.unity3d.ads.core.data.model;

import com.google.android.recaptcha.internal.a;
import kotlin.jvm.internal.m;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OMData {
    private final String partnerName;
    private final String partnerVersion;
    private final String version;

    public OMData(String version, String partnerName, String partnerVersion) {
        m.f(version, "version");
        m.f(partnerName, "partnerName");
        m.f(partnerVersion, "partnerVersion");
        this.version = version;
        this.partnerName = partnerName;
        this.partnerVersion = partnerVersion;
    }

    public static /* synthetic */ OMData copy$default(OMData oMData, String str, String str2, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = oMData.version;
        }
        if ((i4 & 2) != 0) {
            str2 = oMData.partnerName;
        }
        if ((i4 & 4) != 0) {
            str3 = oMData.partnerVersion;
        }
        return oMData.copy(str, str2, str3);
    }

    public final String component1() {
        return this.version;
    }

    public final String component2() {
        return this.partnerName;
    }

    public final String component3() {
        return this.partnerVersion;
    }

    public final OMData copy(String version, String partnerName, String partnerVersion) {
        m.f(version, "version");
        m.f(partnerName, "partnerName");
        m.f(partnerVersion, "partnerVersion");
        return new OMData(version, partnerName, partnerVersion);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OMData)) {
            return false;
        }
        OMData oMData = (OMData) obj;
        return m.a(this.version, oMData.version) && m.a(this.partnerName, oMData.partnerName) && m.a(this.partnerVersion, oMData.partnerVersion);
    }

    public final String getPartnerName() {
        return this.partnerName;
    }

    public final String getPartnerVersion() {
        return this.partnerVersion;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.partnerVersion.hashCode() + a.d(this.version.hashCode() * 31, 31, this.partnerName);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OMData(version=");
        sb2.append(this.version);
        sb2.append(", partnerName=");
        sb2.append(this.partnerName);
        sb2.append(", partnerVersion=");
        return c.m(sb2, this.partnerVersion, ')');
    }
}
