package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class jm1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f9437a = new rf1(il1.class, ul1.L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f9438b = new pf1("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", ul1.G);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f9439c = new af1(ll1.class, ul1.H);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f9440d = new ye1("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", ul1.I);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final af1 f9441e = new af1(jl1.class, ul1.J);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ye1 f9442f = new ye1("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", ul1.K);

    public static wb1 a(mc1 mc1Var) throws GeneralSecurityException {
        if (mc1Var.equals(mc1.P)) {
            return wb1.f14156f;
        }
        if (mc1Var.equals(mc1.M)) {
            return wb1.f14154d;
        }
        if (mc1Var.equals(mc1.N)) {
            return wb1.C;
        }
        if (mc1Var.equals(mc1.O)) {
            return wb1.f14155e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(mc1Var.f10574b));
    }

    public static mc1 b(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var == wb1.f14156f) {
            return mc1.P;
        }
        if (wb1Var == wb1.f14154d) {
            return mc1.M;
        }
        if (wb1Var == wb1.C) {
            return mc1.N;
        }
        if (wb1Var == wb1.f14155e) {
            return mc1.O;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
    }

    public static wi1 c(ll1 ll1Var) {
        vi1 vi1VarC = wi1.C();
        byte[] bArrB = ll1Var.O.b();
        oo1 oo1VarT = qo1.t(bArrB, 0, bArrB.length);
        vi1VarC.c();
        ((wi1) vi1VarC.f6964b).E(oo1VarT);
        return (wi1) vi1VarC.e();
    }
}
