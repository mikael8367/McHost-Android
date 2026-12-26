package com.google.android.gms.internal.ads;

import android.content.Context;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pz0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f11798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f11799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f11800d;

    public /* synthetic */ pz0(mt1 mt1Var, mt1 mt1Var2, Object obj, int i4) {
        this.f11797a = i4;
        this.f11798b = mt1Var;
        this.f11799c = mt1Var2;
        this.f11800d = (rt1) obj;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f11797a) {
            case 0:
                oz0 oz0Var = ((bz0) ((ot1) this.f11800d).f11405a).k0() ? (oz0) mt1.b(this.f11798b).zzb() : (oz0) mt1.b((mt1) this.f11799c).zzb();
                nn1.c(oz0Var);
                return oz0Var;
            case 1:
                return new m21((File) this.f11798b.zzb(), (iw0) ((mt1) this.f11799c).zzb(), (a41) this.f11800d.zzb());
            default:
                Context context = (Context) ((ot1) this.f11800d).f11405a;
                return new y31(context, (ExecutorService) ((ot1) this.f11799c).f11405a, y31.f14751g);
        }
    }

    public pz0(ot1 ot1Var, mt1 mt1Var, ot1 ot1Var2) {
        this.f11797a = 2;
        this.f11800d = ot1Var;
        this.f11798b = mt1Var;
        this.f11799c = ot1Var2;
    }
}
