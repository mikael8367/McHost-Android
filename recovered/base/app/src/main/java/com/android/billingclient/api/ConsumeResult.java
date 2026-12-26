package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ConsumeResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f5597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5598b;

    public ConsumeResult(BillingResult billingResult, String str) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        this.f5597a = billingResult;
        this.f5598b = str;
    }

    public static /* synthetic */ ConsumeResult copy$default(ConsumeResult consumeResult, BillingResult billingResult, String str, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            billingResult = consumeResult.f5597a;
        }
        if ((i4 & 2) != 0) {
            str = consumeResult.f5598b;
        }
        return consumeResult.copy(billingResult, str);
    }

    public final BillingResult component1() {
        return this.f5597a;
    }

    public final String component2() {
        return this.f5598b;
    }

    public final ConsumeResult copy(BillingResult billingResult, String str) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        return new ConsumeResult(billingResult, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConsumeResult)) {
            return false;
        }
        ConsumeResult consumeResult = (ConsumeResult) obj;
        return kotlin.jvm.internal.m.a(this.f5597a, consumeResult.f5597a) && kotlin.jvm.internal.m.a(this.f5598b, consumeResult.f5598b);
    }

    public final BillingResult getBillingResult() {
        return this.f5597a;
    }

    public final String getPurchaseToken() {
        return this.f5598b;
    }

    public int hashCode() {
        int iHashCode = this.f5597a.hashCode() * 31;
        String str = this.f5598b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ConsumeResult(billingResult=");
        sb2.append(this.f5597a);
        sb2.append(", purchaseToken=");
        return l.c.n(sb2, this.f5598b, ")");
    }
}
