package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class il1 extends rg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mc1 f9079a;

    public il1(mc1 mc1Var) {
        this.f9079a = mc1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f9079a != mc1.P;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof il1) && ((il1) obj).f9079a == this.f9079a;
    }

    public final int hashCode() {
        return Objects.hash(il1.class, this.f9079a);
    }

    public final String toString() {
        String str = this.f9079a.f10574b;
        return a4.a.j(new StringBuilder(str.length() + 30), "Ed25519 Parameters (variant: ", str, ")");
    }
}
