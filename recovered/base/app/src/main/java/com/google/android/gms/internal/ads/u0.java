package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13389c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f13391e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13394h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s0 f13395i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t0 f13387a = new t0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t0 f13388b = new t0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f13390d = -9223372036854775807L;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f13392f = -1.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f13393g = -1.0f;

    public u0(s0 s0Var) {
        this.f13395i = s0Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    public final void a(long j) {
        if (j == this.f13390d) {
            return;
        }
        this.f13394h++;
        this.f13387a.c(j);
        if (this.f13387a.b()) {
            this.f13389c = false;
        } else if (this.f13390d != -9223372036854775807L) {
            if (this.f13389c) {
                t0 t0Var = this.f13388b;
                long j10 = t0Var.f13015d;
                if (j10 == 0 ? false : t0Var.f13018g[(int) ((j10 - 1) % 15)]) {
                    this.f13388b.a();
                    this.f13388b.c(this.f13390d);
                }
            } else {
                this.f13388b.a();
                this.f13388b.c(this.f13390d);
            }
            this.f13389c = true;
            this.f13388b.c(j);
        }
        if (this.f13389c && this.f13388b.b()) {
            t0 t0Var2 = this.f13387a;
            this.f13387a = this.f13388b;
            this.f13388b = t0Var2;
            this.f13389c = false;
        }
        this.f13390d = j;
        this.f13391e = this.f13387a.b() ? 0 : this.f13391e + 1;
        c();
    }

    public final long b() {
        if (!this.f13387a.b()) {
            return -9223372036854775807L;
        }
        t0 t0Var = this.f13387a;
        long j = t0Var.f13016e;
        if (j == 0) {
            return 0L;
        }
        return t0Var.f13017f / j;
    }

    public final void c() {
        float f10;
        boolean zB = this.f13387a.b();
        if (zB) {
            t0 t0Var = this.f13387a;
            long j = t0Var.f13016e;
            f10 = (float) (1.0E9d / (j != 0 ? t0Var.f13017f / j : 0L));
        } else {
            f10 = this.f13392f;
        }
        float f11 = this.f13393g;
        if (f10 == f11) {
            return;
        }
        if (f10 != -1.0f && f11 != -1.0f) {
            float f12 = 1.0f;
            if (zB && this.f13387a.f13017f >= 5000000000L) {
                f12 = 0.1f;
            }
            if (Math.abs(f10 - f11) < f12) {
                return;
            }
        } else if (f10 == -1.0f && this.f13391e < 30) {
            return;
        }
        this.f13393g = f10;
        this.f13395i.f(f10);
    }
}
