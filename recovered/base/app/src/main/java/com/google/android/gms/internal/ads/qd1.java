package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qd1 extends gc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vb1 f12030a;

    public qd1(vb1 vb1Var) {
        this.f12030a = vb1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f12030a != vb1.f13856o;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qd1) && ((qd1) obj).f12030a == this.f12030a;
    }

    public final int hashCode() {
        return Objects.hash(qd1.class, this.f12030a);
    }

    public final String toString() {
        String str = this.f12030a.f13864b;
        return a4.a.j(new StringBuilder(str.length() + 40), "XChaCha20Poly1305 Parameters (variant: ", str, ")");
    }
}
