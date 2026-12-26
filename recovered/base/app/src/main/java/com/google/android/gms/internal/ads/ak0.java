package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ak0 extends uh implements mt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yi0 f6248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pj0 f6249b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak0(pj0 pj0Var, yi0 yi0Var) {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.INativeCallback");
        this.f6249b = pj0Var;
        this.f6248a = yi0Var;
    }

    @Override // com.google.android.gms.internal.ads.mt
    public final void b(v7.z1 z1Var) {
        ((sj0) this.f6248a.f14878c).r2(z1Var);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        us tsVar;
        if (i4 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                tsVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
                tsVar = iInterfaceQueryLocalInterface instanceof us ? (us) iInterfaceQueryLocalInterface : new ts(strongBinder);
            }
            vh.f(parcel);
            l3(tsVar);
        } else if (i4 == 2) {
            String string = parcel.readString();
            vh.f(parcel);
            ((sj0) this.f6248a.f14878c).c4(0, string);
        } else {
            if (i4 != 3) {
                return false;
            }
            v7.z1 z1Var = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
            vh.f(parcel);
            b(z1Var);
        }
        parcel2.writeNoException();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.mt
    public final void l3(us usVar) {
        this.f6249b.f11669d = usVar;
        ((sj0) this.f6248a.f14878c).zzj();
    }
}
