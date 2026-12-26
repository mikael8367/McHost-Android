package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wj0 extends uh implements kt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yi0 f14220a;

    public wj0(jj0 jj0Var, yi0 yi0Var) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
        this.f14220a = yi0Var;
    }

    @Override // com.google.android.gms.internal.ads.kt
    public final void b(v7.z1 z1Var) {
        ((sj0) this.f14220a.f14878c).r2(z1Var);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 2) {
            zze();
        } else if (i4 == 3) {
            String string = parcel.readString();
            vh.f(parcel);
            ((sj0) this.f14220a.f14878c).c4(0, string);
        } else {
            if (i4 != 4) {
                return false;
            }
            v7.z1 z1Var = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
            vh.f(parcel);
            b(z1Var);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.kt
    public final void zze() {
        ((sj0) this.f14220a.f14878c).zzj();
    }
}
