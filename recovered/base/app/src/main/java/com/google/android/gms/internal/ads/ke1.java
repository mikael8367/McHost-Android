package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ke1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f9808a = new rf1(qd1.class, he1.C);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f9809b = new pf1("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", he1.f8622d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f9810c = new af1(od1.class, he1.f8623e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f9811d = new ye1("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", he1.f8624f);

    public static wb1 a(vb1 vb1Var) throws GeneralSecurityException {
        if (vb1Var.equals(vb1.f13854m)) {
            return wb1.f14154d;
        }
        if (vb1Var.equals(vb1.f13855n)) {
            return wb1.C;
        }
        if (vb1Var.equals(vb1.f13856o)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(vb1Var.f13864b));
    }

    public static vb1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14154d) {
            return vb1.f13854m;
        }
        if (wb1Var == wb1.C || wb1Var == wb1.f14155e) {
            return vb1.f13855n;
        }
        if (wb1Var == wb1.f14156f) {
            return vb1.f13856o;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }
}
