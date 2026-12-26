package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements k3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f16211e = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n9 f16212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f16213b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f16214c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16215d;

    public b(x8 x8Var) {
        a9 a9Var = x8Var.Y;
        this.f16212a = g3.t(m9.B0(l9.b(a9Var.f16206a), x8Var.Z));
        this.f16213b = a9Var.f16207b;
        this.f16214c = x8Var.f16954a0.b();
        if (a9Var.f16208c.equals(e3.A0)) {
            this.f16215d = Arrays.copyOf(f16211e, 1);
        } else {
            this.f16215d = new byte[0];
        }
    }

    public final byte[] a(byte[] bArr) {
        byte[] bArr2 = this.f16215d;
        int length = bArr2.length;
        int i4 = this.f16213b;
        n9 n9Var = this.f16212a;
        byte[] bArr3 = this.f16214c;
        return length > 0 ? g3.J(bArr3, n9Var.a(i4, g3.J(bArr, bArr2))) : g3.J(bArr3, n9Var.a(i4, bArr));
    }

    public b(b9 b9Var) {
        e9 e9Var = b9Var.Y;
        this.f16212a = new a("HMAC".concat(String.valueOf(e9Var.f16401d)), new SecretKeySpec(((d) b9Var.Z.f16515b).b(), "HMAC"));
        this.f16213b = e9Var.f16399b;
        this.f16214c = b9Var.f16260a0.b();
        if (e9Var.f16400c.equals(e3.E0)) {
            this.f16215d = Arrays.copyOf(f16211e, 1);
        } else {
            this.f16215d = new byte[0];
        }
    }

    public b(a aVar, int i4) throws InvalidAlgorithmParameterException {
        this.f16212a = aVar;
        this.f16213b = i4;
        this.f16214c = new byte[0];
        this.f16215d = new byte[0];
        if (i4 >= 10) {
            aVar.a(i4, new byte[0]);
            return;
        }
        throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
    }
}
