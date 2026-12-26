package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ko1;
import com.google.android.gms.internal.ads.uo1;
import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c2 implements k2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f17079k = new int[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Unsafe f17080l = v2.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f17081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f17082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0 f17085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f17087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f17088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f17089i;
    public final c1 j;

    public c2(int[] iArr, Object[] objArr, int i4, int i10, l0 l0Var, int[] iArr2, int i11, int i12, c1 c1Var, c1 c1Var2) {
        this.f17081a = iArr;
        this.f17082b = objArr;
        this.f17083c = i4;
        this.f17084d = i10;
        this.f17086f = l0Var instanceof f1;
        this.f17087g = iArr2;
        this.f17088h = i11;
        this.f17089i = i12;
        this.j = c1Var;
        this.f17085e = l0Var;
    }

    public static int j(int i4) {
        return (i4 >>> 20) & 255;
    }

    public static boolean k(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof f1) {
            return ((f1) obj).g();
        }
        return true;
    }

    public static void l(Object obj) {
        if (!k(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static int m(long j, Object obj) {
        return ((Integer) v2.i(j, obj)).intValue();
    }

    public static long n(long j, Object obj) {
        return ((Long) v2.i(j, obj)).longValue();
    }

    public static final int v(byte[] bArr, int i4, int i10, y2 y2Var, Class cls, ko1 ko1Var) throws r1 {
        y2 y2Var2 = y2.f17812c;
        switch (y2Var.ordinal()) {
            case 0:
                int i11 = i4 + 8;
                ko1Var.f9897c = Double.valueOf(Double.longBitsToDouble(fb.m(i4, bArr)));
                return i11;
            case 1:
                int i12 = i4 + 4;
                ko1Var.f9897c = Float.valueOf(Float.intBitsToFloat(fb.k(i4, bArr)));
                return i12;
            case 2:
            case 3:
                int i13 = fb.i(bArr, i4, ko1Var);
                ko1Var.f9897c = Long.valueOf(ko1Var.f9896b);
                return i13;
            case 4:
            case 12:
            case 13:
                int iB = fb.b(bArr, i4, ko1Var);
                ko1Var.f9897c = Integer.valueOf(ko1Var.f9895a);
                return iB;
            case 5:
            case 15:
                int i14 = i4 + 8;
                ko1Var.f9897c = Long.valueOf(fb.m(i4, bArr));
                return i14;
            case 6:
            case 14:
                int i15 = i4 + 4;
                ko1Var.f9897c = Integer.valueOf(fb.k(i4, bArr));
                return i15;
            case 7:
                int i16 = fb.i(bArr, i4, ko1Var);
                ko1Var.f9897c = Boolean.valueOf(ko1Var.f9896b != 0);
                return i16;
            case 8:
                return fb.o(bArr, i4, ko1Var);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                k2 k2VarA = h2.f17271c.a(cls);
                f1 f1VarZza = k2VarA.zza();
                int iQ = fb.q(f1VarZza, k2VarA, bArr, i4, i10, ko1Var);
                k2VarA.a(f1VarZza);
                ko1Var.f9897c = f1VarZza;
                return iQ;
            case 11:
                return fb.p(bArr, i4, ko1Var);
            case 16:
                int iB2 = fb.b(bArr, i4, ko1Var);
                ko1Var.f9897c = Integer.valueOf(uo1.q(ko1Var.f9895a));
                return iB2;
            case 17:
                int i17 = fb.i(bArr, i4, ko1Var);
                ko1Var.f9897c = Long.valueOf(uo1.r(ko1Var.f9896b));
                return i17;
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x035d  */
    /* JADX WARN: Code duplicated, block: B:188:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:189:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:196:0x03da  */
    public static c2 x(j2 j2Var, c1 c1Var, c1 c1Var2) {
        int i4;
        int iCharAt;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        Object[] objArr;
        int i24;
        int i25;
        int i26;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i27;
        int i28;
        int i29;
        Field fieldY;
        int i30;
        int i31;
        char cCharAt8;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        Field fieldY2;
        Field fieldY3;
        int i39;
        char cCharAt9;
        int i40;
        int i41;
        char cCharAt10;
        int i42;
        int i43;
        char cCharAt11;
        int i44;
        char cCharAt12;
        if (!(j2Var instanceof j2)) {
            j2Var.getClass();
            throw new ClassCastException();
        }
        String str = j2Var.f17354b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i45 = 1;
            while (true) {
                i4 = i45 + 1;
                if (str.charAt(i45) < 55296) {
                    break;
                }
                i45 = i4;
            }
        } else {
            i4 = 1;
        }
        int i46 = i4 + 1;
        int iCharAt2 = str.charAt(i4);
        if (iCharAt2 >= 55296) {
            int i47 = iCharAt2 & 8191;
            int i48 = 13;
            while (true) {
                i44 = i46 + 1;
                cCharAt12 = str.charAt(i46);
                if (cCharAt12 < 55296) {
                    break;
                }
                i47 |= (cCharAt12 & 8191) << i48;
                i48 += 13;
                i46 = i44;
            }
            iCharAt2 = i47 | (cCharAt12 << i48);
            i46 = i44;
        }
        if (iCharAt2 == 0) {
            i11 = 0;
            i14 = 0;
            iCharAt = 0;
            i10 = 0;
            i13 = 0;
            i15 = 0;
            iArr = f17079k;
            i12 = 0;
        } else {
            int i49 = i46 + 1;
            int iCharAt3 = str.charAt(i46);
            if (iCharAt3 >= 55296) {
                int i50 = iCharAt3 & 8191;
                int i51 = 13;
                while (true) {
                    i23 = i49 + 1;
                    cCharAt7 = str.charAt(i49);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i23;
                }
                iCharAt3 = i50 | (cCharAt7 << i51);
                i49 = i23;
            }
            int i52 = i49 + 1;
            int iCharAt4 = str.charAt(i49);
            if (iCharAt4 >= 55296) {
                int i53 = iCharAt4 & 8191;
                int i54 = 13;
                while (true) {
                    i22 = i52 + 1;
                    cCharAt6 = str.charAt(i52);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i22;
                }
                iCharAt4 = i53 | (cCharAt6 << i54);
                i52 = i22;
            }
            int i55 = i52 + 1;
            int iCharAt5 = str.charAt(i52);
            if (iCharAt5 >= 55296) {
                int i56 = iCharAt5 & 8191;
                int i57 = 13;
                while (true) {
                    i21 = i55 + 1;
                    cCharAt5 = str.charAt(i55);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i21;
                }
                iCharAt5 = i56 | (cCharAt5 << i57);
                i55 = i21;
            }
            int i58 = i55 + 1;
            int iCharAt6 = str.charAt(i55);
            if (iCharAt6 >= 55296) {
                int i59 = iCharAt6 & 8191;
                int i60 = 13;
                while (true) {
                    i20 = i58 + 1;
                    cCharAt4 = str.charAt(i58);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt4 & 8191) << i60;
                    i60 += 13;
                    i58 = i20;
                }
                iCharAt6 = i59 | (cCharAt4 << i60);
                i58 = i20;
            }
            int i61 = i58 + 1;
            iCharAt = str.charAt(i58);
            if (iCharAt >= 55296) {
                int i62 = iCharAt & 8191;
                int i63 = 13;
                while (true) {
                    i19 = i61 + 1;
                    cCharAt3 = str.charAt(i61);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt3 & 8191) << i63;
                    i63 += 13;
                    i61 = i19;
                }
                iCharAt = i62 | (cCharAt3 << i63);
                i61 = i19;
            }
            int i64 = i61 + 1;
            int iCharAt7 = str.charAt(i61);
            if (iCharAt7 >= 55296) {
                int i65 = iCharAt7 & 8191;
                int i66 = 13;
                while (true) {
                    i18 = i64 + 1;
                    cCharAt2 = str.charAt(i64);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i65 |= (cCharAt2 & 8191) << i66;
                    i66 += 13;
                    i64 = i18;
                }
                iCharAt7 = i65 | (cCharAt2 << i66);
                i64 = i18;
            }
            int i67 = i64 + 1;
            if (str.charAt(i64) >= 55296) {
                while (true) {
                    i17 = i67 + 1;
                    if (str.charAt(i67) < 55296) {
                        break;
                    }
                    i67 = i17;
                }
                i67 = i17;
            }
            int i68 = i67 + 1;
            int iCharAt8 = str.charAt(i67);
            if (iCharAt8 >= 55296) {
                int i69 = iCharAt8 & 8191;
                int i70 = 13;
                while (true) {
                    i16 = i68 + 1;
                    cCharAt = str.charAt(i68);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i69 |= (cCharAt & 8191) << i70;
                    i70 += 13;
                    i68 = i16;
                }
                iCharAt8 = i69 | (cCharAt << i70);
                i68 = i16;
            }
            int i71 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt8 + iCharAt7 + iCharAt3];
            int i72 = iCharAt7;
            i10 = iCharAt5;
            i11 = i72;
            iArr = iArr2;
            i12 = iCharAt3;
            i46 = i68;
            i13 = iCharAt6;
            i14 = i71;
            i15 = iCharAt8;
        }
        Unsafe unsafe = f17080l;
        Object[] objArr2 = j2Var.f17355c;
        Class<?> cls = j2Var.f17353a.getClass();
        int i73 = i15 + i11;
        int i74 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i74];
        int i75 = i73;
        int i76 = i15;
        int i77 = 0;
        int i78 = 0;
        while (i46 < length) {
            int i79 = i46 + 1;
            int iCharAt9 = str.charAt(i46);
            int i80 = length;
            if (iCharAt9 >= 55296) {
                int i81 = iCharAt9 & 8191;
                int i82 = i79;
                int i83 = 13;
                while (true) {
                    i43 = i82 + 1;
                    cCharAt11 = str.charAt(i82);
                    objArr = objArr2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i81 |= (cCharAt11 & 8191) << i83;
                    i83 += 13;
                    i82 = i43;
                    objArr2 = objArr;
                }
                iCharAt9 = i81 | (cCharAt11 << i83);
                i24 = i43;
            } else {
                objArr = objArr2;
                i24 = i79;
            }
            int i84 = i24 + 1;
            int iCharAt10 = str.charAt(i24);
            if (iCharAt10 >= 55296) {
                int i85 = iCharAt10 & 8191;
                int i86 = i84;
                int i87 = 13;
                while (true) {
                    i41 = i86 + 1;
                    cCharAt10 = str.charAt(i86);
                    i42 = i85;
                    if (cCharAt10 < 55296) {
                        break;
                    }
                    i85 = i42 | ((cCharAt10 & 8191) << i87);
                    i87 += 13;
                    i86 = i41;
                }
                iCharAt10 = i42 | (cCharAt10 << i87);
                i25 = i41;
            } else {
                i25 = i84;
            }
            int i88 = iCharAt9;
            if ((iCharAt10 & 1024) != 0) {
                iArr[i78] = i77;
                i78++;
            }
            int i89 = iCharAt10 & 255;
            Object[] objArr4 = objArr3;
            int i90 = iCharAt10 & 2048;
            if (i89 >= 51) {
                int i91 = i25 + 1;
                int iCharAt11 = str.charAt(i25);
                if (iCharAt11 >= 55296) {
                    int i92 = iCharAt11 & 8191;
                    int i93 = i91;
                    int i94 = 13;
                    while (true) {
                        i39 = i93 + 1;
                        cCharAt9 = str.charAt(i93);
                        i40 = i92;
                        if (cCharAt9 < 55296) {
                            break;
                        }
                        i92 = i40 | ((cCharAt9 & 8191) << i94);
                        i94 += 13;
                        i93 = i39;
                    }
                    iCharAt11 = i40 | (cCharAt9 << i94);
                    i37 = i39;
                } else {
                    i37 = i91;
                }
                int i95 = iCharAt11;
                int i96 = i89 - 51;
                i27 = i37;
                if (i96 == 9 || i96 == 17) {
                    objArr4[com.google.android.gms.internal.ads.hc.p(i77, 3, 1)] = objArr[i14];
                    i38 = i90;
                    i14++;
                } else if (i96 != 12) {
                    i38 = i90;
                } else if (j2Var.a() == 1 || i90 != 0) {
                    objArr4[com.google.android.gms.internal.ads.hc.p(i77, 3, 1)] = objArr[i14];
                    i14++;
                    i38 = i90;
                } else {
                    i38 = 0;
                }
                int i97 = i95 + i95;
                Object obj = objArr[i97];
                int i98 = i38;
                if (obj instanceof Field) {
                    fieldY2 = (Field) obj;
                } else {
                    fieldY2 = y(cls, (String) obj);
                    objArr[i97] = fieldY2;
                    iArr[i75] = i77;
                    i75++;
                }
                i26 = i12;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldY2);
                int i99 = i97 + 1;
                Object obj2 = objArr[i99];
                if (obj2 instanceof Field) {
                    fieldY3 = (Field) obj2;
                } else {
                    fieldY3 = y(cls, (String) obj2);
                    objArr[i99] = fieldY3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldY3);
                i73 = i73;
                i28 = iObjectFieldOffset3;
                i29 = i98;
            } else {
                i26 = i12;
                int i100 = i14 + 1;
                Field fieldY4 = y(cls, (String) objArr[i14]);
                if (i89 == 9 || i89 == 17) {
                    objArr4[com.google.android.gms.internal.ads.hc.p(i77, 3, 1)] = fieldY4.getType();
                } else {
                    if (i89 != 27) {
                        if (i89 == 49) {
                            i14 += 2;
                            i32 = 3;
                            i33 = 1;
                        } else if (i89 == 12 || i89 == 30 || i89 == 44) {
                            i73 = i73;
                            if (j2Var.a() == 1 || i90 != 0) {
                                i14 += 2;
                                objArr4[com.google.android.gms.internal.ads.hc.p(i77, 3, 1)] = objArr[i100];
                            } else {
                                i14 = i100;
                                i90 = 0;
                            }
                        } else if (i89 == 50) {
                            int i101 = i14 + 2;
                            i76++;
                            iArr[i76] = i77;
                            int i102 = i77 / 3;
                            int i103 = i102 + i102;
                            objArr4[i103] = objArr[i100];
                            if (i90 != 0) {
                                i14 += 3;
                                objArr4[i103 + 1] = objArr[i101];
                            } else {
                                i14 = i101;
                                i90 = 0;
                            }
                            i73 = i73;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldY4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 || i89 > 17) {
                            i27 = i25;
                            i28 = iObjectFieldOffset;
                            i29 = i90;
                        } else {
                            int i104 = i25 + 1;
                            int iCharAt12 = str.charAt(i25);
                            if (iCharAt12 >= 55296) {
                                int i105 = iCharAt12 & 8191;
                                int i106 = 13;
                                while (true) {
                                    i31 = i104 + 1;
                                    cCharAt8 = str.charAt(i104);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i105 |= (cCharAt8 & 8191) << i106;
                                    i106 += 13;
                                    i104 = i31;
                                }
                                iCharAt12 = i105 | (cCharAt8 << i106);
                                i104 = i31;
                            }
                            int i107 = (iCharAt12 / 32) + i26 + i26;
                            Object obj3 = objArr[i107];
                            str = str;
                            if (obj3 instanceof Field) {
                                fieldY = (Field) obj3;
                            } else {
                                fieldY = y(cls, (String) obj3);
                                objArr[i107] = fieldY;
                            }
                            i89 = i89;
                            i30 = iCharAt12 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldY);
                            i28 = iObjectFieldOffset;
                            i27 = i104;
                            i29 = i90;
                        }
                        int i108 = i77 + 1;
                        iArr3[i77] = i88;
                        int i109 = i77 + 2;
                        int i110 = i89;
                        if ((iCharAt10 & 512) != 0) {
                            i34 = 536870912;
                        } else {
                            i34 = 0;
                        }
                        if ((iCharAt10 & 256) != 0) {
                            i35 = 268435456;
                        } else {
                            i35 = 0;
                        }
                        if (i29 != 0) {
                            i36 = Integer.MIN_VALUE;
                        } else {
                            i36 = 0;
                        }
                        iArr3[i108] = i34 | i35 | i36 | (i110 << 20) | i28;
                        i77 += 3;
                        iArr3[i109] = (i30 << 20) | iObjectFieldOffset2;
                        length = i80;
                        objArr3 = objArr4;
                        objArr2 = objArr;
                        i73 = i73;
                        str = str;
                        i46 = i27;
                        i12 = i26;
                    } else {
                        i32 = 3;
                        i33 = 1;
                        i14 += 2;
                    }
                    objArr4[com.google.android.gms.internal.ads.hc.p(i77, i32, i33)] = objArr[i100];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldY4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    }
                    i27 = i25;
                    i28 = iObjectFieldOffset;
                    i29 = i90;
                }
                i14 = i100;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldY4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                }
                i27 = i25;
                i28 = iObjectFieldOffset;
                i29 = i90;
            }
            i30 = 0;
            int i1010 = i77 + 1;
            iArr3[i77] = i88;
            int i1011 = i77 + 2;
            int i111 = i89;
            if ((iCharAt10 & 512) != 0) {
                i34 = 536870912;
            } else {
                i34 = 0;
            }
            if ((iCharAt10 & 256) != 0) {
                i35 = 268435456;
            } else {
                i35 = 0;
            }
            if (i29 != 0) {
                i36 = Integer.MIN_VALUE;
            } else {
                i36 = 0;
            }
            iArr3[i1010] = i34 | i35 | i36 | (i111 << 20) | i28;
            i77 += 3;
            iArr3[i1011] = (i30 << 20) | iObjectFieldOffset2;
            length = i80;
            objArr3 = objArr4;
            objArr2 = objArr;
            i73 = i73;
            str = str;
            i46 = i27;
            i12 = i26;
        }
        return new c2(iArr3, objArr3, i10, i13, j2Var.f17353a, iArr, i15, i73, c1Var, c1Var2);
    }

    public static Field y(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(s.f0.h(11, str) + name.length() + 29 + String.valueOf(string).length());
            a4.a.u(sb2, "Field ", str, " for ", name);
            throw new RuntimeException(l.c.n(sb2, " not found. Known fields are ", string), e10);
        }
    }

    public final void A(int i4, Object obj, Object obj2) {
        int[] iArr = this.f17081a;
        int i10 = iArr[i4];
        if (s(i10, obj2, i4)) {
            int i11 = i(i4) & 1048575;
            Unsafe unsafe = f17080l;
            long j = i11;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i12 = iArr[i4];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(s.f0.e(i12, 38) + string.length());
                sb2.append("Source subfield ");
                sb2.append(i12);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            k2 k2VarB = B(i4);
            if (!s(i10, obj, i4)) {
                if (k(object)) {
                    f1 f1VarZza = k2VarB.zza();
                    k2VarB.b(f1VarZza, object);
                    unsafe.putObject(obj, j, f1VarZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                t(i10, obj, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!k(object2)) {
                f1 f1VarZza2 = k2VarB.zza();
                k2VarB.b(f1VarZza2, object2);
                unsafe.putObject(obj, j, f1VarZza2);
                object2 = f1VarZza2;
            }
            k2VarB.b(object2, object);
        }
    }

    public final k2 B(int i4) {
        int i10 = i4 / 3;
        int i11 = i10 + i10;
        Object[] objArr = this.f17082b;
        k2 k2Var = (k2) objArr[i11];
        if (k2Var != null) {
            return k2Var;
        }
        k2 k2VarA = h2.f17271c.a((Class) objArr[i11 + 1]);
        objArr[i11] = k2VarA;
        return k2VarA;
    }

    public final Object C(int i4) {
        int i10 = i4 / 3;
        return this.f17082b[i10 + i10];
    }

    public final i1 D(int i4) {
        int i10 = i4 / 3;
        return (i1) this.f17082b[i10 + i10 + 1];
    }

    public final Object E(int i4, Object obj) {
        k2 k2VarB = B(i4);
        int i10 = i(i4) & 1048575;
        if (!q(i4, obj)) {
            return k2VarB.zza();
        }
        Object object = f17080l.getObject(obj, i10);
        if (k(object)) {
            return object;
        }
        f1 f1VarZza = k2VarB.zza();
        if (object != null) {
            k2VarB.b(f1VarZza, object);
        }
        return f1VarZza;
    }

    public final void F(int i4, Object obj, Object obj2) {
        f17080l.putObject(obj, i(i4) & 1048575, obj2);
        r(i4, obj);
    }

    public final Object G(int i4, Object obj, int i10) {
        k2 k2VarB = B(i10);
        if (!s(i4, obj, i10)) {
            return k2VarB.zza();
        }
        Object object = f17080l.getObject(obj, i(i10) & 1048575);
        if (k(object)) {
            return object;
        }
        f1 f1VarZza = k2VarB.zza();
        if (object != null) {
            k2VarB.b(f1VarZza, object);
        }
        return f1VarZza;
    }

    public final void H(Object obj, int i4, int i10, Object obj2) {
        f17080l.putObject(obj, i(i10) & 1048575, obj2);
        t(i4, obj, i10);
    }

    public final Object I(Object obj, int i4, Object obj2, c1 c1Var, Object obj3) {
        i1 i1VarD;
        int i10 = this.f17081a[i4];
        Object objI = v2.i(i(i4) & 1048575, obj);
        if (objI == null || (i1VarD = D(i4)) == null) {
            return obj2;
        }
        bf.x0 x0Var = ((w1) C(i4)).f17745a;
        Iterator it = ((x1) objI).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!i1VarD.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    c1Var.getClass();
                    obj2 = c1.d(obj3);
                }
                int iB = w1.b(x0Var, entry.getKey(), entry.getValue());
                q0 q0Var = r0.f17593b;
                byte[] bArr = new byte[iB];
                boolean z2 = w0.f17743d;
                u0 u0Var = new u0(bArr, iB);
                try {
                    w1.a(u0Var, x0Var, entry.getKey(), entry.getValue());
                    if (u0Var.L() > 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    if (u0Var.L() < 0) {
                        throw new IllegalStateException("Wrote more data than expected.");
                    }
                    q0 q0Var2 = new q0(bArr);
                    c1Var.getClass();
                    ((q2) obj2).d((i10 << 3) | 2, q0Var2);
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj2;
    }

    public final void J(int i4, androidx.datastore.preferences.protobuf.k kVar, Object obj) {
        uo1 uo1Var = (uo1) kVar.f1326e;
        long j = i4 & 1048575;
        if ((536870912 & i4) != 0) {
            kVar.j0(2);
            v2.j(obj, j, uo1Var.T());
        } else if (!this.f17086f) {
            v2.j(obj, j, kVar.X0());
        } else {
            kVar.j0(2);
            v2.j(obj, j, uo1Var.S());
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.k2
    public final void a(Object obj) {
        if (!k(obj)) {
            return;
        }
        if (obj instanceof f1) {
            f1 f1Var = (f1) obj;
            f1Var.l();
            f1Var.zza = 0;
            f1Var.h();
        }
        int i4 = 0;
        while (true) {
            int[] iArr = this.f17081a;
            if (i4 >= iArr.length) {
                this.j.getClass();
                q2 q2Var = ((f1) obj).zzc;
                if (q2Var.f17574e) {
                    q2Var.f17574e = false;
                    return;
                }
                return;
            }
            int i10 = i(i4);
            int i11 = 1048575 & i10;
            int iJ = j(i10);
            long j = i11;
            if (iJ != 9) {
                if (iJ != 60 && iJ != 68) {
                    switch (iJ) {
                        case 17:
                            if (q(i4, obj)) {
                                B(i4).a(f17080l.getObject(obj, j));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                        case 36:
                        case 37:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                        case 44:
                        case 45:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                            m0 m0Var = (m0) ((p1) v2.i(j, obj));
                            if (m0Var.f17442a) {
                                m0Var.f17442a = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = f17080l;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((x1) object).f17782a = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (s(iArr[i4], obj, i4)) {
                    B(i4).a(f17080l.getObject(obj, j));
                }
            } else if (q(i4, obj)) {
                B(i4).a(f17080l.getObject(obj, j));
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // com.google.android.gms.internal.measurement.k2
    public final void b(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f17081a;
            if (i4 >= iArr.length) {
                l2.b(obj, obj2);
                return;
            }
            int i10 = i(i4);
            int i11 = 1048575 & i10;
            int iJ = j(i10);
            int i12 = iArr[i4];
            long j = i11;
            switch (iJ) {
                case 0:
                    if (!q(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        u2 u2Var = v2.f17706c;
                        obj3 = obj;
                        u2Var.l(obj3, j, u2Var.k(j, obj2));
                        r(i4, obj3);
                    }
                    break;
                case 1:
                    if (q(i4, obj2)) {
                        u2 u2Var2 = v2.f17706c;
                        u2Var2.j(obj, j, u2Var2.h(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (q(i4, obj2)) {
                        v2.h(obj, j, v2.g(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (q(i4, obj2)) {
                        v2.h(obj, j, v2.g(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (q(i4, obj2)) {
                        v2.f(obj, v2.e(obj2, j), j);
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (q(i4, obj2)) {
                        v2.h(obj, j, v2.g(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (q(i4, obj2)) {
                        v2.f(obj, v2.e(obj2, j), j);
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (q(i4, obj2)) {
                        u2 u2Var3 = v2.f17706c;
                        u2Var3.g(obj, j, u2Var3.d(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (q(i4, obj2)) {
                        v2.j(obj, j, v2.i(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    z(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (q(i4, obj2)) {
                        v2.j(obj, j, v2.i(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (q(i4, obj2)) {
                        v2.f(obj, v2.e(obj2, j), j);
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (q(i4, obj2)) {
                        v2.f(obj, v2.e(obj2, j), j);
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (q(i4, obj2)) {
                        v2.f(obj, v2.e(obj2, j), j);
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (q(i4, obj2)) {
                        v2.h(obj, j, v2.g(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (q(i4, obj2)) {
                        v2.f(obj, v2.e(obj2, j), j);
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (q(i4, obj2)) {
                        v2.h(obj, j, v2.g(j, obj2));
                        r(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    z(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                case 36:
                case 37:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                case 39:
                case 40:
                case 41:
                case 42:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                case 44:
                case 45:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    p1 p1VarZzg = (p1) v2.i(j, obj);
                    p1 p1Var = (p1) v2.i(j, obj2);
                    int size = p1VarZzg.size();
                    int size2 = p1Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((m0) p1VarZzg).f17442a) {
                            p1VarZzg = p1VarZzg.zzg(size2 + size);
                        }
                        p1VarZzg.addAll(p1Var);
                    }
                    if (size > 0) {
                        p1Var = p1VarZzg;
                    }
                    v2.j(obj, j, p1Var);
                    obj3 = obj;
                    break;
                case 50:
                    c1 c1Var = l2.f17401a;
                    v2.j(obj, j, c1.c(v2.i(j, obj), v2.i(j, obj2)));
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (s(i12, obj2, i4)) {
                        v2.j(obj, j, v2.i(j, obj2));
                        t(i12, obj, i4);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    A(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (s(i12, obj2, i4)) {
                        v2.j(obj, j, v2.i(j, obj2));
                        t(i12, obj, i4);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    A(i4, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i4 += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01fa  */
    @Override // com.google.android.gms.internal.measurement.k2
    public final int c(l0 l0Var) {
        int i4;
        int iP;
        int iQ;
        int iZ;
        int i10;
        int iC;
        int iP2;
        int size;
        int iS;
        int iP3;
        int iP4;
        int iP5;
        int iC2;
        int iP6;
        int iQ2;
        Unsafe unsafe = f17080l;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int iZ2 = 0;
        while (true) {
            int[] iArr = this.f17081a;
            if (i13 >= iArr.length) {
                return ((f1) l0Var).zzc.c() + iZ2;
            }
            int i15 = i(i13);
            int iJ = j(i15);
            int i16 = iArr[i13];
            int i17 = iArr[i13 + 2];
            int i18 = i17 & i11;
            if (iJ <= 17) {
                if (i18 != i12) {
                    i14 = i18 == i11 ? 0 : unsafe.getInt(l0Var, i18);
                    i12 = i18;
                }
                i4 = 1 << (i17 >>> 20);
            } else {
                i4 = 0;
            }
            int i19 = i15 & i11;
            if (iJ >= a1.f17029b.f17033a) {
                a1.f17030c.getClass();
            }
            long j = i19;
            switch (iJ) {
                case 0:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 8, iZ2);
                    }
                    break;
                case 1:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 4, iZ2);
                    }
                    break;
                case 2:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        long j10 = unsafe.getLong(l0Var, j);
                        iP = w0.p(i16 << 3);
                        iQ = w0.q(j10);
                        iZ = iQ + iP;
                        iZ2 += iZ;
                    }
                    break;
                case 3:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        long j11 = unsafe.getLong(l0Var, j);
                        iP = w0.p(i16 << 3);
                        iQ = w0.q(j11);
                        iZ = iQ + iP;
                        iZ2 += iZ;
                    }
                    break;
                case 4:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        long j12 = unsafe.getInt(l0Var, j);
                        iP = w0.p(i16 << 3);
                        iQ = w0.q(j12);
                        iZ = iQ + iP;
                        iZ2 += iZ;
                    }
                    break;
                case 5:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 8, iZ2);
                    }
                    break;
                case 6:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 4, iZ2);
                    }
                    break;
                case 7:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 1, iZ2);
                    }
                    break;
                case 8:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        int i20 = i16 << 3;
                        Object object = unsafe.getObject(l0Var, j);
                        if (object instanceof r0) {
                            int iP7 = w0.p(i20);
                            int iB = ((r0) object).b();
                            iZ2 = com.google.android.gms.internal.ads.hc.y(iB, iB, iP7, iZ2);
                        } else {
                            int iP8 = w0.p(i20);
                            int iB2 = x2.b((String) object);
                            iZ2 = com.google.android.gms.internal.ads.hc.y(iB2, iB2, iP8, iZ2);
                        }
                    }
                    break;
                case 9:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        Object object2 = unsafe.getObject(l0Var, j);
                        k2 k2VarB = B(i13);
                        c1 c1Var = l2.f17401a;
                        int iP9 = w0.p(i16 << 3);
                        int iC3 = ((l0) object2).c(k2VarB);
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iC3, iC3, iP9, iZ2);
                    }
                    break;
                case 10:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        r0 r0Var = (r0) unsafe.getObject(l0Var, j);
                        int iP10 = w0.p(i16 << 3);
                        int iB3 = r0Var.b();
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iB3, iB3, iP10, iZ2);
                    }
                    break;
                case 11:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(unsafe.getInt(l0Var, j), w0.p(i16 << 3), iZ2);
                    }
                    break;
                case 12:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        long j13 = unsafe.getInt(l0Var, j);
                        iP = w0.p(i16 << 3);
                        iQ = w0.q(j13);
                        iZ = iQ + iP;
                        iZ2 += iZ;
                    }
                    break;
                case 13:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 4, iZ2);
                    }
                    break;
                case 14:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 8, iZ2);
                    }
                    break;
                case 15:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        int i21 = unsafe.getInt(l0Var, j);
                        iZ2 = com.google.android.gms.internal.ads.hc.z((i21 >> 31) ^ (i21 + i21), w0.p(i16 << 3), iZ2);
                    }
                    break;
                case 16:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        long j14 = unsafe.getLong(l0Var, j);
                        iP = w0.p(i16 << 3);
                        iQ = w0.q((j14 >> 63) ^ (j14 + j14));
                        iZ = iQ + iP;
                        iZ2 += iZ;
                    }
                    break;
                case 17:
                    if (p(l0Var, i13, i12, i14, i4)) {
                        l0 l0Var2 = (l0) unsafe.getObject(l0Var, j);
                        k2 k2VarB2 = B(i13);
                        c1 c1Var2 = l2.f17401a;
                        int iP11 = w0.p(i16 << 3);
                        i10 = iP11 + iP11;
                        iC = l0Var2.c(k2VarB2);
                        iZ = iC + i10;
                        iZ2 += iZ;
                    }
                    break;
                case 18:
                    iZ = l2.z(i16, (List) unsafe.getObject(l0Var, j));
                    iZ2 += iZ;
                    break;
                case 19:
                    iZ = l2.y(i16, (List) unsafe.getObject(l0Var, j));
                    iZ2 += iZ;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var3 = l2.f17401a;
                    if (list.size() == 0) {
                        iP2 = 0;
                    } else {
                        iP2 = (w0.p(i16 << 3) * list.size()) + l2.r(list);
                    }
                    iZ2 += iP2;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var4 = l2.f17401a;
                    size = list2.size();
                    if (size == 0) {
                        iP4 = 0;
                    } else {
                        iS = l2.s(list2);
                        iP3 = w0.p(i16 << 3);
                        iP4 = (iP3 * size) + iS;
                    }
                    iZ2 += iP4;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var5 = l2.f17401a;
                    size = list3.size();
                    if (size == 0) {
                        iP4 = 0;
                    } else {
                        iS = l2.v(list3);
                        iP3 = w0.p(i16 << 3);
                        iP4 = (iP3 * size) + iS;
                    }
                    iZ2 += iP4;
                    break;
                case 23:
                    iZ = l2.z(i16, (List) unsafe.getObject(l0Var, j));
                    iZ2 += iZ;
                    break;
                case 24:
                    iZ = l2.y(i16, (List) unsafe.getObject(l0Var, j));
                    iZ2 += iZ;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var6 = l2.f17401a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iP2 = 0;
                    } else {
                        iP2 = (w0.p(i16 << 3) + 1) * size2;
                    }
                    iZ2 += iP2;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var7 = l2.f17401a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iP4 = 0;
                    } else {
                        iP4 = w0.p(i16 << 3) * size3;
                        for (int i22 = 0; i22 < size3; i22++) {
                            Object obj = list5.get(i22);
                            if (obj instanceof r0) {
                                int iB4 = ((r0) obj).b();
                                iP4 = com.google.android.gms.internal.ads.hc.z(iB4, iB4, iP4);
                            } else {
                                int iB5 = x2.b((String) obj);
                                iP4 = com.google.android.gms.internal.ads.hc.z(iB5, iB5, iP4);
                            }
                        }
                    }
                    iZ2 += iP4;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(l0Var, j);
                    k2 k2VarB3 = B(i13);
                    c1 c1Var8 = l2.f17401a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iP5 = 0;
                    } else {
                        iP5 = w0.p(i16 << 3) * size4;
                        for (int i23 = 0; i23 < size4; i23++) {
                            int iC4 = ((l0) list6.get(i23)).c(k2VarB3);
                            iP5 = com.google.android.gms.internal.ads.hc.z(iC4, iC4, iP5);
                        }
                    }
                    iZ2 += iP5;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var9 = l2.f17401a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iP4 = 0;
                    } else {
                        iP4 = w0.p(i16 << 3) * size5;
                        for (int i24 = 0; i24 < list7.size(); i24++) {
                            int iB6 = ((r0) list7.get(i24)).b();
                            iP4 = com.google.android.gms.internal.ads.hc.z(iB6, iB6, iP4);
                        }
                    }
                    iZ2 += iP4;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var10 = l2.f17401a;
                    size = list8.size();
                    if (size == 0) {
                        iP4 = 0;
                    } else {
                        iS = l2.w(list8);
                        iP3 = w0.p(i16 << 3);
                        iP4 = (iP3 * size) + iS;
                    }
                    iZ2 += iP4;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var11 = l2.f17401a;
                    size = list9.size();
                    if (size == 0) {
                        iP4 = 0;
                    } else {
                        iS = l2.u(list9);
                        iP3 = w0.p(i16 << 3);
                        iP4 = (iP3 * size) + iS;
                    }
                    iZ2 += iP4;
                    break;
                case 31:
                    iZ = l2.y(i16, (List) unsafe.getObject(l0Var, j));
                    iZ2 += iZ;
                    break;
                case 32:
                    iZ = l2.z(i16, (List) unsafe.getObject(l0Var, j));
                    iZ2 += iZ;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var12 = l2.f17401a;
                    size = list10.size();
                    if (size == 0) {
                        iP4 = 0;
                    } else {
                        iS = l2.x(list10);
                        iP3 = w0.p(i16 << 3);
                        iP4 = (iP3 * size) + iS;
                    }
                    iZ2 += iP4;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var13 = l2.f17401a;
                    size = list11.size();
                    if (size == 0) {
                        iP4 = 0;
                    } else {
                        iS = l2.t(list11);
                        iP3 = w0.p(i16 << 3);
                        iP4 = (iP3 * size) + iS;
                    }
                    iZ2 += iP4;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    List list12 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var14 = l2.f17401a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(size6, w0.p(i16 << 3), size6, iZ2);
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var15 = l2.f17401a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(size7, w0.p(i16 << 3), size7, iZ2);
                    }
                    break;
                case 37:
                    int iR = l2.r((List) unsafe.getObject(l0Var, j));
                    if (iR > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iR, w0.p(i16 << 3), iR, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    int iS2 = l2.s((List) unsafe.getObject(l0Var, j));
                    if (iS2 > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iS2, w0.p(i16 << 3), iS2, iZ2);
                    }
                    break;
                case 39:
                    int iV = l2.v((List) unsafe.getObject(l0Var, j));
                    if (iV > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iV, w0.p(i16 << 3), iV, iZ2);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var16 = l2.f17401a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(size8, w0.p(i16 << 3), size8, iZ2);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var17 = l2.f17401a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(size9, w0.p(i16 << 3), size9, iZ2);
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var18 = l2.f17401a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(size10, w0.p(i16 << 3), size10, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    int iW = l2.w((List) unsafe.getObject(l0Var, j));
                    if (iW > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iW, w0.p(i16 << 3), iW, iZ2);
                    }
                    break;
                case 44:
                    int iU = l2.u((List) unsafe.getObject(l0Var, j));
                    if (iU > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iU, w0.p(i16 << 3), iU, iZ2);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var19 = l2.f17401a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(size11, w0.p(i16 << 3), size11, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    List list18 = (List) unsafe.getObject(l0Var, j);
                    c1 c1Var20 = l2.f17401a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(size12, w0.p(i16 << 3), size12, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    int iX = l2.x((List) unsafe.getObject(l0Var, j));
                    if (iX > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iX, w0.p(i16 << 3), iX, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    int iT = l2.t((List) unsafe.getObject(l0Var, j));
                    if (iT > 0) {
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iT, w0.p(i16 << 3), iT, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    List list19 = (List) unsafe.getObject(l0Var, j);
                    k2 k2VarB4 = B(i13);
                    c1 c1Var21 = l2.f17401a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        iC2 = 0;
                    } else {
                        iC2 = 0;
                        for (int i25 = 0; i25 < size13; i25++) {
                            l0 l0Var3 = (l0) list19.get(i25);
                            int iP12 = w0.p(i16 << 3);
                            iC2 += l0Var3.c(k2VarB4) + iP12 + iP12;
                        }
                    }
                    iZ2 += iC2;
                    break;
                case 50:
                    x1 x1Var = (x1) unsafe.getObject(l0Var, j);
                    w1 w1Var = (w1) C(i13);
                    if (x1Var.isEmpty()) {
                        iP4 = 0;
                    } else {
                        iP4 = 0;
                        for (Map.Entry entry : x1Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            bf.x0 x0Var = w1Var.f17745a;
                            int iP13 = w0.p(i16 << 3);
                            int iB7 = w1.b(x0Var, key, value);
                            iP4 = com.google.android.gms.internal.ads.hc.y(iB7, iB7, iP13, iP4);
                        }
                    }
                    iZ2 += iP4;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (s(i16, l0Var, i13)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 8, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (s(i16, l0Var, i13)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 4, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (s(i16, l0Var, i13)) {
                        long jN = n(j, l0Var);
                        iP6 = w0.p(i16 << 3);
                        iQ2 = w0.q(jN);
                        iZ2 += iQ2 + iP6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (s(i16, l0Var, i13)) {
                        long jN2 = n(j, l0Var);
                        iP6 = w0.p(i16 << 3);
                        iQ2 = w0.q(jN2);
                        iZ2 += iQ2 + iP6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (s(i16, l0Var, i13)) {
                        long jM = m(j, l0Var);
                        iP6 = w0.p(i16 << 3);
                        iQ2 = w0.q(jM);
                        iZ2 += iQ2 + iP6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (s(i16, l0Var, i13)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 8, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (s(i16, l0Var, i13)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 4, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (s(i16, l0Var, i13)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 1, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (s(i16, l0Var, i13)) {
                        int i26 = i16 << 3;
                        Object object3 = unsafe.getObject(l0Var, j);
                        if (object3 instanceof r0) {
                            int iP14 = w0.p(i26);
                            int iB8 = ((r0) object3).b();
                            iZ2 = com.google.android.gms.internal.ads.hc.y(iB8, iB8, iP14, iZ2);
                        } else {
                            int iP15 = w0.p(i26);
                            int iB9 = x2.b((String) object3);
                            iZ2 = com.google.android.gms.internal.ads.hc.y(iB9, iB9, iP15, iZ2);
                        }
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (s(i16, l0Var, i13)) {
                        Object object4 = unsafe.getObject(l0Var, j);
                        k2 k2VarB5 = B(i13);
                        c1 c1Var22 = l2.f17401a;
                        int iP16 = w0.p(i16 << 3);
                        int iC5 = ((l0) object4).c(k2VarB5);
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iC5, iC5, iP16, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (s(i16, l0Var, i13)) {
                        r0 r0Var2 = (r0) unsafe.getObject(l0Var, j);
                        int iP17 = w0.p(i16 << 3);
                        int iB10 = r0Var2.b();
                        iZ2 = com.google.android.gms.internal.ads.hc.y(iB10, iB10, iP17, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (s(i16, l0Var, i13)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(m(j, l0Var), w0.p(i16 << 3), iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (s(i16, l0Var, i13)) {
                        long jM2 = m(j, l0Var);
                        iP6 = w0.p(i16 << 3);
                        iQ2 = w0.q(jM2);
                        iZ2 += iQ2 + iP6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (s(i16, l0Var, i13)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 4, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (s(i16, l0Var, i13)) {
                        iZ2 = com.google.android.gms.internal.ads.hc.z(i16 << 3, 8, iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (s(i16, l0Var, i13)) {
                        int iM = m(j, l0Var);
                        iZ2 = com.google.android.gms.internal.ads.hc.z((iM >> 31) ^ (iM + iM), w0.p(i16 << 3), iZ2);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (s(i16, l0Var, i13)) {
                        long jN3 = n(j, l0Var);
                        iP6 = w0.p(i16 << 3);
                        iQ2 = w0.q((jN3 >> 63) ^ (jN3 + jN3));
                        iZ2 += iQ2 + iP6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (s(i16, l0Var, i13)) {
                        l0 l0Var4 = (l0) unsafe.getObject(l0Var, j);
                        k2 k2VarB6 = B(i13);
                        c1 c1Var23 = l2.f17401a;
                        int iP18 = w0.p(i16 << 3);
                        i10 = iP18 + iP18;
                        iC = l0Var4.c(k2VarB6);
                        iZ = iC + i10;
                        iZ2 += iZ;
                    }
                    break;
            }
            i13 += 3;
            i11 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x021d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01d1 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.k2
    public final boolean d(f1 f1Var, f1 f1Var2) {
        boolean zA;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f17081a;
            if (i4 < iArr.length) {
                int i10 = i(i4);
                int iJ = j(i10);
                if (iJ <= 50 || iJ >= 69) {
                    long j = i10 & 1048575;
                    switch (iJ) {
                        case 0:
                            if (o(f1Var, f1Var2, i4)) {
                                u2 u2Var = v2.f17706c;
                                if (Double.doubleToLongBits(u2Var.k(j, f1Var)) != Double.doubleToLongBits(u2Var.k(j, f1Var2))) {
                                }
                            }
                            break;
                        case 1:
                            if (o(f1Var, f1Var2, i4)) {
                                u2 u2Var2 = v2.f17706c;
                                if (Float.floatToIntBits(u2Var2.h(j, f1Var)) != Float.floatToIntBits(u2Var2.h(j, f1Var2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!o(f1Var, f1Var2, i4) || v2.g(j, f1Var) != v2.g(j, f1Var2)) {
                            }
                            break;
                        case 3:
                            if (!o(f1Var, f1Var2, i4) || v2.g(j, f1Var) != v2.g(j, f1Var2)) {
                            }
                            break;
                        case 4:
                            if (!o(f1Var, f1Var2, i4) || v2.e(f1Var, j) != v2.e(f1Var2, j)) {
                            }
                            break;
                        case 5:
                            if (!o(f1Var, f1Var2, i4) || v2.g(j, f1Var) != v2.g(j, f1Var2)) {
                            }
                            break;
                        case 6:
                            if (!o(f1Var, f1Var2, i4) || v2.e(f1Var, j) != v2.e(f1Var2, j)) {
                            }
                            break;
                        case 7:
                            if (o(f1Var, f1Var2, i4)) {
                                u2 u2Var3 = v2.f17706c;
                                if (u2Var3.d(j, f1Var) != u2Var3.d(j, f1Var2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!o(f1Var, f1Var2, i4) || !l2.a(v2.i(j, f1Var), v2.i(j, f1Var2))) {
                            }
                            break;
                        case 9:
                            if (!o(f1Var, f1Var2, i4) || !l2.a(v2.i(j, f1Var), v2.i(j, f1Var2))) {
                            }
                            break;
                        case 10:
                            if (!o(f1Var, f1Var2, i4) || !l2.a(v2.i(j, f1Var), v2.i(j, f1Var2))) {
                            }
                            break;
                        case 11:
                            if (!o(f1Var, f1Var2, i4) || v2.e(f1Var, j) != v2.e(f1Var2, j)) {
                            }
                            break;
                        case 12:
                            if (!o(f1Var, f1Var2, i4) || v2.e(f1Var, j) != v2.e(f1Var2, j)) {
                            }
                            break;
                        case 13:
                            if (!o(f1Var, f1Var2, i4) || v2.e(f1Var, j) != v2.e(f1Var2, j)) {
                            }
                            break;
                        case 14:
                            if (!o(f1Var, f1Var2, i4) || v2.g(j, f1Var) != v2.g(j, f1Var2)) {
                            }
                            break;
                        case 15:
                            if (!o(f1Var, f1Var2, i4) || v2.e(f1Var, j) != v2.e(f1Var2, j)) {
                            }
                            break;
                        case 16:
                            if (!o(f1Var, f1Var2, i4) || v2.g(j, f1Var) != v2.g(j, f1Var2)) {
                            }
                            break;
                        case 17:
                            if (!o(f1Var, f1Var2, i4) || !l2.a(v2.i(j, f1Var), v2.i(j, f1Var2))) {
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                        case 36:
                        case 37:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                        case 44:
                        case 45:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                            zA = l2.a(v2.i(j, f1Var), v2.i(j, f1Var2));
                            if (zA) {
                            }
                            break;
                        case 50:
                            zA = l2.a(v2.i(j, f1Var), v2.i(j, f1Var2));
                            if (zA) {
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                            long j10 = iArr[i4 + 2] & 1048575;
                            if (v2.e(f1Var, j10) == v2.e(f1Var2, j10) && l2.a(v2.i(j, f1Var), v2.i(j, f1Var2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i4 += 3;
            } else {
                int i11 = this.f17089i;
                while (true) {
                    int[] iArr2 = this.f17087g;
                    if (i11 < iArr2.length) {
                        int i12 = iArr2[i11];
                        long j11 = iArr[i12 + 2] & 1048575;
                        if (v2.e(f1Var, j11) == v2.e(f1Var2, j11)) {
                            if (!s(0, f1Var, i12)) {
                                long jI = i(i12) & 1048575;
                                if (!l2.a(v2.i(jI, f1Var), v2.i(jI, f1Var2))) {
                                }
                            }
                            i11++;
                        }
                    } else if (f1Var.zzc.equals(f1Var2.zzc)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final void e(Object obj, byte[] bArr, int i4, int i10, ko1 ko1Var) {
        w(obj, bArr, i4, i10, 0, ko1Var);
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final void f(Object obj, m6 m6Var) {
        int i4;
        w0 w0Var = (w0) m6Var.f17458b;
        Unsafe unsafe = f17080l;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f17081a;
            if (i12 >= iArr.length) {
                ((f1) obj).zzc.b(m6Var);
                return;
            }
            int i14 = i(i12);
            int iJ = j(i14);
            int i15 = iArr[i12];
            if (iJ <= 17) {
                int i16 = iArr[i12 + 2];
                int i17 = i16 & i10;
                if (i17 != i11) {
                    i13 = i17 == i10 ? 0 : unsafe.getInt(obj, i17);
                    i11 = i17;
                }
                i4 = 1 << (i16 >>> 20);
            } else {
                i4 = 0;
            }
            long j = i14 & i10;
            switch (iJ) {
                case 0:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.w(i15, Double.doubleToRawLongBits(v2.f17706c.k(j, obj)));
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 1:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.u(i15, Float.floatToRawIntBits(v2.f17706c.h(j, obj)));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 2:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.v(i15, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 3:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.v(i15, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 4:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.s(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 5:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.w(i15, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 6:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.u(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 7:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.x(i15, v2.f17706c.d(j, obj));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 8:
                    if (p(obj, i12, i11, i13, i4)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            w0Var.y(i15, (String) object);
                        } else {
                            w0Var.z(i15, (r0) object);
                        }
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 9:
                    if (p(obj, i12, i11, i13, i4)) {
                        m6Var.c(i15, unsafe.getObject(obj, j), B(i12));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 10:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.z(i15, (r0) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 11:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.t(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 12:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.s(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 13:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.u(i15, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 14:
                    if (p(obj, i12, i11, i13, i4)) {
                        w0Var.w(i15, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 15:
                    if (p(obj, i12, i11, i13, i4)) {
                        int i18 = unsafe.getInt(obj, j);
                        w0Var.t(i15, (i18 >> 31) ^ (i18 + i18));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 16:
                    if (p(obj, i12, i11, i13, i4)) {
                        long j10 = unsafe.getLong(obj, j);
                        w0Var.v(i15, (j10 >> 63) ^ (j10 + j10));
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 17:
                    if (p(obj, i12, i11, i13, i4)) {
                        Object object2 = unsafe.getObject(obj, j);
                        w0Var.r(i15, 3);
                        B(i12).f((l0) object2, m6Var);
                        w0Var.r(i15, 4);
                    } else {
                        continue;
                    }
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 18:
                    l2.d(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 19:
                    l2.e(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 20:
                    l2.f(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 21:
                    l2.g(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 22:
                    l2.k(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 23:
                    l2.i(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 24:
                    l2.n(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 25:
                    l2.q(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 26:
                    int i19 = iArr[i12];
                    List list = (List) unsafe.getObject(obj, j);
                    c1 c1Var = l2.f17401a;
                    if (list != null && !list.isEmpty()) {
                        for (int i20 = 0; i20 < list.size(); i20++) {
                            w0Var.y(i19, (String) list.get(i20));
                        }
                    }
                    break;
                case 27:
                    int i21 = iArr[i12];
                    List list2 = (List) unsafe.getObject(obj, j);
                    k2 k2VarB = B(i12);
                    c1 c1Var2 = l2.f17401a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i22 = 0; i22 < list2.size(); i22++) {
                            m6Var.c(i21, list2.get(i22), k2VarB);
                        }
                    }
                    break;
                case 28:
                    int i23 = iArr[i12];
                    List list3 = (List) unsafe.getObject(obj, j);
                    c1 c1Var3 = l2.f17401a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i24 = 0; i24 < list3.size(); i24++) {
                            w0Var.z(i23, (r0) list3.get(i24));
                        }
                    }
                    break;
                case 29:
                    l2.l(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 30:
                    l2.p(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 31:
                    l2.o(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 32:
                    l2.j(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 33:
                    l2.m(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case 34:
                    l2.h(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, false);
                    continue;
                    i12 += 3;
                    i10 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    l2.d(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case 36:
                    l2.e(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case 37:
                    l2.f(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    l2.g(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case 39:
                    l2.k(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case 40:
                    l2.i(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case 41:
                    l2.n(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case 42:
                    l2.q(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    l2.l(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case 44:
                    l2.p(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case 45:
                    l2.o(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    l2.j(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    l2.m(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    l2.h(iArr[i12], (List) unsafe.getObject(obj, j), m6Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    int i25 = iArr[i12];
                    List list4 = (List) unsafe.getObject(obj, j);
                    k2 k2VarB2 = B(i12);
                    c1 c1Var4 = l2.f17401a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i26 = 0; i26 < list4.size(); i26++) {
                            l0 l0Var = (l0) list4.get(i26);
                            w0Var.r(i25, 3);
                            k2VarB2.f(l0Var, m6Var);
                            w0Var.r(i25, 4);
                        }
                    }
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        bf.x0 x0Var = ((w1) C(i12)).f17745a;
                        for (Map.Entry entry : ((x1) object3).entrySet()) {
                            w0Var.r(i15, 2);
                            w0Var.F(w1.b(x0Var, entry.getKey(), entry.getValue()));
                            w1.a(w0Var, x0Var, entry.getKey(), entry.getValue());
                        }
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.w(i15, Double.doubleToRawLongBits(((Double) v2.i(j, obj)).doubleValue()));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.u(i15, Float.floatToRawIntBits(((Float) v2.i(j, obj)).floatValue()));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.v(i15, n(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.v(i15, n(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.s(i15, m(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.w(i15, n(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.u(i15, m(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.x(i15, ((Boolean) v2.i(j, obj)).booleanValue());
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (s(i15, obj, i12)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            w0Var.y(i15, (String) object4);
                        } else {
                            w0Var.z(i15, (r0) object4);
                        }
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (s(i15, obj, i12)) {
                        m6Var.c(i15, unsafe.getObject(obj, j), B(i12));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.z(i15, (r0) unsafe.getObject(obj, j));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.t(i15, m(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.s(i15, m(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.u(i15, m(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (s(i15, obj, i12)) {
                        w0Var.w(i15, n(j, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (s(i15, obj, i12)) {
                        int iM = m(j, obj);
                        w0Var.t(i15, (iM >> 31) ^ (iM + iM));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (s(i15, obj, i12)) {
                        long jN = n(j, obj);
                        w0Var.v(i15, (jN >> 63) ^ (jN + jN));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (s(i15, obj, i12)) {
                        Object object5 = unsafe.getObject(obj, j);
                        w0Var.r(i15, 3);
                        B(i12).f((l0) object5, m6Var);
                        w0Var.r(i15, 4);
                    }
                    break;
            }
            i12 += 3;
            i10 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:208:0x07c6 A[LOOP:3: B:207:0x07c4->B:208:0x07c6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:210:0x07db  */
    /* JADX WARN: Code duplicated, block: B:212:0x07e7  */
    /* JADX WARN: Code duplicated, block: B:218:0x07f3 A[LOOP:1: B:217:0x07f1->B:218:0x07f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:220:0x0804  */
    /* JADX WARN: Code duplicated, block: B:231:0x07b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x07c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.k2
    public final void g(Object obj, androidx.datastore.preferences.protobuf.k kVar, x0 x0Var) throws Throwable {
        Object obj2;
        Object objI;
        Object objI2;
        c2 c2Var;
        c1 c1Var;
        Object obj3;
        c2 c2Var2;
        Object objD;
        Object obj4;
        c2 c2Var3 = this;
        uo1 uo1Var = (uo1) kVar.f1326e;
        int[] iArr = c2Var3.f17087g;
        int i4 = c2Var3.f17089i;
        int i10 = c2Var3.f17088h;
        x0Var.getClass();
        l(obj);
        c1 c1Var2 = c2Var3.j;
        Object objD2 = null;
        while (true) {
            try {
                int iZ0 = kVar.z0();
                int iU = (iZ0 < c2Var3.f17083c || iZ0 > c2Var3.f17084d) ? -1 : c2Var3.u(iZ0, 0);
                if (iU >= 0) {
                    int i11 = c2Var3.i(iU);
                    try {
                        try {
                            switch (j(i11)) {
                                case 0:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2 c2Var4 = c2Var3;
                                    int i12 = i11 & 1048575;
                                    try {
                                        kVar.j0(1);
                                        c2Var = c2Var4;
                                        v2.f17706c.l(obj, i12, uo1Var.C());
                                        c2Var.r(iU, obj);
                                        c2Var3 = c2Var;
                                        c1Var2 = c1Var;
                                        objD2 = obj2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        c1Var2 = c1Var;
                                        objD2 = obj2;
                                        objI = objD2;
                                        while (i10 < i4) {
                                            objI = I(obj, iArr[i10], objI, c1Var2, obj);
                                            i10++;
                                        }
                                        if (objI != null) {
                                            c1Var2.getClass();
                                            ((f1) obj).zzc = (q2) objI;
                                        }
                                        throw th;
                                    }
                                    break;
                                case 1:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(5);
                                    v2.f17706c.j(obj, i11 & 1048575, uo1Var.F());
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 2:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(0);
                                    v2.h(obj, i11 & 1048575, uo1Var.K());
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 3:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(0);
                                    v2.h(obj, i11 & 1048575, uo1Var.I());
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 4:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(0);
                                    v2.f(obj, uo1Var.L(), i11 & 1048575);
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 5:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(1);
                                    v2.h(obj, i11 & 1048575, uo1Var.N());
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 6:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(5);
                                    v2.f(obj, uo1Var.O(), i11 & 1048575);
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 7:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(0);
                                    v2.f17706c.g(obj, i11 & 1048575, uo1Var.Q());
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 8:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    c2Var2.J(i11, kVar, obj);
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 9:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    l0 l0Var = (l0) c2Var2.E(iU, obj);
                                    k2 k2VarB = c2Var2.B(iU);
                                    kVar.j0(2);
                                    kVar.l0(l0Var, k2VarB, x0Var);
                                    c2Var2.F(iU, obj, l0Var);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 10:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    v2.j(obj, i11 & 1048575, kVar.X0());
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 11:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(0);
                                    v2.f(obj, uo1Var.a0(), i11 & 1048575);
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 12:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(0);
                                    int iC0 = uo1Var.c0();
                                    i1 i1VarD = c2Var2.D(iU);
                                    if (i1VarD != null && !i1VarD.zza(iC0)) {
                                        c1 c1Var3 = l2.f17401a;
                                        if (obj2 == null) {
                                            c1Var.getClass();
                                            objD = c1.d(obj);
                                        } else {
                                            objD = obj2;
                                        }
                                        c1Var.getClass();
                                        ((q2) objD).d(iZ0 << 3, Long.valueOf(iC0));
                                        c2Var3 = c2Var2;
                                        objD2 = objD;
                                        c1Var2 = c1Var;
                                    }
                                    v2.f(obj, iC0, i11 & 1048575);
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 13:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(5);
                                    v2.f(obj, uo1Var.e0(), i11 & 1048575);
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 14:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(1);
                                    v2.h(obj, i11 & 1048575, uo1Var.i0());
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 15:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(0);
                                    v2.f(obj, uo1Var.k0(), i11 & 1048575);
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 16:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    kVar.j0(0);
                                    v2.h(obj, i11 & 1048575, uo1Var.m0());
                                    c2Var2.r(iU, obj);
                                    c2Var = c2Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 17:
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var2 = c2Var3;
                                    obj3 = obj;
                                    try {
                                        l0 l0Var2 = (l0) c2Var2.E(iU, obj3);
                                        k2 k2VarB2 = c2Var2.B(iU);
                                        kVar.j0(3);
                                        kVar.n0(l0Var2, k2VarB2, x0Var);
                                        c2Var2.F(iU, obj3, l0Var2);
                                        c2Var = c2Var2;
                                        c2Var3 = c2Var;
                                        c1Var2 = c1Var;
                                        objD2 = obj2;
                                    } catch (q1 unused) {
                                        c2Var = c2Var2;
                                        objD2 = obj2;
                                        if (objD2 == null) {
                                            try {
                                                c1Var.getClass();
                                                objD2 = c1.d(obj3);
                                            } catch (Throwable th3) {
                                                th = th3;
                                                c1Var2 = c1Var;
                                                objI = objD2;
                                                while (i10 < i4) {
                                                    objI = I(obj, iArr[i10], objI, c1Var2, obj);
                                                    i10++;
                                                }
                                                if (objI != null) {
                                                    c1Var2.getClass();
                                                    ((f1) obj).zzc = (q2) objI;
                                                }
                                                throw th;
                                            }
                                        }
                                        c1Var.getClass();
                                        if (!c1.e(0, kVar, objD2)) {
                                            objI2 = objD2;
                                            while (i10 < i4) {
                                                objI2 = c2Var.I(obj3, iArr[i10], objI2, c1Var, obj);
                                                i10++;
                                                c2Var = this;
                                                obj3 = obj;
                                            }
                                            c1Var2 = c1Var;
                                            if (objI2 != null) {
                                                c1Var2.getClass();
                                                ((f1) obj).zzc = (q2) objI2;
                                            }
                                        }
                                        c2Var3 = this;
                                        c1Var2 = c1Var;
                                    }
                                    break;
                                case 18:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.a1(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 19:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.c1(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 20:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.E(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 21:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.e1(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 22:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.G(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 23:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.I(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 24:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.K(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 25:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.M(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 26:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    if ((536870912 & i11) != 0) {
                                        kVar.O(c1.a(i11 & 1048575, obj), true);
                                    } else {
                                        kVar.O(c1.a(i11 & 1048575, obj), false);
                                    }
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 27:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.Q(c1.a(i11 & 1048575, obj), c2Var.B(iU), x0Var);
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 28:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    kVar.U(c1.a(i11 & 1048575, obj));
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 29:
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    obj3 = obj;
                                    try {
                                        try {
                                            kVar.W(c1.a(i11 & 1048575, obj3));
                                            c2Var3 = c2Var;
                                            c1Var2 = c1Var;
                                            objD2 = obj2;
                                        } catch (q1 unused2) {
                                            objD2 = obj2;
                                            if (objD2 == null) {
                                                c1Var.getClass();
                                                objD2 = c1.d(obj3);
                                            }
                                            c1Var.getClass();
                                            if (!c1.e(0, kVar, objD2)) {
                                                objI2 = objD2;
                                                while (i10 < i4) {
                                                    objI2 = c2Var.I(obj3, iArr[i10], objI2, c1Var, obj);
                                                    i10++;
                                                    c2Var = this;
                                                    obj3 = obj;
                                                }
                                                c1Var2 = c1Var;
                                                if (objI2 != null) {
                                                    c1Var2.getClass();
                                                    ((f1) obj).zzc = (q2) objI2;
                                                }
                                            }
                                            c2Var3 = this;
                                            c1Var2 = c1Var;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        c1Var2 = c1Var;
                                        objD2 = obj2;
                                        objI = objD2;
                                        while (i10 < i4) {
                                            objI = I(obj, iArr[i10], objI, c1Var2, obj);
                                            i10++;
                                        }
                                        if (objI != null) {
                                            c1Var2.getClass();
                                            ((f1) obj).zzc = (q2) objI;
                                        }
                                        throw th;
                                    }
                                    break;
                                case 30:
                                    c2Var = c2Var3;
                                    c1Var = c1Var2;
                                    obj3 = obj;
                                    Object obj5 = objD2;
                                    try {
                                        p1 p1VarA = c1.a(i11 & 1048575, obj3);
                                        kVar.Y(p1VarA);
                                        try {
                                            objD2 = l2.c(obj3, iZ0, p1VarA, c2Var.D(iU), obj5, c1Var);
                                            c1Var = c1Var;
                                            c2Var3 = c2Var;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            obj2 = obj5;
                                            c1Var = c1Var;
                                            c1Var2 = c1Var;
                                            objD2 = obj2;
                                            objI = objD2;
                                            while (i10 < i4) {
                                                objI = I(obj, iArr[i10], objI, c1Var2, obj);
                                                i10++;
                                            }
                                            if (objI != null) {
                                                c1Var2.getClass();
                                                ((f1) obj).zzc = (q2) objI;
                                            }
                                            throw th;
                                        }
                                    } catch (q1 unused3) {
                                        obj2 = obj5;
                                        objD2 = obj2;
                                        if (objD2 == null) {
                                            c1Var.getClass();
                                            objD2 = c1.d(obj3);
                                        }
                                        c1Var.getClass();
                                        if (!c1.e(0, kVar, objD2)) {
                                            objI2 = objD2;
                                            while (i10 < i4) {
                                                objI2 = c2Var.I(obj3, iArr[i10], objI2, c1Var, obj);
                                                i10++;
                                                c2Var = this;
                                                obj3 = obj;
                                            }
                                            c1Var2 = c1Var;
                                            if (objI2 != null) {
                                                c1Var2.getClass();
                                                ((f1) obj).zzc = (q2) objI2;
                                            }
                                        }
                                        c2Var3 = this;
                                        break;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        obj2 = obj5;
                                    }
                                    c1Var2 = c1Var;
                                    break;
                                case 31:
                                    c2Var = c2Var3;
                                    kVar.a0(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 32:
                                    c2Var = c2Var3;
                                    kVar.c0(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 33:
                                    c2Var = c2Var3;
                                    kVar.e0(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 34:
                                    c2Var = c2Var3;
                                    kVar.g0(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                                    c2Var = c2Var3;
                                    kVar.a1(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 36:
                                    c2Var = c2Var3;
                                    kVar.c1(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 37:
                                    c2Var = c2Var3;
                                    kVar.E(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                                    c2Var = c2Var3;
                                    kVar.e1(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 39:
                                    c2Var = c2Var3;
                                    kVar.G(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 40:
                                    c2Var = c2Var3;
                                    kVar.I(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 41:
                                    c2Var = c2Var3;
                                    kVar.K(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 42:
                                    c2Var = c2Var3;
                                    kVar.M(c1.a(i11 & 1048575, obj));
                                    obj2 = objD2;
                                    c1Var = c1Var2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                                    c2Var = c2Var3;
                                    obj3 = obj;
                                    try {
                                        kVar.W(c1.a(i11 & 1048575, obj3));
                                        obj2 = objD2;
                                        c1Var = c1Var2;
                                        c2Var3 = c2Var;
                                        c1Var2 = c1Var;
                                        objD2 = obj2;
                                    } catch (q1 unused4) {
                                        obj2 = objD2;
                                        c1Var = c1Var2;
                                        objD2 = obj2;
                                        if (objD2 == null) {
                                            c1Var.getClass();
                                            objD2 = c1.d(obj3);
                                        }
                                        c1Var.getClass();
                                        if (!c1.e(0, kVar, objD2)) {
                                            objI2 = objD2;
                                            while (i10 < i4) {
                                                objI2 = c2Var.I(obj3, iArr[i10], objI2, c1Var, obj);
                                                i10++;
                                                c2Var = this;
                                                obj3 = obj;
                                            }
                                            c1Var2 = c1Var;
                                            if (objI2 != null) {
                                                c1Var2.getClass();
                                                ((f1) obj).zzc = (q2) objI2;
                                            }
                                        }
                                        c2Var3 = this;
                                        c1Var2 = c1Var;
                                    }
                                    break;
                                case 44:
                                    c1Var = c1Var2;
                                    try {
                                        p1 p1VarA2 = c1.a(i11 & 1048575, obj);
                                        kVar.Y(p1VarA2);
                                        i1 i1VarD2 = c2Var3.D(iU);
                                        c2Var = c2Var3;
                                        obj3 = obj;
                                        Object obj6 = objD2;
                                        try {
                                            try {
                                                objD2 = l2.c(obj3, iZ0, p1VarA2, i1VarD2, obj6, c1Var);
                                                c1Var2 = c1Var;
                                                c2Var3 = c2Var;
                                            } catch (q1 unused5) {
                                                obj2 = obj6;
                                                c1Var = c1Var;
                                                objD2 = obj2;
                                                if (objD2 == null) {
                                                    c1Var.getClass();
                                                    objD2 = c1.d(obj3);
                                                }
                                                c1Var.getClass();
                                                if (!c1.e(0, kVar, objD2)) {
                                                    objI2 = objD2;
                                                    while (i10 < i4) {
                                                        objI2 = c2Var.I(obj3, iArr[i10], objI2, c1Var, obj);
                                                        i10++;
                                                        c2Var = this;
                                                        obj3 = obj;
                                                    }
                                                    c1Var2 = c1Var;
                                                    if (objI2 != null) {
                                                        c1Var2.getClass();
                                                        ((f1) obj).zzc = (q2) objI2;
                                                    }
                                                }
                                                c2Var3 = this;
                                                c1Var2 = c1Var;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            objD2 = obj6;
                                            c1Var2 = c1Var;
                                            obj2 = objD2;
                                            objD2 = obj2;
                                            objI = objD2;
                                            while (i10 < i4) {
                                                objI = I(obj, iArr[i10], objI, c1Var2, obj);
                                                i10++;
                                            }
                                            if (objI != null) {
                                                c1Var2.getClass();
                                                ((f1) obj).zzc = (q2) objI;
                                            }
                                            throw th;
                                        }
                                    } catch (q1 unused6) {
                                        c2Var = c2Var3;
                                        obj3 = obj;
                                        obj2 = objD2;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        c1Var2 = c1Var;
                                    }
                                    break;
                                case 45:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.a0(c1.a(i11 & 1048575, obj4));
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.c0(c1.a(i11 & 1048575, obj4));
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.e0(c1.a(i11 & 1048575, obj4));
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.g0(c1.a(i11 & 1048575, obj4));
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.S(c1.a(i11 & 1048575, obj4), c2Var3.B(iU), x0Var);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case 50:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    Object objC = c2Var3.C(iU);
                                    long jI = c2Var3.i(iU) & 1048575;
                                    Object objI3 = v2.i(jI, obj4);
                                    if (objI3 == null) {
                                        objI3 = x1.f17781b.c();
                                        v2.j(obj4, jI, objI3);
                                    } else if (!((x1) objI3).f17782a) {
                                        Object objC2 = x1.f17781b.c();
                                        c1.c(objC2, objI3);
                                        v2.j(obj4, jI, objC2);
                                        objI3 = objC2;
                                    }
                                    kVar.i0((x1) objI3, ((w1) objC).c(), x0Var);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(1);
                                    v2.j(obj4, i11 & 1048575, Double.valueOf(uo1Var.C()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(5);
                                    v2.j(obj4, i11 & 1048575, Float.valueOf(uo1Var.F()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(0);
                                    v2.j(obj4, i11 & 1048575, Long.valueOf(uo1Var.K()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(0);
                                    v2.j(obj4, i11 & 1048575, Long.valueOf(uo1Var.I()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(0);
                                    v2.j(obj4, i11 & 1048575, Integer.valueOf(uo1Var.L()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(1);
                                    v2.j(obj4, i11 & 1048575, Long.valueOf(uo1Var.N()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(5);
                                    v2.j(obj4, i11 & 1048575, Integer.valueOf(uo1Var.O()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(0);
                                    v2.j(obj4, i11 & 1048575, Boolean.valueOf(uo1Var.Q()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    c2Var3.J(i11, kVar, obj4);
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    l0 l0Var3 = (l0) c2Var3.G(iZ0, obj4, iU);
                                    k2 k2VarB3 = c2Var3.B(iU);
                                    kVar.j0(2);
                                    kVar.l0(l0Var3, k2VarB3, x0Var);
                                    c2Var3.H(obj4, iZ0, iU, l0Var3);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    v2.j(obj4, i11 & 1048575, kVar.X0());
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(0);
                                    v2.j(obj4, i11 & 1048575, Integer.valueOf(uo1Var.a0()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(0);
                                    int iC1 = uo1Var.c0();
                                    i1 i1VarD3 = c2Var3.D(iU);
                                    if (i1VarD3 != null && !i1VarD3.zza(iC1)) {
                                        c1 c1Var4 = l2.f17401a;
                                        if (objD2 == null) {
                                            c1Var.getClass();
                                            objD = c1.d(obj4);
                                        } else {
                                            objD = objD2;
                                        }
                                        c1Var.getClass();
                                        ((q2) objD).d(iZ0 << 3, Long.valueOf(iC1));
                                        objD2 = objD;
                                        c1Var2 = c1Var;
                                    }
                                    v2.j(obj4, i11 & 1048575, Integer.valueOf(iC1));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(5);
                                    v2.j(obj4, i11 & 1048575, Integer.valueOf(uo1Var.e0()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(1);
                                    v2.j(obj4, i11 & 1048575, Long.valueOf(uo1Var.i0()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(0);
                                    v2.j(obj4, i11 & 1048575, Integer.valueOf(uo1Var.k0()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    kVar.j0(0);
                                    v2.j(obj4, i11 & 1048575, Long.valueOf(uo1Var.m0()));
                                    c2Var3.t(iZ0, obj4, iU);
                                    c2Var = c2Var3;
                                    obj2 = objD2;
                                    c2Var3 = c2Var;
                                    c1Var2 = c1Var;
                                    objD2 = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                                    c1Var = c1Var2;
                                    obj4 = obj;
                                    try {
                                        l0 l0Var4 = (l0) c2Var3.G(iZ0, obj4, iU);
                                        k2 k2VarB4 = c2Var3.B(iU);
                                        kVar.j0(3);
                                        kVar.n0(l0Var4, k2VarB4, x0Var);
                                        c2Var3.H(obj4, iZ0, iU, l0Var4);
                                        c2Var = c2Var3;
                                        obj2 = objD2;
                                        c2Var3 = c2Var;
                                        c1Var2 = c1Var;
                                        objD2 = obj2;
                                    } catch (q1 unused7) {
                                        c2Var = c2Var3;
                                        obj2 = objD2;
                                        obj3 = obj4;
                                        objD2 = obj2;
                                        if (objD2 == null) {
                                            c1Var.getClass();
                                            objD2 = c1.d(obj3);
                                        }
                                        c1Var.getClass();
                                        if (!c1.e(0, kVar, objD2)) {
                                            objI2 = objD2;
                                            while (i10 < i4) {
                                                objI2 = c2Var.I(obj3, iArr[i10], objI2, c1Var, obj);
                                                i10++;
                                                c2Var = this;
                                                obj3 = obj;
                                            }
                                            c1Var2 = c1Var;
                                            if (objI2 != null) {
                                                c1Var2.getClass();
                                                ((f1) obj).zzc = (q2) objI2;
                                            }
                                        }
                                        c2Var3 = this;
                                        c1Var2 = c1Var;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = objD2;
                                        c1Var2 = c1Var;
                                        objD2 = obj2;
                                        objI = objD2;
                                        while (i10 < i4) {
                                            objI = I(obj, iArr[i10], objI, c1Var2, obj);
                                            i10++;
                                        }
                                        if (objI != null) {
                                            c1Var2.getClass();
                                            ((f1) obj).zzc = (q2) objI;
                                        }
                                        throw th;
                                    }
                                    break;
                                default:
                                    if (objD2 == null) {
                                        c1Var2.getClass();
                                        objD2 = c1.d(obj);
                                    }
                                    try {
                                        c1Var2.getClass();
                                        if (c1.e(0, kVar, objD2)) {
                                            c1Var = c1Var2;
                                            c1Var2 = c1Var;
                                        } else {
                                            objI2 = objD2;
                                            while (i10 < i4) {
                                                objI2 = c2Var3.I(obj, iArr[i10], objI2, c1Var2, obj);
                                                i10++;
                                                c1Var2 = c1Var2;
                                            }
                                            c1Var = c1Var2;
                                            c1Var2 = c1Var;
                                        }
                                    } catch (q1 unused8) {
                                        c1Var = c1Var2;
                                        c2Var = c2Var3;
                                        obj3 = obj;
                                        if (objD2 == null) {
                                            c1Var.getClass();
                                            objD2 = c1.d(obj3);
                                        }
                                        c1Var.getClass();
                                        if (!c1.e(0, kVar, objD2)) {
                                            objI2 = objD2;
                                            while (i10 < i4) {
                                                objI2 = c2Var.I(obj3, iArr[i10], objI2, c1Var, obj);
                                                i10++;
                                                c2Var = this;
                                                obj3 = obj;
                                            }
                                            c1Var2 = c1Var;
                                            if (objI2 != null) {
                                                c1Var2.getClass();
                                                ((f1) obj).zzc = (q2) objI2;
                                            }
                                        }
                                        c2Var3 = this;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        c1Var = c1Var2;
                                        c1Var2 = c1Var;
                                        objI = objD2;
                                        while (i10 < i4) {
                                            objI = I(obj, iArr[i10], objI, c1Var2, obj);
                                            i10++;
                                        }
                                        if (objI != null) {
                                            c1Var2.getClass();
                                            ((f1) obj).zzc = (q2) objI;
                                        }
                                        throw th;
                                    }
                                    break;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            obj2 = objD2;
                        }
                    } catch (q1 unused9) {
                        c2Var = c2Var3;
                        obj2 = objD2;
                        c1Var = c1Var2;
                        obj3 = obj;
                    }
                } else if (iZ0 == Integer.MAX_VALUE) {
                    objI2 = objD2;
                    while (i10 < i4) {
                        objI2 = c2Var3.I(obj, iArr[i10], objI2, c1Var2, obj);
                        i10++;
                        c2Var3 = this;
                    }
                } else {
                    if (objD2 == null) {
                        c1Var2.getClass();
                        objD2 = c1.d(obj);
                    }
                    try {
                        c1Var2.getClass();
                        if (c1.e(0, kVar, objD2)) {
                            c2Var3 = this;
                        } else {
                            objI2 = objD2;
                            while (i10 < i4) {
                                objI2 = I(obj, iArr[i10], objI2, c1Var2, obj);
                                i10++;
                            }
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        objI = objD2;
                        while (i10 < i4) {
                            objI = I(obj, iArr[i10], objI, c1Var2, obj);
                            i10++;
                        }
                        if (objI != null) {
                            c1Var2.getClass();
                            ((f1) obj).zzc = (q2) objI;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th13) {
                th = th13;
            }
        }
        if (objI2 != null) {
            c1Var2.getClass();
            ((f1) obj).zzc = (q2) objI2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final int h(f1 f1Var) {
        int i4;
        long jDoubleToLongBits;
        int i10;
        int iFloatToIntBits;
        int i11;
        int i12;
        int iHashCode = 0;
        for (int i13 = 0; i13 < this.f17081a.length; i13 += 3) {
            int i14 = i(i13);
            int iJ = j(i14);
            if (iJ <= 50 || iJ >= 69) {
                long j = i14 & 1048575;
                int iHashCode2 = 37;
                switch (iJ) {
                    case 0:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(v2.f17706c.k(j, f1Var));
                        byte[] bArr = n1.f17471a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 1:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(v2.f17706c.h(j, f1Var));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 2:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = v2.g(j, f1Var);
                        byte[] bArr2 = n1.f17471a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 3:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = v2.g(j, f1Var);
                        byte[] bArr3 = n1.f17471a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 4:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.e(f1Var, j);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 5:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = v2.g(j, f1Var);
                        byte[] bArr4 = n1.f17471a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 6:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.e(f1Var, j);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 7:
                        i4 = iHashCode * 53;
                        boolean zD = v2.f17706c.d(j, f1Var);
                        byte[] bArr5 = n1.f17471a;
                        i11 = zD ? 1231 : 1237;
                        iHashCode = i4 + i11;
                        break;
                    case 8:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ((String) v2.i(j, f1Var)).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 9:
                        i12 = iHashCode * 53;
                        Object objI = v2.i(j, f1Var);
                        if (objI != null) {
                            iHashCode2 = objI.hashCode();
                        }
                        iHashCode = i12 + iHashCode2;
                        break;
                    case 10:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.i(j, f1Var).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 11:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.e(f1Var, j);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 12:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.e(f1Var, j);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 13:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.e(f1Var, j);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 14:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = v2.g(j, f1Var);
                        byte[] bArr6 = n1.f17471a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 15:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.e(f1Var, j);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 16:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = v2.g(j, f1Var);
                        byte[] bArr7 = n1.f17471a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 17:
                        i12 = iHashCode * 53;
                        Object objI2 = v2.i(j, f1Var);
                        if (objI2 != null) {
                            iHashCode2 = objI2.hashCode();
                        }
                        iHashCode = i12 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    case 36:
                    case 37:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    case 44:
                    case 45:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.i(j, f1Var).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 50:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = v2.i(j, f1Var).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i15 = this.f17089i;
        while (true) {
            int[] iArr = this.f17087g;
            if (i15 >= iArr.length) {
                return f1Var.zzc.hashCode() + (iHashCode * 53);
            }
            int i16 = iArr[i15];
            if (!s(0, f1Var, i16)) {
                iHashCode = v2.i(i(i16) & 1048575, f1Var).hashCode() + (iHashCode * 53);
            }
            i15++;
        }
    }

    public final int i(int i4) {
        return this.f17081a[i4 + 1];
    }

    public final boolean o(f1 f1Var, f1 f1Var2, int i4) {
        return q(i4, f1Var) == q(i4, f1Var2);
    }

    public final boolean p(Object obj, int i4, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return q(i4, obj);
        }
        return (i11 & i12) != 0;
    }

    public final boolean q(int i4, Object obj) {
        int i10 = this.f17081a[i4 + 2];
        long j = i10 & 1048575;
        if (j == 1048575) {
            int i11 = i(i4);
            long j10 = i11 & 1048575;
            switch (j(i11)) {
                case 0:
                    if (Double.doubleToRawLongBits(v2.f17706c.k(j10, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(v2.f17706c.h(j10, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (v2.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (v2.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (v2.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (v2.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (v2.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return v2.f17706c.d(j10, obj);
                case 8:
                    Object objI = v2.i(j10, obj);
                    if (objI instanceof String) {
                        if (((String) objI).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objI instanceof r0)) {
                            throw new IllegalArgumentException();
                        }
                        if (r0.f17593b.equals(objI)) {
                            return false;
                        }
                    }
                case 9:
                    if (v2.i(j10, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (r0.f17593b.equals(v2.i(j10, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (v2.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (v2.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (v2.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (v2.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (v2.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (v2.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (v2.i(j10, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & v2.e(obj, j)) == 0) {
            return false;
        }
        return true;
    }

    public final void r(int i4, Object obj) {
        int i10 = this.f17081a[i4 + 2];
        long j = 1048575 & i10;
        if (j == 1048575) {
            return;
        }
        v2.f(obj, (1 << (i10 >>> 20)) | v2.e(obj, j), j);
    }

    public final boolean s(int i4, Object obj, int i10) {
        return v2.e(obj, (long) (this.f17081a[i10 + 2] & 1048575)) == i4;
    }

    public final void t(int i4, Object obj, int i10) {
        v2.f(obj, i4, this.f17081a[i10 + 2] & 1048575);
    }

    public final int u(int i4, int i10) {
        int[] iArr = this.f17081a;
        int length = (iArr.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int i13 = iArr[i12];
            if (i4 == i13) {
                return i12;
            }
            if (i4 < i13) {
                length = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
        }
        return -1;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38801. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int w(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.ads.ko1 r39) {
        /*
            Method dump skipped, instruction units count: 3880
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.c2.w(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.ko1):int");
    }

    public final void z(int i4, Object obj, Object obj2) {
        if (q(i4, obj2)) {
            int i10 = i(i4) & 1048575;
            Unsafe unsafe = f17080l;
            long j = i10;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                int i11 = this.f17081a[i4];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(s.f0.e(i11, 38) + string.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            k2 k2VarB = B(i4);
            if (!q(i4, obj)) {
                if (k(object)) {
                    f1 f1VarZza = k2VarB.zza();
                    k2VarB.b(f1VarZza, object);
                    unsafe.putObject(obj, j, f1VarZza);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                r(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!k(object2)) {
                f1 f1VarZza2 = k2VarB.zza();
                k2VarB.b(f1VarZza2, object2);
                unsafe.putObject(obj, j, f1VarZza2);
                object2 = f1VarZza2;
            }
            k2VarB.b(object2, object);
        }
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final f1 zza() {
        return ((f1) this.f17085e).i();
    }

    @Override // com.google.android.gms.internal.measurement.k2
    public final boolean zzl(Object obj) {
        int i4;
        int i10;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i11 < this.f17088h) {
            int i14 = this.f17087g[i11];
            int i15 = i(i14);
            int[] iArr = this.f17081a;
            int i16 = iArr[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i13) {
                if (i17 != 1048575) {
                    i12 = f17080l.getInt(obj, i17);
                }
                i10 = i12;
                i4 = i17;
            } else {
                i4 = i13;
                i10 = i12;
            }
            Object obj2 = obj;
            if ((268435456 & i15) == 0 || p(obj2, i14, i4, i10, i18)) {
                int iJ = j(i15);
                if (iJ != 9 && iJ != 17) {
                    if (iJ != 27) {
                        if (iJ == 60 || iJ == 68) {
                            if (!s(iArr[i14], obj2, i14) || B(i14).zzl(v2.i(i15 & 1048575, obj2))) {
                                i11++;
                                obj = obj2;
                                i13 = i4;
                                i12 = i10;
                            }
                        } else if (iJ != 49) {
                            if (iJ != 50) {
                                continue;
                            } else {
                                x1 x1Var = (x1) v2.i(i15 & 1048575, obj2);
                                if (!x1Var.isEmpty() && ((y2) ((w1) C(i14)).f17745a.f2796c).f17816a == z2.E) {
                                    k2 k2VarA = null;
                                    for (Object obj3 : x1Var.values()) {
                                        if (k2VarA == null) {
                                            k2VarA = h2.f17271c.a(obj3.getClass());
                                        }
                                        if (!k2VarA.zzl(obj3)) {
                                        }
                                    }
                                }
                            }
                            i11++;
                            obj = obj2;
                            i13 = i4;
                            i12 = i10;
                        }
                    }
                    List list = (List) v2.i(i15 & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        k2 k2VarB = B(i14);
                        for (int i19 = 0; i19 < list.size(); i19++) {
                            if (k2VarB.zzl(list.get(i19))) {
                            }
                        }
                    }
                    i11++;
                    obj = obj2;
                    i13 = i4;
                    i12 = i10;
                } else if (!p(obj2, i14, i4, i10, i18) || B(i14).zzl(v2.i(i15 & 1048575, obj2))) {
                    i11++;
                    obj = obj2;
                    i13 = i4;
                    i12 = i10;
                }
            }
            return false;
        }
        return true;
    }
}
