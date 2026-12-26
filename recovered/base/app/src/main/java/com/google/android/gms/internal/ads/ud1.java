package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ud1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f13569a = new rf1(uc1.class, fd1.Q);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f13570b = new pf1("type.googleapis.com/google.crypto.tink.AesGcmKey", fd1.N);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f13571c = new af1(sc1.class, fd1.O);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f13572d = new ye1("type.googleapis.com/google.crypto.tink.AesGcmKey", fd1.P);

    public static wb1 a(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var.equals(wb1.E)) {
            return wb1.f14154d;
        }
        if (wb1Var.equals(wb1.F)) {
            return wb1.C;
        }
        if (wb1Var.equals(wb1.G)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(wb1Var)));
    }

    public static wb1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14154d) {
            return wb1.E;
        }
        if (wb1Var == wb1.C || wb1Var == wb1.f14155e) {
            return wb1.F;
        }
        if (wb1Var == wb1.f14156f) {
            return wb1.G;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }
}
