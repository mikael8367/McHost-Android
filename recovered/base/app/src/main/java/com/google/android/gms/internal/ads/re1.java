package com.google.android.gms.internal.ads;

import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class re1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long[] f12404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long[] f12405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long[] f12406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final oe1[][] f12407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final oe1[] f12408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f12409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f12410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f12411h;

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(2L).pow(255).subtract(BigInteger.valueOf(19L));
        f12409f = bigIntegerSubtract;
        BigInteger bigIntegerMod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        f12410g = bigIntegerMod;
        BigInteger bigIntegerMod2 = BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        f12411h = bigIntegerMod2;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
        BigInteger bigInteger = BigInteger.ONE;
        BigInteger bigIntegerModPow = bigIntegerValueOf.modPow(bigIntegerSubtract.subtract(bigInteger).divide(BigInteger.valueOf(4L)), bigIntegerSubtract);
        bc0 bc0Var = new bc0(17);
        BigInteger bigIntegerMod3 = BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        bc0Var.f6536c = bigIntegerMod3;
        BigInteger bigIntegerMultiply = bigIntegerMod3.pow(2).subtract(bigInteger).multiply(bigIntegerMod.multiply(bigIntegerMod3.pow(2)).add(bigInteger).modInverse(bigIntegerSubtract));
        BigInteger bigIntegerModPow2 = bigIntegerMultiply.modPow(bigIntegerSubtract.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), bigIntegerSubtract);
        if (!bigIntegerModPow2.pow(2).subtract(bigIntegerMultiply).mod(bigIntegerSubtract).equals(BigInteger.ZERO)) {
            bigIntegerModPow2 = bigIntegerModPow2.multiply(bigIntegerModPow).mod(bigIntegerSubtract);
        }
        if (bigIntegerModPow2.testBit(0)) {
            bigIntegerModPow2 = bigIntegerSubtract.subtract(bigIntegerModPow2);
        }
        bc0Var.f6535b = bigIntegerModPow2;
        f12404a = bp1.Y(b(bigIntegerMod));
        f12405b = bp1.Y(b(bigIntegerMod2));
        f12406c = bp1.Y(b(bigIntegerModPow));
        f12407d = (oe1[][]) Array.newInstance((Class<?>) oe1.class, 32, 8);
        bc0 bc0VarA = bc0Var;
        for (int i4 = 0; i4 < 32; i4++) {
            bc0 bc0VarA2 = bc0VarA;
            for (int i10 = 0; i10 < 8; i10++) {
                f12407d[i4][i10] = c(bc0VarA2);
                bc0VarA2 = a(bc0VarA2, bc0VarA);
            }
            for (int i11 = 0; i11 < 8; i11++) {
                bc0VarA = a(bc0VarA, bc0VarA);
            }
        }
        bc0 bc0VarA3 = a(bc0Var, bc0Var);
        f12408e = new oe1[8];
        for (int i12 = 0; i12 < 8; i12++) {
            f12408e[i12] = c(bc0Var);
            bc0Var = a(bc0Var, bc0VarA3);
        }
    }

    public static bc0 a(bc0 bc0Var, bc0 bc0Var2) {
        bc0 bc0Var3 = new bc0(17);
        BigInteger bigIntegerMultiply = f12410g.multiply(((BigInteger) bc0Var.f6535b).multiply((BigInteger) bc0Var2.f6535b).multiply((BigInteger) bc0Var.f6536c).multiply((BigInteger) bc0Var2.f6536c));
        BigInteger bigInteger = f12409f;
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger);
        BigInteger bigIntegerAdd = ((BigInteger) bc0Var.f6535b).multiply((BigInteger) bc0Var2.f6536c).add(((BigInteger) bc0Var2.f6535b).multiply((BigInteger) bc0Var.f6536c));
        BigInteger bigInteger2 = BigInteger.ONE;
        bc0Var3.f6535b = bigIntegerAdd.multiply(bigInteger2.add(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        bc0Var3.f6536c = ((BigInteger) bc0Var.f6536c).multiply((BigInteger) bc0Var2.f6536c).add(((BigInteger) bc0Var.f6535b).multiply((BigInteger) bc0Var2.f6535b)).multiply(bigInteger2.subtract(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        return bc0Var3;
    }

    public static byte[] b(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        System.arraycopy(byteArray, 0, bArr, 32 - length, length);
        for (int i4 = 0; i4 < 16; i4++) {
            byte b10 = bArr[i4];
            int i10 = 31 - i4;
            bArr[i4] = bArr[i10];
            bArr[i10] = b10;
        }
        return bArr;
    }

    public static oe1 c(bc0 bc0Var) {
        BigInteger bigIntegerAdd = ((BigInteger) bc0Var.f6536c).add((BigInteger) bc0Var.f6535b);
        BigInteger bigInteger = f12409f;
        return new oe1(bp1.Y(b(bigIntegerAdd.mod(bigInteger))), bp1.Y(b(((BigInteger) bc0Var.f6536c).subtract((BigInteger) bc0Var.f6535b).mod(bigInteger))), bp1.Y(b(f12411h.multiply((BigInteger) bc0Var.f6535b).multiply((BigInteger) bc0Var.f6536c).mod(bigInteger))));
    }
}
