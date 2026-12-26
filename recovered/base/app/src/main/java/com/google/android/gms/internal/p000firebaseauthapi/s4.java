package com.google.android.gms.internal.p000firebaseauthapi;

import a4.a;
import java.util.Objects;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s4 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e3 f16803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e3 f16805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v3 f16806d;

    public s4(e3 e3Var, String str, e3 e3Var2, v3 v3Var) {
        this.f16803a = e3Var;
        this.f16804b = str;
        this.f16805c = e3Var2;
        this.f16806d = v3Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16803a != e3.f16363j0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s4)) {
            return false;
        }
        s4 s4Var = (s4) obj;
        return s4Var.f16805c.equals(this.f16805c) && s4Var.f16806d.equals(this.f16806d) && s4Var.f16804b.equals(this.f16804b) && s4Var.f16803a.equals(this.f16803a);
    }

    public final int hashCode() {
        return Objects.hash(s4.class, this.f16804b, this.f16805c, this.f16806d, this.f16803a);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f16805c);
        return f0.q(a.l("LegacyKmsEnvelopeAead Parameters (kekUri: ", this.f16804b, ", dekParsingStrategy: ", strValueOf, ", dekParametersForNewKeys: "), String.valueOf(this.f16806d), ", variant: ", String.valueOf(this.f16803a), ")");
    }
}
