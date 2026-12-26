package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zp extends uh implements w7.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f15733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bq f15734b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp(bq bqVar, String str) {
        super("com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback");
        this.f15733a = str;
        Objects.requireNonNull(bqVar);
        this.f15734b = bqVar;
    }

    @Override // w7.g
    public final void C(Bundle bundle) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Qe)).booleanValue()) {
            this.f15734b.d("hsdp_on_dismissed", bundle, this.f15733a);
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            Bundle bundle = (Bundle) vh.b(parcel, Bundle.CREATOR);
            vh.f(parcel);
            t(bundle);
        } else if (i4 == 2) {
            Bundle bundle2 = (Bundle) vh.b(parcel, Bundle.CREATOR);
            vh.f(parcel);
            C(bundle2);
        } else {
            if (i4 != 3) {
                return false;
            }
            Bundle bundle3 = (Bundle) vh.b(parcel, Bundle.CREATOR);
            vh.f(parcel);
            r(bundle3);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // w7.g
    public final void r(Bundle bundle) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Qe)).booleanValue()) {
            this.f15734b.d("hsdp_on_error", bundle, this.f15733a);
        }
    }

    @Override // w7.g
    public final void t(Bundle bundle) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Qe)).booleanValue()) {
            this.f15734b.d("hsdp_on_shown", bundle, this.f15733a);
        }
    }
}
