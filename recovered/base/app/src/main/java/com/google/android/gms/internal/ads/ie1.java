package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ie1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f9030a = new rf1(nd1.class, he1.f8621c);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f9031b = new pf1("type.googleapis.com/google.crypto.tink.XAesGcmKey", fd1.Z);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f9032c = new af1(ld1.class, fd1.f7988a0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f9033d = new ye1("type.googleapis.com/google.crypto.tink.XAesGcmKey", he1.f8620b);

    public static wb1 a(ob1 ob1Var) {
        if (ob1Var.equals(ob1.f11279l)) {
            return wb1.f14154d;
        }
        if (ob1Var.equals(ob1.f11280m)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(ob1Var.f11289b));
    }
}
