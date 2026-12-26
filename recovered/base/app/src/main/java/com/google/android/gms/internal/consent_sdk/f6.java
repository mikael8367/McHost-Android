package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f6 implements k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f5 f15946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q6 f15947b;

    public f6(q6 q6Var, f5 f5Var) {
        m4 m4Var = m5.f16026a;
        this.f15947b = q6Var;
        this.f15946a = f5Var;
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final void a(Object obj) {
        this.f15947b.getClass();
        p6 p6Var = ((q5) obj).zzc;
        if (p6Var.f16064d) {
            p6Var.f16064d = false;
        }
        m4 m4Var = m5.f16026a;
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final int b(q5 q5Var) {
        q5Var.zzc.getClass();
        return 506991;
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final boolean c(q5 q5Var, q5 q5Var2) {
        return q5Var.zzc.equals(q5Var2.zzc);
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final void d(Object obj, y5 y5Var) {
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final void e(Object obj, Object obj2) {
        l6.o(obj, obj2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final int f(f5 f5Var) {
        p6 p6Var = ((q5) f5Var).zzc;
        int i4 = p6Var.f16063c;
        if (i4 != -1) {
            return i4;
        }
        p6Var.f16063c = 0;
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final boolean g(Object obj) {
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final q5 zzc() {
        f5 f5Var = this.f15946a;
        return f5Var instanceof q5 ? (q5) ((q5) f5Var).f(4) : ((p5) ((q5) f5Var).f(5)).c();
    }
}
