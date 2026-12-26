package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final rf1 f9380a = new rf1(id1.class, fd1.C);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pf1 f9381b = new pf1("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", fd1.f7991d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final af1 f9382c = new af1(hd1.class, fd1.f7992e);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ye1 f9383d = new ye1("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", fd1.f7993f);

    public static wb1 a(mc1 mc1Var) throws GeneralSecurityException {
        if (mc1.G.equals(mc1Var)) {
            return wb1.f14154d;
        }
        if (mc1.H.equals(mc1Var)) {
            return wb1.f14156f;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(mc1Var)));
    }

    public static ak1 b(id1 id1Var) throws GeneralSecurityException {
        Object objCast;
        gc1 gc1Var = id1Var.f9023d;
        if (xb1.class.equals(xb1.class)) {
            objCast = xb1.class.cast(s80.H);
        } else {
            objCast = (!xb1.class.equals(bc1.class) || ((AtomicBoolean) me1.f10585a.f12909b).get()) ? null : xb1.class.cast(new bc1(0));
        }
        xb1 xb1Var = (xb1) objCast;
        if (xb1Var == null) {
            throw new GeneralSecurityException("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
        }
        ju0 ju0VarC = xb1Var.c(gc1Var);
        hj1 hj1VarC = ij1.C();
        String str = (String) ju0VarC.f9494b;
        hj1VarC.c();
        ((ij1) hj1VarC.f6964b).E(str);
        qo1 qo1Var = (qo1) ju0VarC.f9495c;
        hj1VarC.c();
        ((ij1) hj1VarC.f6964b).F(qo1Var);
        int I = r41.I((wb1) ju0VarC.f9496d);
        hj1VarC.c();
        ((ij1) hj1VarC.f6964b).H(I);
        byte[] bArrB = ((ij1) hj1VarC.e()).b();
        try {
            yo1 yo1Var = yo1.f15347a;
            int i4 = jo1.f9456a;
            ij1 ij1VarB = ij1.B(bArrB, yo1.f15348b);
            zj1 zj1VarC = ak1.C();
            String str2 = id1Var.f9021b;
            zj1VarC.c();
            ((ak1) zj1VarC.f6964b).E(str2);
            zj1VarC.c();
            ((ak1) zj1VarC.f6964b).F(ij1VarB);
            return (ak1) zj1VarC.e();
        } catch (qp1 e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
        }
    }

    public static id1 c(ak1 ak1Var, wb1 wb1Var) throws GeneralSecurityException {
        wb1 wb1Var2;
        mc1 mc1Var = mc1.H;
        Object obj = wb1.M;
        wb1 wb1Var3 = wb1.L;
        wb1 wb1Var4 = wb1.K;
        wb1 wb1Var5 = wb1.I;
        wb1 wb1Var6 = wb1.J;
        wb1 wb1Var7 = wb1.H;
        hj1 hj1VarC = ij1.C();
        String strZ = ak1Var.A().z();
        hj1VarC.c();
        ((ij1) hj1VarC.f6964b).E(strZ);
        qo1 qo1VarA = ak1Var.A().A();
        hj1VarC.c();
        ((ij1) hj1VarC.f6964b).F(qo1VarA);
        hj1VarC.c();
        ((ij1) hj1VarC.f6964b).H(5);
        ub1 ub1VarU = s80.u(((ij1) hj1VarC.e()).b());
        if (ub1VarU instanceof uc1) {
            wb1Var2 = wb1Var7;
        } else if (ub1VarU instanceof ad1) {
            wb1Var2 = wb1Var6;
        } else if (ub1VarU instanceof qd1) {
            wb1Var2 = wb1Var5;
        } else if (ub1VarU instanceof nc1) {
            wb1Var2 = wb1Var4;
        } else if (ub1VarU instanceof rc1) {
            wb1Var2 = wb1Var3;
        } else {
            if (!(ub1VarU instanceof xc1)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(ub1VarU.toString()));
            }
            wb1Var2 = obj;
        }
        if (wb1Var.equals(wb1.f14154d)) {
            mc1Var = mc1.G;
        } else if (!wb1Var.equals(wb1.f14156f)) {
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(wb1Var.f14158b));
        }
        String strZ2 = ak1Var.z();
        gc1 gc1Var = (gc1) ub1VarU;
        if (strZ2 == null) {
            throw new GeneralSecurityException("kekUri must be set");
        }
        if (gc1Var == null) {
            throw new GeneralSecurityException("dekParametersForNewKeys must be set");
        }
        if (gc1Var.a()) {
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        }
        if ((wb1Var2.equals(wb1Var7) && (gc1Var instanceof uc1)) || ((wb1Var2.equals(wb1Var6) && (gc1Var instanceof ad1)) || ((wb1Var2.equals(wb1Var5) && (gc1Var instanceof qd1)) || ((wb1Var2.equals(wb1Var4) && (gc1Var instanceof nc1)) || ((wb1Var2.equals(wb1Var3) && (gc1Var instanceof rc1)) || (wb1Var2.equals(obj) && (gc1Var instanceof xc1))))))) {
            return new id1(mc1Var, strZ2, wb1Var2, gc1Var);
        }
        String str = wb1Var2.f14158b;
        String strValueOf = String.valueOf(gc1Var);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + str.length() + 67 + 1);
        a4.a.u(sb2, "Cannot use parsing strategy ", str, " when new keys are picked according to ", strValueOf);
        sb2.append(".");
        throw new GeneralSecurityException(sb2.toString());
    }
}
