package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.rb1;
import ic.v;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Provider;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import l.c;
import v7.n;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m5 implements m8, t7, v7, o8, k8, s8, b3, w6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16649a;

    public /* synthetic */ m5(int i4) {
        this.f16649a = i4;
    }

    public static Cipher h() {
        try {
            Cipher cipher = (Cipher) n5.f16664a.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
        } catch (IllegalStateException e10) {
            throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.b3
    public Object a(rb1 rb1Var, Class cls) throws GeneralSecurityException {
        if (cls.equals(c3.class)) {
            return cls.cast(b8.r(rb1Var, new m5(20)));
        }
        if (cls.equals(d3.class)) {
            return cls.cast(g3.s(rb1Var, new m5(22)));
        }
        throw new GeneralSecurityException("HybridConfigurationV1 can only create HybridEncrypt and HybridDecrypt primitives");
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.o8
    public Object b(g3 g3Var) throws GeneralSecurityException {
        switch (this.f16649a) {
            case 4:
                r5 r5Var = (r5) g3Var;
                s5.a(r5Var.Y);
                return new pf(((d) r5Var.Z.f16515b).b(), r5Var.f16770a0);
            case 5:
                p3 p3Var = p3.f16713d;
                d dVar = ((z7) g3Var).Y;
                z7.B0(dVar, p3Var);
                m3 m3Var = (m3) dVar.f34993e;
                b8.b(m3Var);
                b8.g(m3Var, (Integer) dVar.f34994f).b();
                return new x5();
            case 11:
                return qf.a((j6) g3Var);
            case 12:
                return rf.b((d6) g3Var);
            case 23:
                p3 p3Var2 = p3.f16713d;
                d dVar2 = ((z7) g3Var).Y;
                z7.B0(dVar2, p3Var2);
                return new c7((d3) s7.f16812d.a(d3.class, (String) dVar2.f34990b).a((f1) dVar2.f34991c), b8.g((m3) dVar2.f34993e, (Integer) dVar2.f34994f).b());
            default:
                p3 p3Var3 = p3.f16713d;
                d dVar3 = ((z7) g3Var).Y;
                z7.B0(dVar3, p3Var3);
                b8.g((m3) dVar3.f34993e, (Integer) dVar3.f34994f).b();
                return new x6();
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t7
    public g3 c(d dVar) throws GeneralSecurityException {
        switch (this.f16649a) {
            case 1:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
                }
                try {
                    hf hfVarT = hf.t((f1) dVar.f34991c, p1.f16709a);
                    if (hfVarT.s() == 0) {
                        return y4.C0(g3.P((m3) dVar.f34993e), new i7(d.a(hfVarT.w().n()), 3), (Integer) dVar.f34994f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (z1 unused) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
                }
            case 8:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
                }
                try {
                    kb kbVarT = kb.t((f1) dVar.f34991c, p1.f16709a);
                    if (kbVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    f fVarB = t5.b();
                    fVarB.t(kbVarT.w().b());
                    fVarB.f16407c = w5.a((m3) dVar.f34993e);
                    t5 t5VarQ = fVarB.q();
                    v6 v6Var = new v6(11);
                    v6Var.f16904c = null;
                    v6Var.f16905d = null;
                    v6Var.f16903b = t5VarQ;
                    v6Var.f16904c = new i7(d.a(kbVarT.w().n()), 3);
                    v6Var.f16905d = (Integer) dVar.f34994f;
                    return v6Var.d();
                } catch (z1 unused2) {
                    throw new GeneralSecurityException("Parsing AesSivKey failed");
                }
            case 18:
                String str = (String) dVar.f34990b;
                if (!str.equals("type.googleapis.com/google.crypto.tink.HpkePublicKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to HpkeProtoSerialization.parsePublicKey: ", str));
                }
                try {
                    qd qdVarU = qd.u((f1) dVar.f34991c, p1.f16709a);
                    if (qdVarU.t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    i6 i6VarC = l6.c((m3) dVar.f34993e, qdVarU.y());
                    return m6.C0(i6VarC, l6.a(i6VarC.f16507a, qdVarU.B().n()), (Integer) dVar.f34994f);
                } catch (z1 unused3) {
                    throw new GeneralSecurityException("Parsing HpkePublicKey failed");
                }
            default:
                String str2 = (String) dVar.f34990b;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to HpkeProtoSerialization.parsePrivateKey: ", str2));
                }
                try {
                    nd ndVarT = nd.t((f1) dVar.f34991c, p1.f16709a);
                    if (ndVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    qd qdVarY = ndVarT.y();
                    if (qdVarY.t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    i6 i6VarC2 = l6.c((m3) dVar.f34993e, qdVarY.y());
                    h6 h6Var = i6VarC2.f16507a;
                    return k6.C0(m6.C0(i6VarC2, l6.a(h6Var, qdVarY.B().n()), (Integer) dVar.f34994f), new i7(d.a(g3.F(g3.v(ndVarT.z().n()), d7.c(h6Var))), 3));
                } catch (z1 unused4) {
                    throw new GeneralSecurityException("Parsing HpkePrivateKey failed");
                }
        }
    }

    public Object d() throws GeneralSecurityException {
        HashSet hashSet = new HashSet();
        v vVarB = g4.b();
        vVarB.k();
        vVarB.l(16);
        vVarB.m();
        e3 e3Var = e3.T;
        vVarB.f23816e = e3Var;
        hashSet.add(vVarB.h());
        v vVarB2 = g4.b();
        vVarB2.k();
        vVarB2.l(32);
        vVarB2.m();
        vVarB2.f23816e = e3Var;
        hashSet.add(vVarB2.h());
        n nVarB = a4.b();
        nVarB.w(16);
        nVarB.y(32);
        nVarB.E(16);
        nVarB.B(16);
        e3 e3Var2 = e3.L;
        nVarB.f34147e = e3Var2;
        e3 e3Var3 = e3.I;
        nVarB.f34148f = e3Var3;
        hashSet.add(nVarB.s());
        n nVarB2 = a4.b();
        nVarB2.w(32);
        nVarB2.y(32);
        nVarB2.E(32);
        nVarB2.B(16);
        nVarB2.f34147e = e3Var2;
        nVarB2.f34148f = e3Var3;
        hashSet.add(nVarB2.s());
        hashSet.add(new a5(e3.f16368o0));
        f fVarB = t5.b();
        fVarB.t(64);
        fVarB.f16407c = e3.f16371r0;
        hashSet.add(fVarB.q());
        return Collections.unmodifiableSet(hashSet);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.s8
    public Object e(i3 i3Var) throws GeneralSecurityException {
        switch (this.f16649a) {
            case 20:
                g3 g3VarA = i3Var.a();
                if (g3VarA instanceof j6) {
                    return qf.a((j6) g3VarA);
                }
                if (g3VarA instanceof m6) {
                    return x6.a((m6) g3VarA);
                }
                throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(g3VarA.getClass())));
            default:
                g3 g3VarA2 = i3Var.a();
                if (g3VarA2 instanceof d6) {
                    return rf.b((d6) g3VarA2);
                }
                if (g3VarA2 instanceof k6) {
                    return y6.b((k6) g3VarA2);
                }
                throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(g3VarA2.getClass())));
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m8
    public v6 f(l3 l3Var) throws GeneralSecurityException {
        switch (this.f16649a) {
            case 0:
                return v6.e(kf.u().a(), g3.S(((a5) l3Var).f16200a), "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
            case 7:
                t5 t5Var = (t5) l3Var;
                e3 e3Var = t5Var.f16830b;
                Map map = w5.f16926e;
                if (!map.containsKey(e3Var)) {
                    throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
                }
                m3 m3Var = (m3) map.get(e3Var);
                mb mbVarW = nb.w();
                int i4 = t5Var.f16829a;
                mbVarW.f();
                ((nb) mbVarW.f16798b).zze = i4;
                return v6.e(((nb) mbVarW.d()).a(), m3Var, "type.googleapis.com/google.crypto.tink.AesSivKey");
            case 14:
                i6 i6Var = (i6) l3Var;
                m3 m3VarB = l6.b(i6Var.f16510d);
                fd fdVarU = gd.u();
                jd jdVarE = l6.e(i6Var);
                fdVarU.f();
                gd.t((gd) fdVarU.f16798b, jdVarE);
                return v6.e(((gd) fdVarU.d()).a(), m3VarB, "type.googleapis.com/google.crypto.tink.HpkePrivateKey");
            default:
                c6 c6Var = (c6) l3Var;
                m3 m3VarB2 = t6.b(c6Var.f16280d);
                yb ybVarS = zb.s();
                cc ccVarE = t6.e(c6Var);
                ybVarS.f();
                zb.u((zb) ybVarS.f16798b, ccVarE);
                return v6.e(((zb) ybVarS.d()).a(), m3VarB2, "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.k8
    public l3 g(v6 v6Var) throws GeneralSecurityException {
        switch (this.f16649a) {
            case 6:
                String str = (String) v6Var.f16904c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to AesSivParameters.parseParameters: ", str));
                }
                try {
                    nb nbVarT = nb.t((f1) v6Var.f16903b, p1.f16709a);
                    if (nbVarT.v() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    f fVarB = t5.b();
                    fVarB.t(nbVarT.s());
                    fVarB.f16407c = w5.a((m3) v6Var.f16905d);
                    return fVarB.q();
                } catch (z1 e10) {
                    throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e10);
                }
            case 16:
                String str2 = (String) v6Var.f16904c;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.HpkePrivateKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to HpkeProtoSerialization.parseParameters: ", str2));
                }
                try {
                    return l6.c((m3) v6Var.f16905d, gd.s((f1) v6Var.f16903b, p1.f16709a).v());
                } catch (z1 e11) {
                    throw new GeneralSecurityException("Parsing HpkeParameters failed: ", e11);
                }
            default:
                String str3 = (String) v6Var.f16904c;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to EciesProtoSerialization.parseParameters: ", str3));
                }
                try {
                    return t6.c((m3) v6Var.f16905d, zb.t((f1) v6Var.f16903b, p1.f16709a).v());
                } catch (z1 e12) {
                    throw new GeneralSecurityException("Parsing EciesParameters failed: ", e12);
                }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.w6
    public byte[] i(byte[] bArr, byte[] bArr2, byte[] bArr3, int i4, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != 32) {
            throw new InvalidAlgorithmParameterException("Unexpected key length: 32");
        }
        if (!f5.d()) {
            return new i5(bArr, 0).k(ByteBuffer.wrap(Arrays.copyOfRange(bArr3, i4, bArr3.length)), bArr2, bArr4);
        }
        Provider provider = f5.c().getProvider();
        if (!hc.c(1)) {
            throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
        }
        if (bArr.length != 32) {
            throw new InvalidKeyException("The key length in bytes must be 32.");
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "ChaCha20");
        if (bArr3 == null) {
            throw new NullPointerException("ciphertext is null");
        }
        if (bArr2.length != 12) {
            throw new GeneralSecurityException("nonce length must be 12 bytes.");
        }
        if (bArr3.length < i4 + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
        Cipher cipher = Cipher.getInstance("ChaCha20-Poly1305", provider);
        cipher.init(2, secretKeySpec, ivParameterSpec);
        if (bArr4.length != 0) {
            cipher.updateAAD(bArr4);
        }
        return cipher.doFinal(bArr3, i4, bArr3.length - i4);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.w6, com.google.android.gms.internal.p000firebaseauthapi.s6
    public int zza() {
        return 32;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.w6
    public byte[] zzc() {
        return d7.f16320k;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v7, com.google.android.gms.internal.p000firebaseauthapi.o8
    public d b(g3 g3Var) throws GeneralSecurityException {
        switch (this.f16649a) {
            case 2:
                y4 y4Var = (y4) g3Var;
                gf gfVarV = hf.v();
                byte[] bArrB = ((d) y4Var.Z.f16515b).b();
                i1 i1VarF = f1.f(bArrB, 0, bArrB.length);
                gfVarV.f();
                hf.u((hf) gfVarV.f16798b, i1VarF);
                return d.t("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((hf) gfVarV.d()).a(), e3.C, g3.S(y4Var.Y.f16200a), y4Var.f16973b0);
            case 9:
                r5 r5Var = (r5) g3Var;
                jb jbVarV = kb.v();
                byte[] bArrB2 = ((d) r5Var.Z.f16515b).b();
                i1 i1VarF2 = f1.f(bArrB2, 0, bArrB2.length);
                jbVarV.f();
                kb.u((kb) jbVarV.f16798b, i1VarF2);
                i1 i1VarA = ((kb) jbVarV.d()).a();
                e3 e3Var = e3.C;
                e3 e3Var2 = r5Var.Y.f16830b;
                Map map = w5.f16926e;
                if (map.containsKey(e3Var2)) {
                    return d.t("type.googleapis.com/google.crypto.tink.AesSivKey", i1VarA, e3Var, (m3) map.get(e3Var2), r5Var.f16771b0);
                }
                throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var2)));
            case 15:
                m6 m6Var = (m6) g3Var;
                return d.t("type.googleapis.com/google.crypto.tink.HpkePublicKey", l6.d(m6Var).a(), e3.E, l6.b(m6Var.Y.f16510d), m6Var.f16651b0);
            case 17:
                k6 k6Var = (k6) g3Var;
                md mdVarX = nd.x();
                mdVarX.f();
                ((nd) mdVarX.f16798b).zzf = 0;
                qd qdVarD = l6.d(k6Var.Y);
                mdVarX.f();
                nd.w((nd) mdVarX.f16798b, qdVarD);
                byte[] bArrB3 = ((d) k6Var.Z.f16515b).b();
                i1 i1VarF3 = f1.f(bArrB3, 0, bArrB3.length);
                mdVarX.f();
                nd.v((nd) mdVarX.f16798b, i1VarF3);
                return d.t("type.googleapis.com/google.crypto.tink.HpkePrivateKey", ((nd) mdVarX.d()).a(), e3.D, l6.b(k6Var.Y.Y.f16510d), k6Var.Y());
            case 27:
                j6 j6Var = (j6) g3Var;
                return d.t("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey", t6.d(j6Var).a(), e3.E, t6.b(j6Var.Y.f16280d), j6Var.f16540c0);
            default:
                d6 d6Var = (d6) g3Var;
                ec ecVarX = fc.x();
                ecVarX.f();
                ((fc) ecVarX.f16798b).zzf = 0;
                ic icVarD = t6.d(d6Var.Y);
                ecVarX.f();
                fc.w((fc) ecVarX.f16798b, icVarD);
                c6 c6Var = d6Var.Y.Y;
                if (c6Var.f16277a.equals(a6.f16204e)) {
                    byte[] bArrB4 = ((d) d6Var.f16310a0.f16515b).b();
                    i1 i1VarF4 = f1.f(bArrB4, 0, bArrB4.length);
                    ecVarX.f();
                    fc.v((fc) ecVarX.f16798b, i1VarF4);
                } else {
                    byte[] bArrF = g3.F((BigInteger) d6Var.Z.f16515b, t6.a(c6Var.f16277a));
                    i1 i1VarF5 = f1.f(bArrF, 0, bArrF.length);
                    ecVarX.f();
                    fc.v((fc) ecVarX.f16798b, i1VarF5);
                }
                return d.t("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey", ((fc) ecVarX.d()).a(), e3.D, t6.b(c6Var.f16280d), d6Var.Y());
        }
    }
}
