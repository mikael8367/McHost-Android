package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.hc;
import ic.v;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.spec.ECPoint;
import javax.crypto.KeyAgreement;
import l.c;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u6 implements t7, o8, h7, v7, m8, k8, xf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16873a;

    public /* synthetic */ u6(int i4) {
        this.f16873a = i4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h7
    public byte[] a(byte[] bArr, byte[] bArr2) {
        return g3.I(bArr, bArr2);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.o8
    public Object b(g3 g3Var) throws GeneralSecurityException {
        switch (this.f16873a) {
            case 2:
                return x6.a((m6) g3Var);
            case 3:
                return y6.b((k6) g3Var);
            case 4:
            case 5:
            case 6:
            case 7:
            default:
                p3 p3Var = p3.f16713d;
                d dVar = ((z7) g3Var).Y;
                z7.B0(dVar, p3Var);
                m3 m3Var = (m3) dVar.f34993e;
                b8.b(m3Var);
                b8.g(m3Var, (Integer) dVar.f34994f).b();
                return new k9();
            case 8:
                x8 x8Var = (x8) g3Var;
                if (x8Var.Y.f16206a == 32) {
                    return new b(x8Var);
                }
                throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
            case 9:
                x8 x8Var2 = (x8) g3Var;
                if (x8Var2.Y.f16206a != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                if (!hc.c(1)) {
                    throw new GeneralSecurityException("Cannot use AES-CMAC in FIPS-mode.");
                }
                Provider providerA = b8.A();
                if (providerA != null) {
                    try {
                        return i9.a(x8Var2, providerA);
                    } catch (GeneralSecurityException unused) {
                    }
                }
                return new i9();
            case 10:
                return new b((b9) g3Var);
            case 11:
                i9 i9Var = new i9();
                if (hc.b(2)) {
                    return i9Var;
                }
                throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t7
    public g3 c(d dVar) throws GeneralSecurityException {
        switch (this.f16873a) {
            case 0:
                String str = (String) dVar.f34990b;
                Integer num = (Integer) dVar.f34994f;
                if (!str.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to EciesProtoSerialization.parsePublicKey: ", str));
                }
                try {
                    ic icVarU = ic.u((f1) dVar.f34991c, p1.f16709a);
                    if (icVarU.t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    c6 c6VarC = t6.c((m3) dVar.f34993e, icVarU.y());
                    if (!c6VarC.f16277a.equals(a6.f16204e)) {
                        return j6.E0(c6VarC, new ECPoint(g3.v(icVarU.C().n()), g3.v(icVarU.s().n())), num);
                    }
                    if (icVarU.s().b() == 0) {
                        return j6.D0(c6VarC, d.a(icVarU.C().n()), num);
                    }
                    throw new GeneralSecurityException("Y must be empty for X25519 points");
                } catch (z1 | IllegalArgumentException unused) {
                    throw new GeneralSecurityException("Parsing EcdsaPublicKey failed");
                }
            case 1:
                String str2 = (String) dVar.f34990b;
                Integer num2 = (Integer) dVar.f34994f;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to EciesProtoSerialization.parsePrivateKey: ", str2));
                }
                try {
                    fc fcVarT = fc.t((f1) dVar.f34991c, p1.f16709a);
                    if (fcVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    ic icVarY = fcVarT.y();
                    if (icVarY.t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    c6 c6VarC2 = t6.c((m3) dVar.f34993e, icVarY.y());
                    return c6VarC2.f16277a.equals(a6.f16204e) ? d6.C0(j6.D0(c6VarC2, d.a(icVarY.C().n()), num2), new i7(d.a(fcVarT.z().n()), 3)) : d6.E0(j6.E0(c6VarC2, new ECPoint(g3.v(icVarY.C().n()), g3.v(icVarY.s().n())), num2), new i7(g3.v(fcVarT.z().n()), 2));
                } catch (z1 | IllegalArgumentException unused2) {
                    throw new GeneralSecurityException("Parsing EcdsaPrivateKey failed");
                }
            case 16:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
                }
                try {
                    r9 r9VarT = r9.t((f1) dVar.f34991c, p1.f16709a);
                    if (r9VarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    v6 v6VarB = a9.b();
                    v6VarB.j(r9VarT.y().b());
                    v6VarB.k(r9VarT.x().s());
                    v6VarB.f16905d = g3.R((m3) dVar.f34993e);
                    a9 a9VarH = v6VarB.h();
                    v6 v6Var = new v6(12);
                    v6Var.f16904c = null;
                    v6Var.f16905d = null;
                    v6Var.f16903b = a9VarH;
                    v6Var.f16904c = new i7(d.a(r9VarT.y().n()), 3);
                    v6Var.f16905d = (Integer) dVar.f34994f;
                    return v6Var.g();
                } catch (z1 | IllegalArgumentException unused3) {
                    throw new GeneralSecurityException("Parsing AesCmacKey failed");
                }
            default:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    sc scVarU = sc.u((f1) dVar.f34991c, p1.f16709a);
                    if (scVarU.t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    v vVarB = e9.b();
                    vVarB.f23813b = Integer.valueOf(scVarU.A().b());
                    vVarB.f23814c = Integer.valueOf(scVarU.z().s());
                    vVarB.f23815d = (d9) j9.f16546a.d(scVarU.z().v());
                    vVarB.f23816e = j9.a((m3) dVar.f34993e);
                    e9 e9VarI = vVarB.i();
                    v6 v6Var2 = new v6(14);
                    v6Var2.f16904c = null;
                    v6Var2.f16905d = null;
                    v6Var2.f16903b = e9VarI;
                    v6Var2.f16904c = new i7(d.a(scVarU.A().n()), 3);
                    v6Var2.f16905d = (Integer) dVar.f34994f;
                    return v6Var2.i();
                } catch (z1 | IllegalArgumentException unused4) {
                    throw new GeneralSecurityException("Parsing HmacKey failed");
                }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.xf
    public /* synthetic */ Object d(String str, Provider provider) {
        return provider == null ? KeyAgreement.getInstance(str) : KeyAgreement.getInstance(str, provider);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m8
    public v6 f(l3 l3Var) throws GeneralSecurityException {
        switch (this.f16873a) {
            case 7:
                return ((c8) l3Var).f16285a;
            case 13:
                a9 a9Var = (a9) l3Var;
                m3 m3VarT = g3.T(a9Var.f16208c);
                t9 t9VarW = u9.w();
                w9 w9VarU = x9.u();
                int i4 = a9Var.f16207b;
                w9VarU.f();
                ((x9) w9VarU.f16798b).zze = i4;
                x9 x9Var = (x9) w9VarU.d();
                t9VarW.f();
                u9.v((u9) t9VarW.f16798b, x9Var);
                int i10 = a9Var.f16206a;
                t9VarW.f();
                ((u9) t9VarW.f16798b).zzf = i10;
                return v6.e(((u9) t9VarW.d()).a(), m3VarT, "type.googleapis.com/google.crypto.tink.AesCmacKey");
            default:
                e9 e9Var = (e9) l3Var;
                m3 m3VarB = j9.b(e9Var.f16400c);
                vc vcVarX = wc.x();
                yc ycVarW = zc.w();
                int i11 = e9Var.f16399b;
                ycVarW.f();
                ((zc) ycVarW.f16798b).zzf = i11;
                tc tcVar = (tc) j9.f16546a.c(e9Var.f16401d);
                ycVarW.f();
                ((zc) ycVarW.f16798b).zze = tcVar.zza();
                zc zcVar = (zc) ycVarW.d();
                vcVarX.f();
                wc.v((wc) vcVarX.f16798b, zcVar);
                int i12 = e9Var.f16398a;
                vcVarX.f();
                ((wc) vcVarX.f16798b).zzg = i12;
                return v6.e(((wc) vcVarX.d()).a(), m3VarB, "type.googleapis.com/google.crypto.tink.HmacKey");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.k8
    public l3 g(v6 v6Var) throws GeneralSecurityException {
        switch (this.f16873a) {
            case 15:
                String str = (String) v6Var.f16904c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ", str));
                }
                try {
                    u9 u9VarT = u9.t((f1) v6Var.f16903b, p1.f16709a);
                    v6 v6VarB = a9.b();
                    v6VarB.j(u9VarT.s());
                    v6VarB.k(u9VarT.x().s());
                    v6VarB.f16905d = g3.R((m3) v6Var.f16905d);
                    return v6VarB.h();
                } catch (z1 e10) {
                    throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e10);
                }
            default:
                String str2 = (String) v6Var.f16904c;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to HmacProtoSerialization.parseParameters: ", str2));
                }
                try {
                    wc wcVarT = wc.t((f1) v6Var.f16903b, p1.f16709a);
                    if (wcVarT.w() != 0) {
                        throw new GeneralSecurityException(c.e(wcVarT.w(), "Parsing HmacParameters failed: unknown Version "));
                    }
                    v vVarB = e9.b();
                    vVarB.f23813b = Integer.valueOf(wcVarT.s());
                    vVarB.f23814c = Integer.valueOf(wcVarT.z().s());
                    vVarB.f23815d = (d9) j9.f16546a.d(wcVarT.z().v());
                    vVarB.f23816e = j9.a((m3) v6Var.f16905d);
                    return vVarB.i();
                } catch (z1 e11) {
                    throw new GeneralSecurityException("Parsing HmacParameters failed: ", e11);
                }
        }
    }

    public u6(k3 k3Var, int i4) {
        this.f16873a = 21;
    }

    public u6(byte[] bArr, byte[] bArr2) {
        this.f16873a = 4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.o8
    public d b(g3 g3Var) {
        switch (this.f16873a) {
            case 6:
                p3 p3Var = p3.f16713d;
                d dVar = ((z7) g3Var).Y;
                z7.B0(dVar, p3Var);
                return dVar;
            case 14:
                x8 x8Var = (x8) g3Var;
                q9 q9VarW = r9.w();
                a9 a9Var = x8Var.Y;
                w9 w9VarU = x9.u();
                int i4 = a9Var.f16207b;
                w9VarU.f();
                ((x9) w9VarU.f16798b).zze = i4;
                x9 x9Var = (x9) w9VarU.d();
                q9VarW.f();
                r9.v((r9) q9VarW.f16798b, x9Var);
                byte[] bArrB = ((d) x8Var.Z.f16515b).b();
                i1 i1VarF = f1.f(bArrB, 0, bArrB.length);
                q9VarW.f();
                r9.u((r9) q9VarW.f16798b, i1VarF);
                return d.t("type.googleapis.com/google.crypto.tink.AesCmacKey", ((r9) q9VarW.d()).a(), e3.C, g3.T(x8Var.Y.f16208c), x8Var.f16955b0);
            default:
                b9 b9Var = (b9) g3Var;
                rc rcVarX = sc.x();
                e9 e9Var = b9Var.Y;
                yc ycVarW = zc.w();
                int i10 = e9Var.f16399b;
                ycVarW.f();
                ((zc) ycVarW.f16798b).zzf = i10;
                tc tcVar = (tc) j9.f16546a.c(e9Var.f16401d);
                ycVarW.f();
                ((zc) ycVarW.f16798b).zze = tcVar.zza();
                zc zcVar = (zc) ycVarW.d();
                rcVarX.f();
                sc.w((sc) rcVarX.f16798b, zcVar);
                byte[] bArrB2 = ((d) b9Var.Z.f16515b).b();
                i1 i1VarF2 = f1.f(bArrB2, 0, bArrB2.length);
                rcVarX.f();
                sc.v((sc) rcVarX.f16798b, i1VarF2);
                return d.t("type.googleapis.com/google.crypto.tink.HmacKey", ((sc) rcVarX.d()).a(), e3.C, j9.b(b9Var.Y.f16400c), b9Var.f16261b0);
        }
    }
}
