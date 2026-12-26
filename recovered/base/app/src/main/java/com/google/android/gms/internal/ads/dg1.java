package com.google.android.gms.internal.ads;

import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class dg1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.android.gms.common.api.internal.f0 f7275a = new com.google.android.gms.common.api.internal.f0(4);

    public static byte[] a(int i4) {
        byte[] bArr = new byte[i4];
        ((SecureRandom) f7275a.get()).nextBytes(bArr);
        return bArr;
    }
}
