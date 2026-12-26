package com.google.android.gms.internal.p000firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c8 extends l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v6 f16285a;

    public c8(v6 v6Var) {
        this.f16285a = v6Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return !((m3) this.f16285a.f16905d).equals(m3.f16644e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c8)) {
            return false;
        }
        v6 v6Var = ((c8) obj).f16285a;
        v6 v6Var2 = this.f16285a;
        return ((m3) v6Var2.f16905d).equals((m3) v6Var.f16905d) && ((String) v6Var2.f16904c).equals((String) v6Var.f16904c) && ((f1) v6Var2.f16903b).equals((f1) v6Var.f16903b);
    }

    public final int hashCode() {
        v6 v6Var = this.f16285a;
        return Objects.hash((String) v6Var.f16904c, (f1) v6Var.f16903b, (m3) v6Var.f16905d);
    }

    public final String toString() {
        v6 v6Var = this.f16285a;
        return "(typeUrl=" + ((String) v6Var.f16904c) + ", outputPrefixType=" + ((m3) v6Var.f16905d) + ")";
    }
}
