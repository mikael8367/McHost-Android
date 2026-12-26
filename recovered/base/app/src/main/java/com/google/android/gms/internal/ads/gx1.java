package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gx1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jy1 f8441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s81 f8442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oh f8443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final vz1 f8444d;

    public /* synthetic */ gx1(qc1 qc1Var) {
        this.f8441a = (jy1) qc1Var.f11989b;
        this.f8442b = (s81) qc1Var.f11990c;
        this.f8443c = (oh) qc1Var.f11991d;
        this.f8444d = (vz1) qc1Var.f11992e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gx1)) {
            return false;
        }
        gx1 gx1Var = (gx1) obj;
        return this.f8441a.equals(gx1Var.f8441a) && Objects.equals(this.f8442b, gx1Var.f8442b) && this.f8443c.equals(gx1Var.f8443c) && Objects.equals(this.f8444d, gx1Var.f8444d);
    }

    public final int hashCode() {
        int iHashCode = this.f8441a.hashCode() * 961;
        s81 s81Var = this.f8442b;
        int iHashCode2 = this.f8443c.hashCode() + ((iHashCode + (s81Var == null ? 0 : s81Var.hashCode())) * 31);
        vz1 vz1Var = this.f8444d;
        return (iHashCode2 * 31) + (vz1Var != null ? vz1Var.hashCode() : 0);
    }
}
