package com.google.android.gms.internal.p000firebaseauthapi;

import androidx.datastore.preferences.protobuf.k;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.ko1;
import com.google.android.recaptcha.internal.a;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h2 implements l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c1 f16466a;

    public h2(c1 c1Var) {
        this.f16466a = c1Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void a(Object obj) {
        r2 r2Var = ((u1) obj).zzb;
        if (r2Var.f16768e) {
            r2Var.f16768e = false;
        }
        a.s(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final int b(u1 u1Var) {
        return u1Var.zzb.hashCode();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final boolean c(Object obj) {
        a.s(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final int d(u1 u1Var) {
        r2 r2Var = u1Var.zzb;
        int i4 = r2Var.f16767d;
        if (i4 != -1) {
            return i4;
        }
        int iN = 0;
        for (int i10 = 0; i10 < r2Var.f16764a; i10++) {
            int i11 = r2Var.f16765b[i10] >>> 3;
            iN += m1.n(3, (f1) r2Var.f16766c[i10]) + hc.x(i11, m1.r(16), m1.r(8) << 1);
        }
        r2Var.f16767d = iN;
        return iN;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void e(Object obj, byte[] bArr, int i4, int i10, ko1 ko1Var) {
        u1 u1Var = (u1) obj;
        if (u1Var.zzb == r2.f16763f) {
            u1Var.zzb = r2.e();
        }
        throw f0.k(obj);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void f(Object obj, k kVar, p1 p1Var) {
        p3.j(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void g(Object obj, i7 i7Var) {
        a.s(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void h(Object obj, Object obj2) {
        g3.x(obj, obj2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final boolean i(u1 u1Var, u1 u1Var2) {
        return u1Var.zzb.equals(u1Var2.zzb);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final u1 zza() {
        c1 c1Var = this.f16466a;
        return c1Var instanceof u1 ? ((u1) c1Var).p() : ((s1) ((u1) c1Var).h(5)).e();
    }
}
