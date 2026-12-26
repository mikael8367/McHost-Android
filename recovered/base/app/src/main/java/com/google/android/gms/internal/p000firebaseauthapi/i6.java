package com.google.android.gms.internal.p000firebaseauthapi;

import a4.a;
import java.util.Objects;
import s.f0;
import we.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i6 extends q6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h6 f16507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g6 f16508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f6 f16509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e3 f16510d;

    public i6(h6 h6Var, g6 g6Var, f6 f6Var, e3 e3Var) {
        this.f16507a = h6Var;
        this.f16508b = g6Var;
        this.f16509c = f6Var;
        this.f16510d = e3Var;
    }

    public static m b() {
        m mVar = new m();
        mVar.f35031a = null;
        mVar.f35032b = null;
        mVar.f35033c = null;
        mVar.f35034d = e3.f16377x0;
        return mVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16510d != e3.f16377x0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i6)) {
            return false;
        }
        i6 i6Var = (i6) obj;
        return this.f16507a == i6Var.f16507a && this.f16508b == i6Var.f16508b && this.f16509c == i6Var.f16509c && this.f16510d == i6Var.f16510d;
    }

    public final int hashCode() {
        return Objects.hash(i6.class, this.f16507a, this.f16508b, this.f16509c, this.f16510d);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f16510d);
        String strValueOf2 = String.valueOf(this.f16507a);
        return f0.q(a.l("HPKE Parameters (Variant: ", strValueOf, ", KemId: ", strValueOf2, ", KdfId: "), String.valueOf(this.f16508b), ", AeadId: ", String.valueOf(this.f16509c), ")");
    }
}
