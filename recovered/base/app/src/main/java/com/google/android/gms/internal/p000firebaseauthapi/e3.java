package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import s.f0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e3 implements y, x {
    public static final e3 A0;
    public static final e3 B0;
    public static final e3 C;
    public static final e3 C0;
    public static final e3 D;
    public static final e3 D0;
    public static final e3 E;
    public static final e3 E0;
    public static final e3 F;
    public static final e3 F0;
    public static final e3 G;
    public static final e3 H;
    public static final e3 I;
    public static final e3 J;
    public static final e3 K;
    public static final e3 L;
    public static final e3 M;
    public static final e3 N;
    public static final e3 O;
    public static final e3 P;
    public static final e3 Q;
    public static final e3 R;
    public static final e3 S;
    public static final e3 T;
    public static final e3 U;
    public static final e3 V;
    public static final e3 W;
    public static final e3 X;
    public static final e3 Y;
    public static final e3 Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final e3 f16352a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final e3 f16353b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e3 f16354c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final e3 f16355c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e3 f16356d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final e3 f16357d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e3 f16358e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final e3 f16359e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e3 f16360f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final e3 f16361f0;
    public static final e3 g0;
    public static final e3 h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final e3 f16362i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final e3 f16363j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final e3 f16364k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final e3 f16365l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final e3 f16366m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final e3 f16367n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final e3 f16368o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final e3 f16369p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final e3 f16370q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final e3 f16371r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final e3 f16372s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final e3 f16373t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final e3 f16374u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final e3 f16375v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final e3 f16376w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final e3 f16377x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final e3 f16378y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final e3 f16379z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f16381b;

    static {
        int i4 = 0;
        boolean z2 = false;
        f16354c = new e3("ENABLED", z2, i4);
        f16356d = new e3("DISABLED", z2, i4);
        f16358e = new e3("DESTROYED", z2, i4);
        int i10 = 1;
        f16360f = new e3("UNKNOWN_KEYMATERIAL", z2, i10);
        C = new e3("SYMMETRIC", z2, i10);
        D = new e3("ASYMMETRIC_PRIVATE", z2, i10);
        E = new e3("ASYMMETRIC_PUBLIC", z2, i10);
        F = new e3("REMOTE", z2, i10);
        int i11 = 2;
        G = new e3("TINK", z2, i11);
        H = new e3("CRUNCHY", z2, i11);
        I = new e3("NO_PREFIX", z2, i11);
        int i12 = 3;
        J = new e3("SHA1", z2, i12);
        K = new e3("SHA224", z2, i12);
        L = new e3("SHA256", z2, i12);
        M = new e3("SHA384", z2, i12);
        N = new e3("SHA512", z2, i12);
        int i13 = 4;
        O = new e3("TINK", z2, i13);
        P = new e3("CRUNCHY", z2, i13);
        Q = new e3("NO_PREFIX", z2, i13);
        int i14 = 5;
        R = new e3("TINK", z2, i14);
        S = new e3("CRUNCHY", z2, i14);
        T = new e3("NO_PREFIX", z2, i14);
        int i15 = 6;
        U = new e3("TINK", z2, i15);
        V = new e3("CRUNCHY", z2, i15);
        W = new e3("NO_PREFIX", z2, i15);
        int i16 = 7;
        X = new e3("TINK", z2, i16);
        Y = new e3("CRUNCHY", z2, i16);
        Z = new e3("NO_PREFIX", z2, i16);
        int i17 = 8;
        f16352a0 = new e3("TINK", z2, i17);
        f16353b0 = new e3("NO_PREFIX", z2, i17);
        int i18 = 9;
        f16355c0 = new e3("ASSUME_AES_GCM", z2, i18);
        f16357d0 = new e3("ASSUME_XCHACHA20POLY1305", z2, i18);
        f16359e0 = new e3("ASSUME_CHACHA20POLY1305", z2, i18);
        f16361f0 = new e3("ASSUME_AES_CTR_HMAC", z2, i18);
        g0 = new e3("ASSUME_AES_EAX", z2, i18);
        h0 = new e3("ASSUME_AES_GCM_SIV", z2, i18);
        int i19 = 10;
        f16362i0 = new e3("TINK", z2, i19);
        f16363j0 = new e3("NO_PREFIX", z2, i19);
        int i20 = 11;
        f16364k0 = new e3("TINK", z2, i20);
        f16365l0 = new e3("NO_PREFIX", z2, i20);
        int i21 = 12;
        f16366m0 = new e3("TINK", z2, i21);
        f16367n0 = new e3("CRUNCHY", z2, i21);
        f16368o0 = new e3("NO_PREFIX", z2, i21);
        int i22 = 13;
        f16369p0 = new e3("TINK", z2, i22);
        f16370q0 = new e3("CRUNCHY", z2, i22);
        f16371r0 = new e3("NO_PREFIX", z2, i22);
        int i23 = 14;
        f16372s0 = new e3("TINK", z2, i23);
        f16373t0 = new e3("CRUNCHY", z2, i23);
        f16374u0 = new e3("NO_PREFIX", z2, i23);
        int i24 = 15;
        f16375v0 = new e3("TINK", z2, i24);
        f16376w0 = new e3("CRUNCHY", z2, i24);
        f16377x0 = new e3("NO_PREFIX", z2, i24);
        int i25 = 16;
        f16378y0 = new e3("TINK", z2, i25);
        f16379z0 = new e3("CRUNCHY", z2, i25);
        A0 = new e3("LEGACY", z2, i25);
        B0 = new e3("NO_PREFIX", z2, i25);
        int i26 = 17;
        C0 = new e3("TINK", z2, i26);
        D0 = new e3("CRUNCHY", z2, i26);
        E0 = new e3("LEGACY", z2, i26);
        F0 = new e3("NO_PREFIX", z2, i26);
    }

    public /* synthetic */ e3() {
        this.f16380a = 18;
    }

    public byte[] a(int i4, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        uf ufVar = uf.f16881c;
        String str = this.f16381b;
        Mac mac = (Mac) ufVar.f16885a.a(str);
        if (i4 > mac.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        byte[] bArr3 = new byte[i4];
        mac.init(new SecretKeySpec(bArr, str));
        byte[] bArrDoFinal = new byte[0];
        int i10 = 1;
        int length = 0;
        while (true) {
            mac.update(bArrDoFinal);
            mac.update(bArr2);
            mac.update((byte) i10);
            bArrDoFinal = mac.doFinal();
            if (bArrDoFinal.length + length >= i4) {
                System.arraycopy(bArrDoFinal, 0, bArr3, length, i4 - length);
                return bArr3;
            }
            System.arraycopy(bArrDoFinal, 0, bArr3, length, bArrDoFinal.length);
            length += bArrDoFinal.length;
            i10++;
        }
    }

    public byte[] b(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        uf ufVar = uf.f16881c;
        String str = this.f16381b;
        Mac mac = (Mac) ufVar.f16885a.a(str);
        if (bArr2 == null || bArr2.length == 0) {
            mac.init(new SecretKeySpec(new byte[mac.getMacLength()], str));
        } else {
            mac.init(new SecretKeySpec(bArr2, str));
        }
        return mac.doFinal(bArr);
    }

    public String toString() {
        switch (this.f16380a) {
            case 0:
                return this.f16381b;
            case 1:
                return this.f16381b;
            case 2:
                return this.f16381b;
            case 3:
                return this.f16381b;
            case 4:
                return this.f16381b;
            case 5:
                return this.f16381b;
            case 6:
                return this.f16381b;
            case 7:
                return this.f16381b;
            case 8:
                return this.f16381b;
            case 9:
                return this.f16381b;
            case 10:
                return this.f16381b;
            case 11:
                return this.f16381b;
            case 12:
                return this.f16381b;
            case 13:
                return this.f16381b;
            case 14:
                return this.f16381b;
            case 15:
                return this.f16381b;
            case 16:
                return this.f16381b;
            case 17:
                return this.f16381b;
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.y
    public y zza(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new JSONObject(str).getString("error"));
            jSONObject.getInt("code");
            this.f16381b = jSONObject.getString("message");
            return this;
        } catch (NullPointerException | JSONException e10) {
            Log.e("com.google.android.gms.internal.firebase-auth-api.e3", "Failed to parse error for string [" + str + "] with exception: " + e10.getMessage());
            throw new j(f0.o("Failed to parse error for string [", str, "]"), e10);
        }
    }

    public /* synthetic */ e3(String str, boolean z2, int i4) {
        this.f16380a = i4;
        this.f16381b = str;
    }

    public e3(String str, int i4) {
        this.f16380a = i4;
        switch (i4) {
            case 20:
                z.e(str);
                this.f16381b = str;
                break;
            default:
                z.e(str);
                this.f16381b = str;
                break;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.x
    public String zza() throws JSONException {
        switch (this.f16380a) {
            case 19:
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("grantType", "refresh_token");
                jSONObject.put("refreshToken", this.f16381b);
                return jSONObject.toString();
            case 20:
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("idToken", this.f16381b);
                return jSONObject2.toString();
            default:
                JSONObject jSONObject3 = new JSONObject();
                String str = this.f16381b;
                if (!TextUtils.isEmpty(str)) {
                    jSONObject3.put("tenantId", str);
                }
                if (!TextUtils.isEmpty("CLIENT_TYPE_ANDROID")) {
                    jSONObject3.put("clientType", "CLIENT_TYPE_ANDROID");
                }
                if (!TextUtils.isEmpty("RECAPTCHA_ENTERPRISE")) {
                    jSONObject3.put("recaptchaVersion", "RECAPTCHA_ENTERPRISE");
                }
                return jSONObject3.toString();
        }
    }
}
