package com.google.android.gms.internal.p000firebaseauthapi;

import af.y2;
import com.google.android.gms.internal.ads.bc0;
import ic.v;
import java.security.GeneralSecurityException;
import l.c;
import v7.n;
import we.d;
import we.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u4 implements v7, k8, t7, o8, m8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16872a;

    public /* synthetic */ u4(int i4) {
        this.f16872a = i4;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v7, com.google.android.gms.internal.p000firebaseauthapi.o8
    public d b(g3 g3Var) throws GeneralSecurityException {
        switch (this.f16872a) {
            case 0:
                t4 t4Var = (t4) g3Var;
                qe qeVarV = re.v();
                ue ueVarX = g3.X(t4Var.Y);
                qeVarV.f();
                re.u((re) qeVarV.f16798b, ueVarX);
                return d.t("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((re) qeVarV.d()).a(), e3.F, g3.p(t4Var.Y.f16803a), t4Var.f16828a0);
            case 6:
                w3 w3Var = (w3) g3Var;
                z9 z9VarW = aa.w();
                fa faVarV = ga.v();
                la laVarU = ma.u();
                int i4 = w3Var.Y.f16196c;
                laVarU.f();
                ((ma) laVarU.f16798b).zze = i4;
                ma maVar = (ma) laVarU.d();
                faVarV.f();
                ga.u((ga) faVarV.f16798b, maVar);
                byte[] bArrB = ((d) w3Var.Z.f16515b).b();
                i1 i1VarF = f1.f(bArrB, 0, bArrB.length);
                faVarV.f();
                ga.t((ga) faVarV.f16798b, i1VarF);
                ga gaVar = (ga) faVarV.d();
                z9VarW.f();
                aa.u((aa) z9VarW.f16798b, gaVar);
                rc rcVarX = sc.x();
                a4 a4Var = w3Var.Y;
                zc zcVarW = g3.W(a4Var);
                rcVarX.f();
                sc.w((sc) rcVarX.f16798b, zcVarW);
                byte[] bArrB2 = ((d) w3Var.f16917a0.f16515b).b();
                i1 i1VarF2 = f1.f(bArrB2, 0, bArrB2.length);
                rcVarX.f();
                sc.v((sc) rcVarX.f16798b, i1VarF2);
                sc scVar = (sc) rcVarX.d();
                z9VarW.f();
                aa.v((aa) z9VarW.f16798b, scVar);
                return d.t("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((aa) z9VarW.d()).a(), e3.C, g3.L(a4Var.f16198e), w3Var.f16919c0);
            case 10:
                b4 b4Var = (b4) g3Var;
                oa oaVarW = pa.w();
                va vaVarZ = b8.Z(b4Var.Y);
                oaVarW.f();
                pa.v((pa) oaVarW.f16798b, vaVarZ);
                byte[] bArrB3 = ((d) b4Var.Z.f16515b).b();
                i1 i1VarF3 = f1.f(bArrB3, 0, bArrB3.length);
                oaVarW.f();
                pa.u((pa) oaVarW.f16798b, i1VarF3);
                return d.t("type.googleapis.com/google.crypto.tink.AesEaxKey", ((pa) oaVarW.d()).a(), e3.C, b8.T(b4Var.Y.f16308d), b4Var.f16224b0);
            case 16:
                e4 e4Var = (e4) g3Var;
                g3.a0(e4Var.Y);
                xa xaVarV = ya.v();
                byte[] bArrB4 = ((d) e4Var.Z.f16515b).b();
                i1 i1VarF4 = f1.f(bArrB4, 0, bArrB4.length);
                xaVarV.f();
                ya.u((ya) xaVarV.f16798b, i1VarF4);
                return d.t("type.googleapis.com/google.crypto.tink.AesGcmKey", ((ya) xaVarV.d()).a(), e3.C, g3.O(e4Var.Y.f16453d), e4Var.f16383b0);
            case 18:
                h4 h4Var = (h4) g3Var;
                db dbVarV = eb.v();
                byte[] bArrB5 = ((d) h4Var.Z.f16515b).b();
                i1 i1VarF5 = f1.f(bArrB5, 0, bArrB5.length);
                dbVarV.f();
                eb.u((eb) dbVarV.f16798b, i1VarF5);
                return d.t("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((eb) dbVarV.d()).a(), e3.C, b8.W(h4Var.Y.f16536b), h4Var.f16471b0);
            case 22:
                k4 k4Var = (k4) g3Var;
                pb pbVarV = qb.v();
                byte[] bArrB6 = ((d) k4Var.Z.f16515b).b();
                i1 i1VarF6 = f1.f(bArrB6, 0, bArrB6.length);
                pbVarV.f();
                qb.u((qb) pbVarV.f16798b, i1VarF6);
                return d.t("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((qb) pbVarV.d()).a(), e3.C, g3.Q(k4Var.Y.f16648a), k4Var.f16571b0);
            default:
                w4 w4Var = (w4) g3Var;
                xe xeVarW = ye.w();
                byte[] bArrB7 = ((d) w4Var.Z.f16515b).b();
                i1 i1VarF7 = f1.f(bArrB7, 0, bArrB7.length);
                xeVarW.f();
                ye.u((ye) xeVarW.f16798b, i1VarF7);
                df dfVarU = ef.u();
                x4 x4Var = w4Var.Y;
                int i10 = x4Var.f16950b;
                dfVarU.f();
                ((ef) dfVarU.f16798b).zze = i10;
                ef efVar = (ef) dfVarU.d();
                xeVarW.f();
                ye.v((ye) xeVarW.f16798b, efVar);
                return d.t("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((ye) xeVarW.d()).a(), e3.C, b8.Y(x4Var.f16949a), w4Var.f16921b0);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t7
    public g3 c(d dVar) throws GeneralSecurityException {
        e3 e3Var;
        switch (this.f16872a) {
            case 2:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                }
                try {
                    re reVarT = re.t((f1) dVar.f34991c, p1.f16709a);
                    if (reVarT.s() != 0) {
                        throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got ".concat(String.valueOf(reVarT)));
                    }
                    ue ueVarW = reVarT.w();
                    m3 m3Var = (m3) dVar.f34993e;
                    m3 m3Var2 = m3.f16642c;
                    if (m3Var != m3Var2 && m3Var != (m3Var2 = m3.f16644e)) {
                        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
                    }
                    return t4.C0(g3.q(ueVarW, m3Var2), (Integer) dVar.f34994f);
                } catch (z1 e10) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e10);
                }
            case 8:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
                try {
                    aa aaVarT = aa.t((f1) dVar.f34991c, p1.f16709a);
                    if (aaVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (aaVarT.x().s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                    }
                    if (aaVarT.y().t() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                    }
                    n nVarB = a4.b();
                    nVarB.w(aaVarT.x().y().b());
                    nVarB.y(aaVarT.y().A().b());
                    nVarB.B(aaVarT.x().x().s());
                    nVarB.E(aaVarT.y().z().s());
                    nVarB.f34147e = g3.n(aaVarT.y().z().v());
                    nVarB.f34148f = g3.m((m3) dVar.f34993e);
                    a4 a4VarS = nVarB.s();
                    m mVar = new m();
                    mVar.f35032b = null;
                    mVar.f35033c = null;
                    mVar.f35034d = null;
                    mVar.f35031a = a4VarS;
                    mVar.f35032b = new i7(d.a(aaVarT.x().y().n()), 3);
                    mVar.f35033c = new i7(d.a(aaVarT.y().A().n()), 3);
                    mVar.f35034d = (Integer) dVar.f34994f;
                    return mVar.u();
                } catch (z1 unused) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
                }
            case 12:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
                }
                try {
                    pa paVarT = pa.t((f1) dVar.f34991c, p1.f16709a);
                    if (paVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    y2 y2VarB = d4.b();
                    y2VarB.r(paVarT.y().b());
                    y2VarB.q(paVarT.x().s());
                    y2VarB.t();
                    y2VarB.f946d = b8.l((m3) dVar.f34993e);
                    d4 d4VarP = y2VarB.p();
                    v6 v6Var = new v6(8);
                    v6Var.f16904c = null;
                    v6Var.f16905d = null;
                    v6Var.f16903b = d4VarP;
                    v6Var.f16904c = new i7(d.a(paVarT.y().n()), 3);
                    v6Var.f16905d = (Integer) dVar.f34994f;
                    return v6Var.a();
                } catch (z1 unused2) {
                    throw new GeneralSecurityException("Parsing AesEaxKey failed");
                }
            case 15:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
                }
                try {
                    ya yaVarT = ya.t((f1) dVar.f34991c, p1.f16709a);
                    if (yaVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    v vVarB = g4.b();
                    vVarB.l(yaVarT.w().b());
                    vVarB.k();
                    vVarB.m();
                    vVarB.f23816e = g3.K((m3) dVar.f34993e);
                    g4 g4VarH = vVarB.h();
                    v6 v6Var2 = new v6(9);
                    v6Var2.f16904c = null;
                    v6Var2.f16905d = null;
                    v6Var2.f16903b = g4VarH;
                    v6Var2.f16904c = new i7(d.a(yaVarT.w().n()), 3);
                    v6Var2.f16905d = (Integer) dVar.f34994f;
                    return v6Var2.b();
                } catch (z1 unused3) {
                    throw new GeneralSecurityException("Parsing AesGcmKey failed");
                }
            case 20:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
                }
                try {
                    eb ebVarT = eb.t((f1) dVar.f34991c, p1.f16709a);
                    if (ebVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    bc0 bc0VarB = j4.b();
                    bc0VarB.m(ebVarT.w().b());
                    bc0VarB.f6536c = b8.S((m3) dVar.f34993e);
                    j4 j4VarF = bc0VarB.f();
                    v6 v6Var3 = new v6(10);
                    v6Var3.f16904c = null;
                    v6Var3.f16905d = null;
                    v6Var3.f16903b = j4VarF;
                    v6Var3.f16904c = new i7(d.a(ebVarT.w().n()), 3);
                    v6Var3.f16905d = (Integer) dVar.f34994f;
                    return v6Var3.c();
                } catch (z1 unused4) {
                    throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                }
            case 24:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
                }
                try {
                    qb qbVarT = qb.t((f1) dVar.f34991c, p1.f16709a);
                    if (qbVarT.s() == 0) {
                        return k4.C0(g3.N((m3) dVar.f34993e), new i7(d.a(qbVarT.w().n()), 3), (Integer) dVar.f34994f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (z1 unused5) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                }
            default:
                if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
                }
                try {
                    ye yeVarT = ye.t((f1) dVar.f34991c, p1.f16709a);
                    if (yeVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (yeVarT.y().b() != 32) {
                        throw new GeneralSecurityException("Only 32 byte key size is accepted");
                    }
                    m3 m3Var3 = (m3) dVar.f34993e;
                    if (m3Var3 == m3.f16642c) {
                        e3Var = e3.f16364k0;
                    } else {
                        if (m3Var3 != m3.f16644e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var3)));
                        }
                        e3Var = e3.f16365l0;
                    }
                    return w4.C0(x4.b(yeVarT.x().s(), e3Var), new i7(d.a(yeVarT.y().n()), 3), (Integer) dVar.f34994f);
                } catch (z1 unused6) {
                    throw new GeneralSecurityException("Parsing XAesGcmKey failed");
                }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m8
    public v6 f(l3 l3Var) throws GeneralSecurityException {
        switch (this.f16872a) {
            case 5:
                a4 a4Var = (a4) l3Var;
                m3 m3VarL = g3.L(a4Var.f16198e);
                ca caVarS = da.s();
                ia iaVarV = ja.v();
                la laVarU = ma.u();
                int i4 = a4Var.f16196c;
                laVarU.f();
                ((ma) laVarU.f16798b).zze = i4;
                ma maVar = (ma) laVarU.d();
                iaVarV.f();
                ja.u((ja) iaVarV.f16798b, maVar);
                int i10 = a4Var.f16194a;
                iaVarV.f();
                ((ja) iaVarV.f16798b).zzg = i10;
                ja jaVar = (ja) iaVarV.d();
                caVarS.f();
                da.u((da) caVarS.f16798b, jaVar);
                vc vcVarX = wc.x();
                zc zcVarW = g3.W(a4Var);
                vcVarX.f();
                wc.v((wc) vcVarX.f16798b, zcVarW);
                int i11 = a4Var.f16195b;
                vcVarX.f();
                ((wc) vcVarX.f16798b).zzg = i11;
                wc wcVar = (wc) vcVarX.d();
                caVarS.f();
                da.v((da) caVarS.f16798b, wcVar);
                return v6.e(((da) caVarS.d()).a(), m3VarL, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
            case 9:
                d4 d4Var = (d4) l3Var;
                m3 m3VarT = b8.T(d4Var.f16308d);
                ra raVarW = sa.w();
                va vaVarZ = b8.Z(d4Var);
                raVarW.f();
                sa.v((sa) raVarW.f16798b, vaVarZ);
                int i12 = d4Var.f16305a;
                raVarW.f();
                ((sa) raVarW.f16798b).zzg = i12;
                return v6.e(((sa) raVarW.d()).a(), m3VarT, "type.googleapis.com/google.crypto.tink.AesEaxKey");
            case 14:
                g4 g4Var = (g4) l3Var;
                g3.a0(g4Var);
                m3 m3VarO = g3.O(g4Var.f16453d);
                ab abVarW = bb.w();
                int i13 = g4Var.f16450a;
                abVarW.f();
                ((bb) abVarW.f16798b).zze = i13;
                return v6.e(((bb) abVarW.d()).a(), m3VarO, "type.googleapis.com/google.crypto.tink.AesGcmKey");
            case 17:
                j4 j4Var = (j4) l3Var;
                m3 m3VarW = b8.W(j4Var.f16536b);
                gb gbVarW = hb.w();
                int i14 = j4Var.f16535a;
                gbVarW.f();
                ((hb) gbVarW.f16798b).zze = i14;
                return v6.e(((hb) gbVarW.d()).a(), m3VarW, "type.googleapis.com/google.crypto.tink.AesGcmSivKey");
            case 21:
                return v6.e(tb.t().a(), g3.Q(((m4) l3Var).f16648a), "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
            default:
                x4 x4Var = (x4) l3Var;
                m3 m3VarY = b8.Y(x4Var.f16949a);
                af afVarV = bf.v();
                df dfVarU = ef.u();
                int i15 = x4Var.f16950b;
                dfVarU.f();
                ((ef) dfVarU.f16798b).zze = i15;
                ef efVar = (ef) dfVarU.d();
                afVarV.f();
                bf.u((bf) afVarV.f16798b, efVar);
                return v6.e(((bf) afVarV.d()).a(), m3VarY, "type.googleapis.com/google.crypto.tink.XAesGcmKey");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.k8
    public l3 g(v6 v6Var) throws GeneralSecurityException {
        e3 e3Var;
        switch (this.f16872a) {
            case 1:
                String str = (String) v6Var.f16904c;
                if (!str.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ", str));
                }
                try {
                    return g3.q(ue.t((f1) v6Var.f16903b, p1.f16709a), (m3) v6Var.f16905d);
                } catch (z1 e10) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
                }
            case 7:
                String str2 = (String) v6Var.f16904c;
                if (!str2.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ", str2));
                }
                try {
                    da daVarT = da.t((f1) v6Var.f16903b, p1.f16709a);
                    if (daVarT.x().w() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    n nVarB = a4.b();
                    nVarB.w(daVarT.w().s());
                    nVarB.y(daVarT.x().s());
                    nVarB.B(daVarT.w().x().s());
                    nVarB.E(daVarT.x().z().s());
                    nVarB.f34147e = g3.n(daVarT.x().z().v());
                    nVarB.f34148f = g3.m((m3) v6Var.f16905d);
                    return nVarB.s();
                } catch (z1 e11) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e11);
                }
            case 11:
                String str3 = (String) v6Var.f16904c;
                if (!str3.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ", str3));
                }
                try {
                    sa saVarT = sa.t((f1) v6Var.f16903b, p1.f16709a);
                    y2 y2VarB = d4.b();
                    y2VarB.r(saVarT.s());
                    y2VarB.q(saVarT.x().s());
                    y2VarB.t();
                    y2VarB.f946d = b8.l((m3) v6Var.f16905d);
                    return y2VarB.p();
                } catch (z1 e12) {
                    throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e12);
                }
            case 13:
                String str4 = (String) v6Var.f16904c;
                if (!str4.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ", str4));
                }
                try {
                    bb bbVarT = bb.t((f1) v6Var.f16903b, p1.f16709a);
                    if (bbVarT.v() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    v vVarB = g4.b();
                    vVarB.l(bbVarT.s());
                    vVarB.k();
                    vVarB.m();
                    vVarB.f23816e = g3.K((m3) v6Var.f16905d);
                    return vVarB.h();
                } catch (z1 e13) {
                    throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e13);
                }
            case 19:
                String str5 = (String) v6Var.f16904c;
                if (!str5.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ", str5));
                }
                try {
                    hb hbVarT = hb.t((f1) v6Var.f16903b, p1.f16709a);
                    if (hbVarT.v() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    bc0 bc0VarB = j4.b();
                    bc0VarB.m(hbVarT.s());
                    bc0VarB.f6536c = b8.S((m3) v6Var.f16905d);
                    return bc0VarB.f();
                } catch (z1 e14) {
                    throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e14);
                }
            case 23:
                String str6 = (String) v6Var.f16904c;
                if (!str6.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ", str6));
                }
                try {
                    tb.s((f1) v6Var.f16903b, p1.f16709a);
                    return new m4(g3.N((m3) v6Var.f16905d));
                } catch (z1 e15) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e15);
                }
            case 25:
                String str7 = (String) v6Var.f16904c;
                if (!str7.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ", str7));
                }
                try {
                    bf bfVarT = bf.t((f1) v6Var.f16903b, p1.f16709a);
                    if (bfVarT.s() != 0) {
                        throw new GeneralSecurityException("Only version 0 parameters are accepted");
                    }
                    m3 m3Var = (m3) v6Var.f16905d;
                    if (m3Var == m3.f16642c) {
                        e3Var = e3.f16364k0;
                    } else {
                        if (m3Var != m3.f16644e) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
                        }
                        e3Var = e3.f16365l0;
                    }
                    return x4.b(bfVarT.w().s(), e3Var);
                } catch (z1 e16) {
                    throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e16);
                }
            default:
                String str8 = (String) v6Var.f16904c;
                if (!str8.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException(c.h("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ", str8));
                }
                try {
                    if (kf.t((f1) v6Var.f16903b, p1.f16709a).s() == 0) {
                        return new a5(g3.P((m3) v6Var.f16905d));
                    }
                    throw new GeneralSecurityException("Only version 0 parameters are accepted");
                } catch (z1 e17) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e17);
                }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.o8
    public Object b(g3 g3Var) {
        switch (this.f16872a) {
            case 3:
                return k5.c((w4) g3Var);
            default:
                y4 y4Var = (y4) g3Var;
                d dVar = y4Var.f16972a0;
                i7 i7Var = y4Var.Z;
                if (f5.d()) {
                    return new l5(((d) i7Var.f16515b).b(), dVar.b(), f5.c().getProvider());
                }
                return new c(0, ((d) i7Var.f16515b).b(), dVar.b());
        }
    }
}
