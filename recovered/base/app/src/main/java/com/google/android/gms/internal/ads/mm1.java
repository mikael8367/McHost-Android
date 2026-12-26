package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mm1 implements ac1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10646a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f10647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f10648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f10649d;

    public mm1(ac1 ac1Var, byte[] bArr, byte[] bArr2) {
        this.f10649d = ac1Var;
        this.f10647b = bArr;
        this.f10648c = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.ac1
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        switch (this.f10646a) {
            case 0:
                ac1 ac1Var = (ac1) this.f10649d;
                byte[] bArr3 = this.f10647b;
                int length = bArr3.length;
                byte[] bArr4 = this.f10648c;
                if (length == 0 && bArr4.length == 0) {
                    ac1Var.a(bArr, bArr2);
                    return;
                } else {
                    if (!fg1.a(bArr3, bArr)) {
                        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                    }
                    if (bArr4.length != 0) {
                        bArr2 = xm1.d(bArr2, bArr4);
                    }
                    ac1Var.a(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
                    return;
                }
            default:
                byte[] bArr5 = (byte[]) this.f10649d;
                byte[] bArr6 = this.f10648c;
                int length2 = bArr6.length;
                if (length2 == 0 && bArr5.length == 0) {
                    b(bArr, bArr2);
                    return;
                } else {
                    if (!fg1.a(bArr6, bArr)) {
                        throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
                    }
                    if (bArr5.length != 0) {
                        bArr2 = xm1.d(bArr2, bArr5);
                    }
                    b(Arrays.copyOfRange(bArr, length2, bArr.length), bArr2);
                    return;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r9v42, types: [java.io.Serializable, long[]] */
    public void b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = bArr;
        if (bArr3.length != 64) {
            throw new GeneralSecurityException("The length of the signature is not 64.");
        }
        if (bArr3.length == 64) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr3, 32, 64);
            int i4 = 31;
            while (i4 >= 0) {
                int i10 = bArrCopyOfRange[i4] & 255;
                int i11 = hf1.M[i4] & 255;
                if (i10 == i11) {
                    i4--;
                    bArr3 = bArr;
                } else if (i10 < i11) {
                    MessageDigest messageDigest = (MessageDigest) dn1.f7343e.f7346a.zza("SHA-512");
                    messageDigest.update(bArr3, 0, 32);
                    byte[] bArr4 = this.f10647b;
                    messageDigest.update(bArr4);
                    messageDigest.update(bArr2);
                    byte[] bArrDigest = messageDigest.digest();
                    long jL = hf1.L(0, bArrDigest) & 2097151;
                    long jM = hf1.M(2, bArrDigest) >> 5;
                    long jL2 = hf1.L(5, bArrDigest) >> 2;
                    long jM2 = hf1.M(7, bArrDigest) >> 7;
                    long jM3 = hf1.M(10, bArrDigest) >> 4;
                    long jL3 = hf1.L(13, bArrDigest) >> 1;
                    long jM4 = hf1.M(15, bArrDigest) >> 6;
                    long jL4 = hf1.L(18, bArrDigest) >> 3;
                    long jL5 = hf1.L(21, bArrDigest) & 2097151;
                    long jM5 = hf1.M(23, bArrDigest) >> 5;
                    long jL6 = hf1.L(26, bArrDigest) >> 2;
                    long jM6 = hf1.M(28, bArrDigest) >> 7;
                    long jM7 = hf1.M(31, bArrDigest) >> 4;
                    long jL7 = hf1.L(34, bArrDigest) >> 1;
                    long jM8 = hf1.M(36, bArrDigest) >> 6;
                    long jL8 = hf1.L(39, bArrDigest) >> 3;
                    long jL9 = hf1.L(42, bArrDigest) & 2097151;
                    long jM9 = hf1.M(44, bArrDigest) >> 5;
                    long jL10 = (hf1.L(47, bArrDigest) >> 2) & 2097151;
                    long jM10 = (hf1.M(49, bArrDigest) >> 7) & 2097151;
                    long jM11 = (hf1.M(52, bArrDigest) >> 4) & 2097151;
                    long jL11 = (hf1.L(55, bArrDigest) >> 1) & 2097151;
                    long jM12 = (hf1.M(57, bArrDigest) >> 6) & 2097151;
                    long jM13 = hf1.M(60, bArrDigest) >> 3;
                    long j = (jM11 * 666643) + jL5;
                    long j10 = (jM10 * 666643) + jL4;
                    long j11 = (jL10 * 666643) + (jM4 & 2097151);
                    long j12 = (j11 + 1048576) >> 21;
                    long j13 = j12 << 21;
                    long j14 = (jL10 * 654183) + (jM10 * 470296) + j;
                    long j15 = (j14 + 1048576) >> 21;
                    long j16 = j15 << 21;
                    long j17 = (jL10 * 136657) + (((jM11 * 654183) + ((jL11 * 470296) + ((jM12 * 666643) + (jL6 & 2097151)))) - (jM10 * 997805));
                    long j18 = (j17 + 1048576) >> 21;
                    long j19 = j18 << 21;
                    long j20 = ((jM11 * 136657) + (((jM12 * 654183) + ((jM13 * 470296) + (jM7 & 2097151))) - (jL11 * 997805))) - (jM10 * 683901);
                    long j21 = (j20 + 1048576) >> 21;
                    long j22 = ((jM12 * 136657) + ((jM8 & 2097151) - (jM13 * 997805))) - (jL11 * 683901);
                    long j23 = (j22 + 1048576) >> 21;
                    long j24 = j23 << 21;
                    long j25 = jL9 - (jM13 * 683901);
                    long j26 = (j25 + 1048576) >> 21;
                    long j27 = (jL10 * 470296) + j10 + j12;
                    long j28 = (j27 + 1048576) >> 21;
                    long j29 = j28 << 21;
                    long j30 = (((jM10 * 654183) + ((jM11 * 470296) + ((jL11 * 666643) + (jM5 & 2097151)))) - (jL10 * 997805)) + j15;
                    long j31 = (j30 + 1048576) >> 21;
                    long j32 = j31 << 21;
                    long j33 = (((jM10 * 136657) + (((jL11 * 654183) + ((jM12 * 470296) + ((jM13 * 666643) + (jM6 & 2097151)))) - (jM11 * 997805))) - (jL10 * 683901)) + j18;
                    long j34 = (j33 + 1048576) >> 21;
                    long j35 = j34 << 21;
                    long j36 = (((jL11 * 136657) + (((jM13 * 654183) + (jL7 & 2097151)) - (jM12 * 997805))) - (jM11 * 683901)) + j21;
                    long j37 = (j36 + 1048576) >> 21;
                    long j38 = (((jM13 * 136657) + jL8) - (jM12 * 683901)) + j23;
                    long j39 = (j38 + 1048576) >> 21;
                    long j40 = (j20 - (j21 << 21)) + j34;
                    long j41 = (j40 * 666643) + jL;
                    long j42 = (j41 + 1048576) >> 21;
                    long j43 = j42 << 21;
                    long j44 = (j22 - j24) + j37;
                    long j45 = j36 - (j37 << 21);
                    long j46 = (j40 * 654183) + (j45 * 470296) + (j44 * 666643) + (jL2 & 2097151);
                    long j47 = (j46 + 1048576) >> 21;
                    long j48 = j47 << 21;
                    long j49 = (j25 - (j26 << 21)) + j39;
                    long j50 = j38 - (j39 << 21);
                    long j51 = (j40 * 136657) + (((j44 * 654183) + ((j50 * 470296) + ((j49 * 666643) + (jM3 & 2097151)))) - (j45 * 997805));
                    long j52 = (j51 + 1048576) >> 21;
                    long j53 = j52 << 21;
                    long j54 = (jM9 & 2097151) + j26;
                    long j55 = ((j44 * 136657) + (((j49 * 654183) + ((j54 * 470296) + (j11 - j13))) - (j50 * 997805))) - (j45 * 683901);
                    long j56 = (j55 + 1048576) >> 21;
                    long j57 = j56 << 21;
                    long j58 = ((j49 * 136657) + (((j14 - j16) + j28) - (j54 * 997805))) - (j50 * 683901);
                    long j59 = (j58 + 1048576) >> 21;
                    long j60 = j59 << 21;
                    long j61 = ((j17 - j19) + j31) - (j54 * 683901);
                    long j62 = (j61 + 1048576) >> 21;
                    long j63 = j62 << 21;
                    long j64 = (j40 * 470296) + (j45 * 666643) + (jM & 2097151) + j42;
                    long j65 = (j64 + 1048576) >> 21;
                    long j66 = (((j45 * 654183) + ((j44 * 470296) + ((j50 * 666643) + (jM2 & 2097151)))) - (j40 * 997805)) + j47;
                    long j67 = (j66 + 1048576) >> 21;
                    long j68 = (((j45 * 136657) + (((j50 * 654183) + ((j49 * 470296) + ((j54 * 666643) + (jL3 & 2097151)))) - (j44 * 997805))) - (j40 * 683901)) + j52;
                    long j69 = (j68 + 1048576) >> 21;
                    long j70 = (((j50 * 136657) + (((j54 * 654183) + (j27 - j29)) - (j49 * 997805))) - (j44 * 683901)) + j56;
                    long j71 = (j70 + 1048576) >> 21;
                    long j72 = (((j54 * 136657) + (j30 - j32)) - (j49 * 683901)) + j59;
                    long j73 = (j72 + 1048576) >> 21;
                    long j74 = (j33 - j35) + j62;
                    long j75 = (j74 + 1048576) >> 21;
                    long j76 = j75 << 21;
                    long j77 = (j75 * 666643) + (j41 - j43);
                    long j78 = j77 >> 21;
                    long j79 = j78 << 21;
                    long j80 = (j75 * 470296) + (j64 - (j65 << 21)) + j78;
                    long j81 = j80 >> 21;
                    long j82 = j81 << 21;
                    long j83 = (j75 * 654183) + (j46 - j48) + j65 + j81;
                    long j84 = j83 >> 21;
                    long j85 = j84 << 21;
                    long j86 = ((j66 - (j67 << 21)) - (j75 * 997805)) + j84;
                    long j87 = j86 >> 21;
                    long j88 = j87 << 21;
                    long j89 = (j75 * 136657) + (j51 - j53) + j67 + j87;
                    long j90 = j89 >> 21;
                    long j91 = j90 << 21;
                    long j92 = ((j68 - (j69 << 21)) - (j75 * 683901)) + j90;
                    long j93 = j92 >> 21;
                    long j94 = j93 << 21;
                    long j95 = (j55 - j57) + j69 + j93;
                    long j96 = j95 >> 21;
                    long j97 = j96 << 21;
                    long j98 = (j70 - (j71 << 21)) + j96;
                    long j99 = j98 >> 21;
                    long j100 = j99 << 21;
                    long j101 = (j58 - j60) + j71 + j99;
                    long j102 = j101 >> 21;
                    long j103 = j102 << 21;
                    long j104 = (j72 - (j73 << 21)) + j102;
                    long j105 = j104 >> 21;
                    long j106 = j105 << 21;
                    long j107 = (j61 - j63) + j73 + j105;
                    long j108 = j107 >> 21;
                    long j109 = j108 << 21;
                    long j110 = (j74 - j76) + j108;
                    long j111 = j110 >> 21;
                    long j112 = j111 << 21;
                    long j113 = (666643 * j111) + (j77 - j79);
                    long j114 = j113 >> 21;
                    long j115 = j114 << 21;
                    long j116 = (470296 * j111) + (j80 - j82) + j114;
                    long j117 = j116 >> 21;
                    long j118 = j117 << 21;
                    long j119 = (654183 * j111) + (j83 - j85) + j117;
                    long j120 = j119 >> 21;
                    long j121 = j120 << 21;
                    long j122 = ((j86 - j88) - (997805 * j111)) + j120;
                    long j123 = j122 >> 21;
                    long j124 = j123 << 21;
                    long j125 = (136657 * j111) + (j89 - j91) + j123;
                    long j126 = j125 >> 21;
                    long j127 = j126 << 21;
                    long j128 = ((j92 - j94) - (j111 * 683901)) + j126;
                    long j129 = j128 >> 21;
                    long j130 = j129 << 21;
                    long j131 = (j95 - j97) + j129;
                    long j132 = j131 >> 21;
                    long j133 = j132 << 21;
                    long j134 = (j98 - j100) + j132;
                    long j135 = j134 >> 21;
                    long j136 = j135 << 21;
                    long j137 = (j101 - j103) + j135;
                    long j138 = j137 >> 21;
                    long j139 = j138 << 21;
                    long j140 = (j104 - j106) + j138;
                    long j141 = j140 >> 21;
                    long j142 = j141 << 21;
                    long j143 = (j107 - j109) + j141;
                    long j144 = j143 >> 21;
                    long j145 = j113 - j115;
                    bArrDigest[0] = (byte) j145;
                    long j146 = j134 - j136;
                    long j147 = j131 - j133;
                    long j148 = j128 - j130;
                    long j149 = j125 - j127;
                    long j150 = j122 - j124;
                    long j151 = j119 - j121;
                    long j152 = j116 - j118;
                    bArrDigest[1] = (byte) (j145 >> 8);
                    bArrDigest[2] = (byte) ((j145 >> 16) | (j152 << 5));
                    bArrDigest[3] = (byte) (j152 >> 3);
                    bArrDigest[4] = (byte) (j152 >> 11);
                    bArrDigest[5] = (byte) ((j152 >> 19) | (j151 << 2));
                    bArrDigest[6] = (byte) (j151 >> 6);
                    bArrDigest[7] = (byte) ((j151 >> 14) | (j150 << 7));
                    bArrDigest[8] = (byte) (j150 >> 1);
                    bArrDigest[9] = (byte) (j150 >> 9);
                    bArrDigest[10] = (byte) ((j150 >> 17) | (j149 << 4));
                    bArrDigest[11] = (byte) (j149 >> 4);
                    bArrDigest[12] = (byte) (j149 >> 12);
                    bArrDigest[13] = (byte) ((j149 >> 20) | (j148 + j148));
                    bArrDigest[14] = (byte) (j148 >> 7);
                    bArrDigest[15] = (byte) ((j148 >> 15) | (j147 << 6));
                    bArrDigest[16] = (byte) (j147 >> 2);
                    bArrDigest[17] = (byte) (j147 >> 10);
                    bArrDigest[18] = (byte) ((j147 >> 18) | (j146 << 3));
                    long j153 = j143 - (j144 << 21);
                    long j154 = (j110 - j112) + j144;
                    long j155 = j140 - j142;
                    long j156 = j137 - j139;
                    bArrDigest[19] = (byte) (j146 >> 5);
                    bArrDigest[20] = (byte) (j146 >> 13);
                    bArrDigest[21] = (byte) j156;
                    bArrDigest[22] = (byte) (j156 >> 8);
                    bArrDigest[23] = (byte) ((j156 >> 16) | (j155 << 5));
                    bArrDigest[24] = (byte) (j155 >> 3);
                    bArrDigest[25] = (byte) (j155 >> 11);
                    bArrDigest[26] = (byte) ((j155 >> 19) | (j153 << 2));
                    bArrDigest[27] = (byte) (j153 >> 6);
                    bArrDigest[28] = (byte) ((j153 >> 14) | (j154 << 7));
                    bArrDigest[29] = (byte) (j154 >> 1);
                    bArrDigest[30] = (byte) (j154 >> 9);
                    bArrDigest[31] = (byte) (j154 >> 17);
                    ?? r7 = new long[10];
                    ?? Y = bp1.Y(bArr4);
                    long[] jArr = new long[10];
                    jArr[0] = 1;
                    long[] jArr2 = new long[10];
                    long[] jArr3 = new long[10];
                    long[] jArr4 = new long[10];
                    long[] jArr5 = new long[10];
                    long[] jArr6 = new long[10];
                    bp1.U(jArr3, Y);
                    bp1.P(jArr4, jArr3, re1.f12404a);
                    bp1.A(jArr3, jArr3, jArr);
                    bp1.s(jArr4, jArr4, jArr);
                    long[] jArr7 = new long[10];
                    bp1.U(jArr7, jArr4);
                    bp1.P(jArr7, jArr7, jArr4);
                    bp1.U(r7, jArr7);
                    bp1.P(r7, r7, jArr4);
                    bp1.P(r7, r7, jArr3);
                    long[] jArr8 = new long[10];
                    long[] jArr9 = new long[10];
                    long[] jArr10 = new long[10];
                    bp1.U(jArr8, r7);
                    bp1.U(jArr9, jArr8);
                    bp1.U(jArr9, jArr9);
                    bp1.P(jArr9, r7, jArr9);
                    bp1.P(jArr8, jArr8, jArr9);
                    bp1.U(jArr8, jArr8);
                    bp1.P(jArr8, jArr9, jArr8);
                    bp1.U(jArr9, jArr8);
                    for (int i12 = 1; i12 < 5; i12++) {
                        bp1.U(jArr9, jArr9);
                    }
                    bp1.P(jArr8, jArr9, jArr8);
                    bp1.U(jArr9, jArr8);
                    for (int i13 = 1; i13 < 10; i13++) {
                        bp1.U(jArr9, jArr9);
                    }
                    bp1.P(jArr9, jArr9, jArr8);
                    bp1.U(jArr10, jArr9);
                    for (int i14 = 1; i14 < 20; i14++) {
                        bp1.U(jArr10, jArr10);
                    }
                    bp1.P(jArr9, jArr10, jArr9);
                    bp1.U(jArr9, jArr9);
                    for (int i15 = 1; i15 < 10; i15++) {
                        bp1.U(jArr9, jArr9);
                    }
                    bp1.P(jArr8, jArr9, jArr8);
                    bp1.U(jArr9, jArr8);
                    for (int i16 = 1; i16 < 50; i16++) {
                        bp1.U(jArr9, jArr9);
                    }
                    bp1.P(jArr9, jArr9, jArr8);
                    bp1.U(jArr10, jArr9);
                    for (int i17 = 1; i17 < 100; i17++) {
                        bp1.U(jArr10, jArr10);
                    }
                    bp1.P(jArr9, jArr10, jArr9);
                    bp1.U(jArr9, jArr9);
                    for (int i18 = 1; i18 < 50; i18++) {
                        bp1.U(jArr9, jArr9);
                    }
                    bp1.P(jArr8, jArr9, jArr8);
                    bp1.U(jArr8, jArr8);
                    bp1.U(jArr8, jArr8);
                    bp1.P(r7, jArr8, r7);
                    bp1.P(r7, r7, jArr7);
                    bp1.P(r7, r7, jArr3);
                    bp1.U(jArr5, r7);
                    bp1.P(jArr5, jArr5, jArr4);
                    bp1.A(jArr6, jArr5, jArr3);
                    if (hf1.C(jArr6)) {
                        bp1.s(jArr6, jArr5, jArr3);
                        if (hf1.C(jArr6)) {
                            throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. No square root exists for modulo 2^255-19");
                        }
                        bp1.P(r7, r7, re1.f12406c);
                    }
                    if (!hf1.C(r7) && ((bArr4[31] & 255) >> 7) != 0) {
                        throw new GeneralSecurityException("Cannot convert given bytes to extended projective coordinates. Computed x is zero and encoded x's least significant bit is not zero");
                    }
                    if ((bp1.a0(r7)[0] & 1) == ((bArr4[31] & 255) >> 7)) {
                        for (int i19 = 0; i19 < 10; i19++) {
                            r7[i19] = -r7[i19];
                        }
                    }
                    bp1.P(jArr2, r7, Y);
                    ju0 ju0Var = new ju0(r7, Y, jArr, 8);
                    pe1[] pe1VarArr = new pe1[8];
                    pe1VarArr[0] = new pe1(new u50(17, (Object) ju0Var, (Object) jArr2, false));
                    bc0 bc0Var = new bc0(16, new ju0(8), new long[10]);
                    hf1.I(bc0Var, ju0Var);
                    u50 u50Var = new u50(bc0Var);
                    for (int i20 = 1; i20 < 8; i20++) {
                        hf1.G(bc0Var, u50Var, pe1VarArr[i20 - 1]);
                        pe1VarArr[i20] = new pe1(new u50(bc0Var));
                    }
                    byte[] bArrK = hf1.K(bArrDigest);
                    byte[] bArrK2 = hf1.K(bArrCopyOfRange);
                    bc0 bc0Var2 = new bc0();
                    u50 u50Var2 = new u50(17);
                    int i21 = 255;
                    while (i21 >= 0 && bArrK[i21] == 0 && bArrK2[i21] == 0) {
                        i21--;
                    }
                    while (i21 >= 0) {
                        hf1.I(bc0Var2, new ju0(bc0Var2));
                        byte b10 = bArrK[i21];
                        if (b10 > 0) {
                            u50.w(u50Var2, bc0Var2);
                            hf1.G(bc0Var2, u50Var2, pe1VarArr[bArrK[i21] / 2]);
                        } else if (b10 < 0) {
                            u50.w(u50Var2, bc0Var2);
                            hf1.H(bc0Var2, u50Var2, pe1VarArr[(-bArrK[i21]) / 2]);
                        }
                        byte b11 = bArrK2[i21];
                        if (b11 > 0) {
                            u50.w(u50Var2, bc0Var2);
                            hf1.G(bc0Var2, u50Var2, re1.f12408e[bArrK2[i21] / 2]);
                        } else if (b11 < 0) {
                            u50.w(u50Var2, bc0Var2);
                            hf1.H(bc0Var2, u50Var2, re1.f12408e[(-bArrK2[i21]) / 2]);
                        }
                        i21--;
                    }
                    byte[] bArrH = new ju0(bc0Var2).h();
                    for (int i22 = 0; i22 < 32; i22++) {
                        if (bArrH[i22] == bArr[i22]) {
                        }
                    }
                    return;
                }
            }
        }
        throw new GeneralSecurityException("Signature check failed.");
    }

    public mm1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (!bp1.t(1)) {
            throw new IllegalStateException(new GeneralSecurityException("Can not use Ed25519 in FIPS-mode."));
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Given public key's length is not 32.");
        }
        this.f10647b = (byte[]) bArr.clone();
        this.f10648c = bArr2;
        this.f10649d = bArr3;
        if (re1.f12404a == null) {
            throw new IllegalStateException("Could not initialize Ed25519.");
        }
    }
}
