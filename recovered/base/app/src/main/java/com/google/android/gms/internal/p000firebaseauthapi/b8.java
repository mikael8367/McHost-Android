package com.google.android.gms.internal.p000firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.ads.rb1;
import com.google.android.recaptcha.internal.a;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import java.util.Arrays;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.KeyAgreement;
import l.c;
import org.json.JSONException;
import org.json.JSONObject;
import s.f0;
import t.f;
import w8.z;
import we.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l8 f16237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j8 f16238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w7 f16239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u7 f16240f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final l8 f16250q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final j8 f16251r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final w7 f16252s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final u7 f16253t;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f16235a = {1, 2, 3, 4, 5, 6, 7};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o3 f16236b = new o3();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final y3 f16241g = new y3(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p8 f16242h = new p8(w4.class, z2.class, new u4(3));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l8 f16243i = new l8(d4.class, new u4(9));
    public static final j8 j = new j8("type.googleapis.com/google.crypto.tink.AesEaxKey", new u4(11));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final w7 f16244k = new w7(b4.class, new u4(10));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u7 f16245l = new u7("type.googleapis.com/google.crypto.tink.AesEaxKey", new u4(12));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l8 f16246m = new l8(j4.class, new u4(17));

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final j8 f16247n = new j8("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new u4(19));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final w7 f16248o = new w7(h4.class, new u4(18));

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final u7 f16249p = new u7("type.googleapis.com/google.crypto.tink.AesGcmSivKey", new u4(20));

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m5 f16254u = new m5(21);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String[] f16255v = {"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"};

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int[] f16256w = {0, 3, 6, 9, 12, 16, 19, 22, 25, 28};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f16257x = {0, 2, 3, 5, 6, 0, 1, 3, 4, 6};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f16258y = {67108863, 33554431};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f16259z = {26, 25};

    static {
        int i4 = 26;
        f16237c = new l8(q4.class, new p3(i4));
        int i10 = 25;
        f16238d = new j8("type.googleapis.com/google.crypto.tink.KmsAeadKey", new p3(i10));
        int i11 = 28;
        f16239e = new w7(r4.class, new p3(i11));
        int i12 = 27;
        f16240f = new u7("type.googleapis.com/google.crypto.tink.KmsAeadKey", new p3(i12));
        f16250q = new l8(x4.class, new u4(i4));
        f16251r = new j8("type.googleapis.com/google.crypto.tink.XAesGcmKey", new u4(i10));
        f16252s = new w7(w4.class, new u4(i11));
        f16253t = new u7("type.googleapis.com/google.crypto.tink.XAesGcmKey", new u4(i12));
    }

    public static Provider A() {
        for (int i4 = 0; i4 < 3; i4++) {
            Provider provider = Security.getProvider(f16255v[i4]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    public static ECParameterSpec B(tf tfVar) throws NoSuchAlgorithmException {
        int iOrdinal = tfVar.ordinal();
        if (iOrdinal == 0) {
            return p7.f16720a;
        }
        if (iOrdinal == 1) {
            return p7.f16721b;
        }
        if (iOrdinal == 2) {
            return p7.f16722c;
        }
        throw new NoSuchAlgorithmException("curve not implemented:".concat(String.valueOf(tfVar)));
    }

    public static ECPoint C(EllipticCurve ellipticCurve, sf sfVar, byte[] bArr) throws GeneralSecurityException {
        int iE = e(ellipticCurve);
        int iOrdinal = sfVar.ordinal();
        boolean z2 = false;
        if (iOrdinal == 0) {
            if (bArr.length != (iE * 2) + 1) {
                throw new GeneralSecurityException("invalid point size");
            }
            if (bArr[0] != 4) {
                throw new GeneralSecurityException("invalid point format");
            }
            int i4 = iE + 1;
            ECPoint eCPoint = new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArr, 1, i4)), new BigInteger(1, Arrays.copyOfRange(bArr, i4, bArr.length)));
            p7.g(eCPoint, ellipticCurve);
            return eCPoint;
        }
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                throw new GeneralSecurityException("invalid format:".concat(String.valueOf(sfVar)));
            }
            if (bArr.length != iE * 2) {
                throw new GeneralSecurityException("invalid point size");
            }
            ECPoint eCPoint2 = new ECPoint(new BigInteger(1, Arrays.copyOf(bArr, iE)), new BigInteger(1, Arrays.copyOfRange(bArr, iE, bArr.length)));
            p7.g(eCPoint2, ellipticCurve);
            return eCPoint2;
        }
        BigInteger bigIntegerD = p7.d(ellipticCurve);
        if (bArr.length != iE + 1) {
            throw new GeneralSecurityException("compressed point has wrong length");
        }
        byte b10 = bArr[0];
        if (b10 != 2) {
            if (b10 != 3) {
                throw new GeneralSecurityException("invalid format");
            }
            z2 = true;
        }
        BigInteger bigInteger = new BigInteger(1, Arrays.copyOfRange(bArr, 1, bArr.length));
        if (bigInteger.signum() == -1 || bigInteger.compareTo(bigIntegerD) >= 0) {
            throw new GeneralSecurityException("x is out of range");
        }
        return new ECPoint(bigInteger, y(bigInteger, z2, ellipticCurve));
    }

    public static void D() {
        try {
            if (q5.a()) {
                throw new GeneralSecurityException("Cannot use non-FIPS-compliant AeadConfigurationV1 in FIPS mode");
            }
        } catch (GeneralSecurityException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static void E(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i4 << 3)));
        }
    }

    public static void F(int i4, int i10) {
        String strV;
        if (i4 < 0 || i4 >= i10) {
            if (i4 < 0) {
                strV = v("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(c.e(i10, "negative size: "));
                }
                strV = v("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strV);
        }
    }

    public static void G(int i4, int i10, int i11) {
        String strA0;
        if (i4 < 0 || i10 < i4 || i10 > i11) {
            if (i4 < 0 || i4 > i11) {
                strA0 = a0(i4, i11, "start index");
            } else {
                strA0 = (i10 < 0 || i10 > i11) ? a0(i10, i11, "end index") : v("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strA0);
        }
    }

    public static void H(String str, x xVar, c0 c0Var, y yVar, d dVar) {
        try {
            z.h(xVar);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setDoOutput(true);
            byte[] bytes = xVar.zza().getBytes(Charset.defaultCharset());
            httpURLConnection.setFixedLengthStreamingMode(bytes.length);
            httpURLConnection.setRequestProperty("Content-Type", "application/json");
            httpURLConnection.setConnectTimeout(UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
            httpURLConnection.setReadTimeout(60000);
            dVar.u(httpURLConnection);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream(), bytes.length);
            try {
                bufferedOutputStream.write(bytes, 0, bytes.length);
                bufferedOutputStream.close();
                I(httpURLConnection, c0Var, yVar);
            } catch (Throwable th2) {
                try {
                    bufferedOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (NullPointerException e10) {
            e = e10;
            c0Var.zza(e.getMessage());
        } catch (SocketTimeoutException unused) {
            c0Var.zza("TIMEOUT");
        } catch (UnknownHostException unused2) {
            c0Var.zza("<<Network Error>>");
        } catch (IOException e11) {
            e = e11;
            c0Var.zza(e.getMessage());
        } catch (JSONException e12) {
            e = e12;
            c0Var.zza(e.getMessage());
        }
    }

    public static void I(HttpURLConnection httpURLConnection, c0 c0Var, y yVar) {
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                boolean z2 = false;
                InputStream inputStream = responseCode >= 200 && responseCode < 300 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                StringBuilder sb2 = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sb2.append(line);
                        }
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
                bufferedReader.close();
                String string = sb2.toString();
                if (responseCode >= 200 && responseCode < 300) {
                    z2 = true;
                }
                if (z2) {
                    c0Var.f(i(string, yVar));
                } else {
                    c0Var.zza(U(string));
                }
                httpURLConnection.disconnect();
            } catch (Throwable th4) {
                httpURLConnection.disconnect();
                throw th4;
            }
        } catch (j e10) {
            e = e10;
            c0Var.zza(e.getMessage());
            httpURLConnection.disconnect();
        } catch (SocketTimeoutException unused) {
            c0Var.zza("TIMEOUT");
            httpURLConnection.disconnect();
        } catch (IOException e11) {
            e = e11;
            c0Var.zza(e.getMessage());
            httpURLConnection.disconnect();
        }
    }

    public static void J(JSONObject jSONObject, String str, String str2) throws JSONException {
        jSONObject.put(str, str2);
        jSONObject.put("recaptchaVersion", "RECAPTCHA_ENTERPRISE");
        jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
    }

    public static void K(byte[] bArr, long j10, int i4) {
        int i10 = 0;
        while (i10 < 4) {
            bArr[i4 + i10] = (byte) (255 & j10);
            i10++;
            j10 >>= 8;
        }
    }

    public static void L(long[] jArr) {
        jArr[10] = 0;
        int i4 = 0;
        while (i4 < 10) {
            long j10 = jArr[i4];
            long j11 = j10 / 67108864;
            jArr[i4] = j10 - (j11 << 26);
            int i10 = i4 + 1;
            long j12 = jArr[i10] + j11;
            jArr[i10] = j12;
            long j13 = j12 / 33554432;
            jArr[i10] = j12 - (j13 << 25);
            i4 += 2;
            jArr[i4] = jArr[i4] + j13;
        }
        long j14 = jArr[0];
        long j15 = jArr[10];
        long j16 = j14 + (j15 << 4);
        jArr[0] = j16;
        long j17 = j16 + (j15 << 1);
        jArr[0] = j17;
        long j18 = j17 + j15;
        jArr[0] = j18;
        jArr[10] = 0;
        long j19 = j18 / 67108864;
        jArr[0] = j18 - (j19 << 26);
        jArr[1] = jArr[1] + j19;
    }

    public static void M(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[19];
        e0(jArr4, jArr2, jArr3);
        c0(jArr4);
        L(jArr4);
        System.arraycopy(jArr4, 0, jArr, 0, 10);
    }

    public static byte[] N(l3 l3Var) {
        v6 v6VarB = l3Var instanceof c8 ? ((c8) l3Var).f16285a : g8.f16459b.b(l3Var);
        vd vdVarS = wd.s();
        vdVarS.i((String) v6VarB.f16904c);
        vdVarS.h((f1) v6VarB.f16903b);
        vdVarS.j(b((m3) v6VarB.f16905d));
        return ((wd) vdVarS.d()).c();
    }

    public static byte[] O(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Expected a string of even length");
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i4 = 0; i4 < length; i4++) {
            int i10 = i4 * 2;
            int iDigit = Character.digit(str.charAt(i10), 16);
            int iDigit2 = Character.digit(str.charAt(i10 + 1), 16);
            if (iDigit == -1 || iDigit2 == -1) {
                throw new IllegalArgumentException("input is not hexadecimal");
            }
            bArr[i4] = (byte) ((iDigit << 4) + iDigit2);
        }
        return bArr;
    }

    public static byte[] P(ECPrivateKey eCPrivateKey, ECPublicKey eCPublicKey) throws GeneralSecurityException {
        try {
            if (!p7.h(eCPublicKey.getParams(), eCPrivateKey.getParams())) {
                throw new GeneralSecurityException("invalid public key spec");
            }
            ECPoint w9 = eCPublicKey.getW();
            p7.g(w9, eCPrivateKey.getParams().getCurve());
            PublicKey publicKeyGeneratePublic = ((KeyFactory) uf.f16884f.f16885a.a("EC")).generatePublic(new ECPublicKeySpec(w9, eCPrivateKey.getParams()));
            KeyAgreement keyAgreement = (KeyAgreement) uf.f16882d.f16885a.a("ECDH");
            keyAgreement.init(eCPrivateKey);
            try {
                keyAgreement.doPhase(publicKeyGeneratePublic, true);
                byte[] bArrGenerateSecret = keyAgreement.generateSecret();
                EllipticCurve curve = eCPrivateKey.getParams().getCurve();
                BigInteger bigInteger = new BigInteger(1, bArrGenerateSecret);
                if (bigInteger.signum() == -1 || bigInteger.compareTo(p7.d(curve)) >= 0) {
                    throw new GeneralSecurityException("shared secret is out of range");
                }
                y(bigInteger, true, curve);
                return bArrGenerateSecret;
            } catch (IllegalStateException e10) {
                throw new GeneralSecurityException(e10);
            }
        } catch (IllegalArgumentException | NullPointerException e11) {
            throw new GeneralSecurityException(e11);
        }
    }

    public static byte[] Q(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jF = f(0, bArr) & 67108863;
        int i4 = 3;
        long jF2 = (f(3, bArr) >> 2) & 67108611;
        long jF3 = (f(6, bArr) >> 4) & 67092735;
        long jF4 = (f(9, bArr) >> 6) & 66076671;
        long jF5 = (f(12, bArr) >> 8) & 1048575;
        long j10 = jF2 * 5;
        long j11 = jF3 * 5;
        long j12 = jF4 * 5;
        long j13 = jF5 * 5;
        byte[] bArr3 = new byte[17];
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        int i10 = 0;
        while (i10 < bArr2.length) {
            int iMin = Math.min(16, bArr2.length - i10);
            System.arraycopy(bArr2, i10, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, 17, (byte) 0);
            }
            long jF6 = j18 + (f(0, bArr3) & 67108863);
            long jF7 = j14 + ((f(i4, bArr3) >> 2) & 67108863);
            long jF8 = j15 + ((f(6, bArr3) >> 4) & 67108863);
            long jF9 = j16 + ((f(9, bArr3) >> 6) & 67108863);
            long j19 = jF2;
            long jF10 = j17 + (((f(12, bArr3) >> 8) & 67108863) | ((long) (bArr3[16] << 24)));
            long j20 = (jF10 * j10) + (jF9 * j11) + (jF8 * j12) + (jF7 * j13) + (jF6 * jF);
            long j21 = (jF10 * j11) + (jF9 * j12) + (jF8 * j13) + (jF7 * jF) + (jF6 * j19);
            long j22 = (jF10 * j12) + (jF9 * j13) + (jF8 * jF) + (jF7 * j19) + (jF6 * jF3);
            long j23 = (jF10 * j13) + (jF9 * jF) + (jF8 * j19) + (jF7 * jF3) + (jF6 * jF4);
            long j24 = jF9 * j19;
            long j25 = jF10 * jF;
            long j26 = j21 + (j20 >> 26);
            long j27 = j22 + (j26 >> 26);
            long j28 = j23 + (j27 >> 26);
            long j29 = j25 + j24 + (jF8 * jF3) + (jF7 * jF4) + (jF6 * jF5) + (j28 >> 26);
            long j30 = j29 >> 26;
            j17 = j29 & 67108863;
            long j31 = (j30 * 5) + (j20 & 67108863);
            i10 += 16;
            j15 = j27 & 67108863;
            j16 = j28 & 67108863;
            j18 = j31 & 67108863;
            j14 = (j26 & 67108863) + (j31 >> 26);
            jF2 = j19;
            i4 = 3;
        }
        long j32 = j15 + (j14 >> 26);
        long j33 = j32 & 67108863;
        long j34 = j16 + (j32 >> 26);
        long j35 = j34 & 67108863;
        long j36 = j17 + (j34 >> 26);
        long j37 = j36 & 67108863;
        long j38 = ((j36 >> 26) * 5) + j18;
        long j39 = j38 >> 26;
        long j40 = j38 & 67108863;
        long j41 = (j14 & 67108863) + j39;
        long j42 = j40 + 5;
        long j43 = j42 & 67108863;
        long j44 = j41 + (j42 >> 26);
        long j45 = j33 + (j44 >> 26);
        long j46 = j35 + (j45 >> 26);
        long j47 = j46 & 67108863;
        long j48 = (j37 + (j46 >> 26)) - 67108864;
        long j49 = j48 >> 63;
        long j50 = j40 & j49;
        long j51 = j41 & j49;
        long j52 = j33 & j49;
        long j53 = j35 & j49;
        long j54 = j37 & j49;
        long j55 = ~j49;
        long j56 = j51 | (j44 & 67108863 & j55);
        long j57 = j52 | (j45 & 67108863 & j55);
        long j58 = j53 | (j47 & j55);
        long j59 = (j50 | (j43 & j55) | (j56 << 26)) & 4294967295L;
        long j60 = ((j56 >> 6) | (j57 << 20)) & 4294967295L;
        long j61 = ((j57 >> 12) | (j58 << 14)) & 4294967295L;
        long j62 = ((j58 >> 18) | ((j54 | (j48 & j55)) << 8)) & 4294967295L;
        long jF11 = f(16, bArr) + j59;
        long j63 = jF11 & 4294967295L;
        long jF12 = f(20, bArr) + j60 + (jF11 >> 32);
        long jF13 = f(24, bArr) + j61 + (jF12 >> 32);
        long jF14 = (f(28, bArr) + j62 + (jF13 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        K(bArr4, j63, 0);
        K(bArr4, jF12 & 4294967295L, 4);
        K(bArr4, jF13 & 4294967295L, 8);
        K(bArr4, jF14, 12);
        return bArr4;
    }

    public static int[] R() {
        return (int[]) f16235a.clone();
    }

    public static e3 S(m3 m3Var) throws GeneralSecurityException {
        e3 e3Var = e3.V;
        if (m3Var == m3.f16642c) {
            return e3.U;
        }
        if (m3Var == m3.f16645f || m3Var == m3.f16643d) {
            return e3Var;
        }
        if (m3Var == m3.f16644e) {
            return e3.W;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static m3 T(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.O)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.P)) {
            return m3.f16645f;
        }
        if (e3Var.equals(e3.Q)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static String U(String str) throws j {
        if (str == null || str.isEmpty()) {
            return null;
        }
        try {
            e3 e3Var = new e3();
            e3Var.zza(str);
            if (TextUtils.isEmpty(e3Var.f16381b)) {
                throw new j("No error message: ".concat(str));
            }
            return e3Var.f16381b;
        } catch (Exception e10) {
            throw new j(c.h("Json conversion failed! ", e10.getMessage()), e10);
        }
    }

    public static String V(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length);
        for (byte b10 : bArr) {
            if (b10 == 34) {
                sb2.append("\\\"");
            } else if (b10 == 39) {
                sb2.append("\\'");
            } else if (b10 != 92) {
                switch (b10) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (b10 < 32 || b10 > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((b10 >>> 6) & 3) + 48));
                            sb2.append((char) (((b10 >>> 3) & 7) + 48));
                            sb2.append((char) ((b10 & 7) + 48));
                        } else {
                            sb2.append((char) b10);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static m3 W(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.U)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.V)) {
            return m3.f16645f;
        }
        if (e3Var.equals(e3.W)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static String X(String str) {
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, str);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static m3 Y(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.f16364k0)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.f16365l0)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static va Z(d4 d4Var) throws GeneralSecurityException {
        if (d4Var.f16307c != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(d4Var.f16307c)));
        }
        ua uaVarU = va.u();
        int i4 = d4Var.f16306b;
        uaVarU.f();
        ((va) uaVarU.f16798b).zze = i4;
        return (va) uaVarU.d();
    }

    public static int a(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.f16360f)) {
            return 1;
        }
        if (e3Var.equals(e3.C)) {
            return 2;
        }
        if (e3Var.equals(e3.D)) {
            return 3;
        }
        if (e3Var.equals(e3.E)) {
            return 4;
        }
        if (e3Var.equals(e3.F)) {
            return 5;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(String.valueOf(e3Var)));
    }

    public static String a0(int i4, int i10, String str) {
        if (i4 < 0) {
            return v("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i10 >= 0) {
            return v("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(c.e(i10, "negative size: "));
    }

    public static int b(m3 m3Var) throws GeneralSecurityException {
        if (m3Var.equals(m3.f16641b)) {
            return 1;
        }
        if (m3Var.equals(m3.f16642c)) {
            return 2;
        }
        if (m3Var.equals(m3.f16643d)) {
            return 3;
        }
        if (m3Var.equals(m3.f16644e)) {
            return 4;
        }
        if (m3Var.equals(m3.f16645f)) {
            return 5;
        }
        if (m3Var.equals(m3.f16646g)) {
            return 6;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static void b0(int i4, int i10) {
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(a0(i4, i10, "index"));
        }
    }

    public static int c(String str) {
        int length = str.length();
        int i4 = 0;
        int i10 = 0;
        while (i10 < length && str.charAt(i10) < 128) {
            i10++;
        }
        int i11 = length;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 2048) {
                try {
                    int length2 = str.length();
                    while (i10 < length2) {
                        char cCharAt2 = str.charAt(i10);
                        if (cCharAt2 < 2048) {
                            i4 += (127 - cCharAt2) >>> 31;
                        } else {
                            i4 += 2;
                            if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                                if (Character.codePointAt(str, i10) < 65536) {
                                    throw new w2("Unpaired surrogate at index " + i10 + " of " + length2);
                                }
                                i10++;
                            }
                        }
                        i10++;
                    }
                    i11 += i4;
                    break;
                } catch (w2 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            i11 += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (i11 >= length) {
            return i11;
        }
        throw new IllegalArgumentException(a.j(((long) i11) + 4294967296L, "UTF-8 length does not fit in int: "));
    }

    public static void c0(long[] jArr) {
        long j10 = jArr[8];
        long j11 = jArr[18];
        long j12 = j10 + (j11 << 4);
        jArr[8] = j12;
        long j13 = j12 + (j11 << 1);
        jArr[8] = j13;
        jArr[8] = j13 + j11;
        long j14 = jArr[7];
        long j15 = jArr[17];
        long j16 = j14 + (j15 << 4);
        jArr[7] = j16;
        long j17 = j16 + (j15 << 1);
        jArr[7] = j17;
        jArr[7] = j17 + j15;
        long j18 = jArr[6];
        long j19 = jArr[16];
        long j20 = j18 + (j19 << 4);
        jArr[6] = j20;
        long j21 = j20 + (j19 << 1);
        jArr[6] = j21;
        jArr[6] = j21 + j19;
        long j22 = jArr[5];
        long j23 = jArr[15];
        long j24 = j22 + (j23 << 4);
        jArr[5] = j24;
        long j25 = j24 + (j23 << 1);
        jArr[5] = j25;
        jArr[5] = j25 + j23;
        long j26 = jArr[4];
        long j27 = jArr[14];
        long j28 = j26 + (j27 << 4);
        jArr[4] = j28;
        long j29 = j28 + (j27 << 1);
        jArr[4] = j29;
        jArr[4] = j29 + j27;
        long j30 = jArr[3];
        long j31 = jArr[13];
        long j32 = j30 + (j31 << 4);
        jArr[3] = j32;
        long j33 = j32 + (j31 << 1);
        jArr[3] = j33;
        jArr[3] = j33 + j31;
        long j34 = jArr[2];
        long j35 = jArr[12];
        long j36 = j34 + (j35 << 4);
        jArr[2] = j36;
        long j37 = j36 + (j35 << 1);
        jArr[2] = j37;
        jArr[2] = j37 + j35;
        long j38 = jArr[1];
        long j39 = jArr[11];
        long j40 = j38 + (j39 << 4);
        jArr[1] = j40;
        long j41 = j40 + (j39 << 1);
        jArr[1] = j41;
        jArr[1] = j41 + j39;
        long j42 = jArr[0];
        long j43 = jArr[10];
        long j44 = j42 + (j43 << 4);
        jArr[0] = j44;
        long j45 = j44 + (j43 << 1);
        jArr[0] = j45;
        jArr[0] = j45 + j43;
    }

    public static int d(String str, byte[] bArr, int i4, int i10) {
        int i11;
        int length;
        int i12;
        char cCharAt;
        int length2 = str.length();
        int i13 = i4 + i10;
        int i14 = 0;
        while (i14 < length2 && (i12 = i14 + i4) < i13 && (cCharAt = str.charAt(i14)) < 128) {
            bArr[i12] = (byte) cCharAt;
            i14++;
        }
        if (i14 == length2) {
            return i4 + length2;
        }
        int i15 = i4 + i14;
        while (i14 < length2) {
            char cCharAt2 = str.charAt(i14);
            if (cCharAt2 < 128 && i15 < i13) {
                bArr[i15] = (byte) cCharAt2;
                i15++;
            } else if (cCharAt2 < 2048 && i15 <= i13 - 2) {
                int i16 = i15 + 1;
                bArr[i15] = (byte) ((cCharAt2 >>> 6) | 960);
                i15 += 2;
                bArr[i16] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i15 > i13 - 3) {
                    if (i15 <= i13 - 4) {
                        i14++;
                        if (i14 != str.length()) {
                            char cCharAt3 = str.charAt(i14);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i15] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i15 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                int i17 = i15 + 3;
                                bArr[i15 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i15 += 4;
                                bArr[i17] = (byte) ((codePoint & 63) | 128);
                            }
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        if (bytes.length - i4 > i10) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        System.arraycopy(bytes, 0, bArr, i4, bytes.length);
                        length = bytes.length;
                    } else {
                        if (55296 > cCharAt2 || cCharAt2 > 57343 || ((i11 = i14 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i11)))) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
                        if (bytes2.length - i4 > i10) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        System.arraycopy(bytes2, 0, bArr, i4, bytes2.length);
                        length = bytes2.length;
                    }
                    return i4 + length;
                }
                bArr[i15] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i18 = i15 + 2;
                bArr[i15 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i15 += 3;
                bArr[i18] = (byte) ((cCharAt2 & '?') | 128);
            }
            i14++;
        }
        return i15;
    }

    public static void d0(long[] jArr, long[] jArr2) {
        long j10 = jArr2[0];
        long j11 = j10 * 2;
        long j12 = jArr2[1];
        long j13 = jArr2[2];
        long j14 = jArr2[3];
        long j15 = jArr2[4];
        long j16 = jArr2[5];
        long j17 = jArr2[6];
        long j18 = jArr2[7];
        long j19 = jArr2[8];
        long j20 = jArr2[9];
        long[] jArr3 = {j10 * j10, j11 * j12, ((j10 * j13) + (j12 * j12)) * 2, ((j10 * j14) + (j12 * j13)) * 2, (j11 * j15) + (j12 * 4 * j14) + (j13 * j13), ((j10 * j16) + (j12 * j15) + (j13 * j14)) * 2, ((j12 * 2 * j16) + (j10 * j17) + (j13 * j15) + (j14 * j14)) * 2, ((j10 * j18) + (j12 * j17) + (j13 * j16) + (j14 * j15)) * 2, (((((j14 * j16) + (j12 * j18)) * 2) + (j10 * j19) + (j13 * j17)) * 2) + (j15 * j15), ((j10 * j20) + (j12 * j19) + (j13 * j18) + (j14 * j17) + (j15 * j16)) * 2, ((((j12 * j20) + (j14 * j18)) * 2) + (j13 * j19) + (j15 * j17) + (j16 * j16)) * 2, ((j13 * j20) + (j14 * j19) + (j15 * j18) + (j16 * j17)) * 2, (((((j14 * j20) + (j16 * j18)) * 2) + (j15 * j19)) * 2) + (j17 * j17), ((j15 * j20) + (j16 * j19) + (j17 * j18)) * 2, ((j16 * 2 * j20) + (j17 * j19) + (j18 * j18)) * 2, ((j17 * j20) + (j18 * j19)) * 2, (j18 * 4 * j20) + (j19 * j19), j19 * 2 * j20, 2 * j20 * j20};
        c0(jArr3);
        L(jArr3);
        System.arraycopy(jArr3, 0, jArr, 0, 10);
    }

    public static int e(EllipticCurve ellipticCurve) {
        return (p7.d(ellipticCurve).subtract(BigInteger.ONE).bitLength() + 7) / 8;
    }

    public static void e0(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr[0] = jArr2[0] * jArr3[0];
        long j10 = jArr2[0];
        long j11 = jArr3[1] * j10;
        long j12 = jArr2[1];
        long j13 = jArr3[0];
        jArr[1] = (j12 * j13) + j11;
        long j14 = jArr2[1];
        long j15 = jArr3[1];
        jArr[2] = (jArr2[2] * j13) + (jArr3[2] * j10) + (j14 * 2 * j15);
        long j16 = jArr3[2];
        long j17 = jArr2[2];
        jArr[3] = (jArr2[3] * j13) + (jArr3[3] * j10) + (j17 * j15) + (j14 * j16);
        long j18 = jArr3[3];
        long j19 = jArr2[3];
        jArr[4] = (jArr2[4] * j13) + (jArr3[4] * j10) + (((j19 * j15) + (j14 * j18)) * 2) + (j17 * j16);
        long j20 = jArr3[4];
        long j21 = (j14 * j20) + (j19 * j16) + (j17 * j18);
        long j22 = jArr2[4];
        jArr[5] = (jArr2[5] * j13) + (jArr3[5] * j10) + (j22 * j15) + j21;
        long j23 = jArr3[5];
        long j24 = jArr2[5];
        jArr[6] = (jArr2[6] * j13) + (jArr3[6] * j10) + (j22 * j16) + (j17 * j20) + (((j24 * j15) + (j14 * j23) + (j19 * j18)) * 2);
        long j25 = (j24 * j16) + (j17 * j23) + (j22 * j18) + (j19 * j20);
        long j26 = jArr3[6];
        long j27 = (j14 * j26) + j25;
        long j28 = jArr2[6];
        jArr[7] = (jArr2[7] * j13) + (jArr3[7] * j10) + (j28 * j15) + j27;
        long j29 = jArr3[7];
        long j30 = (j14 * j29) + (j24 * j18) + (j19 * j23);
        long j31 = jArr2[7];
        long j32 = (((j31 * j15) + j30) * 2) + (j22 * j20);
        jArr[8] = (jArr2[8] * j13) + (jArr3[8] * j10) + (j28 * j16) + (j17 * j26) + j32;
        long j33 = (j31 * j16) + (j17 * j29) + (j28 * j18) + (j19 * j26) + (j24 * j20) + (j22 * j23);
        long j34 = jArr3[8];
        long j35 = (j14 * j34) + j33;
        long j36 = jArr2[8];
        jArr[9] = (jArr2[9] * j13) + (j10 * jArr3[9]) + (j36 * j15) + j35;
        long j37 = (j31 * j18) + (j19 * j29) + (j24 * j23);
        long j38 = jArr3[9];
        long j39 = jArr2[9];
        long j40 = j22 * j26;
        jArr[10] = (j36 * j16) + (j17 * j34) + (j28 * j20) + j40 + (((j15 * j39) + (j14 * j38) + j37) * 2);
        long j41 = j17 * j38;
        long j42 = j16 * j39;
        jArr[11] = j42 + j41 + (j36 * j18) + (j19 * j34) + (j31 * j20) + (j22 * j29) + (j28 * j23) + (j24 * j26);
        long j43 = j19 * j38;
        long j44 = j18 * j39;
        long j45 = j36 * j20;
        jArr[12] = j45 + (j22 * j34) + ((j44 + j43 + (j31 * j23) + (j24 * j29)) * 2) + (j28 * j26);
        long j46 = j22 * j38;
        long j47 = j20 * j39;
        jArr[13] = j47 + j46 + (j36 * j23) + (j24 * j34) + (j31 * j26) + (j28 * j29);
        long j48 = j23 * j39;
        long j49 = j36 * j26;
        jArr[14] = j49 + (j28 * j34) + ((j48 + (j24 * j38) + (j31 * j29)) * 2);
        long j50 = j28 * j38;
        long j51 = j26 * j39;
        jArr[15] = j51 + j50 + (j36 * j29) + (j31 * j34);
        jArr[16] = (((j29 * j39) + (j31 * j38)) * 2) + (j36 * j34);
        jArr[17] = (j34 * j39) + (j36 * j38);
        jArr[18] = j39 * 2 * j38;
    }

    public static long f(int i4, byte[] bArr) {
        return ((long) (((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16))) & 4294967295L;
    }

    public static boolean f0(byte[] bArr, int i4, int i10) {
        while (i4 < i10 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 >= i10) {
            return true;
        }
        while (i4 < i10) {
            int i11 = i4 + 1;
            byte b10 = bArr[i4];
            if (b10 < 0) {
                if (b10 < -32) {
                    if (i11 < i10 && b10 >= -62) {
                        i4 += 2;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return false;
                }
                if (b10 < -16) {
                    if (i11 >= i10 - 1) {
                        return false;
                    }
                    int i12 = i4 + 2;
                    byte b11 = bArr[i11];
                    if (b11 <= -65 && ((b10 != -32 || b11 >= -96) && (b10 != -19 || b11 < -96))) {
                        i4 += 3;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return false;
                }
                if (i11 >= i10 - 2) {
                    return false;
                }
                int i13 = i4 + 2;
                byte b12 = bArr[i11];
                if (b12 <= -65) {
                    if ((((b12 + 112) + (b10 << 28)) >> 30) == 0) {
                        int i14 = i4 + 3;
                        if (bArr[i13] <= -65) {
                            i4 += 4;
                            if (bArr[i14] > -65) {
                            }
                        }
                    }
                }
                return false;
            }
            i4 = i11;
        }
        return true;
    }

    public static d g(m3 m3Var, Integer num) throws GeneralSecurityException {
        if (m3Var == m3.f16644e) {
            if (num == null) {
                return i8.f16516a;
            }
            throw new GeneralSecurityException("RAW output prefix type cannot have an id requirement");
        }
        if (num == null) {
            throw new GeneralSecurityException(f0.o("idRequirement must be non-null for ", String.valueOf(m3Var), " type"));
        }
        if (m3Var == m3.f16642c) {
            return i8.b(num.intValue());
        }
        if (m3Var == m3.f16643d || m3Var == m3.f16645f) {
            return i8.a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static void g0(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i4 = 0; i4 < 10; i4++) {
            jArr[i4] = jArr2[i4] - jArr3[i4];
        }
    }

    public static j h(Exception exc, String str, String str2) {
        String message = exc.getMessage();
        StringBuilder sbL = a4.a.l("Failed to parse ", str, " for string [", str2, "] with exception: ");
        sbL.append(message);
        Log.e(str, sbL.toString());
        return new j(c.j("Failed to parse ", str, " for string [", str2, "]"), exc);
    }

    public static byte[] h0(long[] jArr) {
        long j10;
        int[] iArr;
        int i4;
        int[] iArr2;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            j10 = 19;
            iArr = f16259z;
            if (i11 >= 2) {
                break;
            }
            int i12 = 0;
            while (i12 < 9) {
                long j11 = jArrCopyOf[i12];
                int i13 = iArr[i12 & 1];
                int i14 = -((int) (((j11 >> 31) & j11) >> i13));
                jArrCopyOf[i12] = j11 + ((long) (i14 << i13));
                i12++;
                jArrCopyOf[i12] = jArrCopyOf[i12] - ((long) i14);
            }
            long j12 = jArrCopyOf[9];
            int i15 = -((int) (((j12 >> 31) & j12) >> 25));
            jArrCopyOf[9] = j12 + ((long) (i15 << 25));
            jArrCopyOf[0] = jArrCopyOf[0] - (((long) i15) * 19);
            i11++;
        }
        long j13 = jArrCopyOf[0];
        int i16 = -((int) (((j13 >> 31) & j13) >> 26));
        jArrCopyOf[0] = j13 + ((long) (i16 << 26));
        jArrCopyOf[1] = jArrCopyOf[1] - ((long) i16);
        int i17 = 0;
        while (true) {
            iArr2 = f16258y;
            if (i17 >= 2) {
                break;
            }
            int i18 = i10;
            while (i18 < 9) {
                long j14 = jArrCopyOf[i18];
                int i19 = i18 & 1;
                int i20 = i10;
                int i21 = i17;
                int i22 = (int) (j14 >> iArr[i19]);
                jArrCopyOf[i18] = j14 & ((long) iArr2[i19]);
                i18++;
                jArrCopyOf[i18] = jArrCopyOf[i18] + ((long) i22);
                i10 = i20;
                j10 = j10;
                i17 = i21;
            }
            i17++;
        }
        int i23 = i10;
        long j15 = jArrCopyOf[9];
        jArrCopyOf[9] = j15 & 33554431;
        long j16 = (((long) ((int) (j15 >> 25))) * j10) + jArrCopyOf[i23];
        jArrCopyOf[i23] = j16;
        int i24 = ~((((int) j16) - 67108845) >> 31);
        for (int i25 = 1; i25 < 10; i25++) {
            int i26 = ~(((int) jArrCopyOf[i25]) ^ iArr2[i25 & 1]);
            int i27 = i26 & (i26 << 16);
            int i28 = i27 & (i27 << 8);
            int i29 = i28 & (i28 << 4);
            int i30 = i29 & (i29 << 2);
            i24 &= (i30 & (i30 << 1)) >> 31;
        }
        jArrCopyOf[i23] = jArrCopyOf[i23] - ((long) (67108845 & i24));
        long j17 = 33554431 & i24;
        jArrCopyOf[1] = jArrCopyOf[1] - j17;
        for (i4 = 2; i4 < 10; i4 += 2) {
            jArrCopyOf[i4] = jArrCopyOf[i4] - ((long) (67108863 & i24));
            int i31 = i4 + 1;
            jArrCopyOf[i31] = jArrCopyOf[i31] - j17;
        }
        for (int i32 = i23; i32 < 10; i32++) {
            jArrCopyOf[i32] = jArrCopyOf[i32] << f16257x[i32];
        }
        byte[] bArr = new byte[32];
        for (int i33 = i23; i33 < 10; i33++) {
            int i34 = f16256w[i33];
            long j18 = bArr[i34];
            long j19 = jArrCopyOf[i33];
            bArr[i34] = (byte) (j18 | (j19 & 255));
            int i35 = i34 + 1;
            bArr[i35] = (byte) (((long) bArr[i35]) | ((j19 >> 8) & 255));
            int i36 = i34 + 2;
            bArr[i36] = (byte) (((long) bArr[i36]) | ((j19 >> 16) & 255));
            int i37 = i34 + 3;
            bArr[i37] = (byte) (((long) bArr[i37]) | ((j19 >> 24) & 255));
        }
        return bArr;
    }

    public static y i(String str, y yVar) throws j {
        try {
            return yVar.zza(str);
        } catch (Exception e10) {
            throw new j(c.h("Json conversion failed! ", e10.getMessage()), e10);
        }
    }

    public static void i0(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i4 = 0; i4 < 10; i4++) {
            jArr[i4] = jArr2[i4] + jArr3[i4];
        }
    }

    public static x1 j(long j10, Object obj) {
        x1 x1Var = (x1) u2.l(j10, obj);
        if (((d1) x1Var).f16302a) {
            return x1Var;
        }
        j2 j2Var = (j2) x1Var;
        int i4 = j2Var.f16533c;
        j2 j2VarB = j2Var.b(i4 == 0 ? 10 : i4 << 1);
        u2.d(obj, j10, j2VarB);
        return j2VarB;
    }

    public static e3 k(int i4) throws GeneralSecurityException {
        switch (u8.f16876a[f.d(i4)]) {
            case 1:
                return e3.f16360f;
            case 2:
                return e3.C;
            case 3:
                return e3.D;
            case 4:
                return e3.E;
            case 5:
                return e3.F;
            case 6:
                throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(hc.D(i4)));
            default:
                throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(hc.D(i4)));
        }
    }

    public static e3 l(m3 m3Var) throws GeneralSecurityException {
        e3 e3Var = e3.P;
        if (m3Var == m3.f16642c) {
            return e3.O;
        }
        if (m3Var == m3.f16645f || m3Var == m3.f16643d) {
            return e3Var;
        }
        if (m3Var == m3.f16644e) {
            return e3.Q;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static e3 m(g6 g6Var) {
        if (g6Var == g6.f16455d) {
            return new e3("HmacSha256", false, 22);
        }
        if (g6Var == g6.f16456e) {
            return new e3("HmacSha384", false, 22);
        }
        if (g6Var != g6.f16457f) {
            throw new IllegalArgumentException("Unrecognized HPKE KDF identifier");
        }
        return new e3("HmacSha512", false, 22);
    }

    public static l3 n(byte[] bArr) {
        try {
            wd wdVarU = wd.u(bArr, p1.f16709a);
            g8 g8Var = g8.f16459b;
            v6 v6VarE = v6.e(wdVarU.A(), o(wdVarU.z()), wdVarU.B());
            return !((w8) g8Var.f16460a.get()).f16932d.containsKey((String) v6VarE.f16904c) ? new c8(v6VarE) : g8Var.a(v6VarE);
        } catch (IOException e10) {
            throw new GeneralSecurityException("Failed to parse proto", e10);
        }
    }

    public static m3 o(int i4) throws GeneralSecurityException {
        switch (u8.f16877b[f.d(i4)]) {
            case 1:
                return m3.f16641b;
            case 2:
                return m3.f16642c;
            case 3:
                return m3.f16643d;
            case 4:
                return m3.f16644e;
            case 5:
                return m3.f16645f;
            case 6:
                return m3.f16646g;
            case 7:
                throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(hc.E(i4)));
            default:
                throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(hc.E(i4)));
        }
    }

    public static m3 p(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.f16352a0)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.f16353b0)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static w6 q(f6 f6Var) {
        if (f6Var == f6.f16428d) {
            return new r9(16);
        }
        if (f6Var == f6.f16429e) {
            return new r9(32);
        }
        if (f6Var == f6.f16430f) {
            return new m5(25);
        }
        throw new IllegalArgumentException("Unrecognized HPKE AEAD identifier");
    }

    public static x6 r(rb1 rb1Var, s8 s8Var) throws GeneralSecurityException {
        if (!y8.a(rb1Var)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        rb1Var.h();
        return new x6();
    }

    public static z6 s(h6 h6Var) {
        if (h6Var == h6.f16476g) {
            return new j7(new e3("HmacSha256", false, 22));
        }
        if (h6Var == h6.f16473d) {
            return f.p(tf.f16847a);
        }
        if (h6Var == h6.f16474e) {
            return f.p(tf.f16848b);
        }
        if (h6Var == h6.f16475f) {
            return f.p(tf.f16849c);
        }
        throw new IllegalArgumentException("Unrecognized HPKE KEM identifier");
    }

    public static String t(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e10) {
            String strI = c.i(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", c.h("Exception during lenientFormat for ", strI), (Throwable) e10);
            return c.j("<", strI, " threw ", e10.getClass().getName(), ">");
        }
    }

    public static String u(String str) {
        if (str.toLowerCase(Locale.US).startsWith("android-keystore://")) {
            return str.substring(19);
        }
        throw new IllegalArgumentException("key URI must start with android-keystore://");
    }

    public static String v(String str, Object... objArr) {
        int iIndexOf;
        StringBuilder sb2 = new StringBuilder((objArr.length * 16) + str.length());
        int i4 = 0;
        int i10 = 0;
        while (i4 < objArr.length && (iIndexOf = str.indexOf("%s", i10)) != -1) {
            sb2.append((CharSequence) str, i10, iIndexOf);
            sb2.append(t(objArr[i4]));
            i10 = iIndexOf + 2;
            i4++;
        }
        sb2.append((CharSequence) str, i10, str.length());
        if (i4 < objArr.length) {
            String str2 = " [";
            while (i4 < objArr.length) {
                sb2.append(str2);
                sb2.append(t(objArr[i4]));
                i4++;
                str2 = ", ";
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    public static String w(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            int i4 = b10 & 255;
            sb2.append("0123456789abcdef".charAt(i4 / 16));
            sb2.append("0123456789abcdef".charAt(i4 % 16));
        }
        return sb2.toString();
    }

    public static String x(byte[] bArr, int i4, int i10) throws z1 {
        if (i10 == 0) {
            return "";
        }
        if ((i4 | i10 | ((bArr.length - i4) - i10)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i10)));
        }
        int i11 = i4 + i10;
        char[] cArr = new char[i10];
        int i12 = 0;
        while (i4 < i11) {
            byte b10 = bArr[i4];
            if (b10 < 0) {
                break;
            }
            i4++;
            cArr[i12] = (char) b10;
            i12++;
        }
        while (i4 < i11) {
            int i13 = i4 + 1;
            byte b11 = bArr[i4];
            if (b11 >= 0) {
                int i14 = i12 + 1;
                cArr[i12] = (char) b11;
                while (i13 < i11) {
                    byte b12 = bArr[i13];
                    if (b12 < 0) {
                        break;
                    }
                    i13++;
                    cArr[i14] = (char) b12;
                    i14++;
                }
                i12 = i14;
                i4 = i13;
            } else if (b11 < -32) {
                if (i13 >= i11) {
                    throw z1.c();
                }
                i4 += 2;
                byte b13 = bArr[i13];
                int i15 = i12 + 1;
                if (b11 < -62 || g3.A(b13)) {
                    throw z1.c();
                }
                cArr[i12] = (char) ((b13 & 63) | ((b11 & 31) << 6));
                i12 = i15;
            } else {
                if (b11 >= -16) {
                    if (i13 >= i11 - 2) {
                        throw z1.c();
                    }
                    byte b14 = bArr[i13];
                    int i16 = i4 + 3;
                    byte b15 = bArr[i4 + 2];
                    i4 += 4;
                    byte b16 = bArr[i16];
                    int i17 = i12 + 1;
                    if (!g3.A(b14)) {
                        if ((((b14 + 112) + (b11 << 28)) >> 30) == 0 && !g3.A(b15) && !g3.A(b16)) {
                            int i18 = ((b14 & 63) << 12) | ((b11 & 7) << 18) | ((b15 & 63) << 6) | (b16 & 63);
                            cArr[i12] = (char) ((i18 >>> 10) + 55232);
                            cArr[i17] = (char) ((i18 & 1023) + 56320);
                            i12 += 2;
                        }
                    }
                    throw z1.c();
                }
                if (i13 >= i11 - 1) {
                    throw z1.c();
                }
                int i19 = i4 + 2;
                byte b17 = bArr[i13];
                i4 += 3;
                byte b18 = bArr[i19];
                int i20 = i12 + 1;
                if (g3.A(b17) || ((b11 == -32 && b17 < -96) || ((b11 == -19 && b17 >= -96) || g3.A(b18)))) {
                    throw z1.c();
                }
                cArr[i12] = (char) (((b17 & 63) << 6) | ((b11 & 15) << 12) | (b18 & 63));
                i12 = i20;
            }
        }
        return new String(cArr, 0, i12);
    }

    public static BigInteger y(BigInteger bigInteger, boolean z2, EllipticCurve ellipticCurve) throws GeneralSecurityException {
        BigInteger bigIntegerD = p7.d(ellipticCurve);
        BigInteger bigIntegerMod = bigInteger.multiply(bigInteger).add(ellipticCurve.getA()).multiply(bigInteger).add(ellipticCurve.getB()).mod(bigIntegerD);
        if (bigIntegerD.signum() != 1) {
            throw new InvalidAlgorithmParameterException("p must be positive");
        }
        BigInteger bigIntegerMod2 = bigIntegerMod.mod(bigIntegerD);
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        if (!bigIntegerMod2.equals(bigIntegerAdd)) {
            if (bigIntegerD.testBit(0) && bigIntegerD.testBit(1)) {
                bigIntegerAdd = bigIntegerMod2.modPow(bigIntegerD.add(BigInteger.ONE).shiftRight(2), bigIntegerD);
            } else if (!bigIntegerD.testBit(0) || bigIntegerD.testBit(1)) {
                bigIntegerAdd = null;
            } else {
                bigIntegerAdd = BigInteger.ONE;
                BigInteger bigIntegerShiftRight = bigIntegerD.subtract(bigIntegerAdd).shiftRight(1);
                int i4 = 0;
                while (true) {
                    BigInteger bigIntegerMod3 = bigIntegerAdd.multiply(bigIntegerAdd).subtract(bigIntegerMod2).mod(bigIntegerD);
                    if (!bigIntegerMod3.equals(BigInteger.ZERO)) {
                        BigInteger bigIntegerModPow = bigIntegerMod3.modPow(bigIntegerShiftRight, bigIntegerD);
                        BigInteger bigIntegerMod4 = BigInteger.ONE;
                        if (bigIntegerModPow.add(bigIntegerMod4).equals(bigIntegerD)) {
                            BigInteger bigIntegerShiftRight2 = bigIntegerD.add(bigIntegerMod4).shiftRight(1);
                            BigInteger bigIntegerMod5 = bigIntegerAdd;
                            for (int iBitLength = bigIntegerShiftRight2.bitLength() - 2; iBitLength >= 0; iBitLength--) {
                                BigInteger bigIntegerMultiply = bigIntegerMod5.multiply(bigIntegerMod4);
                                bigIntegerMod5 = bigIntegerMod5.multiply(bigIntegerMod5).add(bigIntegerMod4.multiply(bigIntegerMod4).mod(bigIntegerD).multiply(bigIntegerMod3)).mod(bigIntegerD);
                                BigInteger bigIntegerMod6 = bigIntegerMultiply.add(bigIntegerMultiply).mod(bigIntegerD);
                                if (bigIntegerShiftRight2.testBit(iBitLength)) {
                                    BigInteger bigIntegerMod7 = bigIntegerMod5.multiply(bigIntegerAdd).add(bigIntegerMod6.multiply(bigIntegerMod3)).mod(bigIntegerD);
                                    bigIntegerMod4 = bigIntegerAdd.multiply(bigIntegerMod6).add(bigIntegerMod5).mod(bigIntegerD);
                                    bigIntegerMod5 = bigIntegerMod7;
                                } else {
                                    bigIntegerMod4 = bigIntegerMod6;
                                }
                            }
                            bigIntegerAdd = bigIntegerMod5;
                        } else {
                            if (!bigIntegerModPow.equals(bigIntegerMod4)) {
                                throw new InvalidAlgorithmParameterException("p is not prime");
                            }
                            bigIntegerAdd = bigIntegerAdd.add(bigIntegerMod4);
                            i4++;
                            if (i4 == 128 && !bigIntegerD.isProbablePrime(80)) {
                                throw new InvalidAlgorithmParameterException("p is not prime");
                            }
                        }
                    }
                }
            }
            if (bigIntegerAdd != null && bigIntegerAdd.multiply(bigIntegerAdd).mod(bigIntegerD).compareTo(bigIntegerMod2) != 0) {
                throw new GeneralSecurityException("Could not find a modular square root");
            }
        }
        return z2 != bigIntegerAdd.testBit(0) ? bigIntegerD.subtract(bigIntegerAdd).mod(bigIntegerD) : bigIntegerAdd;
    }

    public static KeyPair z(ECParameterSpec eCParameterSpec) throws InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) uf.f16883e.f16885a.a("EC");
        keyPairGenerator.initialize(eCParameterSpec);
        return keyPairGenerator.generateKeyPair();
    }
}
