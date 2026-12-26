package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fw1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oh f8106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vz1 f8108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f8109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final oh f8110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8111g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vz1 f8112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f8113i;
    public final long j;

    public fw1(long j, oh ohVar, int i4, vz1 vz1Var, long j10, oh ohVar2, int i10, vz1 vz1Var2, long j11, long j12) {
        this.f8105a = j;
        this.f8106b = ohVar;
        this.f8107c = i4;
        this.f8108d = vz1Var;
        this.f8109e = j10;
        this.f8110f = ohVar2;
        this.f8111g = i10;
        this.f8112h = vz1Var2;
        this.f8113i = j11;
        this.j = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fw1.class == obj.getClass()) {
            fw1 fw1Var = (fw1) obj;
            if (this.f8105a == fw1Var.f8105a && this.f8107c == fw1Var.f8107c && this.f8109e == fw1Var.f8109e && this.f8111g == fw1Var.f8111g && this.f8113i == fw1Var.f8113i && this.j == fw1Var.j && Objects.equals(this.f8106b, fw1Var.f8106b) && Objects.equals(this.f8108d, fw1Var.f8108d) && Objects.equals(this.f8110f, fw1Var.f8110f) && Objects.equals(this.f8112h, fw1Var.f8112h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f8105a), this.f8106b, Integer.valueOf(this.f8107c), this.f8108d, Long.valueOf(this.f8109e), this.f8110f, Integer.valueOf(this.f8111g), this.f8112h, Long.valueOf(this.f8113i), Long.valueOf(this.j));
    }
}
