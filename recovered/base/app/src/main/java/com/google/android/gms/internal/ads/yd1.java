package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class yd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f14845a = new rf1(ad1.class, fd1.Y);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f14846b = new pf1("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", fd1.V);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f14847c = new af1(yc1.class, fd1.W);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f14848d = new ye1("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", fd1.X);

    public static wb1 a(ob1 ob1Var) throws GeneralSecurityException {
        if (ob1Var.equals(ob1.f11277i)) {
            return wb1.f14154d;
        }
        if (ob1Var.equals(ob1.j)) {
            return wb1.C;
        }
        if (ob1Var.equals(ob1.f11278k)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(ob1Var.f11289b));
    }

    public static ob1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14154d) {
            return ob1.f11277i;
        }
        if (wb1Var == wb1.C || wb1Var == wb1.f14155e) {
            return ob1.j;
        }
        if (wb1Var == wb1.f14156f) {
            return ob1.f11278k;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }
}
