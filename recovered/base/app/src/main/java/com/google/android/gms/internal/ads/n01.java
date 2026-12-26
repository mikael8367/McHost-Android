package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n01 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ot1 f10731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f10732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f10733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ot1 f10734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final mt1 f10735f;

    public /* synthetic */ n01(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2, ot1 ot1Var2, mt1 mt1Var3, int i4) {
        this.f10730a = i4;
        this.f10731b = ot1Var;
        this.f10732c = mt1Var;
        this.f10733d = mt1Var2;
        this.f10734e = ot1Var2;
        this.f10735f = mt1Var3;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f10730a) {
            case 0:
                return new m01((bz0) this.f10731b.f11405a, (l01) this.f10732c.zzb(), (j01) this.f10733d.zzb(), (ExecutorService) this.f10734e.f11405a, (a41) this.f10735f.zzb());
            default:
                return new t31((Context) this.f10731b.f11405a, (a41) this.f10732c.zzb(), (ra1) this.f10733d.zzb(), (bz0) this.f10734e.f11405a, (oz0) this.f10735f.zzb());
        }
    }
}
