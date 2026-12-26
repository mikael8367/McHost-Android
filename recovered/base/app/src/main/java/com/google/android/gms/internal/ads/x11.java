package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x11 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14385a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f14386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f14387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ot1 f14388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mt1 f14389e;

    public x11(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2, ot1 ot1Var2) {
        this.f14386b = ot1Var;
        this.f14387c = mt1Var;
        this.f14389e = mt1Var2;
        this.f14388d = ot1Var2;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f14385a) {
            case 0:
                return new w11((Context) this.f14386b.f11405a, (a41) this.f14387c.zzb(), (u01) this.f14389e.zzb(), (bz0) this.f14388d.f11405a);
            default:
                return new r31((Context) this.f14386b.f11405a, (a41) this.f14387c.zzb(), (bz0) this.f14388d.f11405a, (ra1) this.f14389e.zzb());
        }
    }

    public x11(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2, mt1 mt1Var2) {
        this.f14386b = ot1Var;
        this.f14387c = mt1Var;
        this.f14388d = ot1Var2;
        this.f14389e = mt1Var2;
    }
}
