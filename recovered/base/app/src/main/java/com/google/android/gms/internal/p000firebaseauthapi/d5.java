package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.f0;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f16309a = new f0(9);

    public static AlgorithmParameterSpec a(byte[] bArr, int i4, int i10) {
        Integer numC = y8.c();
        return (numC == null || numC.intValue() > 19) ? new GCMParameterSpec(128, bArr, i4, i10) : new IvParameterSpec(bArr, i4, i10);
    }

    public static Cipher b() {
        return (Cipher) f16309a.get();
    }

    public static SecretKeySpec c(byte[] bArr) {
        b8.E(bArr.length);
        return new SecretKeySpec(bArr, "AES");
    }
}
