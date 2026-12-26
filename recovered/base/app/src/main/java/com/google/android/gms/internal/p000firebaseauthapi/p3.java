package com.google.android.gms.internal.p000firebaseauthapi;

import androidx.datastore.preferences.protobuf.k;
import com.google.android.gms.internal.ads.rb1;
import com.google.android.gms.internal.ads.uo1;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.Provider;
import java.security.Signature;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import l.c;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p3 implements xf, b3, s8, o8, k8, m8, t7, v7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p3 f16711b = new p3(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p3 f16712c = new p3(3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p3 f16713d = new p3(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16714a;

    public /* synthetic */ p3(int i4) {
        this.f16714a = i4;
    }

    public static void h(p3 p3Var) throws GeneralSecurityException {
        if (p3Var == null) {
            throw new GeneralSecurityException("SecretKeyAccess is required");
        }
    }

    public static boolean i(int i4, k kVar, Object obj) throws z1 {
        int i10 = kVar.f1323b;
        uo1 uo1Var = (uo1) kVar.f1326e;
        int i11 = i10 >>> 3;
        int i12 = i10 & 7;
        if (i12 == 0) {
            kVar.A0(0);
            ((r2) obj).c(i11 << 3, Long.valueOf(uo1Var.R()));
            return true;
        }
        if (i12 == 1) {
            kVar.A0(1);
            ((r2) obj).c((i11 << 3) | 1, Long.valueOf(uo1Var.P()));
            return true;
        }
        if (i12 == 2) {
            ((r2) obj).c((i11 << 3) | 2, kVar.U0());
            return true;
        }
        if (i12 != 3) {
            if (i12 == 4) {
                if (i4 != 0) {
                    return false;
                }
                throw new z1("Protocol message end-group tag did not match expected tag.");
            }
            if (i12 != 5) {
                throw z1.a();
            }
            kVar.A0(5);
            ((r2) obj).c(5 | (i11 << 3), Integer.valueOf(uo1Var.G()));
            return true;
        }
        r2 r2VarE = r2.e();
        int i13 = i11 << 3;
        int i14 = i13 | 4;
        int i15 = i4 + 1;
        if (i15 >= 100) {
            throw new z1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (kVar.D0() != Integer.MAX_VALUE && i(i15, kVar, r2VarE)) {
        }
        if (i14 != kVar.f1323b) {
            throw new z1("Protocol message end-group tag did not match expected tag.");
        }
        if (r2VarE.f16768e) {
            r2VarE.f16768e = false;
        }
        ((r2) obj).c(i13 | 3, r2VarE);
        return true;
    }

    public static r2 j(Object obj) {
        u1 u1Var = (u1) obj;
        r2 r2Var = u1Var.zzb;
        if (r2Var != r2.f16763f) {
            return r2Var;
        }
        r2 r2VarE = r2.e();
        u1Var.zzb = r2VarE;
        return r2VarE;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.b3
    public Object a(rb1 rb1Var, Class cls) throws GeneralSecurityException {
        switch (this.f16714a) {
            case 14:
                q8 q8Var = (q8) h8.f16478b.f16479a.get();
                HashMap map = q8Var.f16755b;
                if (!map.containsKey(cls)) {
                    throw new GeneralSecurityException("No wrapper found for ".concat(String.valueOf(cls)));
                }
                t8 t8Var = (t8) map.get(cls);
                f fVar = new f(7, false);
                fVar.f16406b = q8Var;
                fVar.f16407c = t8Var;
                return t8Var.a(rb1Var, fVar);
            default:
                if (cls == z2.class) {
                    return cls.cast(g3.k(rb1Var, new p3(15)));
                }
                throw new GeneralSecurityException("AeadConfigurationV1 can only create AEADs");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.o8
    public Object b(g3 g3Var) throws GeneralSecurityException {
        switch (this.f16714a) {
            case 17:
                d dVar = ((z7) g3Var).Y;
                z7.B0(dVar, f16713d);
                return new c((z2) s7.f16812d.a(z2.class, (String) dVar.f34990b).a((f1) dVar.f34991c), b8.g((m3) dVar.f34993e, (Integer) dVar.f34994f).b());
            case 18:
                return vf.c((w3) g3Var);
            case 19:
                return of.c((b4) g3Var);
            case 20:
                return c.c((e4) g3Var);
            case 21:
                return n5.c((h4) g3Var);
            case 22:
                k4 k4Var = (k4) g3Var;
                d dVar2 = k4Var.f16570a0;
                i7 i7Var = k4Var.Z;
                if (!f5.d()) {
                    return new c(4, ((d) i7Var.f16515b).b(), dVar2.b());
                }
                return new f5(((d) i7Var.f16515b).b(), dVar2.b(), f5.c().getProvider());
            case 23:
                r4 r4Var = (r4) g3Var;
                q4 q4Var = r4Var.Y;
                return new c(j3.a(q4Var.f16746a).a(q4Var.f16746a), r4Var.Z.b());
            default:
                t4 t4Var = (t4) g3Var;
                s4 s4Var = t4Var.Y;
                String str = s4Var.f16804b;
                v3 v3Var = s4Var.f16806d;
                n7 n7VarA = j3.a(str).a(str);
                byte[] bArr = p4.f16715d;
                try {
                    return new c(new p4(wd.u(b8.N(v3Var), p1.f16709a), n7VarA), t4Var.Z.b());
                } catch (z1 e10) {
                    throw new GeneralSecurityException(e10);
                }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.t7
    public g3 c(d dVar) throws GeneralSecurityException {
        e3 e3Var;
        if (!((String) dVar.f34990b).equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
        }
        try {
            le leVarT = le.t((f1) dVar.f34991c, p1.f16709a);
            if (leVarT.s() != 0) {
                throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got ".concat(String.valueOf(leVarT)));
            }
            String strW = leVarT.w().w();
            m3 m3Var = (m3) dVar.f34993e;
            if (m3Var == m3.f16642c) {
                e3Var = e3.f16352a0;
            } else {
                if (m3Var != m3.f16644e) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
                }
                e3Var = e3.f16353b0;
            }
            return r4.C0(new q4(strW, e3Var), (Integer) dVar.f34994f);
        } catch (z1 e10) {
            throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.xf
    public /* synthetic */ Object d(String str, Provider provider) {
        switch (this.f16714a) {
            case 5:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            case 6:
                return provider == null ? KeyPairGenerator.getInstance(str) : KeyPairGenerator.getInstance(str, provider);
            case 7:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            case 8:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
            case 9:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.s8
    public Object e(i3 i3Var) throws GeneralSecurityException {
        g3 g3VarA = i3Var.a();
        if (g3VarA instanceof w3) {
            return vf.c((w3) g3VarA);
        }
        if (g3VarA instanceof e4) {
            return c.c((e4) g3VarA);
        }
        if (g3VarA instanceof h4) {
            return n5.c((h4) g3VarA);
        }
        if (g3VarA instanceof b4) {
            return of.c((b4) g3VarA);
        }
        if (g3VarA instanceof k4) {
            k4 k4Var = (k4) g3VarA;
            d dVar = k4Var.f16570a0;
            i7 i7Var = k4Var.Z;
            if (!f5.d()) {
                return new c(4, ((d) i7Var.f16515b).b(), dVar.b());
            }
            return new f5(((d) i7Var.f16515b).b(), dVar.b(), f5.c().getProvider());
        }
        if (!(g3VarA instanceof y4)) {
            if (g3VarA instanceof w4) {
                return k5.c((w4) g3VarA);
            }
            throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(g3VarA.getClass())));
        }
        y4 y4Var = (y4) g3VarA;
        d dVar2 = y4Var.f16972a0;
        i7 i7Var2 = y4Var.Z;
        if (!f5.d()) {
            return new c(0, ((d) i7Var2.f16515b).b(), dVar2.b());
        }
        return new l5(((d) i7Var2.f16515b).b(), dVar2.b(), f5.c().getProvider());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.m8
    public v6 f(l3 l3Var) throws GeneralSecurityException {
        switch (this.f16714a) {
            case 26:
                q4 q4Var = (q4) l3Var;
                m3 m3VarP = b8.p(q4Var.f16747b);
                ne neVarS = oe.s();
                String str = q4Var.f16746a;
                neVarS.f();
                oe.u((oe) neVarS.f16798b, str);
                return v6.e(((oe) neVarS.d()).a(), m3VarP, "type.googleapis.com/google.crypto.tink.KmsAeadKey");
            default:
                s4 s4Var = (s4) l3Var;
                return v6.e(g3.X(s4Var).a(), g3.p(s4Var.f16803a), "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.k8
    public l3 g(v6 v6Var) throws GeneralSecurityException {
        e3 e3Var;
        String str = (String) v6Var.f16904c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
            throw new IllegalArgumentException(c.h("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ", str));
        }
        try {
            String strW = oe.t((f1) v6Var.f16903b, p1.f16709a).w();
            m3 m3Var = (m3) v6Var.f16905d;
            if (m3Var == m3.f16642c) {
                e3Var = e3.f16352a0;
            } else {
                if (m3Var != m3.f16644e) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
                }
                e3Var = e3.f16353b0;
            }
            return new q4(strW, e3Var);
        } catch (z1 e10) {
            throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e10);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.o8
    public d b(g3 g3Var) {
        r4 r4Var = (r4) g3Var;
        ke keVarV = le.v();
        ne neVarS = oe.s();
        String str = r4Var.Y.f16746a;
        neVarS.f();
        oe.u((oe) neVarS.f16798b, str);
        oe oeVar = (oe) neVarS.d();
        keVarV.f();
        le.u((le) keVarV.f16798b, oeVar);
        return d.t("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((le) keVarV.d()).a(), e3.F, b8.p(r4Var.Y.f16747b), r4Var.f16769a0);
    }
}
