package fe;

import com.google.android.gms.common.api.internal.z;
import com.google.android.gms.internal.ads.q3;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n6.a f21715a;

    public c(int i4) {
        switch (i4) {
            case 1:
                this.f21715a = new n6.a(qd.a.f30471m, 5);
                break;
            default:
                this.f21715a = new n6.a(qd.a.f30470l, 5);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v15 */
    public bb.a a(z zVar, Map map) throws Throwable {
        int iB;
        f fVar;
        ArrayList arrayList;
        char c10;
        Throwable th2;
        String str;
        int iB2;
        int i4;
        int i10;
        h hVarK = zVar.k();
        int i11 = zVar.j().f21718a;
        e eVarJ = zVar.j();
        h hVarK2 = zVar.k();
        int i12 = t.f.e(8)[eVarJ.f21719b];
        od.b bVar = (od.b) zVar.f6057b;
        int i13 = bVar.f28607b;
        int i14 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            for (int i16 = 0; i16 < i13; i16++) {
                if (d.a(i12, i15, i16)) {
                    bVar.b(i16, i15);
                }
            }
        }
        int i17 = hVarK2.f21728a * 4;
        int i18 = i17 + 17;
        int i19 = hVarK2.f21731d;
        od.b bVar2 = new od.b(i18, i18);
        bVar2.h(0, 0, 9, 9);
        int i20 = i17 + 9;
        bVar2.h(i20, 0, 8, 9);
        bVar2.h(0, i20, 9, 8);
        int[] iArr = hVarK2.f21729b;
        int length = iArr.length;
        int i21 = 0;
        while (i21 < length) {
            int i22 = iArr[i21] - 2;
            for (int i23 = i14; i23 < length; i23++) {
                if ((i21 != 0 || (i23 != 0 && i23 != length - 1)) && (i21 != length - 1 || i23 != 0)) {
                    bVar2.h(iArr[i23] - 2, i22, 5, 5);
                }
            }
            i21++;
            i14 = 0;
        }
        int i24 = 2;
        int i25 = 6;
        int i26 = 1;
        bVar2.h(6, 9, 1, i17);
        bVar2.h(9, 6, i17, 1);
        if (hVarK2.f21728a > 6) {
            int i27 = i17 + 6;
            bVar2.h(i27, 0, 3, 6);
            bVar2.h(0, i27, 6, 3);
        }
        byte[] bArr = new byte[i19];
        int i28 = i13 - 1;
        int i29 = i28;
        boolean z2 = true;
        int i30 = 0;
        int i31 = 0;
        int i32 = 0;
        while (i29 > 0) {
            if (i29 == i25) {
                i29--;
            }
            int i33 = 0;
            while (i33 < i13) {
                int i34 = z2 ? i28 - i33 : i33;
                int i35 = i26;
                int i36 = 0;
                for (int i37 = i24; i36 < i37; i37 = 2) {
                    int i38 = i29 - i36;
                    if (!bVar2.c(i38, i34)) {
                        i31++;
                        i32 <<= 1;
                        if (bVar.c(i38, i34)) {
                            i32 |= 1;
                        }
                        if (i31 == 8) {
                            bArr[i30] = (byte) i32;
                            i30++;
                            i31 = 0;
                            i32 = 0;
                        }
                    }
                    i36++;
                }
                i33++;
                i26 = i35;
                i24 = 2;
            }
            z2 = !z2;
            i29 -= 2;
            i25 = 6;
            i24 = 2;
        }
        int i39 = i26;
        if (i30 != i19) {
            throw id.e.a();
        }
        if (i19 != hVarK.f21731d) {
            throw new IllegalArgumentException();
        }
        a8.g gVar = hVarK.f21730c[t.f.d(i11)];
        q3[] q3VarArr = (q3[]) gVar.f296c;
        int i40 = gVar.f295b;
        int i41 = 0;
        for (q3 q3Var : q3VarArr) {
            i41 += q3Var.f11887b;
        }
        a[] aVarArr = new a[i41];
        int i42 = 0;
        for (q3 q3Var2 : q3VarArr) {
            int i43 = 0;
            while (i43 < q3Var2.f11887b) {
                int i44 = q3Var2.f11888c;
                aVarArr[i42] = new a(i44, new byte[i40 + i44]);
                i43++;
                i42++;
            }
        }
        int length2 = aVarArr[0].f21712a.length;
        int i45 = i41 - 1;
        while (i45 >= 0 && aVarArr[i45].f21712a.length != length2) {
            i45--;
        }
        int i46 = i45 + 1;
        int i47 = length2 - i40;
        int i48 = 0;
        int i49 = 0;
        while (i48 < i47) {
            int i50 = i49;
            int i51 = 0;
            while (i51 < i42) {
                aVarArr[i51].f21712a[i48] = bArr[i50];
                i51++;
                i50++;
            }
            i48++;
            i49 = i50;
        }
        int i52 = i46;
        while (i52 < i42) {
            aVarArr[i52].f21712a[i47] = bArr[i49];
            i52++;
            i49++;
        }
        int length3 = aVarArr[0].f21712a.length;
        while (i47 < length3) {
            int i53 = i49;
            int i54 = 0;
            while (i54 < i42) {
                aVarArr[i54].f21712a[i54 < i46 ? i47 : i47 + 1] = bArr[i53];
                i54++;
                i53++;
            }
            i47++;
            i49 = i53;
        }
        int i55 = 0;
        for (int i56 = 0; i56 < i41; i56++) {
            i55 += aVarArr[i56].f21713b;
        }
        byte[] bArr2 = new byte[i55];
        int i57 = 0;
        for (int i58 = 0; i58 < i41; i58++) {
            a aVar = aVarArr[i58];
            byte[] bArr3 = aVar.f21712a;
            int i59 = aVar.f21713b;
            int length4 = bArr3.length;
            int[] iArr2 = new int[length4];
            for (int i60 = 0; i60 < length4; i60++) {
                iArr2[i60] = bArr3[i60] & 255;
            }
            try {
                this.f21715a.o(iArr2, bArr3.length - i59);
                for (int i61 = 0; i61 < i59; i61++) {
                    bArr3[i61] = (byte) iArr2[i61];
                }
                int i62 = 0;
                while (i62 < i59) {
                    bArr2[i57] = bArr3[i62];
                    i62++;
                    i57++;
                }
            } catch (qd.c unused) {
                throw id.c.a();
            }
        }
        char[] cArr = b.f21714a;
        od.c cVar = new od.c(bArr2);
        StringBuilder sb2 = new StringBuilder(50);
        ArrayList arrayList2 = new ArrayList(i39);
        int iB3 = -1;
        int iB4 = -1;
        boolean z8 = false;
        od.d dVar = null;
        while (true) {
            try {
                int iA = cVar.a();
                f fVar2 = f.TERMINATOR;
                if (iA < 4 || (iB = cVar.b(4)) == 0) {
                    fVar = fVar2;
                } else if (iB == 1) {
                    fVar = f.NUMERIC;
                } else if (iB == 2) {
                    fVar = f.ALPHANUMERIC;
                } else if (iB == 3) {
                    fVar = f.STRUCTURED_APPEND;
                } else if (iB == 4) {
                    fVar = f.BYTE;
                } else if (iB == 5) {
                    fVar = f.FNC1_FIRST_POSITION;
                } else if (iB == 7) {
                    fVar = f.ECI;
                } else if (iB == 8) {
                    fVar = f.KANJI;
                } else if (iB == 9) {
                    fVar = f.FNC1_SECOND_POSITION;
                } else {
                    if (iB != 13) {
                        throw new IllegalArgumentException();
                    }
                    fVar = f.HANZI;
                }
                int iOrdinal = fVar.ordinal();
                if (iOrdinal != 0) {
                    th2 = null;
                    if (iOrdinal != 3) {
                        if (iOrdinal == 5) {
                            arrayList = arrayList2;
                            int iB5 = cVar.b(8);
                            if ((iB5 & 128) == 0) {
                                i10 = iB5 & 127;
                            } else {
                                if ((iB5 & 192) == 128) {
                                    iB2 = cVar.b(8);
                                    i4 = (iB5 & 63) << 8;
                                } else {
                                    if ((iB5 & 224) != 192) {
                                        throw id.e.a();
                                    }
                                    iB2 = cVar.b(16);
                                    i4 = (iB5 & 31) << 16;
                                }
                                i10 = i4 | iB2;
                            }
                            HashMap map2 = od.d.f28613c;
                            if (i10 < 0 || i10 >= 900) {
                                throw id.e.a();
                            }
                            dVar = (od.d) od.d.f28613c.get(Integer.valueOf(i10));
                            if (dVar == null) {
                                throw id.e.a();
                            }
                        } else if (iOrdinal == 7 || iOrdinal == 8) {
                            arrayList = arrayList2;
                            z8 = true;
                        } else if (iOrdinal != 9) {
                            int iB6 = cVar.b(fVar.a(hVarK));
                            int iOrdinal2 = fVar.ordinal();
                            if (iOrdinal2 == 1) {
                                arrayList = arrayList2;
                                b.e(cVar, sb2, iB6);
                            } else if (iOrdinal2 == 2) {
                                arrayList = arrayList2;
                                b.a(cVar, sb2, iB6, z8);
                            } else if (iOrdinal2 == 4) {
                                arrayList = arrayList2;
                                b.b(cVar, sb2, iB6, dVar, arrayList, map);
                            } else {
                                if (iOrdinal2 != 6) {
                                    throw id.e.a();
                                }
                                b.d(cVar, sb2, iB6);
                                arrayList = arrayList2;
                            }
                        } else {
                            arrayList = arrayList2;
                            int iB7 = cVar.b(4);
                            int iB8 = cVar.b(fVar.a(hVarK));
                            if (iB7 == 1) {
                                b.c(cVar, sb2, iB8);
                            }
                        }
                        c10 = '\b';
                    } else {
                        arrayList = arrayList2;
                        if (cVar.a() < 16) {
                            throw id.e.a();
                        }
                        c10 = '\b';
                        iB3 = cVar.b(8);
                        iB4 = cVar.b(8);
                    }
                } else {
                    arrayList = arrayList2;
                    c10 = '\b';
                    th2 = null;
                }
                if (fVar == fVar2) {
                    int i63 = iB4;
                    String string = sb2.toString();
                    ?? r10 = arrayList.isEmpty() ? th2 : arrayList;
                    if (i11 == 1) {
                        str = "L";
                    } else if (i11 == 2) {
                        str = "M";
                    } else if (i11 == 3) {
                        str = "Q";
                    } else {
                        if (i11 != 4) {
                            throw th2;
                        }
                        str = "H";
                    }
                    return new bb.a(bArr2, string, r10, str, iB3, i63);
                }
                arrayList2 = arrayList;
            } catch (IllegalArgumentException unused2) {
                throw id.e.a();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:493:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:? A[LOOP:15: B:204:0x0359->B:501:?, LOOP_END, SYNTHETIC] */
    public bb.a b(od.b bVar) throws id.c, id.e {
        byte[] bArr;
        int i4;
        int iB;
        int i10;
        int iB2;
        int iB3;
        ze.f fVar = new ze.f(bVar);
        sd.b bVar2 = (sd.b) fVar.f37298d;
        od.b bVar3 = (od.b) fVar.f37297c;
        int i11 = bVar2.f32110g;
        byte[] bArr2 = new byte[i11];
        od.b bVar4 = (od.b) fVar.f37296b;
        int i12 = bVar4.f28607b;
        int i13 = bVar4.f28606a;
        int i14 = 0;
        int i15 = 0;
        boolean z2 = false;
        int i16 = 0;
        boolean z8 = false;
        boolean z10 = false;
        boolean z11 = false;
        int i17 = 4;
        while (true) {
            if (i17 == i12 && i15 == 0 && !z2) {
                int i18 = i16 + 1;
                int i19 = i12 - 1;
                int i20 = (fVar.s(i19, i14, i12, i13) ? 1 : 0) << 1;
                if (fVar.s(i19, 1, i12, i13)) {
                    i20 |= 1;
                }
                int i21 = i20 << 1;
                if (fVar.s(i19, 2, i12, i13)) {
                    i21 |= 1;
                }
                int i22 = i21 << 1;
                bArr = bArr2;
                if (fVar.s(0, i13 - 2, i12, i13)) {
                    i22 |= 1;
                }
                int i23 = i22 << 1;
                int i24 = i13 - 1;
                if (fVar.s(0, i24, i12, i13)) {
                    i23 |= 1;
                }
                int i25 = i23 << 1;
                if (fVar.s(1, i24, i12, i13)) {
                    i25 |= 1;
                }
                int i26 = i25 << 1;
                if (fVar.s(2, i24, i12, i13)) {
                    i26 |= 1;
                }
                int i27 = i26 << 1;
                if (fVar.s(3, i24, i12, i13)) {
                    i27 |= 1;
                }
                bArr[i16] = (byte) i27;
                i17 -= 2;
                i15 += 2;
                i16 = i18;
                z2 = true;
            } else {
                bArr = bArr2;
                int i28 = i12 - 2;
                if (i17 == i28 && i15 == 0 && (i13 & 3) != 0 && !z8) {
                    int i29 = i16 + 1;
                    int i30 = (fVar.s(i12 + (-3), 0, i12, i13) ? 1 : 0) << 1;
                    if (fVar.s(i28, 0, i12, i13)) {
                        i30 |= 1;
                    }
                    int i31 = i30 << 1;
                    if (fVar.s(i12 - 1, 0, i12, i13)) {
                        i31 |= 1;
                    }
                    int i32 = i31 << 1;
                    if (fVar.s(0, i13 - 4, i12, i13)) {
                        i32 |= 1;
                    }
                    int i33 = i32 << 1;
                    if (fVar.s(0, i13 - 3, i12, i13)) {
                        i33 |= 1;
                    }
                    int i34 = i33 << 1;
                    if (fVar.s(0, i13 - 2, i12, i13)) {
                        i34 |= 1;
                    }
                    int i35 = i34 << 1;
                    int i36 = i13 - 1;
                    if (fVar.s(0, i36, i12, i13)) {
                        i35 |= 1;
                    }
                    int i37 = i35 << 1;
                    if (fVar.s(1, i36, i12, i13)) {
                        i37 |= 1;
                    }
                    bArr[i16] = (byte) i37;
                    i17 -= 2;
                    i15 += 2;
                    i16 = i29;
                    z8 = true;
                } else if (i17 == i12 + 4 && i15 == 2 && (i13 & 7) == 0 && !z10) {
                    int i38 = i16 + 1;
                    int i39 = i12 - 1;
                    int i40 = (fVar.s(i39, 0, i12, i13) ? 1 : 0) << 1;
                    int i41 = i13 - 1;
                    if (fVar.s(i39, i41, i12, i13)) {
                        i40 |= 1;
                    }
                    int i42 = i40 << 1;
                    int i43 = i13 - 3;
                    if (fVar.s(0, i43, i12, i13)) {
                        i42 |= 1;
                    }
                    int i44 = i42 << 1;
                    int i45 = i13 - 2;
                    if (fVar.s(0, i45, i12, i13)) {
                        i44 |= 1;
                    }
                    int i46 = i44 << 1;
                    if (fVar.s(0, i41, i12, i13)) {
                        i46 |= 1;
                    }
                    int i47 = i46 << 1;
                    int i48 = (fVar.s(1, i43, i12, i13) ? i47 | 1 : i47) << 1;
                    if (fVar.s(1, i45, i12, i13)) {
                        i48 |= 1;
                    }
                    int i49 = i48 << 1;
                    if (fVar.s(1, i41, i12, i13)) {
                        i49 |= 1;
                    }
                    bArr[i16] = (byte) i49;
                    i17 -= 2;
                    i15 += 2;
                    i16 = i38;
                    z10 = true;
                } else if (i17 == i28 && i15 == 0 && (i13 & 7) == 4 && !z11) {
                    int i50 = i16 + 1;
                    int i51 = (fVar.s(i12 + (-3), 0, i12, i13) ? 1 : 0) << 1;
                    if (fVar.s(i28, 0, i12, i13)) {
                        i51 |= 1;
                    }
                    int i52 = i51 << 1;
                    if (fVar.s(i12 - 1, 0, i12, i13)) {
                        i52 |= 1;
                    }
                    int i53 = i52 << 1;
                    if (fVar.s(0, i13 - 2, i12, i13)) {
                        i53 |= 1;
                    }
                    int i54 = i53 << 1;
                    int i55 = i13 - 1;
                    if (fVar.s(0, i55, i12, i13)) {
                        i54 |= 1;
                    }
                    int i56 = i54 << 1;
                    if (fVar.s(1, i55, i12, i13)) {
                        i56 |= 1;
                    }
                    int i57 = i56 << 1;
                    if (fVar.s(2, i55, i12, i13)) {
                        i57 |= 1;
                    }
                    int i58 = i57 << 1;
                    if (fVar.s(3, i55, i12, i13)) {
                        i58 |= 1;
                    }
                    bArr[i16] = (byte) i58;
                    i17 -= 2;
                    i15 += 2;
                    i16 = i50;
                    z11 = true;
                } else {
                    while (true) {
                        if (i17 < i12 && i15 >= 0 && !bVar3.c(i15, i17)) {
                            bArr[i16] = (byte) fVar.t(i17, i15, i12, i13);
                            i16++;
                        }
                        int i59 = i17 - 2;
                        int i60 = i15 + 2;
                        if (i59 < 0 || i60 >= i13) {
                            break;
                        }
                        i17 = i59;
                        i15 = i60;
                    }
                    int i61 = i17 - 1;
                    int i62 = i15 + 5;
                    while (true) {
                        if (i61 >= 0 && i62 < i13 && !bVar3.c(i62, i61)) {
                            bArr[i16] = (byte) fVar.t(i61, i62, i12, i13);
                            i16++;
                        }
                        int i63 = i61 + 2;
                        int i64 = i62 - 2;
                        if (i63 >= i12 || i64 < 0) {
                            break;
                        }
                        i61 = i63;
                        i62 = i64;
                    }
                    i17 = i61 + 5;
                    i15 = i62 - 1;
                }
            }
            if (i17 >= i12 && i15 >= i13) {
                break;
            }
            i14 = 0;
            bArr2 = bArr;
        }
        if (i16 != bVar2.f32110g) {
            throw id.e.a();
        }
        a8.g gVar = bVar2.f32109f;
        q3[] q3VarArr = (q3[]) gVar.f296c;
        int i65 = gVar.f295b;
        int i66 = 0;
        for (q3 q3Var : q3VarArr) {
            i66 += q3Var.f11887b;
        }
        a[] aVarArr = new a[i66];
        int i67 = 0;
        for (q3 q3Var2 : q3VarArr) {
            int i68 = 0;
            while (i68 < q3Var2.f11887b) {
                int i69 = q3Var2.f11888c;
                aVarArr[i67] = new a(i69, new byte[i65 + i69]);
                i68++;
                i67++;
            }
        }
        int length = aVarArr[0].f21712a.length - i65;
        int i70 = length - 1;
        int i71 = 0;
        for (int i72 = 0; i72 < i70; i72++) {
            int i73 = 0;
            while (i73 < i67) {
                aVarArr[i73].f21712a[i72] = bArr[i71];
                i73++;
                i71++;
            }
        }
        boolean z12 = bVar2.f32104a == 24;
        int i74 = 8;
        int i75 = z12 ? 8 : i67;
        int i76 = 0;
        while (i76 < i75) {
            aVarArr[i76].f21712a[i70] = bArr[i71];
            i76++;
            i71++;
        }
        int length2 = aVarArr[0].f21712a.length;
        while (true) {
            i4 = 7;
            if (length >= length2) {
                break;
            }
            int i77 = 0;
            while (i77 < i67) {
                int i78 = z12 ? (i77 + 8) % i67 : i77;
                aVarArr[i78].f21712a[(!z12 || i78 <= 7) ? length : length - 1] = bArr[i71];
                i77++;
                i71++;
            }
            length++;
        }
        if (i71 != i11) {
            throw new IllegalArgumentException();
        }
        int i79 = 0;
        for (int i80 = 0; i80 < i66; i80++) {
            i79 += aVarArr[i80].f21713b;
        }
        byte[] bArr3 = new byte[i79];
        for (int i81 = 0; i81 < i66; i81++) {
            a aVar = aVarArr[i81];
            byte[] bArr4 = aVar.f21712a;
            int i82 = aVar.f21713b;
            int length3 = bArr4.length;
            int[] iArr = new int[length3];
            for (int i83 = 0; i83 < length3; i83++) {
                iArr[i83] = bArr4[i83] & 255;
            }
            try {
                this.f21715a.o(iArr, bArr4.length - i82);
                for (int i84 = 0; i84 < i82; i84++) {
                    bArr4[i84] = (byte) iArr[i84];
                }
                for (int i85 = 0; i85 < i82; i85++) {
                    bArr3[(i85 * i66) + i81] = bArr4[i85];
                }
            } catch (qd.c unused) {
                throw id.c.a();
            }
        }
        od.c cVar = new od.c(bArr3);
        StringBuilder sb2 = new StringBuilder(100);
        StringBuilder sb3 = new StringBuilder(0);
        ArrayList arrayList = new ArrayList(1);
        int i86 = 2;
        while (true) {
            int i87 = 6;
            if (i86 == 2) {
                boolean z13 = false;
                while (true) {
                    int iB4 = cVar.b(i74);
                    if (iB4 == 0) {
                        throw id.e.a();
                    }
                    if (iB4 <= 128) {
                        if (z13) {
                            iB4 += 128;
                        }
                        sb2.append((char) (iB4 - 1));
                        i87 = 2;
                    } else if (iB4 == 129) {
                        i87 = 1;
                    } else {
                        if (iB4 > 229) {
                            switch (iB4) {
                                case 230:
                                    i87 = 3;
                                    break;
                                case 231:
                                    i87 = i4;
                                    break;
                                case 232:
                                    sb2.append((char) 29);
                                    if (cVar.a() <= 0) {
                                        i87 = 2;
                                    }
                                    break;
                                case 233:
                                case 234:
                                case 241:
                                    break;
                                case 235:
                                    z13 = true;
                                    if (cVar.a() <= 0) {
                                        i87 = 2;
                                    }
                                    break;
                                case 236:
                                    sb2.append("[)>\u001e05\u001d");
                                    sb3.insert(0, "\u001e\u0004");
                                    if (cVar.a() <= 0) {
                                        i87 = 2;
                                    }
                                    break;
                                case 237:
                                    sb2.append("[)>\u001e06\u001d");
                                    sb3.insert(0, "\u001e\u0004");
                                    if (cVar.a() <= 0) {
                                        i87 = 2;
                                    }
                                    break;
                                case 238:
                                    i87 = 5;
                                    break;
                                case 239:
                                    i87 = 4;
                                    break;
                                case 240:
                                    break;
                                default:
                                    if (iB4 != 254 || cVar.a() != 0) {
                                        throw id.e.a();
                                    }
                                    break;
                            }
                        } else {
                            int i88 = iB4 - 130;
                            if (i88 < 10) {
                                sb2.append('0');
                            }
                            sb2.append(i88);
                        }
                        if (cVar.a() <= 0) {
                            i87 = 2;
                        }
                    }
                }
                i86 = i87;
            } else {
                int iD = t.f.d(i86);
                if (iD == 2) {
                    int i89 = 3;
                    int[] iArr2 = new int[3];
                    boolean z14 = false;
                    int i90 = 0;
                    while (true) {
                        if (cVar.a() != 8 && (iB = cVar.b(8)) != 254) {
                            sd.a.a(iB, cVar.b(8), iArr2);
                            int i91 = i90;
                            boolean z15 = z14;
                            int i92 = 0;
                            while (i92 < i89) {
                                int i93 = iArr2[i92];
                                if (i91 != 0) {
                                    if (i91 != 1) {
                                        if (i91 != 2) {
                                            if (i91 != i89) {
                                                throw id.e.a();
                                            }
                                            if (z15) {
                                                sb2.append((char) (i93 + 224));
                                                z15 = false;
                                            } else {
                                                sb2.append((char) (i93 + 96));
                                            }
                                        } else if (i93 < 27) {
                                            char c10 = sd.a.f32099b[i93];
                                            if (z15) {
                                                sb2.append((char) (c10 + 128));
                                                z15 = false;
                                            } else {
                                                sb2.append(c10);
                                            }
                                        } else if (i93 == 27) {
                                            sb2.append((char) 29);
                                        } else {
                                            if (i93 != 30) {
                                                throw id.e.a();
                                            }
                                            z15 = true;
                                        }
                                    } else if (z15) {
                                        sb2.append((char) (i93 + 128));
                                        z15 = false;
                                    } else {
                                        sb2.append((char) i93);
                                    }
                                    i91 = 0;
                                } else if (i93 < i89) {
                                    i91 = i93 + 1;
                                } else {
                                    if (i93 >= 40) {
                                        throw id.e.a();
                                    }
                                    char c11 = sd.a.f32098a[i93];
                                    if (z15) {
                                        sb2.append((char) (c11 + 128));
                                        z15 = false;
                                    } else {
                                        sb2.append(c11);
                                    }
                                }
                                i92++;
                                i89 = 3;
                            }
                            i10 = 2;
                            if (cVar.a() > 0) {
                                z14 = z15;
                                i90 = i91;
                                i89 = 3;
                            }
                        }
                    }
                    i86 = i10;
                } else if (iD == 3) {
                    int i94 = 3;
                    int[] iArr3 = new int[3];
                    boolean z16 = false;
                    int i95 = 0;
                    for (int i96 = 254; cVar.a() != i74 && (iB2 = cVar.b(i74)) != i96; i96 = 254) {
                        sd.a.a(iB2, cVar.b(i74), iArr3);
                        int i97 = i95;
                        int i98 = 0;
                        while (i98 < i94) {
                            int i99 = iArr3[i98];
                            if (i97 != 0) {
                                if (i97 != 1) {
                                    if (i97 != 2) {
                                        if (i97 != i94) {
                                            throw id.e.a();
                                        }
                                        if (i99 >= 32) {
                                            throw id.e.a();
                                        }
                                        char c12 = sd.a.f32102e[i99];
                                        if (z16) {
                                            sb2.append((char) (c12 + 128));
                                            z16 = false;
                                        } else {
                                            sb2.append(c12);
                                        }
                                    } else if (i99 < 27) {
                                        char c13 = sd.a.f32101d[i99];
                                        if (z16) {
                                            sb2.append((char) (c13 + 128));
                                            z16 = false;
                                        } else {
                                            sb2.append(c13);
                                        }
                                    } else if (i99 == 27) {
                                        sb2.append((char) 29);
                                    } else {
                                        if (i99 != 30) {
                                            throw id.e.a();
                                        }
                                        z16 = true;
                                    }
                                } else if (z16) {
                                    sb2.append((char) (i99 + 128));
                                    z16 = false;
                                } else {
                                    sb2.append((char) i99);
                                }
                                i97 = 0;
                            } else if (i99 < i94) {
                                i97 = i99 + 1;
                            } else {
                                if (i99 >= 40) {
                                    throw id.e.a();
                                }
                                char c14 = sd.a.f32100c[i99];
                                if (z16) {
                                    sb2.append((char) (c14 + 128));
                                    z16 = false;
                                } else {
                                    sb2.append(c14);
                                }
                            }
                            i98++;
                            i94 = 3;
                        }
                        if (cVar.a() > 0) {
                            i95 = i97;
                            i74 = 8;
                            i94 = 3;
                        }
                    }
                } else if (iD == 4) {
                    int i100 = 3;
                    int[] iArr4 = new int[3];
                    while (cVar.a() != i74 && (iB3 = cVar.b(i74)) != 254) {
                        sd.a.a(iB3, cVar.b(i74), iArr4);
                        int i101 = 0;
                        while (i101 < i100) {
                            int i102 = iArr4[i101];
                            if (i102 == 0) {
                                sb2.append('\r');
                            } else if (i102 == 1) {
                                sb2.append('*');
                            } else if (i102 == 2) {
                                sb2.append('>');
                            } else if (i102 == i100) {
                                sb2.append(' ');
                            } else if (i102 < 14) {
                                sb2.append((char) (i102 + 44));
                            } else {
                                if (i102 >= 40) {
                                    throw id.e.a();
                                }
                                sb2.append((char) (i102 + 51));
                            }
                            i101++;
                            i100 = 3;
                        }
                        if (cVar.a() > 0) {
                            i100 = 3;
                        }
                    }
                } else if (iD == 5) {
                    while (cVar.a() > 16) {
                        int i103 = 0;
                        while (true) {
                            if (i103 < 4) {
                                int iB5 = cVar.b(6);
                                if (iB5 == 31) {
                                    int i104 = 8 - cVar.f28612c;
                                    if (i104 != i74) {
                                        cVar.b(i104);
                                    }
                                } else {
                                    if ((iB5 & 32) == 0) {
                                        iB5 |= 64;
                                    }
                                    sb2.append((char) iB5);
                                    i103++;
                                }
                            } else if (cVar.a() <= 0) {
                            }
                        }
                    }
                } else {
                    if (iD != 6) {
                        throw id.e.a();
                    }
                    int i105 = cVar.f28610a;
                    int i106 = i105 + 2;
                    int iB6 = sd.a.b(cVar.b(i74), i105 + 1);
                    if (iB6 == 0) {
                        iB6 = cVar.a() / 8;
                    } else if (iB6 >= 250) {
                        iB6 = ((iB6 - 249) * 250) + sd.a.b(cVar.b(i74), i106);
                        i106 = i105 + 3;
                    }
                    if (iB6 < 0) {
                        throw id.e.a();
                    }
                    byte[] bArr5 = new byte[iB6];
                    int i107 = 0;
                    while (i107 < iB6) {
                        if (cVar.a() < i74) {
                            throw id.e.a();
                        }
                        bArr5[i107] = (byte) sd.a.b(cVar.b(i74), i106);
                        i107++;
                        i106++;
                    }
                    arrayList.add(bArr5);
                    try {
                        sb2.append(new String(bArr5, "ISO8859_1"));
                    } catch (UnsupportedEncodingException e10) {
                        throw new IllegalStateException("Platform does not support required encoding: ".concat(String.valueOf(e10)));
                    }
                }
                i10 = 2;
                i86 = i10;
            }
            if (i86 == 1 || cVar.a() <= 0) {
                if (sb3.length() > 0) {
                    sb2.append((CharSequence) sb3);
                }
                String string = sb2.toString();
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return new bb.a(bArr3, string, arrayList, null);
            }
            i74 = 8;
            i4 = 7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002a A[Catch: c | e -> 0x0052, TryCatch #2 {c | e -> 0x0052, blocks: (B:9:0x0011, B:10:0x0026, B:12:0x002a, B:13:0x002d, B:15:0x0031, B:17:0x003b, B:18:0x0041, B:20:0x0046), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0031 A[Catch: c | e -> 0x0052, TryCatch #2 {c | e -> 0x0052, blocks: (B:9:0x0011, B:10:0x0026, B:12:0x002a, B:13:0x002d, B:15:0x0031, B:17:0x003b, B:18:0x0041, B:20:0x0046), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x003b A[Catch: c | e -> 0x0052, TryCatch #2 {c | e -> 0x0052, blocks: (B:9:0x0011, B:10:0x0026, B:12:0x002a, B:13:0x002d, B:15:0x0031, B:17:0x003b, B:18:0x0041, B:20:0x0046), top: B:25:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0041 A[SYNTHETIC] */
    public bb.a c(od.b bVar, Map map) throws id.c, id.e {
        id.c cVar;
        od.b bVar2;
        int i4;
        int i10;
        z zVar = new z(bVar);
        try {
            return a(zVar, map);
        } catch (id.c e10) {
            cVar = e10;
            e = null;
            try {
                zVar.l();
                zVar.f6058c = null;
                zVar.f6059d = null;
                zVar.f6056a = true;
                zVar.k();
                zVar.j();
                bVar2 = (od.b) zVar.f6057b;
                i4 = 0;
                while (i4 < bVar2.f28606a) {
                    int i11 = i4 + 1;
                    for (i10 = i11; i10 < bVar2.f28607b; i10++) {
                        if (bVar2.c(i4, i10) != bVar2.c(i10, i4)) {
                            bVar2.b(i10, i4);
                            bVar2.b(i4, i10);
                        }
                    }
                    i4 = i11;
                }
                bb.a aVarA = a(zVar, map);
                aVarA.C = new g();
                return aVarA;
            } catch (id.c | id.e unused) {
                if (e != null) {
                    throw e;
                }
                throw cVar;
            }
        } catch (id.e e11) {
            e = e11;
            cVar = null;
            zVar.l();
            zVar.f6058c = null;
            zVar.f6059d = null;
            zVar.f6056a = true;
            zVar.k();
            zVar.j();
            bVar2 = (od.b) zVar.f6057b;
            i4 = 0;
            while (i4 < bVar2.f28606a) {
                int i12 = i4 + 1;
                while (i10 < bVar2.f28607b) {
                    if (bVar2.c(i4, i10) != bVar2.c(i10, i4)) {
                        bVar2.b(i10, i4);
                        bVar2.b(i4, i10);
                    }
                }
                i4 = i12;
            }
            bb.a aVarA2 = a(zVar, map);
            aVarA2.C = new g();
            return aVarA2;
        }
    }
}
