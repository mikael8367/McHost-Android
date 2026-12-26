package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.common.api.internal.n;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import we.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l8 f16596a = new l8(i6.class, new m5(14));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j8 f16597b = new j8("type.googleapis.com/google.crypto.tink.HpkePrivateKey", new m5(16));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w7 f16598c = new w7(m6.class, new m5(15));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u7 f16599d = new u7("type.googleapis.com/google.crypto.tink.HpkePublicKey", new m5(18));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w7 f16600e = new w7(k6.class, new m5(17));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u7 f16601f = new u7("type.googleapis.com/google.crypto.tink.HpkePrivateKey", new m5(19));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final n f16602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f16603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final n f16604i;

    static {
        f fVarB = n.b();
        fVarB.v(cd.DHKEM_P256_HKDF_SHA256, h6.f16473d);
        fVarB.v(cd.DHKEM_P384_HKDF_SHA384, h6.f16474e);
        fVarB.v(cd.DHKEM_P521_HKDF_SHA512, h6.f16475f);
        fVarB.v(cd.DHKEM_X25519_HKDF_SHA256, h6.f16476g);
        fVarB.v(cd.X_WING, h6.f16477h);
        f16602g = fVarB.o();
        f fVarB2 = n.b();
        fVarB2.v(dd.HKDF_SHA256, g6.f16455d);
        fVarB2.v(dd.HKDF_SHA384, g6.f16456e);
        fVarB2.v(dd.HKDF_SHA512, g6.f16457f);
        f16603h = fVarB2.o();
        f fVarB3 = n.b();
        fVarB3.v(bd.AES_128_GCM, f6.f16428d);
        fVarB3.v(bd.AES_256_GCM, f6.f16429e);
        fVarB3.v(bd.CHACHA20_POLY1305, f6.f16430f);
        f16604i = fVarB3.o();
    }

    public static d a(h6 h6Var, byte[] bArr) throws GeneralSecurityException {
        int i4;
        BigInteger bigIntegerV = g3.v(bArr);
        byte[] bArr2 = d7.f16311a;
        if (h6Var == h6.f16476g) {
            i4 = 32;
        } else if (h6Var == h6.f16473d) {
            i4 = 65;
        } else if (h6Var == h6.f16474e) {
            i4 = 97;
        } else if (h6Var == h6.f16475f) {
            i4 = 133;
        } else {
            if (h6Var != h6.f16477h) {
                throw new GeneralSecurityException("Unrecognized HPKE KEM identifier");
            }
            i4 = 1216;
        }
        return d.a(g3.F(bigIntegerV, i4));
    }

    public static m3 b(e3 e3Var) {
        if (e3Var.equals(e3.f16377x0)) {
            return m3.f16644e;
        }
        if (e3Var.equals(e3.f16375v0)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.f16376w0)) {
            return m3.f16645f;
        }
        throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(e3Var)));
    }

    public static i6 c(m3 m3Var, jd jdVar) {
        e3 e3Var;
        m mVarB = i6.b();
        if (m3Var.equals(m3.f16644e)) {
            e3Var = e3.f16377x0;
        } else if (m3Var.equals(m3.f16642c)) {
            e3Var = e3.f16375v0;
        } else {
            if (!m3Var.equals(m3.f16645f) && !m3Var.equals(m3.f16643d)) {
                throw new GeneralSecurityException("unknown variant: ".concat(String.valueOf(m3Var)));
            }
            e3Var = e3.f16376w0;
        }
        mVarB.f35034d = e3Var;
        mVarB.f35031a = (h6) f16602g.d(jdVar.x());
        mVarB.f35032b = (g6) f16603h.d(jdVar.w());
        mVarB.f35033c = (f6) f16604i.d(jdVar.s());
        return mVarB.v();
    }

    public static qd d(m6 m6Var) {
        pd pdVarZ = qd.z();
        pdVarZ.f();
        ((qd) pdVarZ.f16798b).zzf = 0;
        jd jdVarE = e(m6Var.Y);
        pdVarZ.f();
        qd.x((qd) pdVarZ.f16798b, jdVarE);
        byte[] bArrB = m6Var.Z.b();
        i1 i1VarF = f1.f(bArrB, 0, bArrB.length);
        pdVarZ.f();
        qd.w((qd) pdVarZ.f16798b, i1VarF);
        return (qd) pdVarZ.d();
    }

    public static jd e(i6 i6Var) {
        id idVarY = jd.y();
        cd cdVar = (cd) f16602g.c(i6Var.f16507a);
        idVarY.f();
        ((jd) idVarY.f16798b).zze = cdVar.zza();
        dd ddVar = (dd) f16603h.c(i6Var.f16508b);
        idVarY.f();
        ((jd) idVarY.f16798b).zzf = ddVar.zza();
        bd bdVar = (bd) f16604i.c(i6Var.f16509c);
        idVarY.f();
        ((jd) idVarY.f16798b).zzg = bdVar.zza();
        return (jd) idVarY.d();
    }
}
