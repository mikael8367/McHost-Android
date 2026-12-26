package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v60 extends uh implements w7.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f13808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f13809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x60 f13810c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v60(x60 x60Var, String str, long j) {
        super("com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback");
        this.f13808a = str;
        this.f13809b = j;
        this.f13810c = x60Var;
    }

    @Override // w7.e
    public final void J2(Bundle bundle) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Qe)).booleanValue()) {
            this.f13810c.a(this.f13809b, bundle, this.f13808a, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            Bundle bundle = (Bundle) vh.b(parcel, Bundle.CREATOR);
            vh.f(parcel);
            J2(bundle);
            return true;
        }
        if (i4 != 2) {
            return false;
        }
        Bundle bundle2 = (Bundle) vh.b(parcel, Bundle.CREATOR);
        vh.f(parcel);
        r(bundle2);
        return true;
    }

    @Override // w7.e
    public final void r(Bundle bundle) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Qe)).booleanValue()) {
            this.f13810c.a(this.f13809b, bundle, this.f13808a, "0");
        }
    }
}
