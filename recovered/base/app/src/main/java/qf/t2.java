package qf;

import com.android.billingclient.api.Purchase;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t2 implements u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Purchase f31019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f31020b;

    public t2(Purchase purchase, boolean z2) {
        this.f31019a = purchase;
        this.f31020b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t2)) {
            return false;
        }
        t2 t2Var = (t2) obj;
        return kotlin.jvm.internal.m.a(this.f31019a, t2Var.f31019a) && this.f31020b == t2Var.f31020b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f31020b) + (this.f31019a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Purchased(purchase=");
        sb2.append(this.f31019a);
        sb2.append(", planChange=");
        return l.c.o(sb2, this.f31020b, ')');
    }
}
