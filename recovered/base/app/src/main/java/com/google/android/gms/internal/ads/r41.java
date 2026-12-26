package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.RoundingMode;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r41 implements s2 {
    public static final /* synthetic */ int N = 0;
    public static final /* synthetic */ int O = 0;
    public static final /* synthetic */ int P = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f12312a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f12313b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f12314c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f12315d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f12316e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f12317f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};
    public static final int[] C = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
    public static final ob D = new ob("gads:sdk_core_location", 4, "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/sdk-core-v40-loader.html");
    public static final hi E = new hi(13);
    public static final hi F = new hi(28);
    public static final ha0 G = new ha0(9);
    public static final ha0 H = new ha0(17);
    public static final ha0 I = new ha0(23);
    public static final sn0 J = new sn0(5);
    public static final sn0 K = new sn0(12);
    public static final sn0 L = new sn0(18);
    public static final String[] M = {"AndroidOpenSSL", "GmsCore_OpenSSL", "Conscrypt"};

    public static vb1 A(int i4) throws GeneralSecurityException {
        int i10 = i4 - 2;
        if (i10 == 0) {
            return vb1.f13845c;
        }
        if (i10 == 1) {
            return vb1.f13846d;
        }
        if (i10 == 2) {
            return vb1.f13847e;
        }
        if (i10 == 3) {
            return vb1.f13848f;
        }
        if (i10 == 4) {
            return vb1.f13849g;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(Integer.toString(i10)));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005b  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:85:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0079 A[SYNTHETIC] */
    public static void B(ByteBuffer byteBuffer, boolean z2) {
        int iE;
        int i4;
        int i10;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        if (iLimit - iPosition >= 4) {
            while (iPosition < iLimit) {
                int iE2 = E(byteBuffer, iPosition, iLimit);
                if (iE2 == iLimit || (iE = iE2 + 3) >= iLimit || (i4 = (byteBuffer.get(iE) & 126) >> 1) <= 31) {
                    return;
                }
                if (i4 == 39) {
                    int i11 = iE2 + 5;
                    iE = E(byteBuffer, i11, iLimit);
                    int i12 = 0;
                    while (i11 < iE) {
                        int i13 = 0;
                        while (true) {
                            if (i11 >= iE) {
                                i12 = i12;
                                i10 = -1;
                                break;
                            }
                            int i14 = i11 + 1;
                            int i15 = byteBuffer.get(i11) & 255;
                            if (i15 != 3) {
                                if (i15 == 0) {
                                    i12++;
                                } else {
                                    i12 = 0;
                                }
                                i13 += i15;
                                if (i15 != 255) {
                                    if (i13 == 4) {
                                        i10 = i11;
                                    } else {
                                        i10 = -1;
                                    }
                                    i11 = i14;
                                    break;
                                }
                            } else if (i12 >= 2) {
                                i12 = 0;
                            } else {
                                i15 = 3;
                                if (i15 == 0) {
                                    i12++;
                                } else {
                                    i12 = 0;
                                }
                                i13 += i15;
                                if (i15 != 255) {
                                    if (i13 == 4) {
                                        i10 = i11;
                                    } else {
                                        i10 = -1;
                                    }
                                    i11 = i14;
                                    break;
                                }
                            }
                            i11 = i14;
                        }
                        if (i11 >= iE) {
                            if (i10 == -1) {
                                break;
                            }
                            byteBuffer.put(i10, (byte) -2);
                            break;
                        }
                        int i16 = 0;
                        while (i11 < iE) {
                            int i17 = i11 + 1;
                            int i18 = byteBuffer.get(i11) & 255;
                            if (i18 != 3) {
                                if (i18 == 0) {
                                    i12++;
                                } else {
                                    i12 = 0;
                                }
                                i16 += i18;
                                if (i18 != 255) {
                                    i11 = i17;
                                    break;
                                }
                            } else if (i12 >= 2) {
                                i12 = 0;
                            } else {
                                i18 = 3;
                                if (i18 == 0) {
                                    i12++;
                                } else {
                                    i12 = 0;
                                }
                                i16 += i18;
                                if (i18 != 255) {
                                    i11 = i17;
                                    break;
                                }
                            }
                            i11 = i17;
                        }
                        if (i10 != -1 && (!z2 || !eb0.f(byteBuffer, i11, Math.min(i11 + i16, iE)))) {
                            byteBuffer.put(i10, (byte) -2);
                        }
                        i12 = i12;
                        int i19 = 0;
                        while (i19 < i16 && i11 < iE) {
                            int i20 = i11 + 1;
                            int i21 = byteBuffer.get(i11) & 255;
                            if (i21 != 3) {
                                if (i21 == 0) {
                                    i12++;
                                }
                                i19++;
                                i11 = i20;
                            } else if (i12 >= 2) {
                                i19--;
                            }
                            i12 = 0;
                            i19++;
                            i11 = i20;
                        }
                    }
                }
                iPosition = iE;
            }
        }
    }

    public static void C(byte[] bArr, long j, int i4) {
        for (int i10 = 0; i10 < 4; i10++) {
            bArr[i4 + i10] = (byte) (255 & j);
            j >>= 8;
        }
    }

    public static X509Certificate[] D(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws IOException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferU = U(byteBuffer);
        ByteBuffer byteBufferU2 = U(byteBuffer);
        byte[] bArrW = W(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrW2 = null;
        byte[] bArrW3 = null;
        int i4 = -1;
        int i10 = 0;
        while (byteBufferU2.hasRemaining()) {
            i10++;
            try {
                ByteBuffer byteBufferU3 = U(byteBufferU2);
                if (byteBufferU3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i11 = byteBufferU3.getInt();
                arrayList.add(Integer.valueOf(i11));
                if (i11 != 513 && i11 != 514 && i11 != 769) {
                    switch (i11) {
                        case 257:
                        case 258:
                        case 259:
                        case 260:
                            break;
                        default:
                            continue;
                    }
                }
                if (i4 != -1) {
                    int iL = L(i11);
                    int iL2 = L(i4);
                    if (iL != 1 && iL2 == 1) {
                    }
                }
                bArrW3 = W(byteBufferU3);
                i4 = i11;
            } catch (IOException e10) {
                e = e10;
                throw new SecurityException(s.f0.m(i10, "Failed to parse signature record #", new StringBuilder(String.valueOf(i10).length() + 34)), e);
            } catch (BufferUnderflowException e11) {
                e = e11;
                throw new SecurityException(s.f0.m(i10, "Failed to parse signature record #", new StringBuilder(String.valueOf(i10).length() + 34)), e);
            }
        }
        if (i4 == -1) {
            if (i10 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i4 == 513 || i4 == 514) {
            str = "EC";
        } else if (i4 != 769) {
            switch (i4) {
                case 257:
                case 258:
                case 259:
                case 260:
                    str = "RSA";
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i4))));
            }
        } else {
            str = "DSA";
        }
        if (i4 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i4 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i4 != 769) {
            switch (i4) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i4))));
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrW));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferU);
            if (!signature.verify(bArrW3)) {
                throw new SecurityException(String.valueOf(str2).concat(" signature did not verify"));
            }
            byteBufferU.clear();
            ByteBuffer byteBufferU4 = U(byteBufferU);
            ArrayList arrayList2 = new ArrayList();
            int i12 = 0;
            while (byteBufferU4.hasRemaining()) {
                i12++;
                try {
                    ByteBuffer byteBufferU5 = U(byteBufferU4);
                    if (byteBufferU5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i13 = byteBufferU5.getInt();
                    arrayList2.add(Integer.valueOf(i13));
                    if (i13 == i4) {
                        bArrW2 = W(byteBufferU5);
                    }
                } catch (IOException e12) {
                    e = e12;
                    throw new IOException(s.f0.m(i12, "Failed to parse digest record #", new StringBuilder(String.valueOf(i12).length() + 31)), e);
                } catch (BufferUnderflowException e13) {
                    e = e13;
                    throw new IOException(s.f0.m(i12, "Failed to parse digest record #", new StringBuilder(String.valueOf(i12).length() + 31)), e);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iL3 = L(i4);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iL3), bArrW2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrW2)) {
                throw new SecurityException(O(iL3).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferU6 = U(byteBufferU);
            ArrayList arrayList3 = new ArrayList();
            int i14 = 0;
            while (byteBufferU6.hasRemaining()) {
                i14++;
                byte[] bArrW4 = W(byteBufferU6);
                try {
                    arrayList3.add(new wa((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrW4)), bArrW4));
                } catch (CertificateException e14) {
                    throw new SecurityException(s.f0.m(i14, "Failed to decode certificate #", new StringBuilder(String.valueOf(i14).length() + 30)), e14);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrW, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException e15) {
            e = e15;
            throw new SecurityException(a4.a.j(new StringBuilder(String.valueOf(str2).length() + 27), "Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeyException e16) {
            e = e16;
            throw new SecurityException(a4.a.j(new StringBuilder(String.valueOf(str2).length() + 27), "Failed to verify ", str2, " signature"), e);
        } catch (NoSuchAlgorithmException e17) {
            e = e17;
            throw new SecurityException(a4.a.j(new StringBuilder(String.valueOf(str2).length() + 27), "Failed to verify ", str2, " signature"), e);
        } catch (SignatureException e18) {
            e = e18;
            throw new SecurityException(a4.a.j(new StringBuilder(String.valueOf(str2).length() + 27), "Failed to verify ", str2, " signature"), e);
        } catch (InvalidKeySpecException e19) {
            e = e19;
            throw new SecurityException(a4.a.j(new StringBuilder(String.valueOf(str2).length() + 27), "Failed to verify ", str2, " signature"), e);
        }
    }

    public static int E(ByteBuffer byteBuffer, int i4, int i10) {
        int i11 = 0;
        while (i4 < i10) {
            int i12 = byteBuffer.get(i4) & 255;
            if (i11 >= 2 && i12 == 1) {
                return i4 - 2;
            }
            i11 = i12 == 0 ? i11 + 1 : 0;
            i4++;
        }
        return i10;
    }

    public static db1 F(Executor executor, Callable callable) {
        db1 db1Var = new db1(callable);
        executor.execute(db1Var);
        return db1Var;
    }

    public static wb1 G(int i4) throws GeneralSecurityException {
        int i10 = i4 - 2;
        if (i10 == 0) {
            return wb1.f14153c;
        }
        if (i10 == 1) {
            return wb1.f14154d;
        }
        if (i10 == 2) {
            return wb1.f14155e;
        }
        if (i10 == 3) {
            return wb1.f14156f;
        }
        if (i10 == 4) {
            return wb1.C;
        }
        if (i10 == 5) {
            return wb1.D;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(Integer.toString(i10)));
    }

    public static boolean H(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }

    public static int I(wb1 wb1Var) throws GeneralSecurityException {
        if (wb1Var.equals(wb1.f14153c)) {
            return 2;
        }
        if (wb1Var.equals(wb1.f14154d)) {
            return 3;
        }
        if (wb1Var.equals(wb1.f14155e)) {
            return 4;
        }
        if (wb1Var.equals(wb1.f14156f)) {
            return 5;
        }
        if (wb1Var.equals(wb1.C)) {
            return 6;
        }
        if (wb1Var.equals(wb1.D)) {
            return 7;
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(wb1Var.f14158b));
    }

    public static boolean J(CharSequence charSequence, String str) {
        char c10;
        int length = str.length();
        if (str == charSequence) {
            return true;
        }
        if (length == charSequence.length()) {
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt == cCharAt2 || ((c10 = (char) ((cCharAt | ' ') - 97)) < 26 && c10 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static byte[][] K(int[] iArr, sa[] saVarArr) throws DigestException {
        long j;
        int i4;
        int length;
        char c10;
        int i10 = 0;
        long jZza = 0;
        while (true) {
            j = 1048576;
            if (i10 >= 3) {
                break;
            }
            jZza += (saVarArr[i10].zza() + 1048575) / 1048576;
            i10++;
        }
        if (jZza >= 2097151) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(jZza).length() + 17);
            sb2.append("Too many chunks: ");
            sb2.append(jZza);
            throw new DigestException(sb2.toString());
        }
        byte[][] bArr = new byte[iArr.length][];
        int i11 = 0;
        while (true) {
            length = iArr.length;
            c10 = 5;
            if (i11 >= length) {
                break;
            }
            int i12 = (int) jZza;
            byte[] bArr2 = new byte[(P(iArr[i11]) * i12) + 5];
            bArr2[0] = 90;
            X(i12, bArr2);
            bArr[i11] = bArr2;
            i11++;
        }
        byte[] bArr3 = new byte[5];
        bArr3[0] = -91;
        MessageDigest[] messageDigestArr = new MessageDigest[length];
        for (int i13 = 0; i13 < iArr.length; i13++) {
            String strO = O(iArr[i13]);
            try {
                messageDigestArr[i13] = MessageDigest.getInstance(strO);
            } catch (NoSuchAlgorithmException e10) {
                throw new RuntimeException(strO.concat(" digest not supported"), e10);
            }
        }
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        for (i4 = 3; i14 < i4; i4 = 3) {
            sa saVar = saVarArr[i14];
            int i17 = i14;
            long jZza2 = saVar.zza();
            long j10 = 0;
            while (jZza2 > 0) {
                char c11 = c10;
                int i18 = i15;
                int iMin = (int) Math.min(jZza2, j);
                X(iMin, bArr3);
                for (int i19 = 0; i19 < length; i19++) {
                    messageDigestArr[i19].update(bArr3);
                }
                try {
                    saVar.c(messageDigestArr, j10, iMin);
                    int i20 = 0;
                    while (i20 < iArr.length) {
                        int i21 = iArr[i20];
                        byte[] bArr4 = bArr[i20];
                        int iP = P(i21);
                        sa saVar2 = saVar;
                        MessageDigest messageDigest = messageDigestArr[i20];
                        long j11 = jZza2;
                        int iDigest = messageDigest.digest(bArr4, (i18 * iP) + 5, iP);
                        if (iDigest != iP) {
                            String algorithm = messageDigest.getAlgorithm();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(algorithm).length() + 35 + String.valueOf(iDigest).length());
                            sb3.append("Unexpected output size of ");
                            sb3.append(algorithm);
                            sb3.append(" digest: ");
                            sb3.append(iDigest);
                            throw new RuntimeException(sb3.toString());
                        }
                        i20++;
                        saVar = saVar2;
                        jZza2 = j11;
                    }
                    sa saVar3 = saVar;
                    long j12 = iMin;
                    j10 += j12;
                    jZza2 -= j12;
                    i15 = i18 + 1;
                    c10 = c11;
                    saVar = saVar3;
                    j = 1048576;
                } catch (IOException e11) {
                    throw new DigestException(x8.b.b(new StringBuilder(String.valueOf(i18).length() + 37 + String.valueOf(i16).length()), "Failed to digest chunk #", i18, " of section #", i16), e11);
                }
            }
            i16++;
            i14 = i17 + 1;
            j = 1048576;
        }
        byte[][] bArr5 = new byte[iArr.length][];
        for (int i22 = 0; i22 < iArr.length; i22++) {
            int i23 = iArr[i22];
            byte[] bArr6 = bArr[i22];
            String strO2 = O(i23);
            try {
                bArr5[i22] = MessageDigest.getInstance(strO2).digest(bArr6);
            } catch (NoSuchAlgorithmException e12) {
                throw new RuntimeException(strO2.concat(" digest not supported"), e12);
            }
        }
        return bArr5;
    }

    public static int L(int i4) {
        if (i4 == 513) {
            return 1;
        }
        if (i4 == 514) {
            return 2;
        }
        if (i4 == 769) {
            return 1;
        }
        switch (i4) {
            case 257:
            case 259:
                return 1;
            case 258:
            case 260:
                return 2;
            default:
                throw new IllegalArgumentException("Unknown signature algorithm: 0x".concat(String.valueOf(Long.toHexString(i4))));
        }
    }

    public static db1 M(x91 x91Var, Executor executor) {
        db1 db1Var = new db1();
        db1Var.D = new cb1(db1Var, x91Var);
        executor.execute(db1Var);
        return db1Var;
    }

    public static x81 N(ListenableFuture listenableFuture, Class cls, y41 y41Var, Executor executor) {
        int i4 = y81.G;
        x81 x81Var = new x81(listenableFuture, cls, y41Var);
        listenableFuture.a(x81Var, hf1.z(executor, x81Var));
        return x81Var;
    }

    public static String O(int i4) {
        if (i4 == 1) {
            return "SHA-256";
        }
        if (i4 == 2) {
            return "SHA-512";
        }
        throw new IllegalArgumentException(s.f0.m(i4, "Unknown content digest algorthm: ", new StringBuilder(String.valueOf(i4).length() + 33)));
    }

    public static int P(int i4) {
        if (i4 == 1) {
            return 32;
        }
        if (i4 == 2) {
            return 64;
        }
        throw new IllegalArgumentException(s.f0.m(i4, "Unknown content digest algorthm: ", new StringBuilder(String.valueOf(i4).length() + 33)));
    }

    public static w81 Q(ListenableFuture listenableFuture, Class cls, y91 y91Var, Executor executor) {
        int i4 = y81.G;
        w81 w81Var = new w81(listenableFuture, cls, y91Var);
        listenableFuture.a(w81Var, hf1.z(executor, w81Var));
        return w81Var;
    }

    public static ListenableFuture R(ListenableFuture listenableFuture, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        bb1 bb1Var = new bb1();
        bb1Var.D = listenableFuture;
        wr0 wr0Var = new wr0();
        wr0Var.f14290b = bb1Var;
        bb1Var.E = scheduledExecutorService.schedule(wr0Var, j, timeUnit);
        listenableFuture.a(wr0Var, da1.f7227a);
        return bb1Var;
    }

    public static ByteBuffer S(int i4, ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i10 = i4 + iPosition;
        if (i10 < iPosition || i10 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i10);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i10);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    public static q91 T(ListenableFuture listenableFuture, y91 y91Var, Executor executor) {
        int i4 = s91.F;
        q91 q91Var = new q91(listenableFuture, y91Var);
        listenableFuture.a(q91Var, hf1.z(executor, q91Var));
        return q91Var;
    }

    public static ByteBuffer U(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            int iRemaining = byteBuffer.remaining();
            throw new IOException(s.f0.m(iRemaining, "Remaining buffer too short to contain length of length-prefixed field. Remaining: ", new StringBuilder(String.valueOf(iRemaining).length() + 82)));
        }
        int i4 = byteBuffer.getInt();
        if (i4 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i4 <= byteBuffer.remaining()) {
            return S(i4, byteBuffer);
        }
        int iRemaining2 = byteBuffer.remaining();
        throw new IOException(x8.b.b(new StringBuilder(String.valueOf(i4).length() + 79 + String.valueOf(iRemaining2).length()), "Length-prefixed field longer than remaining buffer. Field length: ", i4, ", remaining: ", iRemaining2));
    }

    public static r91 V(ListenableFuture listenableFuture, y41 y41Var, Executor executor) {
        int i4 = s91.F;
        r91 r91Var = new r91(listenableFuture, y41Var);
        listenableFuture.a(r91Var, hf1.z(executor, r91Var));
        return r91Var;
    }

    public static byte[] W(ByteBuffer byteBuffer) throws IOException {
        int i4 = byteBuffer.getInt();
        if (i4 < 0) {
            throw new IOException("Negative length");
        }
        if (i4 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i4];
            byteBuffer.get(bArr);
            return bArr;
        }
        int iRemaining = byteBuffer.remaining();
        throw new IOException(x8.b.b(new StringBuilder(String.valueOf(i4).length() + 68 + String.valueOf(iRemaining).length()), "Underflow while reading length-prefixed value. Length: ", i4, ", available: ", iRemaining));
    }

    public static void X(int i4, byte[] bArr) {
        bArr[1] = (byte) (i4 & 255);
        bArr[2] = (byte) ((i4 >>> 8) & 255);
        bArr[3] = (byte) ((i4 >>> 16) & 255);
        bArr[4] = (byte) (i4 >> 24);
    }

    public static z91 Y(ArrayList arrayList) {
        return new z91(v61.n(arrayList), true);
    }

    public static ab.g Z(Iterable iterable) {
        s61 s61Var = v61.f13811b;
        iterable.getClass();
        return new ab.g(v61.n((Collection) iterable), true);
    }

    public static int a(int i4) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if ((i4 & (-2097152)) != -2097152 || (i10 = (i4 >>> 19) & 3) == 1 || (i11 = (i4 >>> 17) & 3) == 0 || (i12 = (i4 >>> 12) & 15) == 0 || i12 == 15 || (i13 = (i4 >>> 10) & 3) == 3) {
            return -1;
        }
        int i15 = i12 - 1;
        int i16 = f12313b[i13];
        if (i10 == 2) {
            i16 /= 2;
        } else if (i10 == 0) {
            i16 /= 4;
        }
        int i17 = (i4 >>> 9) & 1;
        if (i11 == 3) {
            return ((((i10 == 3 ? f12314c[i15] : f12315d[i15]) * 12) / i16) + i17) * 4;
        }
        if (i10 == 3) {
            i14 = i11 == 2 ? f12316e[i15] : f12317f[i15];
        } else {
            i14 = C[i15];
        }
        if (i10 == 3) {
            return ((i14 * 144) / i16) + i17;
        }
        return (((i11 == 1 ? 72 : 144) * i14) / i16) + i17;
    }

    public static ListenableFuture a0(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        la1 la1Var = new la1();
        la1Var.D = listenableFuture;
        listenableFuture.a(la1Var, da1.f7227a);
        return la1Var;
    }

    public static long b(long j, long j10, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j11 = j / j10;
        long j12 = j - (j10 * j11);
        if (j12 == 0) {
            return j11;
        }
        int i4 = ((int) ((j ^ j10) >> 63)) | 1;
        switch (r81.f12353a[roundingMode.ordinal()]) {
            case 1:
                hf1.p(false);
                return j11;
            case 2:
                return j11;
            case 3:
                if (i4 >= 0) {
                    return j11;
                }
                break;
            case 4:
                break;
            case 5:
                if (i4 <= 0) {
                    return j11;
                }
                break;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j12);
                long jAbs2 = jAbs - (Math.abs(j10) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j11) == 0)) {
                        return j11;
                    }
                } else if (jAbs2 <= 0) {
                    return j11;
                }
            default:
                throw new AssertionError();
        }
        return j11 + ((long) i4);
    }

    public static void b0(ListenableFuture listenableFuture, ja1 ja1Var, Executor executor) {
        listenableFuture.a(new ka1(0, listenableFuture, ja1Var), executor);
    }

    public static ne c(Context context, String str, String str2) {
        ne neVar;
        try {
            neVar = (ne) ((LinkedBlockingQueue) new n8(context, str, str2).f10804e).poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            neVar = null;
        }
        return neVar == null ? n8.e() : neVar;
    }

    public static Object c0(Future future) {
        if (future.isDone()) {
            return bp1.l(future);
        }
        throw new IllegalStateException(s80.L("Future was expected to be done: %s", future));
    }

    public static Object d0(my myVar) {
        try {
            return bp1.l(myVar);
        } catch (ExecutionException e10) {
            if (e10.getCause() instanceof Error) {
                throw new ea1((Error) e10.getCause());
            }
            throw new bb.m(5, e10.getCause());
        }
    }

    public static final ev0 e(Context context, String str) {
        if (str != null && context != null) {
            try {
                if ("FireTVFOSDAT".equals(str)) {
                    return new ev0(context);
                }
            } catch (Exception e10) {
                bp1.r("Error creating attestation mechanism: ".concat(str), e10);
                return null;
            }
        }
        return null;
    }

    public static na1 f(Object obj) {
        return obj == null ? na1.f10830b : new na1(obj);
    }

    public static pn1 g(wb1 wb1Var, Integer num) throws GeneralSecurityException {
        String str = wb1Var.f14158b;
        if (wb1Var == wb1.f14156f) {
            if (num == null) {
                return of1.f11308a;
            }
            throw new GeneralSecurityException("RAW output prefix type cannot have an id requirement");
        }
        if (num == null) {
            throw new GeneralSecurityException(a4.a.j(new StringBuilder(str.length() + 40), "idRequirement must be non-null for ", str, " type"));
        }
        if (wb1Var == wb1.f14154d) {
            return of1.b(num.intValue());
        }
        if (wb1Var == wb1.f14155e || wb1Var == wb1.C) {
            return of1.a(num.intValue());
        }
        throw new GeneralSecurityException("Unknown OutputPrefixType: ".concat(str));
    }

    public static String h(Context context, String str, ArrayList arrayList) throws PackageManager.NameNotFoundException, CertificateEncodingException {
        if (Build.VERSION.SDK_INT <= 30 && !Build.VERSION.CODENAME.equals("S")) {
            return null;
        }
        za1 za1Var = new za1();
        context.getPackageManager().requestChecksums(str, false, 8, arrayList, new cf(za1Var, 1));
        return (String) za1Var.get();
    }

    public static String i(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            if (H(str.charAt(i4))) {
                char[] charArray = str.toCharArray();
                while (i4 < length) {
                    char c10 = charArray[i4];
                    if (H(c10)) {
                        charArray[i4] = (char) (c10 ^ ' ');
                    }
                    i4++;
                }
                return String.valueOf(charArray);
            }
            i4++;
        }
        return str;
    }

    public static Provider j() {
        for (int i4 = 0; i4 < 3; i4++) {
            Provider provider = Security.getProvider(M[i4]);
            if (provider != null) {
                return provider;
            }
        }
        return null;
    }

    public static void k(SpannableStringBuilder spannableStringBuilder, Object obj, int i4, int i10) {
        for (Object obj2 : spannableStringBuilder.getSpans(i4, i10, obj.getClass())) {
            if (spannableStringBuilder.getSpanStart(obj2) == i4 && spannableStringBuilder.getSpanEnd(obj2) == i10 && spannableStringBuilder.getSpanFlags(obj2) == 33) {
                spannableStringBuilder.removeSpan(obj2);
            }
        }
        spannableStringBuilder.setSpan(obj, i4, i10, 33);
    }

    public static void l(dm dmVar, bm bmVar, String... strArr) {
        if (bmVar == null) {
            return;
        }
        u7.k.C.f33316k.getClass();
        dmVar.a(bmVar, SystemClock.elapsedRealtime(), strArr);
    }

    public static void m(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 != null) {
            return;
        }
        String string = obj.toString();
        throw new NullPointerException(a4.a.j(new StringBuilder(string.length() + 26), "null value in entry: ", string, "=null"));
    }

    public static final void n(ug.c0 c0Var, tk0 coroutineSequence, kg.e eVar) {
        kotlin.jvm.internal.m.f(c0Var, "<this>");
        kotlin.jvm.internal.m.f(coroutineSequence, "coroutineSequence");
        ug.d0 d0Var = ug.d0.f33525d;
        af.k2 k2Var = new af.k2(coroutineSequence, eVar, (ag.c) null);
        ag.h hVarE = ug.e0.E(c0Var, ag.i.f965a);
        ug.d0 d0Var2 = ug.d0.f33522a;
        ug.a i0Var = new ug.i0(hVarE, true);
        i0Var.W(d0Var, i0Var, k2Var);
    }

    public static void o(Object[] objArr, int i4) {
        for (int i10 = 0; i10 < i4; i10++) {
            v(i10, objArr[i10]);
        }
    }

    public static byte[] p(byte[] bArr, byte[] bArr2) {
        long jS = s(0, bArr) & 67108863;
        int i4 = 3;
        long jS2 = s(3, bArr) >> 2;
        long jS3 = s(6, bArr) >> 4;
        long jS4 = s(9, bArr) >> 6;
        long jS5 = s(12, bArr) >> 8;
        byte[] bArr3 = new byte[17];
        long j = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        int i10 = 0;
        while (true) {
            int length = bArr2.length;
            if (i10 >= length) {
                long j14 = j + (j10 >> 26);
                long j15 = j14 & 67108863;
                long j16 = j11 + (j14 >> 26);
                long j17 = j16 & 67108863;
                long j18 = j12 + (j16 >> 26);
                long j19 = j18 & 67108863;
                long j20 = ((j18 >> 26) * 5) + j13;
                long j21 = j20 >> 26;
                long j22 = j20 & 67108863;
                long j23 = j22 + 5;
                long j24 = (j10 & 67108863) + j21;
                long j25 = j24 + (j23 >> 26);
                long j26 = j15 + (j25 >> 26);
                long j27 = j17 + (j26 >> 26);
                long j28 = (j19 + (j27 >> 26)) - 67108864;
                long j29 = j28 >> 63;
                long j30 = ~j29;
                long j31 = (j24 & j29) | (j25 & 67108863 & j30);
                long j32 = (j15 & j29) | (j26 & 67108863 & j30);
                long j33 = (j17 & j29) | (j27 & 67108863 & j30);
                long jS6 = s(16, bArr) + (((j23 & 67108863 & j30) | (j22 & j29) | (j31 << 26)) & 4294967295L);
                long jS7 = s(20, bArr);
                long jS8 = s(24, bArr);
                long jS9 = s(28, bArr) + (((j33 >> 18) | (((j19 & j29) | (j28 & j30)) << 8)) & 4294967295L);
                byte[] bArr4 = new byte[16];
                C(bArr4, jS6 & 4294967295L, 0);
                long j34 = jS7 + (((j31 >> 6) | (j32 << 20)) & 4294967295L) + (jS6 >> 32);
                C(bArr4, j34 & 4294967295L, 4);
                long j35 = jS8 + (((j33 << 14) | (j32 >> 12)) & 4294967295L) + (j34 >> 32);
                C(bArr4, j35 & 4294967295L, 8);
                C(bArr4, (jS9 + (j35 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int iMin = Math.min(16, length - i10);
            System.arraycopy(bArr2, i10, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, 17, (byte) 0);
            }
            long j36 = jS5 & 1048575;
            long j37 = jS4 & 66076671;
            long j38 = jS3 & 67092735;
            long j39 = jS2 & 67108611;
            long j40 = j36 * 5;
            long j41 = j37 * 5;
            long j42 = j38 * 5;
            long jS10 = j13 + (s(0, bArr3) & 67108863);
            long jS11 = j10 + ((s(i4, bArr3) >> 2) & 67108863);
            long jS12 = j + ((s(6, bArr3) >> 4) & 67108863);
            long jS13 = j11 + (s(9, bArr3) >> 6);
            long jS14 = j12 + ((s(12, bArr3) >> 8) | ((long) (bArr3[16] << 24)));
            long j43 = jS14 * jS;
            long j44 = (j39 * 5 * jS14) + (jS13 * j42) + (jS12 * j41) + (jS11 * j40) + (jS10 * jS);
            long j45 = (j42 * jS14) + (jS13 * j41) + (jS12 * j40) + (jS10 * j39) + (jS11 * jS) + (j44 >> 26);
            long j46 = j41 * jS14;
            long j47 = j46 + (jS13 * j40) + (jS11 * j39) + (jS10 * j38) + (jS12 * jS) + (j45 >> 26);
            long j48 = (jS14 * j40) + (jS12 * j39) + (jS11 * j38) + (jS10 * j37) + (jS13 * jS) + (j47 >> 26);
            long j49 = jS13 * j39;
            long j50 = j49 + (jS12 * j38) + (jS11 * j37) + (jS10 * j36) + j43 + (j48 >> 26);
            long j51 = j50 & 67108863;
            long j52 = ((j50 >> 26) * 5) + (j44 & 67108863);
            j13 = j52 & 67108863;
            j10 = (j45 & 67108863) + (j52 >> 26);
            i10 += 16;
            j11 = j48 & 67108863;
            jS2 = jS2;
            i4 = 3;
            j12 = j51;
            j = j47 & 67108863;
        }
    }

    public static X509Certificate[][] q(String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        Pair pairY;
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
        try {
            if (randomAccessFile2.length() < 22) {
                pairY = null;
            } else {
                pairY = hf1.y(randomAccessFile2, 0);
                if (pairY == null) {
                    pairY = hf1.y(randomAccessFile2, 65535);
                }
            }
            try {
                if (pairY == null) {
                    long length = randomAccessFile2.length();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 82);
                    sb2.append("Not an APK file: ZIP End of Central Directory record not found in file with ");
                    sb2.append(length);
                    sb2.append(" bytes");
                    throw new va(sb2.toString());
                }
                ByteBuffer byteBuffer = (ByteBuffer) pairY.first;
                long jLongValue = ((Long) pairY.second).longValue();
                long j = (-20) + jLongValue;
                if (j >= 0) {
                    randomAccessFile2.seek(j);
                    if (randomAccessFile2.readInt() == 1347094023) {
                        throw new va("ZIP64 APK not supported");
                    }
                }
                hf1.E(byteBuffer);
                long j10 = ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
                if (j10 >= jLongValue) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(j10).length() + 82 + String.valueOf(jLongValue).length());
                    sb3.append("ZIP Central Directory offset out of range: ");
                    sb3.append(j10);
                    sb3.append(". ZIP End of Central Directory offset: ");
                    sb3.append(jLongValue);
                    throw new va(sb3.toString());
                }
                hf1.E(byteBuffer);
                if ((((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L) + j10 != jLongValue) {
                    throw new va("ZIP Central Directory is not immediately followed by End of Central Directory");
                }
                if (j10 < 32) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(j10).length() + 67);
                    sb4.append("APK too small for APK Signing Block. ZIP Central Directory offset: ");
                    sb4.append(j10);
                    throw new va(sb4.toString());
                }
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                byteBufferAllocate.order(byteOrder);
                randomAccessFile2.seek(j10 - ((long) byteBufferAllocate.capacity()));
                randomAccessFile2.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
                if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
                    throw new va("No APK Signing Block before ZIP Central Directory");
                }
                long j11 = byteBufferAllocate.getLong(0);
                if (j11 < byteBufferAllocate.capacity() || j11 > 2147483639) {
                    StringBuilder sb5 = new StringBuilder(String.valueOf(j11).length() + 37);
                    sb5.append("APK Signing Block size out of range: ");
                    sb5.append(j11);
                    throw new va(sb5.toString());
                }
                int i4 = (int) (8 + j11);
                long j12 = j10 - ((long) i4);
                if (j12 < 0) {
                    StringBuilder sb6 = new StringBuilder(String.valueOf(j12).length() + 39);
                    sb6.append("APK Signing Block offset out of range: ");
                    sb6.append(j12);
                    throw new va(sb6.toString());
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i4);
                byteBufferAllocate2.order(byteOrder);
                randomAccessFile2.seek(j12);
                long j13 = j10;
                randomAccessFile2.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
                long j14 = byteBufferAllocate2.getLong(0);
                if (j14 != j11) {
                    StringBuilder sb7 = new StringBuilder(String.valueOf(j14).length() + 63 + String.valueOf(j11).length());
                    sb7.append("APK Signing Block sizes in header and footer do not match: ");
                    sb7.append(j14);
                    sb7.append(" vs ");
                    sb7.append(j11);
                    throw new va(sb7.toString());
                }
                Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j12));
                ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
                long jLongValue2 = ((Long) pairCreate.second).longValue();
                if (byteBuffer2.order() != byteOrder) {
                    throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
                }
                int iCapacity = byteBuffer2.capacity() - 24;
                randomAccessFile = randomAccessFile2;
                if (iCapacity < 8) {
                    StringBuilder sb8 = new StringBuilder(String.valueOf(iCapacity).length() + 17);
                    sb8.append("end < start: ");
                    sb8.append(iCapacity);
                    sb8.append(" < 8");
                    throw new IllegalArgumentException(sb8.toString());
                }
                int iCapacity2 = byteBuffer2.capacity();
                if (iCapacity > byteBuffer2.capacity()) {
                    StringBuilder sb9 = new StringBuilder(String.valueOf(iCapacity).length() + 19 + String.valueOf(iCapacity2).length());
                    sb9.append("end > capacity: ");
                    sb9.append(iCapacity);
                    sb9.append(" > ");
                    sb9.append(iCapacity2);
                    throw new IllegalArgumentException(sb9.toString());
                }
                int iLimit = byteBuffer2.limit();
                int iPosition = byteBuffer2.position();
                try {
                    byteBuffer2.position(0);
                    byteBuffer2.limit(iCapacity);
                    byteBuffer2.position(8);
                    ByteBuffer byteBufferSlice = byteBuffer2.slice();
                    byteBufferSlice.order(byteBuffer2.order());
                    byteBuffer2.position(0);
                    byteBuffer2.limit(iLimit);
                    byteBuffer2.position(iPosition);
                    int i10 = 0;
                    while (byteBufferSlice.hasRemaining()) {
                        i10++;
                        if (byteBufferSlice.remaining() < 8) {
                            StringBuilder sb10 = new StringBuilder(String.valueOf(i10).length() + 59);
                            sb10.append("Insufficient data to read size of APK Signing Block entry #");
                            sb10.append(i10);
                            throw new va(sb10.toString());
                        }
                        long j15 = byteBufferSlice.getLong();
                        if (j15 < 4 || j15 > 2147483647L) {
                            StringBuilder sb11 = new StringBuilder(String.valueOf(i10).length() + 45 + String.valueOf(j15).length());
                            sb11.append("APK Signing Block entry #");
                            sb11.append(i10);
                            sb11.append(" size out of range: ");
                            sb11.append(j15);
                            throw new va(sb11.toString());
                        }
                        int i11 = (int) j15;
                        int iPosition2 = byteBufferSlice.position() + i11;
                        if (i11 > byteBufferSlice.remaining()) {
                            int iRemaining = byteBufferSlice.remaining();
                            StringBuilder sb12 = new StringBuilder(String.valueOf(i10).length() + 45 + String.valueOf(i11).length() + 13 + String.valueOf(iRemaining).length());
                            sb12.append("APK Signing Block entry #");
                            sb12.append(i10);
                            sb12.append(" size out of range: ");
                            sb12.append(i11);
                            sb12.append(", available: ");
                            sb12.append(iRemaining);
                            throw new va(sb12.toString());
                        }
                        if (byteBufferSlice.getInt() == 1896449818) {
                            X509Certificate[][] x509CertificateArrX = x(randomAccessFile.getChannel(), new ua(S(i11 - 4, byteBufferSlice), jLongValue2, j13, jLongValue, byteBuffer));
                            randomAccessFile.close();
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused) {
                            }
                            return x509CertificateArrX;
                        }
                        long j16 = j13;
                        byteBufferSlice.position(iPosition2);
                        j13 = j16;
                    }
                    throw new va("No APK Signature Scheme v2 block in APK Signing Block");
                } catch (Throwable th2) {
                    byteBuffer2.position(0);
                    byteBuffer2.limit(iLimit);
                    byteBuffer2.position(iPosition);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            randomAccessFile = randomAccessFile2;
        }
    }

    public static int r(vb1 vb1Var) throws GeneralSecurityException {
        if (vb1Var.equals(vb1.f13845c)) {
            return 2;
        }
        if (vb1Var.equals(vb1.f13846d)) {
            return 3;
        }
        if (vb1Var.equals(vb1.f13847e)) {
            return 4;
        }
        if (vb1Var.equals(vb1.f13848f)) {
            return 5;
        }
        if (vb1Var.equals(vb1.f13849g)) {
            return 6;
        }
        throw new GeneralSecurityException("Unknown KeyMaterialType: ".concat(vb1Var.f13864b));
    }

    public static long s(int i4, byte[] bArr) {
        int i10 = bArr[i4] & 255;
        int i11 = bArr[i4 + 1] & 255;
        int i12 = bArr[i4 + 2] & 255;
        return ((long) (((bArr[i4 + 3] & 255) << 24) | (i11 << 8) | i10 | (i12 << 16))) & 4294967295L;
    }

    public static long t(long j, long j10) {
        hf1.f(j, "a");
        hf1.f(j10, "b");
        if (j == 0) {
            return j10;
        }
        if (j10 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j10);
        long j11 = j10 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j11) {
            long j12 = jNumberOfTrailingZeros - j11;
            long j13 = (j12 >> 63) & j12;
            long j14 = (j12 - j13) - j13;
            jNumberOfTrailingZeros = j14 >> Long.numberOfTrailingZeros(j14);
            j11 += j13;
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static String u(String str) {
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            char cCharAt = str.charAt(i4);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i4 < length) {
                    char c10 = charArray[i4];
                    if (c10 >= 'a' && c10 <= 'z') {
                        charArray[i4] = (char) (c10 ^ ' ');
                    }
                    i4++;
                }
                return String.valueOf(charArray);
            }
            i4++;
        }
        return str;
    }

    public static void v(int i4, Object obj) {
        if (obj == null) {
            throw new NullPointerException(s.f0.m(i4, "at index ", new StringBuilder(String.valueOf(i4).length() + 9)));
        }
    }

    public static void w(int i4, String str) {
        if (i4 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 29 + String.valueOf(i4).length());
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i4);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static X509Certificate[][] x(FileChannel fileChannel, ua uaVar) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance(AndroidStaticDeviceInfoDataSource.CERTIFICATE_TYPE_X509);
            try {
                ByteBuffer byteBufferU = U((ByteBuffer) uaVar.f13535d);
                int i4 = 0;
                while (byteBufferU.hasRemaining()) {
                    i4++;
                    try {
                        arrayList.add(D(U(byteBufferU), map, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e10) {
                        throw new SecurityException(x8.b.a(new StringBuilder(String.valueOf(i4).length() + 37), "Failed to parse/verify signer #", i4, " block"), e10);
                    }
                }
                if (i4 <= 0) {
                    throw new SecurityException("No signers found");
                }
                if (map.isEmpty()) {
                    throw new SecurityException("No content digests found");
                }
                long j = uaVar.f13532a;
                long j10 = uaVar.f13533b;
                long j11 = uaVar.f13534c;
                ByteBuffer byteBuffer = (ByteBuffer) uaVar.f13536e;
                if (map.isEmpty()) {
                    throw new SecurityException("No digests provided");
                }
                ta taVar = new ta(fileChannel, 0L, j);
                ta taVar2 = new ta(fileChannel, j10, j11 - j10);
                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                hf1.E(byteBufferDuplicate);
                int iPosition = byteBufferDuplicate.position() + 16;
                if (j < 0 || j > 4294967295L) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 27);
                    sb2.append("uint32 value of out range: ");
                    sb2.append(j);
                    throw new IllegalArgumentException(sb2.toString());
                }
                byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition, (int) j);
                ry0 ry0Var = new ry0(byteBufferDuplicate);
                int size = map.size();
                int[] iArr = new int[size];
                Iterator it = map.keySet().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    iArr[i10] = ((Integer) it.next()).intValue();
                    i10++;
                }
                try {
                    byte[][] bArrK = K(iArr, new sa[]{taVar, taVar2, ry0Var});
                    for (int i11 = 0; i11 < size; i11++) {
                        int i12 = iArr[i11];
                        if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i12)), bArrK[i11])) {
                            throw new SecurityException(O(i12).concat(" digest of contents did not verify"));
                        }
                    }
                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                } catch (DigestException e11) {
                    throw new SecurityException("Failed to compute digest(s) of contents", e11);
                }
            } catch (IOException e12) {
                throw new SecurityException("Failed to read list of signers", e12);
            }
        } catch (CertificateException e13) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e13);
        }
    }

    public static long y(long j, long j10) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j10) + Long.numberOfLeadingZeros(j10) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j10;
        }
        long j11 = j ^ j10;
        long j12 = (j11 >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j10 == Long.MIN_VALUE) & (j < 0)))) {
            long j13 = j * j10;
            if (j == 0 || j13 / j == j10) {
                return j13;
            }
        }
        return j12;
    }

    public static ma1 z(Throwable th2) {
        th2.getClass();
        ma1 ma1Var = new ma1();
        ma1Var.f(th2);
        return ma1Var;
    }
}
