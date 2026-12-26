package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class rd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f12398a = new rf1(nc1.class, fd1.I);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f12399b = new pf1("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", fd1.F);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f12400c = new af1(ic1.class, fd1.G);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f12401d = new ye1("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", fd1.H);

    public static wb1 a(ob1 ob1Var) throws GeneralSecurityException {
        if (ob1Var.equals(ob1.f11274f)) {
            return wb1.f14154d;
        }
        if (ob1Var.equals(ob1.f11275g)) {
            return wb1.C;
        }
        if (ob1Var.equals(ob1.f11276h)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ob1Var)));
    }

    public static ob1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14154d) {
            return ob1.f11274f;
        }
        if (wb1Var == wb1.C || wb1Var == wb1.f14155e) {
            return ob1.f11275g;
        }
        if (wb1Var == wb1.f14156f) {
            return ob1.f11276h;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }

    public static mc1 c(xi1 xi1Var) throws GeneralSecurityException {
        int iOrdinal = xi1Var.ordinal();
        if (iOrdinal == 1) {
            return mc1.f10569c;
        }
        if (iOrdinal == 2) {
            return mc1.f10572f;
        }
        if (iOrdinal == 3) {
            return mc1.f10571e;
        }
        if (iOrdinal == 4) {
            return mc1.C;
        }
        if (iOrdinal == 5) {
            return mc1.f10570d;
        }
        int iZza = xi1Var.zza();
        throw new GeneralSecurityException(s.f0.m(iZza, "Unable to parse HashType: ", new StringBuilder(String.valueOf(iZza).length() + 26)));
    }

    public static ej1 d(nc1 nc1Var) throws GeneralSecurityException {
        xi1 xi1Var;
        dj1 dj1VarB = ej1.B();
        int i4 = nc1Var.f10864d;
        dj1VarB.c();
        ((ej1) dj1VarB.f6964b).E(i4);
        mc1 mc1Var = nc1Var.f10866f;
        if (mc1Var.equals(mc1.f10569c)) {
            xi1Var = xi1.SHA1;
        } else if (mc1Var.equals(mc1.f10570d)) {
            xi1Var = xi1.SHA224;
        } else if (mc1Var.equals(mc1.f10571e)) {
            xi1Var = xi1.SHA256;
        } else if (mc1Var.equals(mc1.f10572f)) {
            xi1Var = xi1.SHA384;
        } else {
            if (!mc1Var.equals(mc1.C)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(mc1Var)));
            }
            xi1Var = xi1.SHA512;
        }
        dj1VarB.c();
        ((ej1) dj1VarB.f6964b).D(xi1Var);
        return (ej1) dj1VarB.e();
    }
}
