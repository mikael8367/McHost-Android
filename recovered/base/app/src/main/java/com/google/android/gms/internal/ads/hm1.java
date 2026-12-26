package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class hm1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f8693a = new rf1(el1.class, ul1.F);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f8694b = new pf1("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ul1.f13622e);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f8695c = new af1(gl1.class, ul1.f13623f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f8696d = new ye1("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", ul1.C);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final af1 f8697e = new af1(fl1.class, ul1.D);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ye1 f8698f = new ye1("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ul1.E);

    public static wb1 a(wb1 wb1Var) {
        if (wb1Var.equals(wb1.R)) {
            return wb1.f14154d;
        }
        if (wb1Var.equals(wb1.S)) {
            return wb1.C;
        }
        if (wb1Var.equals(wb1.U)) {
            return wb1.f14156f;
        }
        if (wb1Var.equals(wb1.T)) {
            return wb1.f14155e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(wb1Var.f14158b));
    }

    public static ob1 b(xi1 xi1Var) throws GeneralSecurityException {
        int iOrdinal = xi1Var.ordinal();
        if (iOrdinal == 2) {
            return ob1.f11282o;
        }
        if (iOrdinal == 3) {
            return ob1.f11281n;
        }
        if (iOrdinal == 4) {
            return ob1.f11283p;
        }
        int iZza = xi1Var.zza();
        throw new GeneralSecurityException(s.f0.m(iZza, "Unable to parse HashType: ", new StringBuilder(String.valueOf(iZza).length() + 26)));
    }

    public static wb1 c(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var.equals(wb1.f14154d)) {
            return wb1.R;
        }
        if (wb1Var.equals(wb1.C)) {
            return wb1.S;
        }
        if (wb1Var.equals(wb1.f14155e)) {
            return wb1.T;
        }
        if (wb1Var.equals(wb1.f14156f)) {
            return wb1.U;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }

    public static int d(dl1 dl1Var) {
        if (dl1Var.equals(dl1.f7315c)) {
            return 33;
        }
        if (dl1Var.equals(dl1.f7316d)) {
            return 49;
        }
        if (dl1Var.equals(dl1.f7317e)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(dl1Var.f7318a));
    }

    public static ni1 e(el1 el1Var) {
        xi1 xi1Var;
        int i4;
        mi1 mi1VarA = ni1.A();
        ob1 ob1Var = el1Var.f7668c;
        if (ob1Var.equals(ob1.f11281n)) {
            xi1Var = xi1.SHA256;
        } else if (ob1Var.equals(ob1.f11282o)) {
            xi1Var = xi1.SHA384;
        } else {
            if (!ob1Var.equals(ob1.f11283p)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(ob1Var.f11289b));
            }
            xi1Var = xi1.SHA512;
        }
        mi1VarA.c();
        ((ni1) mi1VarA.f6964b).C(xi1Var);
        dl1 dl1Var = el1Var.f7667b;
        int i10 = 4;
        if (dl1Var.equals(dl1.f7315c)) {
            i4 = 4;
        } else if (dl1Var.equals(dl1.f7316d)) {
            i4 = 5;
        } else {
            if (!dl1Var.equals(dl1.f7317e)) {
                throw new GeneralSecurityException("Unable to serialize CurveType ".concat(dl1Var.f7318a));
            }
            i4 = 6;
        }
        mi1VarA.c();
        ((ni1) mi1VarA.f6964b).F(i4);
        vb1 vb1Var = el1Var.f7666a;
        if (vb1Var.equals(vb1.f13857p)) {
            i10 = 3;
        } else if (!vb1Var.equals(vb1.f13858q)) {
            throw new GeneralSecurityException("Unable to serialize SignatureEncoding ".concat(vb1Var.f13864b));
        }
        mi1VarA.c();
        ((ni1) mi1VarA.f6964b).G(i10);
        return (ni1) mi1VarA.e();
    }

    public static ri1 f(gl1 gl1Var) {
        int iD = d(gl1Var.N.f7667b);
        ECPoint eCPoint = gl1Var.O;
        qi1 qi1VarE = ri1.E();
        ni1 ni1VarE = e(gl1Var.N);
        qi1VarE.c();
        ((ri1) qi1VarE.f6964b).G(ni1VarE);
        byte[] bArrV = iz.v(eCPoint.getAffineX(), iD);
        oo1 oo1Var = qo1.f12119b;
        oo1 oo1VarT = qo1.t(bArrV, 0, bArrV.length);
        qi1VarE.c();
        ((ri1) qi1VarE.f6964b).H(oo1VarT);
        byte[] bArrV2 = iz.v(eCPoint.getAffineY(), iD);
        oo1 oo1VarT2 = qo1.t(bArrV2, 0, bArrV2.length);
        qi1VarE.c();
        ((ri1) qi1VarE.f6964b).I(oo1VarT2);
        return (ri1) qi1VarE.e();
    }

    public static dl1 g(int i4) throws GeneralSecurityException {
        int i10 = i4 - 2;
        if (i10 == 2) {
            return dl1.f7315c;
        }
        if (i10 == 3) {
            return dl1.f7316d;
        }
        if (i10 == 4) {
            return dl1.f7317e;
        }
        if (i4 != 1) {
            throw new GeneralSecurityException(s.f0.m(i10, "Unable to parse EllipticCurveType: ", new StringBuilder(String.valueOf(i10).length() + 35)));
        }
        np1.a();
        throw null;
    }

    public static vb1 h(int i4) throws GeneralSecurityException {
        int i10 = i4 - 2;
        if (i10 == 1) {
            return vb1.f13857p;
        }
        if (i10 == 2) {
            return vb1.f13858q;
        }
        if (i4 != 1) {
            throw new GeneralSecurityException(s.f0.m(i10, "Unable to parse EcdsaSignatureEncoding: ", new StringBuilder(String.valueOf(i10).length() + 40)));
        }
        np1.a();
        throw null;
    }
}
