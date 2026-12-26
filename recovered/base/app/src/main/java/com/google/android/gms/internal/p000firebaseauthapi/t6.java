package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.n;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l8 f16831a = new l8(c6.class, new m5(26));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j8 f16832b = new j8("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new m5(28));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w7 f16833c = new w7(j6.class, new m5(27));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u7 f16834d = new u7("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", new u6(0));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w7 f16835e = new w7(d6.class, new m5(29));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u7 f16836f = new u7("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", new u6(1));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f16837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f16838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f16839i;

    static {
        f fVarB = n.b();
        fVarB.v(tc.SHA1, z5.f17014b);
        fVarB.v(tc.SHA224, z5.f17015c);
        fVarB.v(tc.SHA256, z5.f17016d);
        fVarB.v(tc.SHA384, z5.f17017e);
        fVarB.v(tc.SHA512, z5.f17018f);
        f16837g = fVarB.o();
        f fVarB2 = n.b();
        fVarB2.v(nc.NIST_P256, a6.f16201b);
        fVarB2.v(nc.NIST_P384, a6.f16202c);
        fVarB2.v(nc.NIST_P521, a6.f16203d);
        fVarB2.v(nc.CURVE25519, a6.f16204e);
        f16838h = fVarB2.o();
        f fVarB3 = n.b();
        fVarB3.v(wb.UNCOMPRESSED, b6.f16227c);
        fVarB3.v(wb.COMPRESSED, b6.f16226b);
        fVarB3.v(wb.DO_NOT_USE_CRUNCHY_UNCOMPRESSED, b6.f16228d);
        f16839i = fVarB3.o();
    }

    public static int a(a6 a6Var) {
        if (a6.f16201b.equals(a6Var)) {
            return 33;
        }
        if (a6.f16202c.equals(a6Var)) {
            return 49;
        }
        if (a6.f16203d.equals(a6Var)) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(String.valueOf(a6Var)));
    }

    public static m3 b(e3 e3Var) {
        if (e3Var.equals(e3.f16374u0)) {
            return m3.f16644e;
        }
        if (e3Var.equals(e3.f16372s0)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.f16373t0)) {
            return m3.f16645f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(e3Var)));
    }

    public static c6 c(m3 m3Var, cc ccVar) {
        e3 e3Var;
        vd vdVarS = wd.s();
        vdVarS.i(ccVar.w().v().B());
        vdVarS.j(4);
        vdVarS.h(ccVar.w().v().A());
        wd wdVar = (wd) vdVarS.d();
        v7.n nVarB = c6.b();
        if (m3Var.equals(m3.f16644e)) {
            e3Var = e3.f16374u0;
        } else if (m3Var.equals(m3.f16642c)) {
            e3Var = e3.f16372s0;
        } else {
            if (!m3Var.equals(m3.f16645f) && !m3Var.equals(m3.f16643d)) {
                throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(m3Var)));
            }
            e3Var = e3.f16373t0;
        }
        nVarB.f34147e = e3Var;
        nVarB.f34143a = (a6) f16838h.d(ccVar.z().x());
        nVarB.f34144b = (z5) f16837g.d(ccVar.z().y());
        nVarB.x(b8.n(wdVar.c()));
        d dVarA = d.a(ccVar.z().z().n());
        if (dVarA.f16300a.length == 0) {
            nVarB.f34148f = null;
        } else {
            nVarB.f34148f = dVarA;
        }
        if (!ccVar.z().x().equals(nc.CURVE25519)) {
            nVarB.f34145c = (b6) f16839i.d(ccVar.s());
        } else if (!ccVar.s().equals(wb.COMPRESSED)) {
            throw new GeneralSecurityException("For CURVE25519 EcPointFormat must be compressed");
        }
        return nVarB.t();
    }

    public static ic d(j6 j6Var) {
        c6 c6Var = j6Var.Y;
        if (c6Var.f16277a.equals(a6.f16204e)) {
            hc hcVarA = ic.A();
            hcVarA.f();
            ((ic) hcVarA.f16798b).zzf = 0;
            cc ccVarE = e(c6Var);
            hcVarA.f();
            ic.x((ic) hcVarA.f16798b, ccVarE);
            byte[] bArrB = j6Var.f16538a0.b();
            i1 i1VarF = f1.f(bArrB, 0, bArrB.length);
            hcVarA.f();
            ic.w((ic) hcVarA.f16798b, i1VarF);
            i1 i1Var = f1.f16410b;
            hcVarA.f();
            ic.z((ic) hcVarA.f16798b, i1Var);
            return (ic) hcVarA.d();
        }
        int iA = a(c6Var.f16277a);
        ECPoint eCPoint = j6Var.Z;
        if (eCPoint == null) {
            throw new GeneralSecurityException("NistCurvePoint was null for NIST curve");
        }
        hc hcVarA2 = ic.A();
        hcVarA2.f();
        ((ic) hcVarA2.f16798b).zzf = 0;
        cc ccVarE2 = e(c6Var);
        hcVarA2.f();
        ic.x((ic) hcVarA2.f16798b, ccVarE2);
        byte[] bArrF = g3.F(eCPoint.getAffineX(), iA);
        i1 i1VarF2 = f1.f(bArrF, 0, bArrF.length);
        hcVarA2.f();
        ic.w((ic) hcVarA2.f16798b, i1VarF2);
        byte[] bArrF2 = g3.F(eCPoint.getAffineY(), iA);
        i1 i1VarF3 = f1.f(bArrF2, 0, bArrF2.length);
        hcVarA2.f();
        ic.z((ic) hcVarA2.f16798b, i1VarF3);
        return (ic) hcVarA2.d();
    }

    public static cc e(c6 c6Var) {
        kc kcVarS = lc.s();
        nc ncVar = (nc) f16838h.c(c6Var.f16277a);
        kcVarS.f();
        ((lc) kcVarS.f16798b).zze = ncVar.zza();
        tc tcVar = (tc) f16837g.c(c6Var.f16278b);
        kcVarS.f();
        ((lc) kcVarS.f16798b).zzf = tcVar.zza();
        d dVar = c6Var.f16282f;
        if (dVar != null && dVar.f16300a.length > 0) {
            byte[] bArrB = dVar.b();
            i1 i1VarF = f1.f(bArrB, 0, bArrB.length);
            kcVarS.f();
            lc.t((lc) kcVarS.f16798b, i1VarF);
        }
        lc lcVar = (lc) kcVarS.d();
        try {
            wd wdVarU = wd.u(b8.N(c6Var.f16281e), p1.f16709a);
            ub ubVarS = vb.s();
            vd vdVarS = wd.s();
            vdVarS.i(wdVarU.B());
            vdVarS.j(2);
            vdVarS.h(wdVarU.A());
            wd wdVar = (wd) vdVarS.d();
            ubVarS.f();
            vb.t((vb) ubVarS.f16798b, wdVar);
            vb vbVar = (vb) ubVarS.d();
            b6 b6Var = c6Var.f16279c;
            if (b6Var == null) {
                b6Var = b6.f16226b;
            }
            bc bcVarX = cc.x();
            bcVarX.f();
            cc.v((cc) bcVarX.f16798b, lcVar);
            bcVarX.f();
            cc.t((cc) bcVarX.f16798b, vbVar);
            wb wbVar = (wb) f16839i.c(b6Var);
            bcVarX.f();
            ((cc) bcVarX.f16798b).zzh = wbVar.zza();
            return (cc) bcVarX.d();
        } catch (z1 e10) {
            throw new GeneralSecurityException("Parsing EciesParameters failed: ", e10);
        }
    }
}
