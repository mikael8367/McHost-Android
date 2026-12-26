package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n5 implements z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f16664a = new f0(10);

    public static e5 c(h4 h4Var) {
        m5 m5Var = new m5(3);
        byte[] bArr = e5.f16384d;
        if (e5.c(m5.h())) {
            return new e5(((d) h4Var.Z.f16515b).b(), h4Var.f16470a0.b(), m5Var);
        }
        throw new IllegalStateException("Cipher does not implement AES GCM SIV.");
    }
}
