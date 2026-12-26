package com.unity3d.ads.core.data.model;

import je.f;
import je.g;
import je.h;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class OmidOptions {
    private final f creativeType;
    private final String customReferenceData;
    private final h impressionOwner;
    private final g impressionType;
    private final boolean isolateVerificationScripts;
    private final h mediaEventsOwner;
    private final h videoEventsOwner;

    public OmidOptions() {
        this(false, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ OmidOptions copy$default(OmidOptions omidOptions, boolean z2, h hVar, h hVar2, String str, g gVar, f fVar, h hVar3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z2 = omidOptions.isolateVerificationScripts;
        }
        if ((i4 & 2) != 0) {
            hVar = omidOptions.impressionOwner;
        }
        if ((i4 & 4) != 0) {
            hVar2 = omidOptions.videoEventsOwner;
        }
        if ((i4 & 8) != 0) {
            str = omidOptions.customReferenceData;
        }
        if ((i4 & 16) != 0) {
            gVar = omidOptions.impressionType;
        }
        if ((i4 & 32) != 0) {
            fVar = omidOptions.creativeType;
        }
        if ((i4 & 64) != 0) {
            hVar3 = omidOptions.mediaEventsOwner;
        }
        f fVar2 = fVar;
        h hVar4 = hVar3;
        g gVar2 = gVar;
        h hVar5 = hVar2;
        return omidOptions.copy(z2, hVar, hVar5, str, gVar2, fVar2, hVar4);
    }

    public final boolean component1() {
        return this.isolateVerificationScripts;
    }

    public final h component2() {
        return this.impressionOwner;
    }

    public final h component3() {
        return this.videoEventsOwner;
    }

    public final String component4() {
        return this.customReferenceData;
    }

    public final g component5() {
        return this.impressionType;
    }

    public final f component6() {
        return this.creativeType;
    }

    public final h component7() {
        return this.mediaEventsOwner;
    }

    public final OmidOptions copy(boolean z2, h hVar, h hVar2, String str, g gVar, f fVar, h hVar3) {
        return new OmidOptions(z2, hVar, hVar2, str, gVar, fVar, hVar3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OmidOptions)) {
            return false;
        }
        OmidOptions omidOptions = (OmidOptions) obj;
        return this.isolateVerificationScripts == omidOptions.isolateVerificationScripts && this.impressionOwner == omidOptions.impressionOwner && this.videoEventsOwner == omidOptions.videoEventsOwner && m.a(this.customReferenceData, omidOptions.customReferenceData) && this.impressionType == omidOptions.impressionType && this.creativeType == omidOptions.creativeType && this.mediaEventsOwner == omidOptions.mediaEventsOwner;
    }

    public final f getCreativeType() {
        return this.creativeType;
    }

    public final String getCustomReferenceData() {
        return this.customReferenceData;
    }

    public final h getImpressionOwner() {
        return this.impressionOwner;
    }

    public final g getImpressionType() {
        return this.impressionType;
    }

    public final boolean getIsolateVerificationScripts() {
        return this.isolateVerificationScripts;
    }

    public final h getMediaEventsOwner() {
        return this.mediaEventsOwner;
    }

    public final h getVideoEventsOwner() {
        return this.videoEventsOwner;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isolateVerificationScripts) * 31;
        h hVar = this.impressionOwner;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        h hVar2 = this.videoEventsOwner;
        int iHashCode3 = (iHashCode2 + (hVar2 == null ? 0 : hVar2.hashCode())) * 31;
        String str = this.customReferenceData;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        g gVar = this.impressionType;
        int iHashCode5 = (iHashCode4 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        f fVar = this.creativeType;
        int iHashCode6 = (iHashCode5 + (fVar == null ? 0 : fVar.hashCode())) * 31;
        h hVar3 = this.mediaEventsOwner;
        return iHashCode6 + (hVar3 != null ? hVar3.hashCode() : 0);
    }

    public String toString() {
        return "OmidOptions(isolateVerificationScripts=" + this.isolateVerificationScripts + ", impressionOwner=" + this.impressionOwner + ", videoEventsOwner=" + this.videoEventsOwner + ", customReferenceData=" + this.customReferenceData + ", impressionType=" + this.impressionType + ", creativeType=" + this.creativeType + ", mediaEventsOwner=" + this.mediaEventsOwner + ')';
    }

    public OmidOptions(boolean z2, h hVar, h hVar2, String str, g gVar, f fVar, h hVar3) {
        this.isolateVerificationScripts = z2;
        this.impressionOwner = hVar;
        this.videoEventsOwner = hVar2;
        this.customReferenceData = str;
        this.impressionType = gVar;
        this.creativeType = fVar;
        this.mediaEventsOwner = hVar3;
    }

    public /* synthetic */ OmidOptions(boolean z2, h hVar, h hVar2, String str, g gVar, f fVar, h hVar3, int i4, kotlin.jvm.internal.g gVar2) {
        this((i4 & 1) != 0 ? false : z2, (i4 & 2) != 0 ? null : hVar, (i4 & 4) != 0 ? null : hVar2, (i4 & 8) != 0 ? null : str, (i4 & 16) != 0 ? null : gVar, (i4 & 32) != 0 ? null : fVar, (i4 & 64) != 0 ? null : hVar3);
    }
}
