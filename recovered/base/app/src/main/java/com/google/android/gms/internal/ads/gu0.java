package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gu0 extends v7.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ul0 f8386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bc0 f8387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8388c;

    @Override // v7.a0
    public final void c() {
        bc0 bc0Var = this.f8387b;
        ul0 ul0Var = this.f8386a;
        if (ul0Var == null || bc0Var == null) {
            return;
        }
        ((za1) bc0Var.f6535b).d(ul0Var);
        this.f8386a = null;
        this.f8387b = null;
        this.f8388c = null;
    }

    @Override // v7.a0
    public final void s0(v7.z1 z1Var) {
        bc0 bc0Var = this.f8387b;
        if (this.f8386a == null || bc0Var == null) {
            return;
        }
        String string = z1Var.f().toString();
        String str = this.f8388c;
        StringBuilder sb2 = new StringBuilder(string.length() + 57 + String.valueOf(str).length());
        sb2.append("Failed to load interstitial ad with error: ");
        sb2.append(string);
        sb2.append(" for ad unit: ");
        sb2.append(str);
        a8.m.f(sb2.toString());
        ((du0) bc0Var.f6536c).c(z1Var);
        this.f8386a = null;
        this.f8387b = null;
        this.f8388c = null;
    }
}
