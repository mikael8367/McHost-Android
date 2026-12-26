package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vz1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f14021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14022e;

    public vz1(Object obj, int i4, int i10, long j, int i11) {
        this.f14018a = obj;
        this.f14019b = i4;
        this.f14020c = i10;
        this.f14021d = j;
        this.f14022e = i11;
    }

    public final vz1 a(Object obj) {
        return this.f14018a.equals(obj) ? this : new vz1(obj, this.f14019b, this.f14020c, this.f14021d, this.f14022e);
    }

    public final boolean b() {
        return this.f14019b != -1;
    }

    public final boolean c(vz1 vz1Var) {
        if (vz1Var == null) {
            return false;
        }
        if (this == vz1Var) {
            return true;
        }
        return this.f14018a.equals(vz1Var.f14018a) && this.f14019b == vz1Var.f14019b && this.f14020c == vz1Var.f14020c && this.f14021d == vz1Var.f14021d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vz1)) {
            return false;
        }
        vz1 vz1Var = (vz1) obj;
        return c(vz1Var) && this.f14022e == vz1Var.f14022e;
    }

    public final int hashCode() {
        return ((((((((this.f14018a.hashCode() + 527) * 31) + this.f14019b) * 31) + this.f14020c) * 31) + ((int) this.f14021d)) * 31) + this.f14022e;
    }

    public vz1(Object obj, long j) {
        this(obj, -1, -1, j, -1);
    }

    public vz1(Object obj, int i4, long j) {
        this(obj, -1, -1, j, i4);
    }
}
