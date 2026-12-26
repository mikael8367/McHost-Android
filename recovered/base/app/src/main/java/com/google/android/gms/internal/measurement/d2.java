package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ko1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d2 implements k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f17107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c1 f17108b;

    public d2(c1 c1Var, l0 l0Var) {
        c1 c1Var2 = y0.f17810a;
        this.f17108b = c1Var;
        this.f17107a = l0Var;
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final void a(Object obj) {
        this.f17108b.getClass();
        q2 q2Var = ((f1) obj).zzc;
        if (q2Var.f17574e) {
            q2Var.f17574e = false;
        }
        c1 c1Var = y0.f17810a;
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final void b(Object obj, Object obj2) {
        l2.b(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final int c(l0 l0Var) {
        q2 q2Var = ((f1) l0Var).zzc;
        int i4 = q2Var.f17573d;
        if (i4 != -1) {
            return i4;
        }
        int iB = 0;
        for (int i10 = 0; i10 < q2Var.f17570a; i10++) {
            int i11 = q2Var.f17571b[i10] >>> 3;
            r0 r0Var = (r0) q2Var.f17572c[i10];
            int iP = w0.p(8);
            int iP2 = w0.p(i11) + w0.p(16);
            int iP3 = w0.p(24);
            int iB2 = r0Var.b();
            iB = l.c.b(iP + iP, iP2, com.google.android.gms.internal.ads.hc.z(iB2, iB2, iP3), iB);
        }
        q2Var.f17573d = iB;
        return iB;
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final boolean d(f1 f1Var, f1 f1Var2) {
        return f1Var.zzc.equals(f1Var2.zzc);
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final void e(Object obj, byte[] bArr, int i4, int i10, ko1 ko1Var) {
        f1 f1Var = (f1) obj;
        if (f1Var.zzc == q2.f17569f) {
            f1Var.zzc = q2.a();
        }
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final void f(Object obj, m6 m6Var) {
        throw s.f0.k(obj);
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final void g(Object obj, androidx.datastore.preferences.protobuf.k kVar, x0 x0Var) {
        this.f17108b.getClass();
        c1.d(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final int h(f1 f1Var) {
        return f1Var.zzc.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final f1 zza() {
        l0 l0Var = this.f17107a;
        return l0Var instanceof f1 ? ((f1) l0Var).i() : ((d1) ((f1) l0Var).s(5)).e();
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final boolean zzl(Object obj) {
        throw s.f0.k(obj);
    }
}
