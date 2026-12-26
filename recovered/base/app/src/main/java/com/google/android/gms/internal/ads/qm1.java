package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class qm1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f12101a = new rf1(yl1.class, ul1.X);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f12102b = new pf1("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", ul1.S);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f12103c = new af1(am1.class, ul1.T);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f12104d = new ye1("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", ul1.U);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final af1 f12105e = new af1(zl1.class, ul1.V);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ye1 f12106f = new ye1("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", ul1.W);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u50 f12107g;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        xi1 xi1Var = xi1.SHA256;
        xl1 xl1Var = xl1.f14587b;
        map.put(xi1Var, xl1Var);
        map2.put(xl1Var, xi1Var);
        xi1 xi1Var2 = xi1.SHA384;
        xl1 xl1Var2 = xl1.f14588c;
        map.put(xi1Var2, xl1Var2);
        map2.put(xl1Var2, xi1Var2);
        xi1 xi1Var3 = xi1.SHA512;
        xl1 xl1Var3 = xl1.f14589d;
        map.put(xi1Var3, xl1Var3);
        map2.put(xl1Var3, xi1Var3);
        f12107g = new u50(18, (Object) Collections.unmodifiableMap(map), (Object) Collections.unmodifiableMap(map2), false);
    }

    public static wb1 a(vb1 vb1Var) {
        if (vb1Var.equals(vb1.f13862u)) {
            return wb1.f14156f;
        }
        if (vb1Var.equals(vb1.f13859r)) {
            return wb1.f14154d;
        }
        if (vb1Var.equals(vb1.f13860s)) {
            return wb1.C;
        }
        if (vb1Var.equals(vb1.f13861t)) {
            return wb1.f14155e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(vb1Var)));
    }

    public static vb1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14156f) {
            return vb1.f13862u;
        }
        if (wb1Var == wb1.f14154d) {
            return vb1.f13859r;
        }
        if (wb1Var == wb1.C) {
            return vb1.f13860s;
        }
        if (wb1Var == wb1.f14155e) {
            return vb1.f13861t;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }

    public static ok1 c(yl1 yl1Var) {
        nk1 nk1VarC = ok1.C();
        xl1 xl1Var = yl1Var.f15326d;
        u50 u50Var = f12107g;
        xi1 xi1Var = (xi1) u50Var.v(xl1Var);
        nk1VarC.c();
        ((ok1) nk1VarC.f6964b).E(xi1Var);
        xi1 xi1Var2 = (xi1) u50Var.v(yl1Var.f15327e);
        nk1VarC.c();
        ((ok1) nk1VarC.f6964b).F(xi1Var2);
        int i4 = yl1Var.f15328f;
        nk1VarC.c();
        ((ok1) nk1VarC.f6964b).G(i4);
        return (ok1) nk1VarC.e();
    }

    public static sk1 d(am1 am1Var) {
        rk1 rk1VarE = sk1.E();
        ok1 ok1VarC = c(am1Var.N);
        rk1VarE.c();
        ((sk1) rk1VarE.f6964b).H(ok1VarC);
        byte[] bArrO = iz.o(am1Var.O);
        oo1 oo1Var = qo1.f12119b;
        oo1 oo1VarT = qo1.t(bArrO, 0, bArrO.length);
        rk1VarE.c();
        ((sk1) rk1VarE.f6964b).I(oo1VarT);
        byte[] bArrO2 = iz.o(am1Var.N.f15324b);
        oo1 oo1VarT2 = qo1.t(bArrO2, 0, bArrO2.length);
        rk1VarE.c();
        ((sk1) rk1VarE.f6964b).J(oo1VarT2);
        rk1VarE.c();
        ((sk1) rk1VarE.f6964b).G(0);
        return (sk1) rk1VarE.e();
    }

    public static tk0 e(qo1 qo1Var) {
        return new tk0(new BigInteger(1, qo1Var.a()), 12);
    }
}
