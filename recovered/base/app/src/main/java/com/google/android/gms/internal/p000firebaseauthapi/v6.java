package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import cf.ii;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.vx1;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import nb.c;
import v7.n;
import w8.z;
import we.d;
import za.o;
import za.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v6 implements c0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f16901e = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f16905d;

    public /* synthetic */ v6(int i4) {
        this.f16902a = i4;
    }

    public static v6 e(f1 f1Var, m3 m3Var, String str) throws GeneralSecurityException {
        Charset charset = y8.f16988a;
        byte[] bArr = new byte[str.length()];
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("Not a printable ASCII character: " + cCharAt);
            }
            bArr[i4] = (byte) cCharAt;
        }
        d.a(bArr);
        return new v6(f1Var, m3Var, str);
    }

    public b4 a() throws GeneralSecurityException {
        i7 i7Var;
        d dVarB;
        d4 d4Var = (d4) this.f16903b;
        if (d4Var == null || (i7Var = (i7) this.f16904c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (d4Var.f16305a != ((d) i7Var.f16515b).f16300a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (d4Var.a() && ((Integer) this.f16905d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((d4) this.f16903b).a() && ((Integer) this.f16905d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        e3 e3Var = ((d4) this.f16903b).f16308d;
        if (e3Var == e3.Q) {
            dVarB = i8.f16516a;
        } else if (e3Var == e3.P) {
            dVarB = i8.a(((Integer) this.f16905d).intValue());
        } else {
            if (e3Var != e3.O) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(((d4) this.f16903b).f16308d)));
            }
            dVarB = i8.b(((Integer) this.f16905d).intValue());
        }
        return new b4((d4) this.f16903b, (i7) this.f16904c, dVarB, (Integer) this.f16905d);
    }

    public e4 b() throws GeneralSecurityException {
        i7 i7Var;
        d dVarB;
        g4 g4Var = (g4) this.f16903b;
        if (g4Var == null || (i7Var = (i7) this.f16904c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (g4Var.f16450a != ((d) i7Var.f16515b).f16300a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (g4Var.a() && ((Integer) this.f16905d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((g4) this.f16903b).a() && ((Integer) this.f16905d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        e3 e3Var = ((g4) this.f16903b).f16453d;
        if (e3Var == e3.T) {
            dVarB = i8.f16516a;
        } else if (e3Var == e3.S) {
            dVarB = i8.a(((Integer) this.f16905d).intValue());
        } else {
            if (e3Var != e3.R) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(((g4) this.f16903b).f16453d)));
            }
            dVarB = i8.b(((Integer) this.f16905d).intValue());
        }
        return new e4((g4) this.f16903b, (i7) this.f16904c, dVarB, (Integer) this.f16905d);
    }

    public h4 c() throws GeneralSecurityException {
        i7 i7Var;
        d dVarB;
        j4 j4Var = (j4) this.f16903b;
        if (j4Var == null || (i7Var = (i7) this.f16904c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (j4Var.f16535a != ((d) i7Var.f16515b).f16300a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (j4Var.a() && ((Integer) this.f16905d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((j4) this.f16903b).a() && ((Integer) this.f16905d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        e3 e3Var = ((j4) this.f16903b).f16536b;
        if (e3Var == e3.W) {
            dVarB = i8.f16516a;
        } else if (e3Var == e3.V) {
            dVarB = i8.a(((Integer) this.f16905d).intValue());
        } else {
            if (e3Var != e3.U) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(((j4) this.f16903b).f16536b)));
            }
            dVarB = i8.b(((Integer) this.f16905d).intValue());
        }
        return new h4((j4) this.f16903b, (i7) this.f16904c, dVarB, (Integer) this.f16905d);
    }

    public r5 d() throws GeneralSecurityException {
        i7 i7Var;
        d dVarB;
        t5 t5Var = (t5) this.f16903b;
        if (t5Var == null || (i7Var = (i7) this.f16904c) == null) {
            throw new IllegalArgumentException("Cannot build without parameters and/or key material");
        }
        if (t5Var.f16829a != ((d) i7Var.f16515b).f16300a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (t5Var.a() && ((Integer) this.f16905d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((t5) this.f16903b).a() && ((Integer) this.f16905d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        e3 e3Var = ((t5) this.f16903b).f16830b;
        if (e3Var == e3.f16371r0) {
            dVarB = i8.f16516a;
        } else if (e3Var == e3.f16370q0) {
            dVarB = i8.a(((Integer) this.f16905d).intValue());
        } else {
            if (e3Var != e3.f16369p0) {
                throw new IllegalStateException("Unknown AesSivParameters.Variant: ".concat(String.valueOf(((t5) this.f16903b).f16830b)));
            }
            dVarB = i8.b(((Integer) this.f16905d).intValue());
        }
        return new r5((t5) this.f16903b, (i7) this.f16904c, dVarB, (Integer) this.f16905d);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void f(y yVar) {
        switch (this.f16902a) {
            case 1:
                v0 v0Var = (v0) yVar;
                ((i7) this.f16905d).p(new p0(v0Var.f16889b, v0Var.f16888a, Long.valueOf(v0Var.f16890c), "Bearer"), null, "password", Boolean.FALSE, null, (bc0) this.f16903b, this);
                break;
            case 2:
                bc0 bc0Var = (bc0) this.f16903b;
                b1 b1Var = (b1) yVar;
                if (!TextUtils.isEmpty(b1Var.f16221e)) {
                    bc0Var.j(new Status(17025, null, null, null), new o(null, null, b1Var.f16222f, b1Var.f16221e, true));
                } else {
                    ((i7) ((v6) this.f16905d).f16905d).p(new p0(b1Var.f16218b, b1Var.f16217a, Long.valueOf(b1Var.f16219c), "Bearer"), null, "phone", Boolean.valueOf(b1Var.f16220d), null, bc0Var, (v6) this.f16904c);
                }
                break;
            case 3:
                vx1 vx1Var = (vx1) this.f16903b;
                vx1Var.f14005f = ((p0) yVar).f16705b;
                c cVar = (c) ((i7) this.f16905d).f16515b;
                v6 v6Var = new v6(this, (bc0) this.f16904c, this, 2);
                w wVar = (w) cVar.f28445b;
                b8.H(wVar.i("/verifyPhoneNumber", (String) cVar.f28444a), vx1Var, v6Var, new b1(), (d) wVar.f12058c);
                break;
            case 4:
                i7.q((i7) ((v6) this.f16905d).f16905d, (z0) yVar, (bc0) this.f16903b, this);
                break;
            case 5:
                y0 y0Var = (y0) this.f16903b;
                y0Var.K = true;
                String str = ((p0) yVar).f16705b;
                z.e(str);
                y0Var.f16960b = str;
                c cVar2 = (c) ((i7) this.f16905d).f16515b;
                v6 v6Var2 = new v6(this, (bc0) this.f16904c, this, 4);
                cVar2.getClass();
                w wVar2 = (w) cVar2.f28445b;
                b8.H(wVar2.i("/verifyAssertion", (String) cVar2.f28444a), y0Var, v6Var2, new z0(), (d) wVar2.f12058c);
                break;
            default:
                p0 p0Var = (p0) yVar;
                d dVar = new d(6);
                o0 o0Var = new o0();
                dVar.f34993e = o0Var;
                dVar.f34994f = new o0();
                String str2 = p0Var.f16705b;
                z.e(str2);
                dVar.f34990b = str2;
                u uVar = (u) this.f16903b;
                boolean z2 = uVar.f37103c;
                String str3 = uVar.f37101a;
                if (z2 || str3 != null) {
                    if (str3 == null) {
                        o0Var.f16678a.add("DISPLAY_NAME");
                    } else {
                        dVar.f34991c = str3;
                    }
                }
                if (uVar.f37104d || uVar.f37105e != null) {
                    String str4 = uVar.f37102b;
                    if (str4 == null) {
                        o0Var.f16678a.add("PHOTO_URL");
                    } else {
                        dVar.f34992d = str4;
                    }
                }
                i7 i7Var = (i7) this.f16905d;
                bc0 bc0Var2 = (bc0) this.f16904c;
                e3 e3Var = new e3(p0Var.f16705b, 20);
                c cVar3 = (c) i7Var.f16515b;
                d dVar2 = new d(i7Var, this, bc0Var2, p0Var, dVar);
                w wVar3 = (w) cVar3.f28445b;
                b8.H(wVar3.i("/getAccountInfo", (String) cVar3.f28444a), e3Var, dVar2, new k0(), (d) wVar3.f12058c);
                break;
        }
    }

    public x8 g() throws GeneralSecurityException {
        i7 i7Var;
        d dVarA;
        a9 a9Var = (a9) this.f16903b;
        if (a9Var == null || (i7Var = (i7) this.f16904c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (a9Var.f16206a != ((d) i7Var.f16515b).f16300a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (a9Var.a() && ((Integer) this.f16905d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((a9) this.f16903b).a() && ((Integer) this.f16905d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        e3 e3Var = ((a9) this.f16903b).f16208c;
        if (e3Var == e3.B0) {
            dVarA = i8.f16516a;
        } else if (e3Var == e3.A0 || e3Var == e3.f16379z0) {
            dVarA = i8.a(((Integer) this.f16905d).intValue());
        } else {
            if (e3Var != e3.f16378y0) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(((a9) this.f16903b).f16208c)));
            }
            dVarA = i8.b(((Integer) this.f16905d).intValue());
        }
        return new x8((a9) this.f16903b, (i7) this.f16904c, dVarA, (Integer) this.f16905d);
    }

    public a9 h() throws GeneralSecurityException {
        Integer num = (Integer) this.f16903b;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        }
        if (((Integer) this.f16904c) == null) {
            throw new GeneralSecurityException("tag size not set");
        }
        if (((e3) this.f16905d) != null) {
            return new a9(num.intValue(), ((Integer) this.f16904c).intValue(), (e3) this.f16905d);
        }
        throw new GeneralSecurityException("variant not set");
    }

    public b9 i() throws GeneralSecurityException {
        i7 i7Var;
        d dVarA;
        e9 e9Var = (e9) this.f16903b;
        if (e9Var == null || (i7Var = (i7) this.f16904c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (e9Var.f16398a != ((d) i7Var.f16515b).f16300a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (e9Var.a() && ((Integer) this.f16905d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((e9) this.f16903b).a() && ((Integer) this.f16905d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        e3 e3Var = ((e9) this.f16903b).f16400c;
        if (e3Var == e3.F0) {
            dVarA = i8.f16516a;
        } else if (e3Var == e3.E0 || e3Var == e3.D0) {
            dVarA = i8.a(((Integer) this.f16905d).intValue());
        } else {
            if (e3Var != e3.C0) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(((e9) this.f16903b).f16400c)));
            }
            dVarA = i8.b(((Integer) this.f16905d).intValue());
        }
        return new b9((e9) this.f16903b, (i7) this.f16904c, dVarA, (Integer) this.f16905d);
    }

    public void j(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i4 << 3)));
        }
        this.f16903b = Integer.valueOf(i4);
    }

    public void k(int i4) throws GeneralSecurityException {
        if (i4 < 10 || 16 < i4) {
            throw new GeneralSecurityException(l.c.e(i4, "Invalid tag size for AesCmacParameters: "));
        }
        this.f16904c = Integer.valueOf(i4);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c0
    public void zza(String str) {
        switch (this.f16902a) {
            case 1:
                ((n) this.f16904c).zza(str);
                break;
            case 2:
                ((v6) this.f16904c).zza(str);
                break;
            case 3:
                ((bc0) this.f16904c).b(ii.g0(str));
                break;
            case 4:
                ((v6) this.f16904c).zza(str);
                break;
            case 5:
                ((bc0) this.f16904c).b(ii.g0(str));
                break;
            default:
                ((bc0) this.f16904c).b(ii.g0(str));
                break;
        }
    }

    public /* synthetic */ v6(c0 c0Var, bc0 bc0Var, c0 c0Var2, int i4) {
        this.f16902a = i4;
        this.f16903b = bc0Var;
        this.f16904c = c0Var2;
        this.f16905d = c0Var;
    }

    public v6(i7 i7Var, bc0 bc0Var, n nVar) {
        this.f16902a = 1;
        this.f16903b = bc0Var;
        this.f16904c = nVar;
        Objects.requireNonNull(i7Var);
        this.f16905d = i7Var;
    }

    public v6(i7 i7Var, vx1 vx1Var, bc0 bc0Var) {
        this.f16902a = 3;
        this.f16903b = vx1Var;
        this.f16904c = bc0Var;
        Objects.requireNonNull(i7Var);
        this.f16905d = i7Var;
    }

    public v6(i7 i7Var, y0 y0Var, bc0 bc0Var) {
        this.f16902a = 5;
        this.f16903b = y0Var;
        this.f16904c = bc0Var;
        Objects.requireNonNull(i7Var);
        this.f16905d = i7Var;
    }

    public v6(i7 i7Var, u uVar, bc0 bc0Var) {
        this.f16902a = 6;
        this.f16903b = uVar;
        this.f16904c = bc0Var;
        Objects.requireNonNull(i7Var);
        this.f16905d = i7Var;
    }

    public v6(f1 f1Var, m3 m3Var, String str) {
        this.f16902a = 7;
        this.f16903b = f1Var;
        this.f16904c = str;
        this.f16905d = m3Var;
    }

    public v6(byte[] bArr, byte[] bArr2, byte[] bArr3, BigInteger bigInteger, w6 w6Var) {
        this.f16902a = 0;
        this.f16905d = BigInteger.ZERO;
        this.f16904c = bigInteger;
        this.f16903b = w6Var;
    }
}
