package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.InvalidAlgorithmParameterException;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p8 f16807a = new p8(r5.class, a3.class, new m5(4));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x7 f16808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z3 f16809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y3 f16810d;

    static {
        kb.x();
        f16808b = new x7(2, a3.class, "type.googleapis.com/google.crypto.tink.AesSivKey");
        f16809c = new z3();
        f16810d = new y3(9);
    }

    public static void a(t5 t5Var) {
        if (t5Var.f16829a != 64) {
            throw new InvalidAlgorithmParameterException(f0.n("invalid key size: ", t5Var.f16829a, ". Valid keys must have 64 bytes."));
        }
    }
}
