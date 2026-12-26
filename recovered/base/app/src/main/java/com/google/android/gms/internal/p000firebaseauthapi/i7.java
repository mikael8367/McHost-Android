package com.google.android.gms.internal.p000firebaseauthapi;

import af.y2;
import android.content.Context;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import cf.ii;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.c10;
import com.google.android.gms.internal.ads.rb1;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import javax.crypto.KeyAgreement;
import nb.c;
import w8.z;
import we.d;
import za.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i7 implements h7, c0, q, nf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f16511c = {48, 46, 2, 1, 0, 48, 5, 6, 3, 43, 101, 110, 4, 34, 4, 32};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f16512d = {48, 42, 48, 5, 6, 3, 43, 101, 110, 3, 33, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f16513e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16515b;

    public /* synthetic */ i7(int i4, boolean z2) {
        this.f16514a = i4;
    }

    public static i7 m(int i4) {
        return new i7(d.a(v8.a(i4)), 3);
    }

    public static void n(bc0 bc0Var, m0 m0Var, p0 p0Var, v6 v6Var, i7 i7Var, d dVar) {
        z.h(p0Var);
        z.h(m0Var);
        c cVar = (c) i7Var.f16515b;
        d dVar2 = new d(bc0Var, m0Var, p0Var, v6Var, i7Var, dVar);
        cVar.getClass();
        w wVar = (w) cVar.f28445b;
        b8.H(wVar.i("/setAccountInfo", (String) cVar.f28444a), dVar, dVar2, new u0(), (d) wVar.f12058c);
    }

    public static void q(i7 i7Var, z0 z0Var, bc0 bc0Var, c0 c0Var) {
        if (!z0Var.f17003a && TextUtils.isEmpty(z0Var.H)) {
            i7Var.p(new p0(z0Var.f17005c, z0Var.f17004b, Long.valueOf(z0Var.f17006d), "Bearer"), z0Var.C, z0Var.f17008f, Boolean.valueOf(z0Var.D), z0Var.a(), bc0Var, c0Var);
            return;
        }
        bc0Var.k(new y2(z0Var.f17003a ? new Status(17012, null, null, null) : ii.g0(z0Var.H), z0Var.a(), z0Var.f17007e, z0Var.J));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h7
    public byte[] a(byte[] bArr, byte[] bArr2) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        Provider provider = (Provider) this.f16515b;
        KeyFactory keyFactory = KeyFactory.getInstance("XDH", provider);
        if (bArr.length != 32) {
            throw new InvalidKeyException("Invalid X25519 private key");
        }
        PrivateKey privateKeyGeneratePrivate = keyFactory.generatePrivate(new PKCS8EncodedKeySpec(g3.J(f16511c, bArr)));
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Invalid X25519 public key");
        }
        PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(g3.J(f16512d, bArr2)));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("XDH", provider);
        keyAgreement.init(privateKeyGeneratePrivate);
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        return keyAgreement.generateSecret();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [ab.h, java.lang.Object] */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void b(Status status) {
        z zVar = (z) this.f16515b;
        String str = status.f5939b;
        if (str != null) {
            if (str.contains("MISSING_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17081, null, null, null);
            } else if (str.contains("MISSING_MFA_ENROLLMENT_ID")) {
                status = new Status(17082, null, null, null);
            } else if (str.contains("INVALID_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17083, null, null, null);
            } else if (str.contains("MFA_ENROLLMENT_NOT_FOUND")) {
                status = new Status(17084, null, null, null);
            } else if (str.contains("ADMIN_ONLY_OPERATION")) {
                status = new Status(17085, null, null, null);
            } else if (str.contains("UNVERIFIED_EMAIL")) {
                status = new Status(17086, null, null, null);
            } else if (str.contains("SECOND_FACTOR_EXISTS")) {
                status = new Status(17087, null, null, null);
            } else if (str.contains("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                status = new Status(17088, null, null, null);
            } else if (str.contains("UNSUPPORTED_FIRST_FACTOR")) {
                status = new Status(17089, null, null, null);
            } else if (str.contains("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                status = new Status(17090, null, null, null);
            }
        }
        if (zVar.f16990a == 8) {
            zVar.f17002n = true;
            throw null;
        }
        ?? r7 = zVar.f16995f;
        if (r7 != 0) {
            r7.b(status);
        }
        zVar.b(status);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void c(q0 q0Var) {
        z zVar = (z) this.f16515b;
        zVar.f17001m = q0Var;
        z.c(zVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void d(p0 p0Var) {
        z zVar = (z) this.f16515b;
        int i4 = zVar.f16990a;
        z.j("Unexpected response type: " + i4, i4 == 1);
        zVar.f16997h = p0Var;
        z.c(zVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.nf
    public Iterator e(j0 j0Var, CharSequence charSequence) {
        switch (this.f16514a) {
            case 15:
                return new ld(j0Var, charSequence, new i7(((r7) this.f16515b).Y.matcher(charSequence)), 0);
            default:
                return new ld(j0Var, charSequence, (c5) this.f16515b, 1);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public /* synthetic */ void f(y yVar) {
        ((c0) this.f16515b).f((p0) yVar);
    }

    public synchronized rb1 g() {
        rb1 rb1VarD;
        i7 i7Var = (i7) this.f16515b;
        synchronized (i7Var) {
            rb1VarD = rb1.d((de) ((ce) i7Var.f16515b).d());
        }
        return rb1VarD;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void h(f fVar) {
        z zVar = (z) this.f16515b;
        zVar.f17000l = fVar;
        zVar.b(ii.g0("REQUIRES_SECOND_FACTOR_AUTH"));
    }

    public u6 i() {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("XDH", (Provider) this.f16515b);
        keyPairGenerator.initialize(255);
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        byte[] encoded = keyPairGenerateKeyPair.getPrivate().getEncoded();
        if (encoded.length != 48) {
            throw new GeneralSecurityException("Invalid encoded private key length");
        }
        if (!y8.b(f16511c, encoded)) {
            throw new GeneralSecurityException("Invalid encoded private key prefix");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(encoded, 16, encoded.length);
        byte[] encoded2 = keyPairGenerateKeyPair.getPublic().getEncoded();
        if (encoded2.length != 44) {
            throw new GeneralSecurityException("Invalid encoded public key length");
        }
        if (y8.b(f16512d, encoded2)) {
            return new u6(bArrCopyOfRange, Arrays.copyOfRange(encoded2, 12, encoded2.length));
        }
        throw new GeneralSecurityException("Invalid encoded public key prefix");
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [ab.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [ab.h, java.lang.Object] */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void j(Status status, o oVar) {
        z zVar = (z) this.f16515b;
        int i4 = zVar.f16990a;
        z.j("Unexpected response type " + i4, i4 == 2);
        ?? r7 = zVar.f16995f;
        if (r7 != 0) {
            r7.b(status);
        }
        zVar.j = oVar;
        zVar.f16999k = null;
        ?? r10 = zVar.f16995f;
        if (r10 != 0) {
            r10.b(status);
        }
        zVar.b(status);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [ab.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [ab.h, java.lang.Object] */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void k(y2 y2Var) {
        Status status = (Status) y2Var.f943a;
        za.z zVar = (za.z) y2Var.f944b;
        String str = (String) y2Var.f945c;
        z zVar2 = (z) this.f16515b;
        ?? r7 = zVar2.f16995f;
        if (r7 != 0) {
            r7.b(status);
        }
        zVar2.j = zVar;
        zVar2.f16999k = str;
        ?? r10 = zVar2.f16995f;
        if (r10 != 0) {
            r10.b(status);
        }
        zVar2.b(status);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    public void l(p0 p0Var, m0 m0Var) {
        z zVar = (z) this.f16515b;
        int i4 = zVar.f16990a;
        z.j("Unexpected response type: " + i4, i4 == 2);
        zVar.f16997h = p0Var;
        zVar.f16998i = m0Var;
        z.c(zVar);
    }

    public void o(i0 i0Var, bc0 bc0Var) {
        c cVar = (c) this.f16515b;
        h hVar = new h(this, bc0Var, 1);
        cVar.getClass();
        w wVar = (w) cVar.f28445b;
        b8.H(wVar.i("/emailLinkSignin", (String) cVar.f28444a), i0Var, hVar, new j0(), (d) wVar.f12058c);
    }

    public void p(p0 p0Var, String str, String str2, Boolean bool, za.z zVar, bc0 bc0Var, c0 c0Var) {
        e3 e3Var = new e3(p0Var.f16705b, 20);
        c cVar = (c) this.f16515b;
        c cVar2 = new c(this, c0Var, str2, str, bool, zVar, bc0Var, p0Var);
        w wVar = (w) cVar.f28445b;
        b8.H(wVar.i("/getAccountInfo", (String) cVar.f28444a), e3Var, cVar2, new k0(), (d) wVar.f12058c);
    }

    public void r(String str, c0 c0Var) {
        z.e(str);
        p0 p0VarE = p0.e(str);
        if (p0VarE.zzg()) {
            c0Var.f(p0VarE);
            return;
        }
        e3 e3Var = new e3(p0VarE.f16704a, 19);
        c cVar = (c) this.f16515b;
        i7 i7Var = new i7(this, c0Var);
        w wVar = (w) cVar.f28447d;
        b8.H(wVar.i("/token", (String) cVar.f28444a), e3Var, i7Var, new p0(), (d) wVar.f12058c);
    }

    public void s(int i4, Object obj, l2 l2Var) {
        c1 c1Var = (c1) obj;
        m1 m1Var = (m1) this.f16515b;
        m1Var.q(i4, 2);
        m1Var.p(c1Var.b(l2Var));
        l2Var.g(c1Var, this);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void zza(String str) {
        ((c0) this.f16515b).zza(str);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    /* JADX INFO: renamed from: zzb */
    public void mo34zzb() {
        z zVar = (z) this.f16515b;
        int i4 = zVar.f16990a;
        z.j("Unexpected response type " + i4, i4 == 6);
        z.c(zVar);
    }

    public /* synthetic */ i7(Object obj, int i4) {
        this.f16514a = i4;
        this.f16515b = obj;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.q
    /* JADX INFO: renamed from: zza */
    public void mo32zza() {
        z zVar = (z) this.f16515b;
        int i4 = zVar.f16990a;
        z.j("Unexpected response type " + i4, i4 == 4);
        z.c(zVar);
    }

    public i7(Matcher matcher) {
        this.f16514a = 14;
        matcher.getClass();
        this.f16515b = matcher;
    }

    public i7(i7 i7Var, c0 c0Var) {
        this.f16514a = 5;
        this.f16515b = c0Var;
    }

    public i7(m1 m1Var) {
        this.f16514a = 7;
        byte[] bArr = w1.f16916a;
        if (m1Var != null) {
            this.f16515b = m1Var;
            m1Var.f16636a = this;
            return;
        }
        throw new NullPointerException("output");
    }

    public i7(c10 c10Var) {
        this.f16514a = 1;
        Context context = (Context) c10Var.f6746b;
        String str = (String) c10Var.E;
        String str2 = (String) c10Var.f6747c;
        if (str != null) {
            Context applicationContext = context.getApplicationContext();
            if (str2 == null) {
                PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
            } else {
                applicationContext.getSharedPreferences(str2, 0).edit();
            }
            this.f16515b = (i7) c10Var.D;
            return;
        }
        throw new IllegalArgumentException("keysetName cannot be null");
    }

    public i7(int i4) {
        this.f16514a = i4;
        switch (i4) {
            case 13:
                this.f16515b = new AtomicBoolean(false);
                break;
            default:
                p3 p3Var = p3.f16711b;
                byte[] bArr = w1.f16916a;
                this.f16515b = p3Var;
                break;
        }
    }
}
