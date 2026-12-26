package qf;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f30772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Purchase f30773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30776e;

    public k3(BillingResult billingResult, Purchase purchase, boolean z2, boolean z8, boolean z10) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        this.f30772a = billingResult;
        this.f30773b = purchase;
        this.f30774c = z2;
        this.f30775d = z8;
        this.f30776e = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k3)) {
            return false;
        }
        k3 k3Var = (k3) obj;
        return kotlin.jvm.internal.m.a(this.f30772a, k3Var.f30772a) && kotlin.jvm.internal.m.a(this.f30773b, k3Var.f30773b) && this.f30774c == k3Var.f30774c && this.f30775d == k3Var.f30775d && this.f30776e == k3Var.f30776e;
    }

    public final int hashCode() {
        int iHashCode = this.f30772a.hashCode() * 31;
        Purchase purchase = this.f30773b;
        return Boolean.hashCode(this.f30776e) + s.f0.f(s.f0.f((iHashCode + (purchase == null ? 0 : purchase.hashCode())) * 31, 31, this.f30774c), 31, this.f30775d);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PremiumRestoreResult(billingResult=");
        sb2.append(this.f30772a);
        sb2.append(", purchase=");
        sb2.append(this.f30773b);
        sb2.append(", foundUnlinkedPurchase=");
        sb2.append(this.f30774c);
        sb2.append(", pending=");
        sb2.append(this.f30775d);
        sb2.append(", suspended=");
        return l.c.o(sb2, this.f30776e, ')');
    }
}
