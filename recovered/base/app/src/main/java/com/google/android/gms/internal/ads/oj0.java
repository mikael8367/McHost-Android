package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oj0 extends uh implements ht {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yi0 f11338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pj0 f11339b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oj0(pj0 pj0Var, yi0 yi0Var) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
        this.f11339b = pj0Var;
        this.f11338a = yi0Var;
    }

    @Override // com.google.android.gms.internal.ads.ht
    public final void K(e9.a aVar) {
        this.f11339b.f11669d = (View) e9.b.G1(aVar);
        ((sj0) this.f11338a.f14878c).zzj();
    }

    @Override // com.google.android.gms.internal.ads.ht
    public final void b(v7.z1 z1Var) {
        ((sj0) this.f11338a.f14878c).r2(z1Var);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        qs qsVar;
        if (i4 == 1) {
            e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
            vh.f(parcel);
            K(aVarZ1);
        } else if (i4 == 2) {
            String string = parcel.readString();
            vh.f(parcel);
            ((sj0) this.f11338a.f14878c).c4(0, string);
        } else if (i4 == 3) {
            v7.z1 z1Var = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
            vh.f(parcel);
            b(z1Var);
        } else {
            if (i4 != 4) {
                return false;
            }
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                qsVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
                qsVar = iInterfaceQueryLocalInterface instanceof qs ? (qs) iInterfaceQueryLocalInterface : new qs(strongBinder);
            }
            vh.f(parcel);
            this.f11339b.f11670e = qsVar;
            ((sj0) this.f11338a.f14878c).zzj();
        }
        parcel2.writeNoException();
        return true;
    }
}
