package qf;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f30611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ProductDetails f30612b;

    public e3(BillingResult billingResult, ProductDetails productDetails) {
        this.f30611a = billingResult;
        this.f30612b = productDetails;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3)) {
            return false;
        }
        e3 e3Var = (e3) obj;
        return kotlin.jvm.internal.m.a(this.f30611a, e3Var.f30611a) && kotlin.jvm.internal.m.a(this.f30612b, e3Var.f30612b);
    }

    public final int hashCode() {
        int iHashCode = this.f30611a.hashCode() * 31;
        ProductDetails productDetails = this.f30612b;
        return iHashCode + (productDetails == null ? 0 : productDetails.hashCode());
    }

    public final String toString() {
        return "PremiumProductQuery(billingResult=" + this.f30611a + ", product=" + this.f30612b + ')';
    }
}
