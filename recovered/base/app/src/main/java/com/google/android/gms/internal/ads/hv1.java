package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hv1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8810c;

    public /* synthetic */ hv1(gv1 gv1Var) {
        this.f8808a = gv1Var.f8432a;
        this.f8809b = gv1Var.f8433b;
        this.f8810c = gv1Var.f8434c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv1)) {
            return false;
        }
        hv1 hv1Var = (hv1) obj;
        return this.f8808a == hv1Var.f8808a && this.f8809b == hv1Var.f8809b && this.f8810c == hv1Var.f8810c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f8808a), Float.valueOf(this.f8809b), Long.valueOf(this.f8810c));
    }
}
