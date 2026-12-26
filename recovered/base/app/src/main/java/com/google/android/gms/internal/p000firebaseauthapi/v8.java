package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.f0;
import java.security.SecureRandom;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class v8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f16906a = new f0(11);

    public static byte[] a(int i4) {
        byte[] bArr = new byte[i4];
        ((SecureRandom) f16906a.get()).nextBytes(bArr);
        return bArr;
    }
}
