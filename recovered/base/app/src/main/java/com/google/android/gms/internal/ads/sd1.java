package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class sd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f12804a = new rf1(rc1.class, fd1.M);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f12805b = new pf1("type.googleapis.com/google.crypto.tink.AesEaxKey", fd1.J);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f12806c = new af1(oc1.class, fd1.K);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f12807d = new ye1("type.googleapis.com/google.crypto.tink.AesEaxKey", fd1.L);

    public static wb1 a(vb1 vb1Var) throws GeneralSecurityException {
        if (vb1Var.equals(vb1.f13850h)) {
            return wb1.f14154d;
        }
        if (vb1Var.equals(vb1.f13851i)) {
            return wb1.C;
        }
        if (vb1Var.equals(vb1.j)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(vb1Var)));
    }

    public static vb1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14154d) {
            return vb1.f13850h;
        }
        if (wb1Var == wb1.C || wb1Var == wb1.f14155e) {
            return vb1.f13851i;
        }
        if (wb1Var == wb1.f14156f) {
            return vb1.j;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }
}
