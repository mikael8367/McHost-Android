package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import java.io.EOFException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.ECPoint;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.IntConsumer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ju0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f9494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f9496d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Serializable, long[]] */
    public ju0(int i4) {
        this(new long[10], new long[10], new long[10], 8);
        this.f9493a = i4;
        switch (i4) {
            case 2:
                this.f9495c = new ArrayDeque();
                this.f9496d = null;
                this.f9494b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                break;
            case 8:
                break;
            case 10:
                this.f9494b = null;
                this.f9495c = null;
                this.f9496d = wb1.Q;
                break;
        }
    }

    public static ju0 c(wb1 wb1Var, qo1 qo1Var, String str) throws GeneralSecurityException {
        int i4 = fg1.f8007a;
        byte[] bArr = new byte[str.length()];
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < '!' || cCharAt > '~') {
                StringBuilder sb2 = new StringBuilder(String.valueOf(cCharAt).length() + 33);
                sb2.append("Not a printable ASCII character: ");
                sb2.append(cCharAt);
                throw new GeneralSecurityException(sb2.toString());
            }
            bArr[i10] = (byte) cCharAt;
        }
        pn1.a(bArr);
        return new ju0(wb1Var, qo1Var, str);
    }

    public static void e(bc0 bc0Var, ju0 ju0Var) {
        ju0 ju0Var2 = (ju0) bc0Var.f6535b;
        long[] jArr = (long[]) ju0Var.f9494b;
        long[] jArr2 = (long[]) ju0Var2.f9494b;
        long[] jArr3 = (long[]) bc0Var.f6536c;
        bp1.P(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) ju0Var.f9495c;
        long[] jArr5 = (long[]) ju0Var2.f9495c;
        long[] jArr6 = (long[]) ju0Var2.f9496d;
        bp1.P(jArr4, jArr5, jArr6);
        bp1.P((long[]) ju0Var.f9496d, jArr6, jArr3);
    }

    @Override // com.google.android.gms.internal.ads.w
    public synchronized void a(v vVar) {
        ((iu1) this.f9496d).f9169c.a(vVar);
        t(vVar);
    }

    @Override // com.google.android.gms.internal.ads.w
    public synchronized void b(e6 e6Var) {
        ((iu1) this.f9496d).f9169c.b(e6Var);
        while (e6Var != null) {
            v vVar = (v) e6Var.f7565c;
            vVar.getClass();
            t(vVar);
            e6Var = (e6) e6Var.f7566d;
            if (e6Var == null || ((v) e6Var.f7565c) == null) {
                e6Var = null;
            }
        }
    }

    public void d(int i4) throws InvalidAlgorithmParameterException {
        if (i4 != 16 && i4 != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i4 * 8)));
        }
        this.f9494b = Integer.valueOf(i4);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    public void f(yj1 yj1Var, Uri uri, Map map, long j, long j10, m02 m02Var) throws a12 {
        k2 k2Var = new k2(yj1Var, j, j10);
        this.f9496d = k2Var;
        if (((p2) this.f9495c) != null) {
            return;
        }
        p2[] p2VarArrD = ((s2) this.f9494b).d(uri, map);
        int length = p2VarArrD.length;
        s61 s61Var = v61.f13811b;
        r41.w(length, "expectedSize");
        r61 r61Var = new r61(length);
        boolean z2 = true;
        if (length == 1) {
            this.f9495c = p2VarArrD[0];
        } else {
            for (p2 p2Var : p2VarArrD) {
                try {
                    if (p2Var.c(k2Var)) {
                        this.f9495c = p2Var;
                        k2Var.f9650f = 0;
                        break;
                    }
                    r61Var.b(p2Var.zzb());
                    boolean z8 = ((p2) this.f9495c) != null || k2Var.f9648d == j;
                    iz.N(z8);
                    k2Var.f9650f = 0;
                } catch (EOFException unused) {
                    if (((p2) this.f9495c) != null || k2Var.f9648d == j) {
                    }
                } catch (Throwable th2) {
                    if (((p2) this.f9495c) == null && k2Var.f9648d != j) {
                        z2 = false;
                    }
                    iz.N(z2);
                    k2Var.f9650f = 0;
                    throw th2;
                }
                iz.N(z8);
                k2Var.f9650f = 0;
            }
            if (((p2) this.f9495c) == null) {
                Iterator it = s80.E(v61.o(p2VarArrD), f21.f7840i).iterator();
                StringBuilder sb2 = new StringBuilder();
                bp1.H(sb2, it, ", ");
                String string = sb2.toString();
                throw new a12(a4.a.j(new StringBuilder(string.length() + 58), "None of the available extractors (", string, ") could read the stream."), r61Var.f());
            }
        }
        ((p2) this.f9495c).d(m02Var);
    }

    public void g(int i4) throws GeneralSecurityException {
        if (i4 < 10 || i4 > 16) {
            throw new GeneralSecurityException(s.f0.m(i4, "Invalid tag size for AesCmacParameters: ", new StringBuilder(String.valueOf(i4).length() + 40)));
        }
        this.f9495c = Integer.valueOf(i4);
    }

    public byte[] h() {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        long[] jArr11 = new long[10];
        long[] jArr12 = new long[10];
        long[] jArr13 = new long[10];
        long[] jArr14 = (long[]) this.f9496d;
        bp1.U(jArr4, jArr14);
        bp1.U(jArr13, jArr4);
        bp1.U(jArr12, jArr13);
        bp1.P(jArr5, jArr12, jArr14);
        bp1.P(jArr6, jArr5, jArr4);
        bp1.U(jArr12, jArr6);
        bp1.P(jArr7, jArr12, jArr5);
        bp1.U(jArr12, jArr7);
        bp1.U(jArr13, jArr12);
        bp1.U(jArr12, jArr13);
        bp1.U(jArr13, jArr12);
        bp1.U(jArr12, jArr13);
        bp1.P(jArr8, jArr12, jArr7);
        bp1.U(jArr12, jArr8);
        bp1.U(jArr13, jArr12);
        for (int i4 = 2; i4 < 10; i4 += 2) {
            bp1.U(jArr12, jArr13);
            bp1.U(jArr13, jArr12);
        }
        bp1.P(jArr9, jArr13, jArr8);
        bp1.U(jArr12, jArr9);
        bp1.U(jArr13, jArr12);
        for (int i10 = 2; i10 < 20; i10 += 2) {
            bp1.U(jArr12, jArr13);
            bp1.U(jArr13, jArr12);
        }
        bp1.P(jArr12, jArr13, jArr9);
        bp1.U(jArr13, jArr12);
        bp1.U(jArr12, jArr13);
        for (int i11 = 2; i11 < 10; i11 += 2) {
            bp1.U(jArr13, jArr12);
            bp1.U(jArr12, jArr13);
        }
        bp1.P(jArr10, jArr12, jArr8);
        bp1.U(jArr12, jArr10);
        bp1.U(jArr13, jArr12);
        for (int i12 = 2; i12 < 50; i12 += 2) {
            bp1.U(jArr12, jArr13);
            bp1.U(jArr13, jArr12);
        }
        bp1.P(jArr11, jArr13, jArr10);
        bp1.U(jArr13, jArr11);
        bp1.U(jArr12, jArr13);
        for (int i13 = 2; i13 < 100; i13 += 2) {
            bp1.U(jArr13, jArr12);
            bp1.U(jArr12, jArr13);
        }
        bp1.P(jArr13, jArr12, jArr11);
        bp1.U(jArr12, jArr13);
        bp1.U(jArr13, jArr12);
        for (int i14 = 2; i14 < 50; i14 += 2) {
            bp1.U(jArr12, jArr13);
            bp1.U(jArr13, jArr12);
        }
        bp1.P(jArr12, jArr13, jArr10);
        bp1.U(jArr13, jArr12);
        bp1.U(jArr12, jArr13);
        bp1.U(jArr13, jArr12);
        bp1.U(jArr12, jArr13);
        bp1.U(jArr13, jArr12);
        bp1.P(jArr, jArr13, jArr6);
        bp1.P(jArr2, (long[]) this.f9494b, jArr);
        bp1.P(jArr3, (long[]) this.f9495c, jArr);
        byte[] bArrA0 = bp1.a0(jArr3);
        bArrA0[31] = (byte) (((bp1.a0(jArr2)[0] & 1) << 7) ^ bArrA0[31]);
        return bArrA0;
    }

    public long i() {
        k2 k2Var = (k2) this.f9496d;
        if (k2Var != null) {
            return k2Var.f9648d;
        }
        return -1L;
    }

    public oc1 j() throws GeneralSecurityException {
        ps0 ps0Var;
        pn1 pn1VarB;
        rc1 rc1Var = (rc1) this.f9494b;
        if (rc1Var == null || (ps0Var = (ps0) this.f9495c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (rc1Var.f12394a != ((pn1) ps0Var.f11737b).f11716a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (rc1Var.a() && ((Integer) this.f9496d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((rc1) this.f9494b).a() && ((Integer) this.f9496d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        vb1 vb1Var = ((rc1) this.f9494b).f12396c;
        if (vb1Var == vb1.j) {
            pn1VarB = of1.f11308a;
        } else if (vb1Var == vb1.f13851i) {
            pn1VarB = of1.a(((Integer) this.f9496d).intValue());
        } else {
            if (vb1Var != vb1.f13850h) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(((rc1) this.f9494b).f12396c)));
            }
            pn1VarB = of1.b(((Integer) this.f9496d).intValue());
        }
        return new oc1((rc1) this.f9494b, (ps0) this.f9495c, pn1VarB, (Integer) this.f9496d);
    }

    public sc1 k() throws GeneralSecurityException {
        ps0 ps0Var;
        pn1 pn1VarB;
        uc1 uc1Var = (uc1) this.f9494b;
        if (uc1Var == null || (ps0Var = (ps0) this.f9495c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (uc1Var.f13566a != ((pn1) ps0Var.f11737b).f11716a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (uc1Var.a() && ((Integer) this.f9496d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((uc1) this.f9494b).a() && ((Integer) this.f9496d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        wb1 wb1Var = ((uc1) this.f9494b).f13567b;
        if (wb1Var == wb1.G) {
            pn1VarB = of1.f11308a;
        } else if (wb1Var == wb1.F) {
            pn1VarB = of1.a(((Integer) this.f9496d).intValue());
        } else {
            if (wb1Var != wb1.E) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(((uc1) this.f9494b).f13567b)));
            }
            pn1VarB = of1.b(((Integer) this.f9496d).intValue());
        }
        return new sc1((uc1) this.f9494b, (ps0) this.f9495c, pn1VarB, (Integer) this.f9496d);
    }

    public vc1 l() throws GeneralSecurityException {
        ps0 ps0Var;
        pn1 pn1VarB;
        xc1 xc1Var = (xc1) this.f9494b;
        if (xc1Var == null || (ps0Var = (ps0) this.f9495c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (xc1Var.f14519a != ((pn1) ps0Var.f11737b).f11716a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (xc1Var.a() && ((Integer) this.f9496d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((xc1) this.f9494b).a() && ((Integer) this.f9496d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        mc1 mc1Var = ((xc1) this.f9494b).f14520b;
        if (mc1Var == mc1.F) {
            pn1VarB = of1.f11308a;
        } else if (mc1Var == mc1.E) {
            pn1VarB = of1.a(((Integer) this.f9496d).intValue());
        } else {
            if (mc1Var != mc1.D) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(((xc1) this.f9494b).f14520b)));
            }
            pn1VarB = of1.b(((Integer) this.f9496d).intValue());
        }
        return new vc1((xc1) this.f9494b, (ps0) this.f9495c, pn1VarB, (Integer) this.f9496d);
    }

    public gg1 m() throws GeneralSecurityException {
        ps0 ps0Var;
        pn1 pn1VarA;
        ig1 ig1Var = (ig1) this.f9494b;
        if (ig1Var == null || (ps0Var = (ps0) this.f9495c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (ig1Var.f9056a != ((pn1) ps0Var.f11737b).f11716a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (ig1Var.a() && ((Integer) this.f9496d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((ig1) this.f9494b).a() && ((Integer) this.f9496d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        wb1 wb1Var = ((ig1) this.f9494b).f9058c;
        if (wb1Var == wb1.Q) {
            pn1VarA = of1.f11308a;
        } else if (wb1Var == wb1.P || wb1Var == wb1.O) {
            pn1VarA = of1.a(((Integer) this.f9496d).intValue());
        } else {
            if (wb1Var != wb1.N) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(((ig1) this.f9494b).f9058c)));
            }
            pn1VarA = of1.b(((Integer) this.f9496d).intValue());
        }
        return new gg1((ig1) this.f9494b, (ps0) this.f9495c, pn1VarA, (Integer) this.f9496d);
    }

    public ig1 n() throws GeneralSecurityException {
        Integer num = (Integer) this.f9494b;
        if (num == null) {
            throw new GeneralSecurityException("key size not set");
        }
        if (((Integer) this.f9495c) != null) {
            return new ig1(num.intValue(), ((Integer) this.f9495c).intValue(), (wb1) this.f9496d);
        }
        throw new GeneralSecurityException("tag size not set");
    }

    public lg1 o() throws GeneralSecurityException {
        ps0 ps0Var;
        pn1 pn1VarA;
        og1 og1Var = (og1) this.f9494b;
        if (og1Var == null || (ps0Var = (ps0) this.f9495c) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (og1Var.f11321a != ((pn1) ps0Var.f11737b).f11716a.length) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (og1Var.a() && ((Integer) this.f9496d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((og1) this.f9494b).a() && ((Integer) this.f9496d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        mc1 mc1Var = ((og1) this.f9494b).f11323c;
        if (mc1Var == mc1.L) {
            pn1VarA = of1.f11308a;
        } else if (mc1Var == mc1.K || mc1Var == mc1.J) {
            pn1VarA = of1.a(((Integer) this.f9496d).intValue());
        } else {
            if (mc1Var != mc1.I) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(((og1) this.f9494b).f11323c)));
            }
            pn1VarA = of1.b(((Integer) this.f9496d).intValue());
        }
        return new lg1((og1) this.f9494b, (ps0) this.f9495c, pn1VarA, (Integer) this.f9496d);
    }

    public gl1 p() throws GeneralSecurityException {
        pn1 pn1VarA;
        el1 el1Var = (el1) this.f9494b;
        if (el1Var == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        ECPoint eCPoint = (ECPoint) this.f9495c;
        if (eCPoint == null) {
            throw new GeneralSecurityException("Cannot build without public point");
        }
        te1.a(eCPoint, el1Var.f7667b.f7319b.getCurve());
        if (((el1) this.f9494b).a() && ((Integer) this.f9496d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((el1) this.f9494b).a() && ((Integer) this.f9496d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        wb1 wb1Var = ((el1) this.f9494b).f7669d;
        if (wb1Var == wb1.U) {
            pn1VarA = of1.f11308a;
        } else if (wb1Var == wb1.T || wb1Var == wb1.S) {
            pn1VarA = of1.a(((Integer) this.f9496d).intValue());
        } else {
            if (wb1Var != wb1.R) {
                throw new IllegalStateException("Unknown EcdsaParameters.Variant: ".concat(((el1) this.f9494b).f7669d.f14158b));
            }
            pn1VarA = of1.b(((Integer) this.f9496d).intValue());
        }
        return new gl1((el1) this.f9494b, (ECPoint) this.f9495c, pn1VarA, (Integer) this.f9496d);
    }

    public tl1 q() throws GeneralSecurityException {
        pn1 pn1VarA;
        if (((rl1) this.f9494b) == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        BigInteger bigInteger = (BigInteger) this.f9495c;
        if (bigInteger == null) {
            throw new GeneralSecurityException("Cannot build without modulus");
        }
        int iBitLength = bigInteger.bitLength();
        rl1 rl1Var = (rl1) this.f9494b;
        int i4 = rl1Var.f12441a;
        if (iBitLength != i4) {
            throw new GeneralSecurityException(x8.b.b(new StringBuilder(String.valueOf(iBitLength).length() + 56 + String.valueOf(i4).length()), "Got modulus size ", iBitLength, ", but parameters requires modulus size ", i4));
        }
        if (rl1Var.a() && ((Integer) this.f9496d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((rl1) this.f9494b).a() && ((Integer) this.f9496d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        ob1 ob1Var = ((rl1) this.f9494b).f12443c;
        if (ob1Var == ob1.f11287t) {
            pn1VarA = of1.f11308a;
        } else if (ob1Var == ob1.f11286s || ob1Var == ob1.f11285r) {
            pn1VarA = of1.a(((Integer) this.f9496d).intValue());
        } else {
            if (ob1Var != ob1.f11284q) {
                throw new IllegalStateException("Unknown RsaSsaPkcs1Parameters.Variant: ".concat(String.valueOf(((rl1) this.f9494b).f12443c)));
            }
            pn1VarA = of1.b(((Integer) this.f9496d).intValue());
        }
        return new tl1((rl1) this.f9494b, (BigInteger) this.f9495c, pn1VarA, (Integer) this.f9496d);
    }

    public am1 r() throws GeneralSecurityException {
        pn1 pn1VarA;
        if (((yl1) this.f9494b) == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        BigInteger bigInteger = (BigInteger) this.f9495c;
        if (bigInteger == null) {
            throw new GeneralSecurityException("Cannot build without modulus");
        }
        int iBitLength = bigInteger.bitLength();
        yl1 yl1Var = (yl1) this.f9494b;
        int i4 = yl1Var.f15323a;
        if (iBitLength != i4) {
            throw new GeneralSecurityException(x8.b.b(new StringBuilder(String.valueOf(iBitLength).length() + 56 + String.valueOf(i4).length()), "Got modulus size ", iBitLength, ", but parameters requires modulus size ", i4));
        }
        if (yl1Var.a() && ((Integer) this.f9496d) == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!((yl1) this.f9494b).a() && ((Integer) this.f9496d) != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        vb1 vb1Var = ((yl1) this.f9494b).f15325c;
        if (vb1Var == vb1.f13862u) {
            pn1VarA = of1.f11308a;
        } else if (vb1Var == vb1.f13861t || vb1Var == vb1.f13860s) {
            pn1VarA = of1.a(((Integer) this.f9496d).intValue());
        } else {
            if (vb1Var != vb1.f13859r) {
                throw new IllegalStateException("Unknown RsaSsaPssParameters.Variant: ".concat(String.valueOf(((yl1) this.f9494b).f15325c)));
            }
            pn1VarA = of1.b(((Integer) this.f9496d).intValue());
        }
        return new am1((yl1) this.f9494b, (BigInteger) this.f9495c, pn1VarA, (Integer) this.f9496d);
    }

    public void s(View view) {
        if (((wu0) this.f9495c) == null) {
            this.f9495c = new wu0();
            view.getViewTreeObserver().addOnWindowFocusChangeListener((wu0) this.f9495c);
            if (view.hasWindowFocus()) {
                rv0.b();
                jv0 jv0Var = jv0.f9498e;
                jv0Var.p(jv0Var.m());
            }
        }
    }

    public void t(v vVar) {
        qw1 qw1Var = (qw1) ((HashMap) this.f9494b).remove(vVar);
        qw1Var.getClass();
        hu1 hu1Var = (hu1) ((iu1) this.f9496d).f9179n.get(qw1Var);
        if (hu1Var != null) {
            synchronized (hu1Var) {
                hu1Var.f8798d--;
            }
        }
    }

    public String toString() {
        switch (this.f9493a) {
            case 3:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f9494b);
                sb2.append('{');
                bc0 bc0Var = (bc0) ((bc0) this.f9495c).f6536c;
                String str = "";
                while (bc0Var != null) {
                    Object obj = bc0Var.f6535b;
                    sb2.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    bc0Var = (bc0) bc0Var.f6536c;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.w
    public synchronized v zza() {
        v vVarZza;
        iu1 iu1Var = (iu1) this.f9496d;
        androidx.datastore.preferences.protobuf.k kVar = iu1Var.f9169c;
        HashMap map = (HashMap) this.f9494b;
        vVarZza = kVar.zza();
        qw1 qw1Var = (qw1) this.f9495c;
        map.put(vVarZza, qw1Var);
        hu1 hu1Var = (hu1) iu1Var.f9179n.get(qw1Var);
        if (hu1Var != null) {
            synchronized (hu1Var) {
                hu1Var.f8798d++;
            }
        }
        return vVarZza;
    }

    @Override // com.google.android.gms.internal.ads.w
    public synchronized void zzd() {
        ((iu1) this.f9496d).f9169c.zzd();
    }

    public /* synthetic */ ju0(int i4, boolean z2) {
        this.f9493a = i4;
        this.f9494b = null;
        this.f9495c = null;
        this.f9496d = null;
    }

    public ju0(s2 s2Var) {
        this.f9493a = 21;
        this.f9494b = s2Var;
    }

    public ju0(wb1 wb1Var, qo1 qo1Var, String str) {
        this.f9493a = 4;
        this.f9495c = qo1Var;
        this.f9494b = str;
        this.f9496d = wb1Var;
    }

    public /* synthetic */ ju0(Serializable serializable, Serializable serializable2, Object obj, int i4) {
        this.f9493a = i4;
        this.f9494b = serializable;
        this.f9495c = serializable2;
        this.f9496d = obj;
    }

    public ju0(String str, p7.a aVar) {
        this.f9493a = 0;
        this.f9494b = str;
        this.f9496d = aVar;
    }

    public ju0(Context context) {
        this.f9493a = 19;
        this.f9494b = context != null ? context.getApplicationContext() : null;
        if (context == null) {
            this.f9495c = sw1.f12955f;
        }
    }

    public ju0(iu1 iu1Var, qw1 qw1Var) {
        this.f9493a = 16;
        this.f9496d = iu1Var;
        this.f9494b = new HashMap();
        this.f9495c = qw1Var;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.internal.ads.vu1, java.lang.Object] */
    public /* synthetic */ ju0(wu1 wu1Var, Context context) {
        this.f9493a = 17;
        this.f9496d = wu1Var;
        this.f9494b = new WeakReference(context);
        ?? r7 = new IntConsumer() { // from class: com.google.android.gms.internal.ads.vu1
            @Override // java.util.function.IntConsumer
            public final /* synthetic */ void accept(int i4) {
                wu1 wu1Var2 = (wu1) this.f13991a.f9496d;
                if (wu1Var2.f14322q0) {
                    return;
                }
                wu1Var2.R1(1, Integer.valueOf(i4), 19);
            }
        };
        this.f9495c = r7;
        context.registerDeviceIdChangeListener(new j0(wu1Var.P.r(wu1Var.N, null), 2), r7);
    }

    public /* synthetic */ ju0(px1 px1Var) {
        this.f9493a = 18;
        this.f9496d = px1Var;
        Handler handlerP = zr0.p();
        this.f9494b = handlerP;
        ox1 ox1Var = new ox1(this);
        this.f9495c = ox1Var;
        px1Var.f11768a.registerStreamEventCallback(new l0(handlerP, 2), ox1Var);
    }

    public ju0(f20[] f20VarArr) {
        this.f9493a = 20;
        cy1 cy1Var = new cy1();
        cy1Var.f7049m = 0;
        cy1Var.f7051o = 0;
        cy1Var.f7052p = 0;
        byte[] bArr = zr0.f15761b;
        cy1Var.f7050n = bArr;
        cy1Var.f7053q = bArr;
        d40 d40Var = new d40();
        d40Var.f7127c = 1.0f;
        d40Var.f7128d = 1.0f;
        j00 j00Var = j00.f9233e;
        d40Var.f7129e = j00Var;
        d40Var.f7130f = j00Var;
        d40Var.f7131g = j00Var;
        d40Var.f7132h = j00Var;
        ByteBuffer byteBuffer = f20.f7832a;
        d40Var.f7134k = byteBuffer;
        d40Var.f7135l = byteBuffer;
        d40Var.f7126b = -1;
        f20[] f20VarArr2 = {cy1Var, d40Var};
        this.f9494b = f20VarArr2;
        System.arraycopy(f20VarArr, 0, f20VarArr2, 0, 0);
        this.f9495c = cy1Var;
        this.f9496d = d40Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ju0(bc0 bc0Var) {
        this(8);
        this.f9493a = 8;
        e(bc0Var, this);
    }

    public ju0(String str) {
        this.f9493a = 3;
        bc0 bc0Var = new bc0(15);
        this.f9495c = bc0Var;
        this.f9496d = bc0Var;
        this.f9494b = str;
    }

    public ju0(ju0 ju0Var) {
        this.f9493a = 8;
        this.f9494b = Arrays.copyOf((long[]) ju0Var.f9494b, 10);
        this.f9495c = Arrays.copyOf((long[]) ju0Var.f9495c, 10);
        this.f9496d = Arrays.copyOf((long[]) ju0Var.f9496d, 10);
    }
}
