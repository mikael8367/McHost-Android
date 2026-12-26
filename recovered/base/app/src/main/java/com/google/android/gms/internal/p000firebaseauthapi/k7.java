package com.google.android.gms.internal.p000firebaseauthapi;

import android.crypto.hpke.Hpke;
import android.crypto.hpke.Message;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k7 implements d3 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f16575e = new byte[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final byte[] f16576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f16577g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PrivateKey f16578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f16581d;

    static {
        Charset charset = StandardCharsets.UTF_8;
        f16576f = "Workload".getBytes(charset);
        f16577g = "ContextInfo".getBytes(charset);
    }

    public k7(PrivateKey privateKey, String str, int i4, byte[] bArr) {
        this.f16578a = privateKey;
        this.f16579b = str;
        this.f16580c = i4;
        this.f16581d = bArr;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d3
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f16581d;
        int length = bArr3.length + this.f16580c;
        if (bArr.length < length) {
            throw new GeneralSecurityException("Ciphertext is too short");
        }
        if (!y8.b(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, bArr3.length, length);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, length, bArr.length);
        return Hpke.getInstance(this.f16579b).open(this.f16578a, bArr2, new Message(bArrCopyOfRange, bArrCopyOfRange2), f16575e);
    }
}
