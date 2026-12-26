package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class nm1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f10940a = new rf1(rl1.class, ul1.R);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f10941b = new pf1("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", ul1.M);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f10942c = new af1(tl1.class, ul1.N);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f10943d = new ye1("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", ul1.O);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final af1 f10944e = new af1(sl1.class, ul1.P);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ye1 f10945f = new ye1("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", ul1.Q);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u50 f10946g;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        xi1 xi1Var = xi1.SHA256;
        ql1 ql1Var = ql1.f12093b;
        map.put(xi1Var, ql1Var);
        map2.put(ql1Var, xi1Var);
        xi1 xi1Var2 = xi1.SHA384;
        ql1 ql1Var2 = ql1.f12094c;
        map.put(xi1Var2, ql1Var2);
        map2.put(ql1Var2, xi1Var2);
        xi1 xi1Var3 = xi1.SHA512;
        ql1 ql1Var3 = ql1.f12095d;
        map.put(xi1Var3, ql1Var3);
        map2.put(ql1Var3, xi1Var3);
        f10946g = new u50(18, (Object) Collections.unmodifiableMap(map), (Object) Collections.unmodifiableMap(map2), false);
    }

    public static wb1 a(ob1 ob1Var) {
        if (ob1Var.equals(ob1.f11287t)) {
            return wb1.f14156f;
        }
        if (ob1Var.equals(ob1.f11284q)) {
            return wb1.f14154d;
        }
        if (ob1Var.equals(ob1.f11285r)) {
            return wb1.C;
        }
        if (ob1Var.equals(ob1.f11286s)) {
            return wb1.f14155e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(ob1Var)));
    }

    public static ob1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14156f) {
            return ob1.f11287t;
        }
        if (wb1Var == wb1.f14154d) {
            return ob1.f11284q;
        }
        if (wb1Var == wb1.C) {
            return ob1.f11285r;
        }
        if (wb1Var == wb1.f14155e) {
            return ob1.f11286s;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }

    public static kk1 c(tl1 tl1Var) {
        jk1 jk1VarE = kk1.E();
        rl1 rl1Var = tl1Var.N;
        fk1 fk1VarA = gk1.A();
        xi1 xi1Var = (xi1) f10946g.v(rl1Var.f12444d);
        fk1VarA.c();
        ((gk1) fk1VarA.f6964b).C(xi1Var);
        gk1 gk1Var = (gk1) fk1VarA.e();
        jk1VarE.c();
        ((kk1) jk1VarE.f6964b).G(gk1Var);
        byte[] bArrO = iz.o(tl1Var.O);
        oo1 oo1Var = qo1.f12119b;
        oo1 oo1VarT = qo1.t(bArrO, 0, bArrO.length);
        jk1VarE.c();
        ((kk1) jk1VarE.f6964b).H(oo1VarT);
        byte[] bArrO2 = iz.o(tl1Var.N.f12442b);
        oo1 oo1VarT2 = qo1.t(bArrO2, 0, bArrO2.length);
        jk1VarE.c();
        ((kk1) jk1VarE.f6964b).I(oo1VarT2);
        return (kk1) jk1VarE.e();
    }

    public static tk0 d(qo1 qo1Var) {
        return new tk0(new BigInteger(1, qo1Var.a()), 12);
    }
}
