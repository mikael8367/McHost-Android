package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gf1 extends ub1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ju0 f8268a;

    public gf1(ju0 ju0Var) {
        this.f8268a = ju0Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return !((wb1) this.f8268a.f9496d).equals(wb1.f14156f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gf1)) {
            return false;
        }
        ju0 ju0Var = ((gf1) obj).f8268a;
        ju0 ju0Var2 = this.f8268a;
        return ((wb1) ju0Var2.f9496d).equals((wb1) ju0Var.f9496d) && ((String) ju0Var2.f9494b).equals((String) ju0Var.f9494b) && ((qo1) ju0Var2.f9495c).equals((qo1) ju0Var.f9495c);
    }

    public final int hashCode() {
        ju0 ju0Var = this.f8268a;
        return Objects.hash((String) ju0Var.f9494b, (qo1) ju0Var.f9495c, (wb1) ju0Var.f9496d);
    }

    public final String toString() {
        ju0 ju0Var = this.f8268a;
        return "(typeUrl=" + ((String) ju0Var.f9494b) + ", outputPrefixType=" + ((wb1) ju0Var.f9496d) + ")";
    }
}
