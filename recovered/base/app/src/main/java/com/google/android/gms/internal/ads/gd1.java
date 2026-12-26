package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class gd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f8257a = new rf1(ed1.class, fd1.f7990c);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f8258b = new pf1("type.googleapis.com/google.crypto.tink.KmsAeadKey", ap0.Q);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f8259c = new af1(dd1.class, ap0.R);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f8260d = new ye1("type.googleapis.com/google.crypto.tink.KmsAeadKey", fd1.f7989b);

    public static wb1 a(vb1 vb1Var) throws GeneralSecurityException {
        if (vb1Var.equals(vb1.f13852k)) {
            return wb1.f14154d;
        }
        if (vb1Var.equals(vb1.f13853l)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(vb1Var.f13864b));
    }
}
