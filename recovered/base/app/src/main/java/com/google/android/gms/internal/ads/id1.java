package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class id1 extends gc1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final mc1 f9020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wb1 f9022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gc1 f9023d;

    public id1(mc1 mc1Var, String str, wb1 wb1Var, gc1 gc1Var) {
        this.f9020a = mc1Var;
        this.f9021b = str;
        this.f9022c = wb1Var;
        this.f9023d = gc1Var;
    }

    @Override // com.google.android.gms.internal.ads.ub1
    public final boolean a() {
        return this.f9020a != mc1.H;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof id1)) {
            return false;
        }
        id1 id1Var = (id1) obj;
        return id1Var.f9022c.equals(this.f9022c) && id1Var.f9023d.equals(this.f9023d) && id1Var.f9021b.equals(this.f9021b) && id1Var.f9020a.equals(this.f9020a);
    }

    public final int hashCode() {
        return Objects.hash(id1.class, this.f9021b, this.f9022c, this.f9023d, this.f9020a);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9022c);
        String strValueOf2 = String.valueOf(this.f9023d);
        String strValueOf3 = String.valueOf(this.f9020a);
        String str = this.f9021b;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        StringBuilder sb2 = new StringBuilder(length + 64 + length2 + 27 + strValueOf2.length() + 11 + strValueOf3.length() + 1);
        a4.a.u(sb2, "LegacyKmsEnvelopeAead Parameters (kekUri: ", str, ", dekParsingStrategy: ", strValueOf);
        a4.a.u(sb2, ", dekParametersForNewKeys: ", strValueOf2, ", variant: ", strValueOf3);
        sb2.append(")");
        return sb2.toString();
    }
}
