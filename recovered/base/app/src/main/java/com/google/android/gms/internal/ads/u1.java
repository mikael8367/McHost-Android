package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13404a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f13405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13407d;

    public /* synthetic */ u1(zu zuVar, Object obj, long j) {
        this.f13406c = zuVar;
        this.f13407d = obj;
        this.f13405b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i4 = this.f13404a;
        long j = this.f13405b;
        Object obj = this.f13406c;
        Object obj2 = this.f13407d;
        switch (i4) {
            case 0:
                String str = zr0.f15760a;
                wu1 wu1Var = ((pu1) ((zu) obj).f15779b).f11749a;
                jw1 jw1Var = wu1Var.M;
                fw1 fw1VarL = jw1Var.l();
                jw1Var.h(fw1VarL, 26, new ps0(fw1VarL, obj2, j));
                if (wu1Var.g0 == obj2) {
                    zg0 zg0Var = wu1Var.I;
                    zg0Var.c(26, en1.f7681c);
                    zg0Var.d();
                }
                break;
            case 1:
                hb hbVar = (hb) obj2;
                hbVar.f8600a.a(j, (String) obj);
                hbVar.f8600a.b(hbVar.toString());
                break;
            case 2:
                du0 du0Var = (du0) obj2;
                if (du0Var.f7396q != null) {
                    v7.w1 w1Var = (v7.w1) obj;
                    String str2 = w1Var instanceof h70 ? ((h70) w1Var).f8584d : null;
                    du0Var.f7396q.t("paa", "pano_ts", this.f13405b, du0Var.s(), du0Var.t(), str2, du0Var.f7398s, du0Var.g());
                }
                break;
            case 3:
                ((com.google.android.gms.internal.measurement.rd) obj).run();
                TimeUnit timeUnit = TimeUnit.MINUTES;
                pa.v0 v0Var = (pa.v0) ((pa.s0) obj2);
                v0Var.getClass();
                pa.z0 z0Var = new pa.z0(Executors.callable(this, null));
                pa.t0 t0Var = new pa.t0(z0Var, v0Var.f29886b.schedule(z0Var, j, timeUnit));
                t0Var.a(new com.google.android.gms.internal.measurement.rd(t0Var, 1), pa.d0.f29830a);
                break;
            default:
                x9.u2 u2Var = (x9.u2) obj2;
                u2Var.H((x9.r2) obj, false, j);
                u2Var.f35771e = null;
                x9.c3 c3VarO = ((x9.j1) u2Var.f20791a).o();
                c3VarO.x();
                c3VarO.y();
                c3VarO.N(new u8.j(c3VarO, (x9.r2) null));
                break;
        }
    }

    public u1(hb hbVar, String str, long j) {
        this.f13406c = str;
        this.f13405b = j;
        this.f13407d = hbVar;
    }

    public u1(du0 du0Var, long j, v7.w1 w1Var) {
        this.f13405b = j;
        this.f13406c = w1Var;
        Objects.requireNonNull(du0Var);
        this.f13407d = du0Var;
    }

    public u1(com.google.android.gms.internal.measurement.wd wdVar, com.google.android.gms.internal.measurement.rd rdVar, pa.s0 s0Var, long j) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f13406c = rdVar;
        this.f13407d = s0Var;
        this.f13405b = j;
    }

    public u1(x9.u2 u2Var, x9.r2 r2Var, long j) {
        this.f13406c = r2Var;
        this.f13405b = j;
        Objects.requireNonNull(u2Var);
        this.f13407d = u2Var;
    }
}
