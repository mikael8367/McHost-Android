package com.google.android.gms.internal.p000firebaseauthapi;

import a8.g;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.bc0;
import com.google.android.gms.internal.ads.ch1;
import com.google.android.gms.internal.ads.ko1;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.ads.rb1;
import com.google.android.gms.internal.ads.vx1;
import com.google.android.recaptcha.internal.a;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import javax.crypto.Mac;
import l.c;
import w8.z;
import za.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g3 implements n9 {
    public static final l8 G;
    public static final j8 H;
    public static final w7 I;
    public static final u7 J;
    public static final l8 O;
    public static final j8 P;
    public static final w7 Q;
    public static final u7 R;
    public static final l8 U;
    public static final j8 V;
    public static final w7 W;
    public static final u7 X;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p3 f16445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l8 f16446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j8 f16447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w7 f16448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u7 f16449f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p3 f16444a = new p3(12);
    public static final l8 C = new l8(a4.class, new u4(5));
    public static final j8 D = new j8("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new u4(7));
    public static final w7 E = new w7(w3.class, new u4(6));
    public static final u7 F = new u7("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new u4(8));
    public static final l8 K = new l8(m4.class, new u4(21));
    public static final j8 L = new j8("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new u4(23));
    public static final w7 M = new w7(k4.class, new u4(22));
    public static final u7 N = new u7("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", new u4(24));
    public static final byte[] S = new byte[0];
    public static final byte[][] T = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, 22, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, 22, 95, 73, -72, 0}, new byte[]{95, -100, -107, -68, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, -17, 91, 4, 68, 92, -60, 88, 28, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};

    static {
        int i4 = 16;
        f16445b = new p3(i4);
        int i10 = 29;
        f16446c = new l8(s4.class, new p3(i10));
        int i11 = 1;
        f16447d = new j8("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new u4(i11));
        int i12 = 0;
        f16448e = new w7(t4.class, new u4(i12));
        int i13 = 2;
        f16449f = new u7("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new u4(i13));
        int i14 = 14;
        G = new l8(g4.class, new u4(i14));
        int i15 = 13;
        H = new j8("type.googleapis.com/google.crypto.tink.AesGcmKey", new u4(i15));
        I = new w7(e4.class, new u4(i4));
        int i16 = 15;
        J = new u7("type.googleapis.com/google.crypto.tink.AesGcmKey", new u4(i16));
        O = new l8(a5.class, new m5(i12));
        P = new j8("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new u4(i10));
        Q = new w7(y4.class, new m5(i13));
        R = new u7("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", new m5(i11));
        U = new l8(a9.class, new u6(i15));
        V = new j8("type.googleapis.com/google.crypto.tink.AesCmacKey", new u6(i16));
        W = new w7(x8.class, new u6(i14));
        X = new u7("type.googleapis.com/google.crypto.tink.AesCmacKey", new u6(i4));
    }

    public static boolean A(byte b10) {
        return b10 > -65;
    }

    public static void A0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.l(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int iO = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iO += m1.o(((Long) list.get(i11)).longValue());
        }
        m1Var.p(iO);
        while (i10 < list.size()) {
            m1Var.m(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static boolean C(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static byte[] D() {
        byte[] bArrA = v8.a(32);
        bArrA[0] = (byte) (bArrA[0] | 7);
        byte b10 = (byte) (bArrA[31] & 63);
        bArrA[31] = b10;
        bArrA[31] = (byte) (b10 | 128);
        return bArrA;
    }

    public static byte[] E(BigInteger bigInteger) {
        if (bigInteger.signum() != -1) {
            return bigInteger.toByteArray();
        }
        throw new IllegalArgumentException("n must not be negative");
    }

    public static byte[] F(BigInteger bigInteger, int i4) throws GeneralSecurityException {
        if (bigInteger.signum() == -1) {
            throw new IllegalArgumentException("integer must be nonnegative");
        }
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i4) {
            return byteArray;
        }
        int i10 = i4 + 1;
        if (byteArray.length > i10) {
            throw new GeneralSecurityException("integer too large");
        }
        if (byteArray.length == i10) {
            if (byteArray[0] == 0) {
                return Arrays.copyOfRange(byteArray, 1, byteArray.length);
            }
            throw new GeneralSecurityException("integer too large");
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(byteArray, 0, bArr, i4 - byteArray.length, byteArray.length);
        return bArr;
    }

    public static byte[] G(byte[] bArr) throws InvalidKeyException {
        if (bArr.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        byte[] bArr2 = new byte[32];
        bArr2[0] = 9;
        return I(bArr, bArr2);
    }

    public static final byte[] H(byte[] bArr, int i4, byte[] bArr2, int i10) {
        if (i10 < 0 || bArr.length - i10 < i4 || bArr2.length - i10 < 0) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr3[i11] = (byte) (bArr[i11 + i4] ^ bArr2[i11]);
        }
        return bArr3;
    }

    public static byte[] I(byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        int i4 = 32;
        if (bArr.length != 32) {
            throw new InvalidKeyException("Private key must have 32 bytes.");
        }
        long[] jArr = new long[11];
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 32);
        int i10 = 0;
        bArrCopyOf[0] = (byte) (bArrCopyOf[0] & 248);
        byte b10 = (byte) (bArrCopyOf[31] & 127);
        bArrCopyOf[31] = b10;
        bArrCopyOf[31] = (byte) (b10 | 64);
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Public key length is not 32-byte");
        }
        byte[] bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
        bArrCopyOf2[31] = (byte) (bArrCopyOf2[31] & 127);
        for (int i11 = 0; i11 < 7; i11++) {
            byte[][] bArr3 = T;
            if (MessageDigest.isEqual(bArr3[i11], bArrCopyOf2)) {
                throw new InvalidKeyException(c.h("Banned public key: ", b8.w(bArr3[i11])));
            }
        }
        int i12 = 10;
        long[] jArr2 = new long[10];
        for (int i13 = 0; i13 < 10; i13++) {
            int i14 = b8.f16256w[i13];
            jArr2[i13] = (((((long) (bArrCopyOf2[i14 + 3] & 255)) << 24) | ((((long) (bArrCopyOf2[i14] & 255)) | (((long) (bArrCopyOf2[i14 + 1] & 255)) << 8)) | (((long) (bArrCopyOf2[i14 + 2] & 255)) << 16))) >> b8.f16257x[i13]) & ((long) b8.f16258y[i13 & 1]);
        }
        long[] jArr3 = new long[19];
        long[] jArr4 = new long[19];
        jArr4[0] = 1;
        long[] jArr5 = new long[19];
        jArr5[0] = 1;
        long[] jArr6 = new long[19];
        long[] jArr7 = new long[19];
        long[] jArr8 = new long[19];
        jArr8[0] = 1;
        long[] jArr9 = new long[19];
        long[] jArr10 = new long[19];
        jArr10[0] = 1;
        System.arraycopy(jArr2, 0, jArr3, 0, 10);
        while (i10 < i4) {
            int i15 = bArrCopyOf[31 - i10] & 255;
            int i16 = 0;
            while (i16 < 8) {
                int i17 = (i15 >> (7 - i16)) & 1;
                z(jArr5, jArr3, i17);
                z(jArr6, jArr4, i17);
                byte[] bArr4 = bArrCopyOf;
                long[] jArrCopyOf = Arrays.copyOf(jArr5, 10);
                int i18 = i15;
                long[] jArr11 = new long[19];
                int i19 = i10;
                long[] jArr12 = new long[19];
                int i20 = i16;
                long[] jArr13 = new long[19];
                long[] jArr14 = jArr;
                long[] jArr15 = new long[19];
                long[] jArr16 = new long[19];
                long[] jArr17 = jArr10;
                long[] jArr18 = new long[19];
                long[] jArr19 = new long[19];
                b8.i0(jArr5, jArr5, jArr6);
                b8.g0(jArr6, jArrCopyOf, jArr6);
                long[] jArrCopyOf2 = Arrays.copyOf(jArr3, 10);
                b8.i0(jArr3, jArr3, jArr4);
                b8.g0(jArr4, jArrCopyOf2, jArr4);
                b8.e0(jArr15, jArr3, jArr6);
                b8.e0(jArr16, jArr5, jArr4);
                b8.c0(jArr15);
                b8.L(jArr15);
                b8.c0(jArr16);
                b8.L(jArr16);
                long[] jArr20 = jArr3;
                System.arraycopy(jArr15, 0, jArrCopyOf2, 0, 10);
                b8.i0(jArr15, jArr15, jArr16);
                b8.g0(jArr16, jArrCopyOf2, jArr16);
                b8.d0(jArr19, jArr15);
                b8.d0(jArr18, jArr16);
                b8.e0(jArr16, jArr18, jArr2);
                b8.c0(jArr16);
                b8.L(jArr16);
                System.arraycopy(jArr19, 0, jArr7, 0, 10);
                System.arraycopy(jArr16, 0, jArr8, 0, 10);
                b8.d0(jArr12, jArr5);
                b8.d0(jArr13, jArr6);
                b8.e0(jArr9, jArr12, jArr13);
                b8.c0(jArr9);
                b8.L(jArr9);
                b8.g0(jArr13, jArr12, jArr13);
                Arrays.fill(jArr11, 10, 18, 0L);
                int i21 = 0;
                for (int i22 = 10; i21 < i22; i22 = 10) {
                    jArr11[i21] = jArr13[i21] * 121665;
                    i21++;
                }
                b8.L(jArr11);
                b8.i0(jArr11, jArr11, jArr12);
                b8.e0(jArr17, jArr13, jArr11);
                b8.c0(jArr17);
                b8.L(jArr17);
                z(jArr9, jArr7, i17);
                z(jArr17, jArr8, i17);
                i16 = i20 + 1;
                long[] jArr21 = jArr5;
                jArr5 = jArr9;
                jArr9 = jArr21;
                long[] jArr22 = jArr6;
                jArr6 = jArr17;
                jArr10 = jArr22;
                long[] jArr23 = jArr8;
                jArr8 = jArr4;
                jArr4 = jArr23;
                i15 = i18;
                jArr3 = jArr7;
                bArrCopyOf = bArr4;
                i10 = i19;
                jArr = jArr14;
                jArr7 = jArr20;
            }
            i10++;
            i4 = 32;
            i12 = 10;
        }
        long[] jArr24 = jArr;
        int i23 = i12;
        long[] jArr25 = new long[i23];
        long[] jArr26 = new long[i23];
        long[] jArr27 = new long[i23];
        long[] jArr28 = new long[i23];
        long[] jArr29 = new long[i23];
        long[] jArr30 = new long[i23];
        long[] jArr31 = new long[i23];
        long[] jArr32 = new long[i23];
        long[] jArr33 = new long[i23];
        long[] jArr34 = new long[i23];
        long[] jArr35 = jArr3;
        long[] jArr36 = new long[i23];
        b8.d0(jArr26, jArr6);
        b8.d0(jArr36, jArr26);
        b8.d0(jArr34, jArr36);
        b8.M(jArr27, jArr34, jArr6);
        b8.M(jArr28, jArr27, jArr26);
        b8.d0(jArr34, jArr28);
        b8.M(jArr29, jArr34, jArr27);
        b8.d0(jArr34, jArr29);
        b8.d0(jArr36, jArr34);
        b8.d0(jArr34, jArr36);
        b8.d0(jArr36, jArr34);
        b8.d0(jArr34, jArr36);
        b8.M(jArr30, jArr34, jArr29);
        b8.d0(jArr34, jArr30);
        b8.d0(jArr36, jArr34);
        for (int i24 = 2; i24 < 10; i24 += 2) {
            b8.d0(jArr34, jArr36);
            b8.d0(jArr36, jArr34);
        }
        b8.M(jArr31, jArr36, jArr30);
        b8.d0(jArr34, jArr31);
        b8.d0(jArr36, jArr34);
        for (int i25 = 2; i25 < 20; i25 += 2) {
            b8.d0(jArr34, jArr36);
            b8.d0(jArr36, jArr34);
        }
        b8.M(jArr34, jArr36, jArr31);
        b8.d0(jArr36, jArr34);
        b8.d0(jArr34, jArr36);
        for (int i26 = 2; i26 < 10; i26 += 2) {
            b8.d0(jArr36, jArr34);
            b8.d0(jArr34, jArr36);
        }
        b8.M(jArr32, jArr34, jArr30);
        b8.d0(jArr34, jArr32);
        b8.d0(jArr36, jArr34);
        for (int i27 = 2; i27 < 50; i27 += 2) {
            b8.d0(jArr34, jArr36);
            b8.d0(jArr36, jArr34);
        }
        b8.M(jArr33, jArr36, jArr32);
        b8.d0(jArr36, jArr33);
        b8.d0(jArr34, jArr36);
        for (int i28 = 2; i28 < 100; i28 += 2) {
            b8.d0(jArr36, jArr34);
            b8.d0(jArr34, jArr36);
        }
        b8.M(jArr36, jArr34, jArr33);
        b8.d0(jArr34, jArr36);
        b8.d0(jArr36, jArr34);
        for (int i29 = 2; i29 < 50; i29 += 2) {
            b8.d0(jArr34, jArr36);
            b8.d0(jArr36, jArr34);
        }
        b8.M(jArr34, jArr36, jArr32);
        b8.d0(jArr36, jArr34);
        b8.d0(jArr34, jArr36);
        b8.d0(jArr36, jArr34);
        b8.d0(jArr34, jArr36);
        b8.d0(jArr36, jArr34);
        b8.M(jArr25, jArr36, jArr28);
        b8.M(jArr24, jArr5, jArr25);
        long[] jArr37 = new long[10];
        long[] jArr38 = new long[10];
        long[] jArr39 = new long[11];
        long[] jArr40 = new long[11];
        long[] jArr41 = new long[11];
        b8.M(jArr37, jArr2, jArr24);
        b8.i0(jArr38, jArr2, jArr24);
        long[] jArr42 = new long[10];
        jArr42[0] = 486662;
        b8.i0(jArr40, jArr38, jArr42);
        b8.M(jArr40, jArr40, jArr4);
        b8.i0(jArr40, jArr40, jArr35);
        b8.M(jArr40, jArr40, jArr37);
        b8.M(jArr40, jArr40, jArr35);
        for (int i30 = 0; i30 < 10; i30++) {
            jArr39[i30] = jArr40[i30] * 4;
        }
        b8.L(jArr39);
        b8.M(jArr40, jArr37, jArr4);
        b8.g0(jArr40, jArr40, jArr4);
        b8.M(jArr41, jArr38, jArr35);
        b8.i0(jArr40, jArr40, jArr41);
        b8.d0(jArr40, jArr40);
        if (MessageDigest.isEqual(b8.h0(jArr39), b8.h0(jArr40))) {
            return b8.h0(jArr24);
        }
        throw new IllegalStateException(c.h("Arithmetic error in curve multiplication with the public key: ", b8.w(bArr2)));
    }

    public static byte[] J(byte[]... bArr) throws GeneralSecurityException {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            if (length > Integer.MAX_VALUE - bArr2.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    public static e3 K(m3 m3Var) throws GeneralSecurityException {
        e3 e3Var = e3.S;
        if (m3Var == m3.f16642c) {
            return e3.R;
        }
        if (m3Var == m3.f16645f || m3Var == m3.f16643d) {
            return e3Var;
        }
        if (m3Var == m3.f16644e) {
            return e3.T;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static m3 L(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.G)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.H)) {
            return m3.f16645f;
        }
        if (e3Var.equals(e3.I)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static final byte[] M(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return H(bArr, 0, bArr2, bArr.length);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static e3 N(m3 m3Var) throws GeneralSecurityException {
        e3 e3Var = e3.Y;
        if (m3Var == m3.f16642c) {
            return e3.X;
        }
        if (m3Var == m3.f16645f || m3Var == m3.f16643d) {
            return e3Var;
        }
        if (m3Var == m3.f16644e) {
            return e3.Z;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static m3 O(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.R)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.S)) {
            return m3.f16645f;
        }
        if (e3Var.equals(e3.T)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static e3 P(m3 m3Var) throws GeneralSecurityException {
        e3 e3Var = e3.f16367n0;
        if (m3Var == m3.f16642c) {
            return e3.f16366m0;
        }
        if (m3Var == m3.f16645f || m3Var == m3.f16643d) {
            return e3Var;
        }
        if (m3Var == m3.f16644e) {
            return e3.f16368o0;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static m3 Q(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.X)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.Y)) {
            return m3.f16645f;
        }
        if (e3Var.equals(e3.Z)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static e3 R(m3 m3Var) throws GeneralSecurityException {
        if (m3Var == m3.f16642c) {
            return e3.f16378y0;
        }
        if (m3Var == m3.f16645f) {
            return e3.f16379z0;
        }
        if (m3Var == m3.f16643d) {
            return e3.A0;
        }
        if (m3Var == m3.f16644e) {
            return e3.B0;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static m3 S(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.f16366m0)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.f16367n0)) {
            return m3.f16645f;
        }
        if (e3Var.equals(e3.f16368o0)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static m3 T(e3 e3Var) throws GeneralSecurityException {
        if (e3Var.equals(e3.f16378y0)) {
            return m3.f16642c;
        }
        if (e3Var.equals(e3.f16379z0)) {
            return m3.f16645f;
        }
        if (e3Var.equals(e3.B0)) {
            return m3.f16644e;
        }
        if (e3Var.equals(e3.A0)) {
            return m3.f16643d;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static int U(l2 l2Var, int i4, byte[] bArr, int i10, int i11, x1 x1Var, ko1 ko1Var) throws z1 {
        u1 u1VarZza = l2Var.zza();
        l2 l2Var2 = l2Var;
        byte[] bArr2 = bArr;
        int i12 = i11;
        ko1 ko1Var2 = ko1Var;
        int iH = h(u1VarZza, l2Var2, bArr2, i10, i12, ko1Var2);
        l2Var2.a(u1VarZza);
        ko1Var2.f9897c = u1VarZza;
        j2 j2Var = (j2) x1Var;
        j2Var.add(u1VarZza);
        while (iH < i12) {
            ko1 ko1Var3 = ko1Var2;
            int i13 = i12;
            int iE0 = e0(bArr2, iH, ko1Var3);
            if (i4 != ko1Var3.f9895a) {
                break;
            }
            byte[] bArr3 = bArr2;
            l2 l2Var3 = l2Var2;
            u1 u1VarZza2 = l2Var3.zza();
            iH = h(u1VarZza2, l2Var3, bArr3, iE0, i13, ko1Var3);
            l2Var2 = l2Var3;
            bArr2 = bArr3;
            i12 = i13;
            ko1Var2 = ko1Var3;
            l2Var2.a(u1VarZza2);
            ko1Var2.f9897c = u1VarZza2;
            j2Var.add(u1VarZza2);
        }
        return iH;
    }

    public static int V(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iO += m1.o(((Integer) list.get(i4)).intValue());
        }
        return iO;
    }

    public static zc W(a4 a4Var) throws GeneralSecurityException {
        tc tcVar;
        yc ycVarW = zc.w();
        int i4 = a4Var.f16197d;
        ycVarW.f();
        ((zc) ycVarW.f16798b).zzf = i4;
        e3 e3Var = a4Var.f16199f;
        if (e3Var.equals(e3.J)) {
            tcVar = tc.SHA1;
        } else if (e3Var.equals(e3.K)) {
            tcVar = tc.SHA224;
        } else if (e3Var.equals(e3.L)) {
            tcVar = tc.SHA256;
        } else if (e3Var.equals(e3.M)) {
            tcVar = tc.SHA384;
        } else {
            if (!e3Var.equals(e3.N)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(e3Var)));
            }
            tcVar = tc.SHA512;
        }
        ycVarW.f();
        ((zc) ycVarW.f16798b).zze = tcVar.zza();
        return (zc) ycVarW.d();
    }

    public static ue X(s4 s4Var) throws GeneralSecurityException {
        try {
            wd wdVarU = wd.u(b8.N(s4Var.f16806d), p1.f16709a);
            te teVarW = ue.w();
            String str = s4Var.f16804b;
            teVarW.f();
            ue.v((ue) teVarW.f16798b, str);
            teVarW.f();
            ue.u((ue) teVarW.f16798b, wdVarU);
            return (ue) teVarW.d();
        } catch (z1 e10) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e10);
        }
    }

    public static void Z(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                double dDoubleValue = ((Double) list.get(i10)).doubleValue();
                m1Var.getClass();
                m1Var.d(i4, Double.doubleToRawLongBits(dDoubleValue));
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            i11 += 8;
        }
        m1Var.p(i11);
        while (i10 < list.size()) {
            m1Var.h(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void a0(g4 g4Var) throws GeneralSecurityException {
        int i4 = g4Var.f16452c;
        int i10 = g4Var.f16451b;
        if (i4 != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(g4Var.f16452c)));
        }
        if (i10 != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(i10)));
        }
    }

    public static int b(int i4) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i4) * (-862048943)), 15)) * 461845907);
    }

    public static byte[] b0(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i4 = 0; i4 < 16; i4++) {
            byte b10 = (byte) ((bArr[i4] << 1) & 254);
            bArr2[i4] = b10;
            if (i4 < 15) {
                bArr2[i4] = (byte) (((byte) ((bArr[i4 + 1] >> 7) & 1)) | b10);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    public static int c(int i4, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i10 <= i4) {
            return i4;
        }
        int iHighestOneBit = i4 + (i4 >> 1) + 1;
        if (iHighestOneBit < i10) {
            iHighestOneBit = Integer.highestOneBit(i10 - 1) << 1;
        }
        if (iHighestOneBit < 0) {
            return Integer.MAX_VALUE;
        }
        return iHighestOneBit;
    }

    public static int c0(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (m1.r(i4 << 3) + 4) * size;
    }

    public static int d(int i4, int i10, ko1 ko1Var, byte[] bArr) {
        int i11 = i4 & 127;
        int i12 = i10 + 1;
        byte b10 = bArr[i10];
        if (b10 >= 0) {
            ko1Var.f9895a = i11 | (b10 << 7);
            return i12;
        }
        int i13 = i11 | ((b10 & 127) << 7);
        int i14 = i10 + 2;
        byte b11 = bArr[i12];
        if (b11 >= 0) {
            ko1Var.f9895a = i13 | (b11 << 14);
            return i14;
        }
        int i15 = i13 | ((b11 & 127) << 14);
        int i16 = i10 + 3;
        byte b12 = bArr[i14];
        if (b12 >= 0) {
            ko1Var.f9895a = i15 | (b12 << 21);
            return i16;
        }
        int i17 = i15 | ((b12 & 127) << 21);
        int i18 = i10 + 4;
        byte b13 = bArr[i16];
        if (b13 >= 0) {
            ko1Var.f9895a = i17 | (b13 << 28);
            return i18;
        }
        int i19 = i17 | ((b13 & 127) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                ko1Var.f9895a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static int d0(int i4, byte[] bArr) {
        return ((bArr[i4 + 3] & 255) << 24) | (bArr[i4] & 255) | ((bArr[i4 + 1] & 255) << 8) | ((bArr[i4 + 2] & 255) << 16);
    }

    public static int e(int i4, c1 c1Var, l2 l2Var) {
        return c1Var.b(l2Var) + (m1.r(i4 << 3) << 1);
    }

    public static int e0(byte[] bArr, int i4, ko1 ko1Var) {
        int i10 = i4 + 1;
        byte b10 = bArr[i4];
        if (b10 < 0) {
            return d(b10, i10, ko1Var, bArr);
        }
        ko1Var.f9895a = b10;
        return i10;
    }

    public static int f(int i4, byte[] bArr, int i10, int i11, r2 r2Var, ko1 ko1Var) throws z1 {
        if ((i4 >>> 3) == 0) {
            throw z1.b();
        }
        int i12 = i4 & 7;
        if (i12 == 0) {
            int iH0 = h0(bArr, i10, ko1Var);
            r2Var.c(i4, Long.valueOf(ko1Var.f9896b));
            return iH0;
        }
        if (i12 == 1) {
            r2Var.c(i4, Long.valueOf(i0(i10, bArr)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int iE0 = e0(bArr, i10, ko1Var);
            int i13 = ko1Var.f9895a;
            if (i13 < 0) {
                throw z1.e();
            }
            if (i13 > bArr.length - iE0) {
                throw z1.g();
            }
            if (i13 == 0) {
                r2Var.c(i4, f1.f16410b);
            } else {
                r2Var.c(i4, f1.f(bArr, iE0, i13));
            }
            return iE0 + i13;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw z1.b();
            }
            r2Var.c(i4, Integer.valueOf(d0(i10, bArr)));
            return i10 + 4;
        }
        r2 r2VarE = r2.e();
        int i14 = (i4 & (-8)) | 4;
        int i15 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i15;
        if (i15 >= 100) {
            throw new z1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i16 = 0;
        while (i10 < i11) {
            int iE1 = e0(bArr, i10, ko1Var);
            i16 = ko1Var.f9895a;
            if (i16 == i14) {
                i10 = iE1;
                break;
            }
            i10 = f(i16, bArr, iE1, i11, r2VarE, ko1Var);
        }
        ko1Var.f9898d--;
        if (i10 > i11 || i16 != i14) {
            throw z1.f();
        }
        r2Var.c(i4, r2VarE);
        return i10;
    }

    public static void f0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.k(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int iO = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iO += m1.o(((Integer) list.get(i11)).intValue());
        }
        m1Var.p(iO);
        while (i10 < list.size()) {
            m1Var.j(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static int g(Object obj, l2 l2Var, byte[] bArr, int i4, int i10, int i11, ko1 ko1Var) throws z1 {
        e2 e2Var = (e2) l2Var;
        int i12 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i12;
        if (i12 >= 100) {
            throw new z1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iL = e2Var.l(obj, bArr, i4, i10, i11, ko1Var);
        ko1Var.f9898d--;
        ko1Var.f9897c = obj;
        return iL;
    }

    public static int g0(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (m1.r(i4 << 3) + 8) * size;
    }

    public static int h(Object obj, l2 l2Var, byte[] bArr, int i4, int i10, ko1 ko1Var) throws z1 {
        int iD = i4 + 1;
        int i11 = bArr[i4];
        if (i11 < 0) {
            iD = d(i11, iD, ko1Var, bArr);
            i11 = ko1Var.f9895a;
        }
        int i12 = iD;
        if (i11 < 0 || i11 > i10 - i12) {
            throw z1.g();
        }
        int i13 = ko1Var.f9898d + 1;
        ko1Var.f9898d = i13;
        if (i13 >= 100) {
            throw new z1("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i14 = i12 + i11;
        l2Var.e(obj, bArr, i12, i14, ko1Var);
        ko1Var.f9898d--;
        ko1Var.f9897c = obj;
        return i14;
    }

    public static int h0(byte[] bArr, int i4, ko1 ko1Var) {
        int i10 = i4 + 1;
        long j = bArr[i4];
        if (j >= 0) {
            ko1Var.f9896b = j;
            return i10;
        }
        int i11 = i4 + 2;
        byte b10 = bArr[i10];
        long j10 = (j & 127) | (((long) (b10 & 127)) << 7);
        int i12 = 7;
        while (b10 < 0) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            i12 += 7;
            j10 |= ((long) (b11 & 127)) << i12;
            b10 = b11;
            i11 = i13;
        }
        ko1Var.f9896b = j10;
        return i11;
    }

    public static int i(byte[] bArr, int i4, ko1 ko1Var) throws z1 {
        int iE0 = e0(bArr, i4, ko1Var);
        int i10 = ko1Var.f9895a;
        if (i10 < 0) {
            throw z1.e();
        }
        if (i10 > bArr.length - iE0) {
            throw z1.g();
        }
        if (i10 == 0) {
            ko1Var.f9897c = f1.f16410b;
            return iE0;
        }
        ko1Var.f9897c = f1.f(bArr, iE0, i10);
        return iE0 + i10;
    }

    public static long i0(int i4, byte[] bArr) {
        return ((((long) bArr[i4 + 7]) & 255) << 56) | (((long) bArr[i4]) & 255) | ((((long) bArr[i4 + 1]) & 255) << 8) | ((((long) bArr[i4 + 2]) & 255) << 16) | ((((long) bArr[i4 + 3]) & 255) << 24) | ((((long) bArr[i4 + 4]) & 255) << 32) | ((((long) bArr[i4 + 5]) & 255) << 40) | ((((long) bArr[i4 + 6]) & 255) << 48);
    }

    public static vx1 j(o oVar) {
        if (TextUtils.isEmpty(oVar.f37089e)) {
            String str = oVar.f37085a;
            String str2 = oVar.f37086b;
            boolean z2 = oVar.f37088d;
            vx1 vx1Var = new vx1();
            z.e(str);
            vx1Var.f14002c = str;
            z.e(str2);
            vx1Var.f14003d = str2;
            vx1Var.f14000a = z2;
            return vx1Var;
        }
        String str3 = oVar.f37087c;
        String str4 = oVar.f37089e;
        boolean z8 = oVar.f37088d;
        vx1 vx1Var2 = new vx1();
        z.e(str3);
        vx1Var2.f14001b = str3;
        z.e(str4);
        vx1Var2.f14004e = str4;
        vx1Var2.f14000a = z8;
        return vx1Var2;
    }

    public static void j0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.c(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            i11 += 4;
        }
        m1Var.p(i11);
        while (i10 < list.size()) {
            m1Var.b(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static c k(rb1 rb1Var, s8 s8Var) throws GeneralSecurityException {
        d dVarC0;
        List arrayList;
        if (!y8.a(rb1Var)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < rb1Var.f12371b.size(); i4++) {
            i3 i3VarE = rb1Var.e(i4);
            if (i3VarE.f16497c.equals(e3.f16354c)) {
                g3 g3VarA = i3VarE.a();
                if (g3VarA instanceof t3) {
                    dVarC0 = ((t3) g3VarA).B0();
                } else {
                    if (!(g3VarA instanceof z7)) {
                        throw new GeneralSecurityException(a.l("Cannot get output prefix for key of class ", g3VarA.getClass().getName(), " with parameters ", String.valueOf(g3VarA.o())));
                    }
                    dVarC0 = ((z7) g3VarA).C0();
                }
                j5 j5Var = new j5((z2) s8Var.e(i3VarE), i3VarE.f16498d);
                byte[] bArr = dVarC0.f16300a;
                if (bArr.length != 0 && bArr.length != 5) {
                    throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                }
                if (map.containsKey(dVarC0)) {
                    arrayList = (List) map.get(dVarC0);
                } else {
                    arrayList = new ArrayList();
                    map.put(dVarC0, arrayList);
                }
                arrayList.add(j5Var);
            }
        }
        rb1Var.h();
        return new c(new j5((z2) s8Var.e(rb1Var.o()), rb1Var.o().f16498d), new n8(map));
    }

    public static int k0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iO += m1.o(((Integer) list.get(i4)).intValue());
        }
        return iO;
    }

    public static d2 l(Object obj, Object obj2) {
        d2 d2VarD = (d2) obj;
        d2 d2Var = (d2) obj2;
        if (!d2Var.isEmpty()) {
            if (!d2VarD.f16304a) {
                d2VarD = d2VarD.d();
            }
            d2VarD.e();
            if (!d2Var.isEmpty()) {
                d2VarD.putAll(d2Var);
            }
        }
        return d2VarD;
    }

    public static void l0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.d(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            i11 += 8;
        }
        m1Var.p(i11);
        while (i10 < list.size()) {
            m1Var.h(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static e3 m(m3 m3Var) throws GeneralSecurityException {
        e3 e3Var = e3.H;
        if (m3Var == m3.f16642c) {
            return e3.G;
        }
        if (m3Var == m3.f16645f || m3Var == m3.f16643d) {
            return e3Var;
        }
        if (m3Var == m3.f16644e) {
            return e3.I;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
    }

    public static void m0(Object obj) {
    }

    public static e3 n(tc tcVar) throws GeneralSecurityException {
        int i4 = b5.f16225a[tcVar.ordinal()];
        if (i4 == 1) {
            return e3.J;
        }
        if (i4 == 2) {
            return e3.K;
        }
        if (i4 == 3) {
            return e3.L;
        }
        if (i4 == 4) {
            return e3.M;
        }
        if (i4 == 5) {
            return e3.N;
        }
        throw new GeneralSecurityException(c.e(tcVar.zza(), "Unable to parse HashType: "));
    }

    public static int n0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iO += m1.o(((Long) list.get(i4)).longValue());
        }
        return iO;
    }

    public static void o0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                float fFloatValue = ((Float) list.get(i10)).floatValue();
                m1Var.getClass();
                m1Var.c(i4, Float.floatToRawIntBits(fFloatValue));
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            i11 += 4;
        }
        m1Var.p(i11);
        while (i10 < list.size()) {
            m1Var.b(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static m3 p(e3 e3Var) throws GeneralSecurityException {
        if (e3.f16362i0.equals(e3Var)) {
            return m3.f16642c;
        }
        if (e3.f16363j0.equals(e3Var)) {
            return m3.f16644e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(e3Var)));
    }

    public static int p0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iR += m1.r(m1.u(((Integer) list.get(i4)).intValue()));
        }
        return iR;
    }

    public static s4 q(ue ueVar, m3 m3Var) throws GeneralSecurityException {
        e3 e3Var;
        e3 e3Var2 = e3.f16363j0;
        Object obj = e3.h0;
        e3 e3Var3 = e3.g0;
        e3 e3Var4 = e3.f16361f0;
        e3 e3Var5 = e3.f16357d0;
        e3 e3Var6 = e3.f16359e0;
        e3 e3Var7 = e3.f16355c0;
        vd vdVarS = wd.s();
        vdVarS.i(ueVar.s().B());
        vdVarS.h(ueVar.s().A());
        vdVarS.j(4);
        l3 l3VarN = b8.n(((wd) vdVarS.d()).c());
        if (l3VarN instanceof g4) {
            e3Var = e3Var7;
        } else if (l3VarN instanceof m4) {
            e3Var = e3Var6;
        } else if (l3VarN instanceof a5) {
            e3Var = e3Var5;
        } else if (l3VarN instanceof a4) {
            e3Var = e3Var4;
        } else if (l3VarN instanceof d4) {
            e3Var = e3Var3;
        } else {
            if (!(l3VarN instanceof j4)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(String.valueOf(l3VarN)));
            }
            e3Var = obj;
        }
        if (m3Var.equals(m3.f16642c)) {
            e3Var2 = e3.f16362i0;
        } else if (!m3Var.equals(m3.f16644e)) {
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(m3Var)));
        }
        String strY = ueVar.y();
        v3 v3Var = (v3) l3VarN;
        if (strY == null) {
            throw new GeneralSecurityException("kekUri must be set");
        }
        if (v3Var.a()) {
            throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
        }
        if ((e3Var.equals(e3Var7) && (v3Var instanceof g4)) || ((e3Var.equals(e3Var6) && (v3Var instanceof m4)) || ((e3Var.equals(e3Var5) && (v3Var instanceof a5)) || ((e3Var.equals(e3Var4) && (v3Var instanceof a4)) || ((e3Var.equals(e3Var3) && (v3Var instanceof d4)) || (e3Var.equals(obj) && (v3Var instanceof j4))))))) {
            return new s4(e3Var2, strY, e3Var, v3Var);
        }
        throw new GeneralSecurityException(c.j("Cannot use parsing strategy ", e3Var.f16381b, " when new keys are picked according to ", String.valueOf(v3Var), "."));
    }

    public static void q0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.k(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int iO = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iO += m1.o(((Integer) list.get(i11)).intValue());
        }
        m1Var.p(iO);
        while (i10 < list.size()) {
            m1Var.j(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static s6 r(c6 c6Var) throws GeneralSecurityException {
        l3 l3Var = c6Var.f16281e;
        if (l3Var instanceof g4) {
            return new r9((g4) l3Var);
        }
        if (l3Var instanceof a4) {
            return new g((a4) l3Var);
        }
        if (l3Var instanceof t5) {
            return new g((t5) l3Var);
        }
        throw new GeneralSecurityException("Unsupported DEM parameters: ".concat(String.valueOf(l3Var)));
    }

    public static int r0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iO += m1.o(m1.s(((Long) list.get(i4)).longValue()));
        }
        return iO;
    }

    public static f7 s(rb1 rb1Var, s8 s8Var) throws GeneralSecurityException {
        d dVarC0;
        List arrayList;
        if (!y8.a(rb1Var)) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
        HashMap map = new HashMap();
        for (int i4 = 0; i4 < rb1Var.f12371b.size(); i4++) {
            i3 i3VarE = rb1Var.e(i4);
            if (i3VarE.f16497c.equals(e3.f16354c)) {
                d3 d3Var = (d3) s8Var.e(i3VarE);
                g3 g3VarA = i3VarE.a();
                if (g3VarA instanceof p6) {
                    dVarC0 = ((r6) ((p6) g3VarA).B0()).B0();
                } else {
                    if (!(g3VarA instanceof z7)) {
                        throw new GeneralSecurityException(a.l("Cannot get output prefix for key of class ", g3VarA.getClass().getName(), " with parameters ", String.valueOf(g3VarA.o())));
                    }
                    dVarC0 = ((z7) g3VarA).C0();
                }
                g7 g7Var = new g7(d3Var, i3VarE.f16498d);
                byte[] bArr = dVarC0.f16300a;
                if (bArr.length != 0 && bArr.length != 5) {
                    throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
                }
                if (map.containsKey(dVarC0)) {
                    arrayList = (List) map.get(dVarC0);
                } else {
                    arrayList = new ArrayList();
                    map.put(dVarC0, arrayList);
                }
                arrayList.add(g7Var);
            }
        }
        rb1Var.h();
        return new f7(new n8(map));
    }

    public static void s0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.l(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int iO = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iO += m1.o(((Long) list.get(i11)).longValue());
        }
        m1Var.p(iO);
        while (i10 < list.size()) {
            m1Var.m(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static n9 t(m9 m9Var) {
        i7 i7Var = m9Var.Z;
        o9 o9Var = new o9(((d) i7Var.f16515b).b());
        try {
            Provider providerA = b8.A();
            if (providerA == null) {
                throw new GeneralSecurityException("Conscrypt not available");
            }
            Mac.getInstance("AESCMAC", providerA);
            return new bc0(26, o9Var, new ch1(((d) i7Var.f16515b).b(), providerA, 1));
        } catch (GeneralSecurityException unused) {
            return o9Var;
        }
    }

    public static int t0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iR += m1.r(((Integer) list.get(i4)).intValue());
        }
        return iR;
    }

    public static String u() {
        Locale locale = Locale.getDefault();
        StringBuilder sb2 = new StringBuilder();
        String language = locale.getLanguage();
        if (language != null) {
            sb2.append(language);
            String country = locale.getCountry();
            if (country != null) {
                sb2.append("-");
                sb2.append(country);
            }
        }
        Locale locale2 = Locale.US;
        if (!locale.equals(locale2)) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            String language2 = locale2.getLanguage();
            if (language2 != null) {
                sb2.append(language2);
                String country2 = locale2.getCountry();
                if (country2 != null) {
                    sb2.append("-");
                    sb2.append(country2);
                }
            }
        }
        return sb2.toString();
    }

    public static void u0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.c(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            i11 += 4;
        }
        m1Var.p(i11);
        while (i10 < list.size()) {
            m1Var.b(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static BigInteger v(byte[] bArr) {
        return new BigInteger(1, bArr);
    }

    public static int v0(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = 0;
        for (int i4 = 0; i4 < size; i4++) {
            iO += m1.o(((Long) list.get(i4)).longValue());
        }
        return iO;
    }

    public static void w(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.g(i4, ((Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            i11++;
        }
        m1Var.p(i11);
        while (i10 < list.size()) {
            m1Var.a(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    public static void w0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.d(i4, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            i11 += 8;
        }
        m1Var.p(i11);
        while (i10 < list.size()) {
            m1Var.h(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void x(Object obj, Object obj2) {
        u1 u1Var = (u1) obj;
        r2 r2Var = u1Var.zzb;
        r2 r2Var2 = ((u1) obj2).zzb;
        r2 r2Var3 = r2.f16763f;
        if (!r2Var3.equals(r2Var2)) {
            if (r2Var3.equals(r2Var)) {
                int i4 = r2Var.f16764a + r2Var2.f16764a;
                int[] iArrCopyOf = Arrays.copyOf(r2Var.f16765b, i4);
                System.arraycopy(r2Var2.f16765b, 0, iArrCopyOf, r2Var.f16764a, r2Var2.f16764a);
                Object[] objArrCopyOf = Arrays.copyOf(r2Var.f16766c, i4);
                System.arraycopy(r2Var2.f16766c, 0, objArrCopyOf, r2Var.f16764a, r2Var2.f16764a);
                r2Var = new r2(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                r2Var.getClass();
                if (!r2Var2.equals(r2Var3)) {
                    if (!r2Var.f16768e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = r2Var.f16764a + r2Var2.f16764a;
                    r2Var.b(i10);
                    System.arraycopy(r2Var2.f16765b, 0, r2Var.f16765b, r2Var.f16764a, r2Var2.f16764a);
                    System.arraycopy(r2Var2.f16766c, 0, r2Var.f16766c, r2Var.f16764a, r2Var2.f16764a);
                    r2Var.f16764a = i10;
                }
            }
        }
        u1Var.zzb = r2Var;
    }

    public static void x0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.t(i4, m1.u(((Integer) list.get(i10)).intValue()));
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int iR = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iR += m1.r(m1.u(((Integer) list.get(i11)).intValue()));
        }
        m1Var.p(iR);
        while (i10 < list.size()) {
            m1Var.p(m1.u(((Integer) list.get(i10)).intValue()));
            i10++;
        }
    }

    public static final void y(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i4) {
        if (i4 < 0 || byteBuffer2.remaining() < i4 || byteBuffer3.remaining() < i4 || byteBuffer.remaining() < i4) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i10 = 0; i10 < i4; i10++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static void y0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.l(i4, m1.s(((Long) list.get(i10)).longValue()));
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int iO = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iO += m1.o(m1.s(((Long) list.get(i11)).longValue()));
        }
        m1Var.p(iO);
        while (i10 < list.size()) {
            m1Var.m(m1.s(((Long) list.get(i10)).longValue()));
            i10++;
        }
    }

    public static void z(long[] jArr, long[] jArr2, int i4) {
        int i10 = -i4;
        for (int i11 = 0; i11 < 10; i11++) {
            int i12 = (int) jArr[i11];
            int i13 = (((int) jArr2[i11]) ^ i12) & i10;
            jArr[i11] = i12 ^ i13;
            jArr2[i11] = ((int) jArr2[i11]) ^ i13;
        }
    }

    public static void z0(int i4, List list, i7 i7Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1 m1Var = (m1) i7Var.f16515b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                m1Var.t(i4, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        m1Var.q(i4, 2);
        int iR = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iR += m1.r(((Integer) list.get(i11)).intValue());
        }
        m1Var.p(iR);
        while (i10 < list.size()) {
            m1Var.p(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public abstract boolean B(char c10);

    public abstract Integer Y();

    public abstract l3 o();
}
