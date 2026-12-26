package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a60 f7453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f7455g;

    public /* synthetic */ dx1(a3 a3Var) {
        this.f7449a = a3Var.f6110a;
        this.f7450b = a3Var.f6111b;
        this.f7451c = a3Var.f6112c;
        this.f7452d = a3Var.f6113d;
        this.f7453e = (a60) a3Var.f6116g;
        this.f7454f = a3Var.f6114e;
        this.f7455g = a3Var.f6115f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dx1.class == obj.getClass()) {
            dx1 dx1Var = (dx1) obj;
            if (this.f7449a == dx1Var.f7449a && this.f7450b == dx1Var.f7450b && this.f7451c == dx1Var.f7451c && this.f7452d == dx1Var.f7452d && this.f7454f == dx1Var.f7454f && this.f7455g == dx1Var.f7455g && this.f7453e.equals(dx1Var.f7453e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer numValueOf = Integer.valueOf(this.f7449a);
        Integer numValueOf2 = Integer.valueOf(this.f7450b);
        Integer numValueOf3 = Integer.valueOf(this.f7451c);
        Boolean bool = Boolean.FALSE;
        return Objects.hash(numValueOf, numValueOf2, numValueOf3, bool, bool, Integer.valueOf(this.f7452d), this.f7453e, Integer.valueOf(this.f7454f), Integer.valueOf(this.f7455g), bool, bool);
    }
}
