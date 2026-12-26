package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.ko1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x2 implements c3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o1 f18146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a2 f18147b;

    public x2(a2 a2Var, o1 o1Var) {
        a2 a2Var2 = x1.f18145a;
        this.f18147b = a2Var;
        this.f18146a = o1Var;
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final boolean a(Object obj) {
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final void b(Object obj, byte[] bArr, int i4, int i10, ko1 ko1Var) {
        c2 c2Var = (c2) obj;
        if (c2Var.zzc == k3.f18020f) {
            c2Var.zzc = k3.b();
        }
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final int c(o1 o1Var) {
        k3 k3Var = ((c2) o1Var).zzc;
        int i4 = k3Var.f18024d;
        if (i4 != -1) {
            return i4;
        }
        int iB = 0;
        for (int i10 = 0; i10 < k3Var.f18021a; i10++) {
            int i11 = k3Var.f18022b[i10] >>> 3;
            s1 s1Var = (s1) k3Var.f18023c[i10];
            int iF = u1.F(8);
            int iF2 = u1.F(i11) + u1.F(16);
            int iF3 = u1.F(24);
            int iE = s1Var.e();
            iB = l.c.b(iF + iF, iF2, hc.B(iE, iE, iF3), iB);
        }
        k3Var.f18024d = iB;
        return iB;
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final void d(Object obj, p2 p2Var) {
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final int e(c2 c2Var) {
        return c2Var.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final boolean f(c2 c2Var, c2 c2Var2) {
        return c2Var.zzc.equals(c2Var2.zzc);
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final c2 zze() {
        o1 o1Var = this.f18146a;
        return o1Var instanceof c2 ? (c2) ((c2) o1Var).j(4) : ((b2) ((c2) o1Var).j(5)).c();
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final void zzf(Object obj) {
        this.f18147b.getClass();
        k3 k3Var = ((c2) obj).zzc;
        if (k3Var.f18025e) {
            k3Var.f18025e = false;
        }
        a2 a2Var = x1.f18145a;
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final void zzg(Object obj, Object obj2) {
        d3.p(obj, obj2);
    }
}
