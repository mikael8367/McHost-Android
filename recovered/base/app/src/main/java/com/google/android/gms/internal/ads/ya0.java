package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ya0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f14813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f14814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f14815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f14816e;

    public /* synthetic */ ya0(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, Object obj, int i4) {
        this.f14812a = i4;
        this.f14813b = mt1Var;
        this.f14814c = mt1Var2;
        this.f14815d = mt1Var3;
        this.f14816e = (rt1) obj;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final /* bridge */ /* synthetic */ Object zzb() {
        switch (this.f14812a) {
            case 0:
                ci ciVar = (ci) this.f14813b.zzb();
                Executor executor = (Executor) this.f14814c.zzb();
                Context context = (Context) this.f14815d.zzb();
                return new p40(executor, new j40(context, ciVar), (b9.a) this.f14816e.zzb());
            default:
                jt1 jt1VarB = mt1.b(this.f14813b);
                a41 a41Var = (a41) this.f14814c.zzb();
                return new m31(jt1VarB, a41Var, ((bz0) this.f14816e.zzb()).a0().A());
        }
    }
}
