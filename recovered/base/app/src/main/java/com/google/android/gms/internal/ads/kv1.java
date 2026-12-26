package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vz1 f9928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9935h;

    public kv1(vz1 vz1Var, long j, long j10, long j11, long j12, boolean z2, boolean z8, boolean z10) {
        iz.l(!z10 || z2);
        iz.l(!z8 || z2);
        this.f9928a = vz1Var;
        this.f9929b = j;
        this.f9930c = j10;
        this.f9931d = j11;
        this.f9932e = j12;
        this.f9933f = z2;
        this.f9934g = z8;
        this.f9935h = z10;
    }

    public final kv1 a(long j, long j10) {
        return (j == this.f9929b && j10 == this.f9930c) ? this : new kv1(this.f9928a, j, j10, this.f9931d, this.f9932e, this.f9933f, this.f9934g, this.f9935h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kv1.class == obj.getClass()) {
            kv1 kv1Var = (kv1) obj;
            if (this.f9929b == kv1Var.f9929b && this.f9931d == kv1Var.f9931d && this.f9932e == kv1Var.f9932e && this.f9933f == kv1Var.f9933f && this.f9934g == kv1Var.f9934g && this.f9935h == kv1Var.f9935h && Objects.equals(this.f9928a, kv1Var.f9928a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((this.f9928a.hashCode() + 527) * 31) + ((int) this.f9929b)) * 31) + ((int) this.f9931d)) * 31) + ((int) this.f9932e)) * 961) + (this.f9933f ? 1 : 0)) * 31) + (this.f9934g ? 1 : 0)) * 31) + (this.f9935h ? 1 : 0);
    }
}
