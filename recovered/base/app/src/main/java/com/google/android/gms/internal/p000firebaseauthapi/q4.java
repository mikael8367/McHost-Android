package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;
import l.c;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q4 extends v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e3 f16747b;

    public q4(String str, e3 e3Var) {
        this.f16746a = str;
        this.f16747b = e3Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16747b != e3.f16353b0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q4)) {
            return false;
        }
        q4 q4Var = (q4) obj;
        return q4Var.f16746a.equals(this.f16746a) && q4Var.f16747b.equals(this.f16747b);
    }

    public final int hashCode() {
        return Objects.hash(q4.class, this.f16746a, this.f16747b);
    }

    public final String toString() {
        return c.j("LegacyKmsAead Parameters (keyUri: ", this.f16746a, ", variant: ", String.valueOf(this.f16747b), ")");
    }
}
