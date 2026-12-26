package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.uo1;
import com.google.android.recaptcha.internal.a;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i1 extends h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16493d;

    public i1(byte[] bArr) {
        bArr.getClass();
        this.f16493d = bArr;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final byte a(int i4) {
        return this.f16493d[i4];
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final int b() {
        return this.f16493d.length;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final h1 e(int i4, int i10) {
        byte[] bArr = this.f16493d;
        int iD = f1.d(0, i10, bArr.length);
        return iD == 0 ? f1.f16410b : new g1(bArr, 0, iD);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final void g(int i4, byte[] bArr) {
        System.arraycopy(this.f16493d, 0, bArr, 0, i4);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final boolean i(f1 f1Var) {
        boolean z2 = f1Var instanceof i1;
        byte[] bArr = this.f16493d;
        if (z2) {
            return Arrays.equals(bArr, ((i1) f1Var).f16493d);
        }
        if (!(f1Var instanceof g1)) {
            return f1Var.i(this);
        }
        int length = bArr.length;
        if (length > f1Var.b()) {
            throw new IllegalArgumentException("Length too large: " + length + bArr.length);
        }
        if (length > f1Var.b()) {
            throw new IllegalArgumentException(a.k("Ran off end of other: 0, ", length, f1Var.b(), ", "));
        }
        if (f1Var instanceof i1) {
            return f1.h(0, 0, length, bArr, ((i1) f1Var).f16493d);
        }
        g1 g1Var = (g1) f1Var;
        return f1.h(0, g1Var.f16441e, length, bArr, g1Var.f16440d);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final void k(m1 m1Var) {
        byte[] bArr = this.f16493d;
        m1Var.i(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final int l(int i4, int i10) {
        return w1.a(i4, this.f16493d, 0, i10);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.f1
    public final j1 m() {
        byte[] bArr = this.f16493d;
        return uo1.v(bArr, 0, bArr.length);
    }
}
