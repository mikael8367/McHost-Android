package com.google.android.gms.internal.measurement;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lb implements ka.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ka.j f17416b;

    public /* synthetic */ lb(ka.j jVar, int i4) {
        this.f17415a = i4;
        this.f17416b = jVar;
    }

    @Override // ka.j
    public final Object get() {
        int i4 = this.f17415a;
        ka.j jVar = this.f17416b;
        switch (i4) {
            case 0:
                Object obj = ib.j;
                return (yd) ((ka.f) jVar.get()).c();
            default:
                pa.s0 s0Var = (pa.s0) jVar.get();
                s0Var.getClass();
                p7 p7Var = p7.f17544c;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                pa.z0 z0Var = new pa.z0(p7Var);
                return new pa.t0(z0Var, ((pa.v0) s0Var).f29886b.schedule(z0Var, 10000L, timeUnit));
        }
    }
}
