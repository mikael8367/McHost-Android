package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class su0 extends pw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public eq0 f12927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public bc0 f12928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12929c;

    @Override // com.google.android.gms.internal.ads.qw
    public final void b(v7.z1 z1Var) {
        bc0 bc0Var = this.f12928b;
        if (this.f12927a == null || bc0Var == null) {
            return;
        }
        String string = z1Var.f().toString();
        String str = this.f12929c;
        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 51 + String.valueOf(str).length());
        sb2.append("Failed to load rewarded ad with error: ");
        sb2.append(string);
        sb2.append(", adUnitId: ");
        sb2.append(str);
        a8.m.f(sb2.toString());
        ((du0) bc0Var.f6536c).c(z1Var);
        this.f12927a = null;
        this.f12928b = null;
        this.f12929c = null;
    }

    @Override // com.google.android.gms.internal.ads.qw
    public final void e(int i4) {
        this.f12927a = null;
        this.f12928b = null;
        this.f12929c = null;
    }

    @Override // com.google.android.gms.internal.ads.qw
    public final void zze() {
        bc0 bc0Var = this.f12928b;
        eq0 eq0Var = this.f12927a;
        if (eq0Var == null || bc0Var == null) {
            return;
        }
        ((za1) bc0Var.f6535b).d(eq0Var);
        this.f12927a = null;
        this.f12928b = null;
        this.f12929c = null;
    }
}
