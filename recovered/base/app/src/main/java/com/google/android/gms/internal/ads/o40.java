package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o40 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11173a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f11174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f11175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f11176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mt1 f11177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f11178f;

    public o40(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, mt1 mt1Var5) {
        this.f11175c = mt1Var;
        this.f11176d = mt1Var2;
        this.f11174b = mt1Var3;
        this.f11177e = mt1Var4;
        this.f11178f = mt1Var5;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final /* bridge */ /* synthetic */ Object zzb() {
        switch (this.f11173a) {
            case 0:
                return new n40((es) this.f11175c.zzb(), (j40) this.f11176d.zzb(), (Executor) this.f11174b.zzb(), (i40) this.f11177e.zzb(), (b9.a) this.f11178f.zzb());
            case 1:
                return new jx0((Context) this.f11174b.zzb(), (kx0) this.f11175c.zzb(), (kw0) this.f11176d.zzb(), (iw0) this.f11177e.zzb(), ((bz0) this.f11178f.zzb()).j0());
            default:
                return new i31((vz0) this.f11175c.zzb(), (vz0) this.f11176d.zzb(), mt1.b(this.f11177e), (ExecutorService) this.f11174b.zzb(), (a41) this.f11178f.zzb());
        }
    }

    public o40(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, ot1 ot1Var, mt1 mt1Var4) {
        this.f11175c = mt1Var;
        this.f11176d = mt1Var2;
        this.f11177e = mt1Var3;
        this.f11174b = ot1Var;
        this.f11178f = mt1Var4;
    }

    public o40(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2, ot1 ot1Var2, mt1 mt1Var3) {
        this.f11174b = ot1Var;
        this.f11175c = mt1Var;
        this.f11176d = mt1Var2;
        this.f11177e = mt1Var3;
        this.f11178f = ot1Var2;
    }
}
