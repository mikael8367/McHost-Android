package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ej0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f7656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f7657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g70 f7658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f7659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ot1 f7660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final mt1 f7661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final rt1 f7662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mt1 f7663i;
    public final rt1 j;

    public /* synthetic */ ej0(mt1 mt1Var, rt1 rt1Var, g70 g70Var, rt1 rt1Var2, ot1 ot1Var, mt1 mt1Var2, rt1 rt1Var3, mt1 mt1Var3, rt1 rt1Var4, int i4) {
        this.f7655a = i4;
        this.f7656b = mt1Var;
        this.f7657c = rt1Var;
        this.f7658d = g70Var;
        this.f7659e = rt1Var2;
        this.f7660f = ot1Var;
        this.f7661g = mt1Var2;
        this.f7662h = rt1Var3;
        this.f7663i = mt1Var3;
        this.j = rt1Var4;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f7655a) {
            case 0:
                t20 t20Var = (t20) this.f7660f.f11405a;
                return new dj0(t20Var, (Executor) this.f7657c.zzb(), (yd0) this.f7661g.zzb(), this.f7658d.a(), ((k20) this.f7659e).a(), new vp(), (oi0) this.f7662h.zzb(), (qe0) this.f7663i.zzb(), (se0) this.j.zzb());
            case 1:
                return new vj0((Context) this.f7656b.zzb(), ((k20) this.f7657c).a(), this.f7658d.a(), (Executor) this.f7659e.zzb(), (y20) this.f7660f.f11405a, (yd0) this.f7661g.zzb(), new vp(), (oi0) this.f7662h.zzb(), (qe0) this.f7663i.zzb(), (se0) this.j.zzb());
            default:
                return new vj0((Context) this.f7656b.zzb(), ((k20) this.f7657c).a(), this.f7658d.a(), (Executor) this.f7659e.zzb(), (b30) this.f7660f.f11405a, (yd0) this.f7661g.zzb(), new vp(), (oi0) this.f7662h.zzb(), (qe0) this.f7663i.zzb(), (se0) this.j.zzb());
        }
    }

    public ej0(ot1 ot1Var, mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, g70 g70Var, k20 k20Var, mt1 mt1Var4, mt1 mt1Var5, mt1 mt1Var6) {
        this.f7655a = 0;
        this.f7660f = ot1Var;
        this.f7656b = mt1Var;
        this.f7657c = mt1Var2;
        this.f7661g = mt1Var3;
        this.f7658d = g70Var;
        this.f7659e = k20Var;
        this.f7662h = mt1Var4;
        this.f7663i = mt1Var5;
        this.j = mt1Var6;
    }
}
