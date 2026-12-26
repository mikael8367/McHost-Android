package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v40 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mt1 f13791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f13792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f13793c;

    public v40(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3) {
        this.f13791a = mt1Var;
        this.f13792b = mt1Var2;
        this.f13793c = mt1Var3;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final o80 zzb() {
        return new o80((ScheduledExecutorService) this.f13791a.zzb(), (b9.a) this.f13792b.zzb(), (se0) this.f13793c.zzb());
    }
}
