package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class wd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f14170a = new rf1(xc1.class, fd1.U);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f14171b = new pf1("type.googleapis.com/google.crypto.tink.AesGcmSivKey", fd1.R);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f14172c = new af1(vc1.class, fd1.S);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f14173d = new ye1("type.googleapis.com/google.crypto.tink.AesGcmSivKey", fd1.T);

    public static wb1 a(mc1 mc1Var) throws GeneralSecurityException {
        if (mc1Var.equals(mc1.D)) {
            return wb1.f14154d;
        }
        if (mc1Var.equals(mc1.E)) {
            return wb1.C;
        }
        if (mc1Var.equals(mc1.F)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(mc1Var)));
    }

    public static mc1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14154d) {
            return mc1.D;
        }
        if (wb1Var == wb1.C || wb1Var == wb1.f14155e) {
            return mc1.E;
        }
        if (wb1Var == wb1.f14156f) {
            return mc1.F;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }
}
