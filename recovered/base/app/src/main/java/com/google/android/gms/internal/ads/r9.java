package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r9 implements f90, ve0, com.google.android.gms.internal.p000firebaseauthapi.w6, com.google.android.gms.internal.p000firebaseauthapi.s6, f9.b, oi.g, oi.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12355b;

    public /* synthetic */ r9(int i4, byte b10) {
        this.f12354a = i4;
    }

    public static r9 j() throws Throwable {
        InputStream resourceAsStream;
        String str;
        w8.j jVar = w8.j.f34793c;
        jVar.getClass();
        y80 y80Var = w8.j.f34792b;
        w8.z.f("firebase-auth", "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = jVar.f34794a;
        if (concurrentHashMap.containsKey("firebase-auth")) {
            str = (String) concurrentHashMap.get("firebase-auth");
        } else {
            Properties properties = new Properties();
            InputStream inputStream = null;
            property = null;
            String property = null;
            inputStream = null;
            try {
                try {
                    resourceAsStream = w8.j.class.getResourceAsStream("/firebase-auth.properties");
                    try {
                        if (resourceAsStream != null) {
                            properties.load(resourceAsStream);
                            property = properties.getProperty("version", null);
                            StringBuilder sb2 = new StringBuilder(25 + String.valueOf(property).length());
                            sb2.append("firebase-auth version is ");
                            sb2.append(property);
                            String string = sb2.toString();
                            if (Log.isLoggable(y80Var.f14794a, 2)) {
                                String str2 = y80Var.f14795b;
                                if (str2 != null) {
                                    string = str2.concat(string);
                                }
                                Log.v("LibraryVersion", string);
                            }
                        } else {
                            StringBuilder sb3 = new StringBuilder(56);
                            sb3.append("Failed to get app version for libraryName: firebase-auth");
                            String string2 = sb3.toString();
                            if (Log.isLoggable(y80Var.f14794a, 5)) {
                                String str3 = y80Var.f14795b;
                                if (str3 != null) {
                                    string2 = str3.concat(string2);
                                }
                                Log.w("LibraryVersion", string2);
                            }
                        }
                    } catch (IOException e10) {
                        e = e10;
                        inputStream = resourceAsStream;
                        StringBuilder sb4 = new StringBuilder(56);
                        sb4.append("Failed to get app version for libraryName: firebase-auth");
                        String string3 = sb4.toString();
                        if (Log.isLoggable(y80Var.f14794a, 6)) {
                            String str4 = y80Var.f14795b;
                            if (str4 != null) {
                                string3 = str4.concat(string3);
                            }
                            Log.e("LibraryVersion", string3, e);
                        }
                        resourceAsStream = inputStream;
                        property = null;
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = resourceAsStream;
                        if (inputStream != null) {
                            b9.b.d(inputStream);
                        }
                        throw th;
                    }
                } catch (IOException e11) {
                    e = e11;
                }
                if (resourceAsStream != null) {
                    b9.b.d(resourceAsStream);
                }
                if (property == null) {
                    if (Log.isLoggable(y80Var.f14794a, 3)) {
                        String str5 = y80Var.f14795b;
                        Log.d("LibraryVersion", str5 != null ? str5.concat(".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used") : ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
                    }
                    str = "UNKNOWN";
                } else {
                    str = property;
                }
                concurrentHashMap.put("firebase-auth", str);
            } catch (Throwable th3) {
                th = th3;
            }
        }
        if (TextUtils.isEmpty(str) || str.equals("UNKNOWN")) {
            str = "-1";
        }
        return new r9(str);
    }

    @Override // f9.b
    public int a(Context context, String str, boolean z2) {
        return 0;
    }

    @Override // oi.f
    public boolean b() {
        switch (this.f12354a) {
            case 14:
                return true;
            default:
                return false;
        }
    }

    @Override // f9.b
    public int c(Context context, String str) {
        return this.f12355b;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.s6
    public byte[] d(int i4, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr2.length < i4) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (bArr.length != this.f12355b) {
            throw new GeneralSecurityException("invalid key size");
        }
        SecretKeySpec secretKeySpecC = com.google.android.gms.internal.p000firebaseauthapi.d5.c(bArr);
        int i10 = i4 + 12;
        if (bArr2.length < i4 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = com.google.android.gms.internal.p000firebaseauthapi.d5.a(bArr2, i4, 12);
        Cipher cipherB = com.google.android.gms.internal.p000firebaseauthapi.d5.b();
        cipherB.init(2, secretKeySpecC, algorithmParameterSpecA);
        return cipherB.doFinal(bArr2, i10, (bArr2.length - i4) - 12);
    }

    @Override // oi.f
    public boolean e() {
        switch (this.f12354a) {
            case 14:
                return false;
            default:
                return true;
        }
    }

    @Override // oi.g
    public int f() {
        switch (this.f12354a) {
            case 14:
                return 1;
            default:
                return (oi.i.I(this.f12355b) / 1024) + 104;
        }
    }

    @Override // oi.g
    public InputStream g(InputStream inputStream, oi.a aVar) {
        switch (this.f12354a) {
            case 14:
                return new oi.e(inputStream, this.f12355b);
            default:
                return new oi.i(inputStream, this.f12355b, aVar);
        }
    }

    @Override // oi.f
    public boolean h() {
        switch (this.f12354a) {
            case 14:
                return false;
            default:
                return true;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.w6
    public byte[] i(byte[] bArr, byte[] bArr2, byte[] bArr3, int i4, byte[] bArr4) throws GeneralSecurityException {
        if (bArr.length != this.f12355b) {
            throw new InvalidAlgorithmParameterException(l.c.e(bArr.length, "Unexpected key length: "));
        }
        if (!hc.b(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        SecretKeySpec secretKeySpecC = com.google.android.gms.internal.p000firebaseauthapi.d5.c(bArr);
        if (bArr2.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr3.length < i4 + 16) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecA = com.google.android.gms.internal.p000firebaseauthapi.d5.a(bArr2, 0, bArr2.length);
        Cipher cipherB = com.google.android.gms.internal.p000firebaseauthapi.d5.b();
        cipherB.init(2, secretKeySpecC, algorithmParameterSpecA);
        if (bArr4.length != 0) {
            cipherB.updateAAD(bArr4);
        }
        return cipherB.doFinal(bArr3, i4, bArr3.length - i4);
    }

    public String k() {
        return l.c.h("X", Integer.toString(this.f12355b));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.w6, com.google.android.gms.internal.p000firebaseauthapi.s6
    public int zza() {
        switch (this.f12354a) {
            case 0:
                int i4 = this.f12355b;
                if (i4 == 2) {
                    return 10;
                }
                if (i4 == 5) {
                    return 11;
                }
                if (i4 == 29) {
                    return 12;
                }
                if (i4 == 42) {
                    return 16;
                }
                if (i4 != 22) {
                    return i4 != 23 ? 0 : 15;
                }
                return 1073741824;
            case 10:
                return this.f12355b;
            default:
                return this.f12355b;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.w6
    public byte[] zzc() throws GeneralSecurityException {
        int i4 = this.f12355b;
        if (i4 == 16) {
            return com.google.android.gms.internal.p000firebaseauthapi.d7.f16319i;
        }
        if (i4 == 32) {
            return com.google.android.gms.internal.p000firebaseauthapi.d7.j;
        }
        throw new GeneralSecurityException("Could not determine HPKE AEAD ID");
    }

    public /* synthetic */ r9(int i4, int i10) {
        this.f12354a = i10;
        this.f12355b = i4;
    }

    public /* synthetic */ r9(r9 r9Var) {
        this.f12354a = 4;
        this.f12355b = r9Var.f12355b;
    }

    @Override // com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ void mo38zza(Object obj) {
        switch (this.f12354a) {
            case 2:
                ((y7.k) obj).t2(this.f12355b);
                break;
            case 6:
                ((gw1) obj).a(this.f12355b);
                break;
            case 7:
                ((gw1) obj).b(this.f12355b);
                break;
            default:
                ((gw1) obj).d(this.f12355b);
                break;
        }
    }

    public /* synthetic */ r9(fw1 fw1Var, int i4) {
        this.f12354a = 7;
        this.f12355b = i4;
    }

    public /* synthetic */ r9(fw1 fw1Var, int i4, long j) {
        this.f12354a = 6;
        this.f12355b = i4;
    }

    public /* synthetic */ r9(fw1 fw1Var, int i4, we weVar, we weVar2) {
        this.f12354a = 8;
        this.f12355b = i4;
    }

    public r9(byte[] bArr) throws oi.l {
        this.f12354a = 14;
        if (bArr.length != 1) {
            throw new oi.l("Unsupported Delta filter properties");
        }
        this.f12355b = (bArr[0] & 255) + 1;
    }

    public r9(com.google.android.gms.internal.p000firebaseauthapi.g4 g4Var) throws GeneralSecurityException {
        this.f12354a = 11;
        if (g4Var.f16451b == 12) {
            if (g4Var.f16452c == 16) {
                if (g4Var.f16453d == com.google.android.gms.internal.p000firebaseauthapi.e3.T) {
                    this.f12355b = g4Var.f16450a;
                    return;
                }
                throw new GeneralSecurityException("invalid variant");
            }
            throw new GeneralSecurityException("invalid tag size");
        }
        throw new GeneralSecurityException("invalid IV size");
    }

    public r9(int i4) throws InvalidAlgorithmParameterException {
        this.f12354a = 10;
        if (i4 != 16 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(l.c.e(i4, "Unsupported key length: "));
        }
        this.f12355b = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0062 -> B:16:0x0063). Please report as a decompilation issue!!! */
    public r9(String str) {
        this.f12354a = 9;
        ?? r7 = 3;
        r7 = 3;
        r7 = 3;
        ?? r10 = 3;
        try {
            List listT = com.google.android.gms.common.api.internal.j0.s().t(str);
            if (listT.size() == 1) {
                str = Integer.parseInt(str);
            } else if (listT.size() >= 3) {
                str = Integer.parseInt((String) listT.get(2)) + (Integer.parseInt((String) listT.get(1)) * 1000) + (Integer.parseInt((String) listT.get(0)) * 1000000);
            } else {
                str = -1;
                r7 = r10;
            }
        } catch (IllegalArgumentException e10) {
            boolean zIsLoggable = Log.isLoggable("LibraryVersionContainer", r7);
            r10 = zIsLoggable;
            if (zIsLoggable) {
                Log.d("LibraryVersionContainer", String.format("Version code parsing failed for: %s with exception %s.", str, e10));
                r10 = "Version code parsing failed for: %s with exception %s.";
            }
        }
        this.f12355b = str;
    }
}
