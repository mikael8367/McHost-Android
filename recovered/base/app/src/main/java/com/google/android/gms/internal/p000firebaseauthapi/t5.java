package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t5 extends l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e3 f16830b;

    public t5(int i4, e3 e3Var) {
        this.f16829a = i4;
        this.f16830b = e3Var;
    }

    public static f b() {
        f fVar = new f(3, false);
        fVar.f16406b = null;
        fVar.f16407c = e3.f16371r0;
        return fVar;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l3
    public final boolean a() {
        return this.f16830b != e3.f16371r0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t5)) {
            return false;
        }
        t5 t5Var = (t5) obj;
        return t5Var.f16829a == this.f16829a && t5Var.f16830b == this.f16830b;
    }

    public final int hashCode() {
        return Objects.hash(t5.class, Integer.valueOf(this.f16829a), this.f16830b);
    }

    public final String toString() {
        return hc.t(this.f16829a, "AesSiv Parameters (variant: ", String.valueOf(this.f16830b), ", ", "-byte key)");
    }
}
