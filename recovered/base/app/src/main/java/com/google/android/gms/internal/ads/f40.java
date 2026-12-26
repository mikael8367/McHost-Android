package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f40 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rt1 f7855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f7856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f7857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y50 f7858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y50 f7859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f7860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mt1 f7861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final nt1 f7862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final nt1 f7863i;
    public final rt1 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final rt1 f7864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final rt1 f7865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final rt1 f7866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final mt1 f7867n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final mt1 f7868o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final rt1 f7869p;

    public f40(e20 e20Var, mt1 mt1Var, mt1 mt1Var2, y50 y50Var, y50 y50Var2, mt1 mt1Var3, mt1 mt1Var4, nt1 nt1Var, nt1 nt1Var2, mt1 mt1Var5, mt1 mt1Var6, mt1 mt1Var7, f70 f70Var, mt1 mt1Var8, mt1 mt1Var9, st1 st1Var) {
        this.f7855a = e20Var;
        this.f7856b = mt1Var;
        this.f7857c = mt1Var2;
        this.f7858d = y50Var;
        this.f7859e = y50Var2;
        this.f7860f = mt1Var3;
        this.f7861g = mt1Var4;
        this.f7862h = nt1Var;
        this.f7863i = nt1Var2;
        this.j = mt1Var5;
        this.f7864k = mt1Var6;
        this.f7865l = mt1Var7;
        this.f7866m = f70Var;
        this.f7867n = mt1Var8;
        this.f7868o = mt1Var9;
        this.f7869p = st1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        Context contextA = ((e20) this.f7855a).a();
        jy jyVar = ky.f9963a;
        nn1.c(jyVar);
        Executor executor = (Executor) this.f7856b.zzb();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.f7857c.zzb();
        nq0 nq0VarB = this.f7858d.b();
        hq0 hq0VarA = this.f7859e.a();
        vt0 vt0Var = (vt0) this.f7860f.zzb();
        vq0 vq0Var = (vq0) this.f7861g.zzb();
        View view = (View) this.f7862h.zzb();
        u00 u00Var = (u00) this.f7863i.zzb();
        qf qfVar = (qf) this.j.zzb();
        nm nmVar = (nm) this.f7864k.zzb();
        return new e40(contextA, jyVar, executor, scheduledExecutorService, nq0VarB, hq0VarA, vt0Var, vq0Var, view, u00Var, qfVar, nmVar, ((f70) this.f7866m).f7906a.f7176e, (j80) this.f7867n.zzb(), (u60) this.f7868o.zzb(), ((st1) this.f7869p).zzb());
    }
}
