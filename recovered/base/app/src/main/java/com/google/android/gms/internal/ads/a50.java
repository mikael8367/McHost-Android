package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a50 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hx f6142b;

    public /* synthetic */ a50(hx hxVar, int i4) {
        this.f6141a = i4;
        this.f6142b = hxVar;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f6141a) {
            case 0:
                View view = (View) this.f6142b.f8822c;
                nn1.c(view);
                return view;
            case 1:
                iq0 iq0Var = (iq0) this.f6142b.f8823d;
                nn1.c(iq0Var);
                return iq0Var;
            case 2:
                return (p50) this.f6142b.f8821b;
            default:
                return (u00) this.f6142b.f8824e;
        }
    }
}
