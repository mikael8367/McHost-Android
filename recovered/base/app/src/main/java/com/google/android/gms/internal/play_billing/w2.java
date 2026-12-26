package com.google.android.gms.internal.play_billing;

import cf.sj;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.ko1;
import com.google.protobuf.CodedOutputStream;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w2 implements c3 {
    public static final int[] j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Unsafe f18133k = p3.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f18134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f18135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o1 f18138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f18139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f18141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a2 f18142i;

    public w2(int[] iArr, Object[] objArr, int i4, int i10, o1 o1Var, int[] iArr2, int i11, int i12, a2 a2Var, a2 a2Var2) {
        this.f18134a = iArr;
        this.f18135b = objArr;
        this.f18136c = i4;
        this.f18137d = i10;
        this.f18139f = iArr2;
        this.f18140g = i11;
        this.f18141h = i12;
        this.f18142i = a2Var;
        this.f18138e = o1Var;
    }

    public static Field C(Class cls, String str) {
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
            StringBuilder sbL = a4.a.l("Field ", str, " for ", name, " not found. Known fields are ");
            sbL.append(string);
            throw new RuntimeException(sbL.toString(), e10);
        }
    }

    public static boolean o(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof c2) {
            return ((c2) obj).h();
        }
        return true;
    }

    public static final int q(byte[] bArr, int i4, int i10, u3 u3Var, Class cls, ko1 ko1Var) throws l2 {
        u3 u3Var2 = u3.f18112c;
        switch (u3Var.ordinal()) {
            case 0:
                int i11 = i4 + 8;
                ko1Var.f9897c = Double.valueOf(Double.longBitsToDouble(sj.K(bArr, i4)));
                return i11;
            case 1:
                int i12 = i4 + 4;
                ko1Var.f9897c = Float.valueOf(Float.intBitsToFloat(sj.y(bArr, i4)));
                return i12;
            case 2:
            case 3:
                int iG = sj.G(bArr, i4, ko1Var);
                ko1Var.f9897c = Long.valueOf(ko1Var.f9896b);
                return iG;
            case 4:
            case 12:
            case 13:
                int iD = sj.D(bArr, i4, ko1Var);
                ko1Var.f9897c = Integer.valueOf(ko1Var.f9895a);
                return iD;
            case 5:
            case 15:
                int i13 = i4 + 8;
                ko1Var.f9897c = Long.valueOf(sj.K(bArr, i4));
                return i13;
            case 6:
            case 14:
                int i14 = i4 + 4;
                ko1Var.f9897c = Integer.valueOf(sj.y(bArr, i4));
                return i14;
            case 7:
                int iG2 = sj.G(bArr, i4, ko1Var);
                ko1Var.f9897c = Boolean.valueOf(ko1Var.f9896b != 0);
                return iG2;
            case 8:
                return sj.B(bArr, i4, ko1Var);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                c3 c3VarA = z2.f18164c.a(cls);
                c2 c2VarZze = c3VarA.zze();
                int I = sj.I(c2VarZze, c3VarA, bArr, i4, i10, ko1Var);
                c3VarA.zzf(c2VarZze);
                ko1Var.f9897c = c2VarZze;
                return I;
            case 11:
                return sj.x(bArr, i4, ko1Var);
            case 16:
                int iD2 = sj.D(bArr, i4, ko1Var);
                ko1Var.f9897c = Integer.valueOf(ea.z.s(ko1Var.f9895a));
                return iD2;
            case 17:
                int iG3 = sj.G(bArr, i4, ko1Var);
                long j10 = ko1Var.f9896b;
                ko1Var.f9897c = Long.valueOf((j10 >>> 1) ^ (-(1 & j10)));
                return iG3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0369  */
    /* JADX WARN: Code duplicated, block: B:186:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:189:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d3  */
    public static w2 s(b3 b3Var, a2 a2Var, a2 a2Var2) {
        int i4;
        int iCharAt;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        char cCharAt;
        int i17;
        char cCharAt2;
        int i18;
        char cCharAt3;
        int i19;
        char cCharAt4;
        int i20;
        char cCharAt5;
        int i21;
        char cCharAt6;
        int i22;
        char cCharAt7;
        int i23;
        char cCharAt8;
        Object[] objArr;
        int i24;
        int i25;
        int i26;
        int iObjectFieldOffset;
        int i27;
        int i28;
        int i29;
        Field fieldC;
        char cCharAt9;
        int i30;
        int i31;
        int i32;
        int i33;
        Field fieldC2;
        Field fieldC3;
        int i34;
        char cCharAt10;
        int i35;
        int i36;
        char cCharAt11;
        int i37;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        if (!(b3Var instanceof b3)) {
            b3Var.getClass();
            throw new ClassCastException();
        }
        String str = b3Var.f17896b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i40 = 1;
            while (true) {
                i4 = i40 + 1;
                if (str.charAt(i40) < 55296) {
                    break;
                }
                i40 = i4;
            }
        } else {
            i4 = 1;
        }
        int i41 = i4 + 1;
        int iCharAt2 = str.charAt(i4);
        if (iCharAt2 >= 55296) {
            int i42 = iCharAt2 & 8191;
            int i43 = 13;
            while (true) {
                i39 = i41 + 1;
                cCharAt13 = str.charAt(i41);
                if (cCharAt13 < 55296) {
                    break;
                }
                i42 |= (cCharAt13 & 8191) << i43;
                i43 += 13;
                i41 = i39;
            }
            iCharAt2 = i42 | (cCharAt13 << i43);
            i41 = i39;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i14 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i15 = 0;
            iArr = j;
            i10 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = str.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i23 = i44 + 1;
                    cCharAt8 = str.charAt(i44);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt8 & 8191) << i46;
                    i46 += 13;
                    i44 = i23;
                }
                iCharAt3 = i45 | (cCharAt8 << i46);
                i44 = i23;
            }
            int i47 = i44 + 1;
            int iCharAt4 = str.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i22 = i47 + 1;
                    cCharAt7 = str.charAt(i47);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt7 & 8191) << i49;
                    i49 += 13;
                    i47 = i22;
                }
                iCharAt4 = i48 | (cCharAt7 << i49);
                i47 = i22;
            }
            int i50 = i47 + 1;
            int iCharAt5 = str.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i21 = i50 + 1;
                    cCharAt6 = str.charAt(i50);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt6 & 8191) << i52;
                    i52 += 13;
                    i50 = i21;
                }
                iCharAt5 = i51 | (cCharAt6 << i52);
                i50 = i21;
            }
            int i53 = i50 + 1;
            int iCharAt6 = str.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i20 = i53 + 1;
                    cCharAt5 = str.charAt(i53);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt5 & 8191) << i55;
                    i55 += 13;
                    i53 = i20;
                }
                iCharAt6 = i54 | (cCharAt5 << i55);
                i53 = i20;
            }
            int i56 = i53 + 1;
            iCharAt = str.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i19 = i56 + 1;
                    cCharAt4 = str.charAt(i56);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt4 & 8191) << i58;
                    i58 += 13;
                    i56 = i19;
                }
                iCharAt = i57 | (cCharAt4 << i58);
                i56 = i19;
            }
            int i59 = i56 + 1;
            int iCharAt7 = str.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i18 = i59 + 1;
                    cCharAt3 = str.charAt(i59);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt3 & 8191) << i61;
                    i61 += 13;
                    i59 = i18;
                }
                iCharAt7 = i60 | (cCharAt3 << i61);
                i59 = i18;
            }
            int i62 = i59 + 1;
            int iCharAt8 = str.charAt(i59);
            if (iCharAt8 >= 55296) {
                int i63 = iCharAt8 & 8191;
                int i64 = 13;
                while (true) {
                    i17 = i62 + 1;
                    cCharAt2 = str.charAt(i62);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt2 & 8191) << i64;
                    i64 += 13;
                    i62 = i17;
                }
                iCharAt8 = i63 | (cCharAt2 << i64);
                i62 = i17;
            }
            int i65 = i62 + 1;
            int iCharAt9 = str.charAt(i62);
            if (iCharAt9 >= 55296) {
                int i66 = iCharAt9 & 8191;
                int i67 = 13;
                while (true) {
                    i16 = i65 + 1;
                    cCharAt = str.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i66 |= (cCharAt & 8191) << i67;
                    i67 += 13;
                    i65 = i16;
                }
                iCharAt9 = i66 | (cCharAt << i67);
                i65 = i16;
            }
            int i68 = iCharAt3 + iCharAt3 + iCharAt4;
            i10 = iCharAt3;
            i41 = i65;
            iArr = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i69 = iCharAt7;
            i11 = iCharAt5;
            i12 = i69;
            i13 = iCharAt6;
            i14 = i68;
            i15 = iCharAt9;
        }
        Unsafe unsafe = f18133k;
        Object[] objArr2 = b3Var.f17897c;
        Class<?> cls = b3Var.f17895a.getClass();
        int i70 = i15 + i12;
        int i71 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i71];
        int i72 = i70;
        int i73 = i15;
        int i74 = 0;
        int i75 = 0;
        while (i41 < length) {
            int i76 = i41 + 1;
            int iCharAt10 = str.charAt(i41);
            int i77 = length;
            if (iCharAt10 >= 55296) {
                int i78 = iCharAt10 & 8191;
                int i79 = i76;
                int i80 = 13;
                while (true) {
                    i38 = i79 + 1;
                    cCharAt12 = str.charAt(i79);
                    objArr = objArr2;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i78 |= (cCharAt12 & 8191) << i80;
                    i80 += 13;
                    i79 = i38;
                    objArr2 = objArr;
                }
                iCharAt10 = i78 | (cCharAt12 << i80);
                i24 = i38;
            } else {
                objArr = objArr2;
                i24 = i76;
            }
            int i81 = i24 + 1;
            int iCharAt11 = str.charAt(i24);
            if (iCharAt11 >= 55296) {
                int i82 = iCharAt11 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i36 = i83 + 1;
                    cCharAt11 = str.charAt(i83);
                    i37 = i82;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i82 = i37 | ((cCharAt11 & 8191) << i84);
                    i84 += 13;
                    i83 = i36;
                }
                iCharAt11 = i37 | (cCharAt11 << i84);
                i25 = i36;
            } else {
                i25 = i81;
            }
            int i85 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i75] = i74;
                i75++;
            }
            int i86 = iCharAt11 & 255;
            Object[] objArr4 = objArr3;
            int i87 = iCharAt11 & 2048;
            if (i86 >= 51) {
                int i88 = i25 + 1;
                int iCharAt12 = str.charAt(i25);
                if (iCharAt12 >= 55296) {
                    int i89 = iCharAt12 & 8191;
                    int i90 = i88;
                    int i91 = 13;
                    while (true) {
                        i34 = i90 + 1;
                        cCharAt10 = str.charAt(i90);
                        i35 = i89;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i89 = i35 | ((cCharAt10 & 8191) << i91);
                        i91 += 13;
                        i90 = i34;
                    }
                    iCharAt12 = i35 | (cCharAt10 << i91);
                    i32 = i34;
                } else {
                    i32 = i88;
                }
                int i92 = iCharAt12;
                int i93 = i86 - 51;
                int i94 = i32;
                if (i93 == 9 || i93 == 17) {
                    objArr4[hc.p(i74, 3, 1)] = objArr[i14];
                    i33 = i87;
                    i14++;
                } else if (i93 != 12) {
                    i33 = i87;
                } else if (b3Var.a() == 1 || i87 != 0) {
                    objArr4[hc.p(i74, 3, 1)] = objArr[i14];
                    i14++;
                    i33 = i87;
                } else {
                    i33 = 0;
                }
                int i95 = i92 + i92;
                Object obj = objArr[i95];
                int i96 = i33;
                if (obj instanceof Field) {
                    fieldC2 = (Field) obj;
                } else {
                    fieldC2 = C(cls, (String) obj);
                    objArr[i95] = fieldC2;
                }
                i26 = i10;
                int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldC2);
                int i97 = i95 + 1;
                Object obj2 = objArr[i97];
                if (obj2 instanceof Field) {
                    fieldC3 = (Field) obj2;
                } else {
                    fieldC3 = C(cls, (String) obj2);
                    objArr[i97] = fieldC3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldC3);
                i70 = i70;
                i29 = iObjectFieldOffset2;
                i87 = i96;
                i27 = i94;
                i74 = i74;
                i28 = 0;
            } else {
                i26 = i10;
                int i98 = i14 + 1;
                Field fieldC4 = C(cls, (String) objArr[i14]);
                if (i86 == 9 || i86 == 17) {
                    objArr4[hc.p(i74, 3, 1)] = fieldC4.getType();
                } else {
                    if (i86 != 27) {
                        if (i86 == 49) {
                            i14 += 2;
                            i30 = 3;
                            i31 = 1;
                        } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                            i70 = i70;
                            if (b3Var.a() == 1 || i87 != 0) {
                                i14 += 2;
                                objArr4[hc.p(i74, 3, 1)] = objArr[i98];
                            } else {
                                i14 = i98;
                                i87 = 0;
                            }
                        } else if (i86 == 50) {
                            int i99 = i14 + 2;
                            i73++;
                            iArr[i73] = i74;
                            int i100 = i74 / 3;
                            int i101 = i100 + i100;
                            objArr4[i101] = objArr[i98];
                            if (i87 != 0) {
                                i14 += 3;
                                objArr4[i101 + 1] = objArr[i99];
                            } else {
                                i14 = i99;
                                i87 = 0;
                            }
                            i70 = i70;
                        }
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldC4);
                        iObjectFieldOffset = 1048575;
                        if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 || i86 > 17) {
                            i27 = i25;
                            i28 = 0;
                        } else {
                            int i102 = i25 + 1;
                            int iCharAt13 = str.charAt(i25);
                            if (iCharAt13 >= 55296) {
                                int i103 = iCharAt13 & 8191;
                                int i104 = 13;
                                while (true) {
                                    i27 = i102 + 1;
                                    cCharAt9 = str.charAt(i102);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i103 |= (cCharAt9 & 8191) << i104;
                                    i104 += 13;
                                    i102 = i27;
                                }
                                iCharAt13 = i103 | (cCharAt9 << i104);
                            } else {
                                i27 = i102;
                            }
                            int i105 = (iCharAt13 / 32) + i26 + i26;
                            Object obj3 = objArr[i105];
                            if (obj3 instanceof Field) {
                                fieldC = (Field) obj3;
                            } else {
                                fieldC = C(cls, (String) obj3);
                                objArr[i105] = fieldC;
                            }
                            i28 = iCharAt13 % 32;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldC);
                        }
                        if (i86 < 18 && i86 <= 49) {
                            iArr[i72] = iObjectFieldOffset3;
                            i72++;
                        }
                        i29 = iObjectFieldOffset3;
                    } else {
                        i30 = 3;
                        i31 = 1;
                        i14 += 2;
                    }
                    objArr4[hc.p(i74, i30, i31)] = objArr[i98];
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldC4);
                    iObjectFieldOffset = 1048575;
                    if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        i27 = i25;
                        i28 = 0;
                    } else {
                        i27 = i25;
                        i28 = 0;
                    }
                    if (i86 < 18) {
                    }
                    i29 = iObjectFieldOffset4;
                }
                i14 = i98;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldC4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    i27 = i25;
                    i28 = 0;
                } else {
                    i27 = i25;
                    i28 = 0;
                }
                if (i86 < 18) {
                }
                i29 = iObjectFieldOffset5;
            }
            int i106 = i74 + 1;
            iArr2[i74] = i85;
            int i107 = i74 + 2;
            String str2 = str;
            iArr2[i106] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i87 != 0 ? Integer.MIN_VALUE : 0) | (i86 << 20) | i29;
            iArr2[i107] = (i28 << 20) | iObjectFieldOffset;
            i74 += 3;
            i41 = i27;
            length = i77;
            objArr3 = objArr4;
            objArr2 = objArr;
            str = str2;
            i70 = i70;
            i10 = i26;
        }
        return new w2(iArr2, objArr3, i11, i13, b3Var.f17895a, iArr, i15, i70, a2Var, a2Var2);
    }

    public static int t(long j10, Object obj) {
        return ((Integer) p3.h(obj, j10)).intValue();
    }

    public static int v(int i4) {
        return (i4 >>> 20) & 255;
    }

    public static long x(long j10, Object obj) {
        return ((Long) p3.h(obj, j10)).longValue();
    }

    public final Object A(int i4, Object obj) {
        c3 c3VarZ = z(i4);
        int iW = w(i4) & 1048575;
        if (!m(i4, obj)) {
            return c3VarZ.zze();
        }
        Object object = f18133k.getObject(obj, iW);
        if (o(object)) {
            return object;
        }
        c2 c2VarZze = c3VarZ.zze();
        if (object != null) {
            c3VarZ.zzg(c2VarZze, object);
        }
        return c2VarZze;
    }

    public final Object B(int i4, Object obj, int i10) {
        c3 c3VarZ = z(i10);
        if (!p(i4, obj, i10)) {
            return c3VarZ.zze();
        }
        Object object = f18133k.getObject(obj, w(i10) & 1048575);
        if (o(object)) {
            return object;
        }
        c2 c2VarZze = c3VarZ.zze();
        if (object != null) {
            c3VarZ.zzg(c2VarZze, object);
        }
        return c2VarZze;
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final boolean a(Object obj) {
        int i4;
        int i10;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i12 < this.f18140g) {
            int i14 = this.f18139f[i12];
            int[] iArr = this.f18134a;
            int i15 = iArr[i14];
            int iW = w(i14);
            int i16 = iArr[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i13) {
                if (i17 != 1048575) {
                    i11 = f18133k.getInt(obj, i17);
                }
                i10 = i11;
                i4 = i17;
            } else {
                int i19 = i11;
                i4 = i13;
                i10 = i19;
            }
            if ((268435456 & iW) == 0 || n(obj, i14, i4, i10, i18)) {
                int iV = v(iW);
                if (iV != 9 && iV != 17) {
                    if (iV != 27) {
                        if (iV == 60 || iV == 68) {
                            if (!p(i15, obj, i14) || z(i14).a(p3.h(obj, iW & 1048575))) {
                                i12++;
                                i13 = i4;
                                i11 = i10;
                            }
                        } else if (iV != 49) {
                            if (iV != 50) {
                                continue;
                            } else {
                                r2 r2Var = (r2) p3.h(obj, iW & 1048575);
                                if (r2Var.isEmpty()) {
                                    continue;
                                } else {
                                    int i20 = i14 / 3;
                                    if (((u3) ((q2) this.f18135b[i20 + i20]).f18082a.f2796c).f18116a == v3.E) {
                                        c3 c3VarA = null;
                                        for (Object obj2 : r2Var.values()) {
                                            if (c3VarA == null) {
                                                c3VarA = z2.f18164c.a(obj2.getClass());
                                            }
                                            if (!c3VarA.a(obj2)) {
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            i12++;
                            i13 = i4;
                            i11 = i10;
                        }
                    }
                    List list = (List) p3.h(obj, iW & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        c3 c3VarZ = z(i14);
                        for (int i21 = 0; i21 < list.size(); i21++) {
                            if (c3VarZ.a(list.get(i21))) {
                            }
                        }
                    }
                    i12++;
                    i13 = i4;
                    i11 = i10;
                } else if (!n(obj, i14, i4, i10, i18) || z(i14).a(p3.h(obj, iW & 1048575))) {
                    i12++;
                    i13 = i4;
                    i11 = i10;
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final void b(Object obj, byte[] bArr, int i4, int i10, ko1 ko1Var) {
        r(obj, bArr, i4, i10, 0, ko1Var);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0372  */
    /* JADX WARN: Code duplicated, block: B:132:0x0380  */
    /* JADX WARN: Code duplicated, block: B:133:0x0391  */
    /* JADX WARN: Code duplicated, block: B:134:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:140:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:141:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:142:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:143:0x03de  */
    /* JADX WARN: Code duplicated, block: B:145:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:147:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:148:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:149:0x0402  */
    /* JADX WARN: Code duplicated, block: B:150:0x0409  */
    /* JADX WARN: Code duplicated, block: B:152:0x040d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0418  */
    /* JADX WARN: Code duplicated, block: B:154:0x0423  */
    /* JADX WARN: Code duplicated, block: B:155:0x042b  */
    /* JADX WARN: Code duplicated, block: B:156:0x0432  */
    /* JADX WARN: Code duplicated, block: B:157:0x0439  */
    /* JADX WARN: Code duplicated, block: B:158:0x0445  */
    /* JADX WARN: Code duplicated, block: B:159:0x0450  */
    /* JADX WARN: Code duplicated, block: B:160:0x045b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0462  */
    /* JADX WARN: Code duplicated, block: B:216:0x0678 A[PHI: r21 r22
      0x0678: PHI (r21v21 int) = (r21v3 int), (r21v4 int), (r21v10 int), (r21v12 int), (r21v13 int), (r21v14 int), (r21v18 int), (r21v22 int) binds: [B:271:0x0820, B:267:0x0800, B:250:0x0780, B:236:0x0717, B:232:0x06f7, B:228:0x06d9, B:221:0x0699, B:215:0x0676] A[DONT_GENERATE, DONT_INLINE]
      0x0678: PHI (r22v20 int) = (r22v3 int), (r22v4 int), (r22v10 int), (r22v12 int), (r22v13 int), (r22v14 int), (r22v17 int), (r22v21 int) binds: [B:271:0x0820, B:267:0x0800, B:250:0x0780, B:236:0x0717, B:232:0x06f7, B:228:0x06d9, B:221:0x0699, B:215:0x0676] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:261:0x07c2 A[PHI: r21 r22
      0x07c2: PHI (r21v8 int) = (r21v2 int), (r21v9 int) binds: [B:275:0x0840, B:260:0x07c0] A[DONT_GENERATE, DONT_INLINE]
      0x07c2: PHI (r22v8 int) = (r22v2 int), (r22v9 int) binds: [B:275:0x0840, B:260:0x07c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:343:0x037a A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.c3
    public final int c(o1 o1Var) {
        int i4;
        int iF;
        int iG;
        int i10;
        int i11;
        int iC;
        int i12;
        int i13;
        int i14;
        int iF2;
        int size;
        int iO;
        int iF3;
        int iF4;
        int iF5;
        int iC2;
        int iA;
        int iG2;
        int iB;
        int iF6;
        int i15;
        int iF7;
        int iG3;
        int iB2;
        int iF8;
        int iF9;
        int iG4;
        Unsafe unsafe = f18133k;
        int i16 = 1048575;
        int i17 = 1048575;
        int i18 = 0;
        int i19 = 0;
        int iB3 = 0;
        while (true) {
            int[] iArr = this.f18134a;
            if (i18 >= iArr.length) {
                return ((c2) o1Var).zzc.a() + iB3;
            }
            int iW = w(i18);
            int iV = v(iW);
            int i20 = iArr[i18];
            int i21 = iArr[i18 + 2];
            int i22 = i21 & i16;
            int i23 = 1;
            if (iV <= 17) {
                if (i22 != i17) {
                    i19 = i22 == i16 ? 0 : unsafe.getInt(o1Var, i22);
                    i17 = i22;
                }
                i4 = 1 << (i21 >>> 20);
            } else {
                i4 = 0;
            }
            int i24 = iW & i16;
            if (iV >= z1.f18159b.f18163a) {
                z1.f18160c.getClass();
            }
            long j10 = i24;
            char c10 = '?';
            int i25 = 4;
            int i26 = 8;
            switch (iV) {
                case 0:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        iB3 = hc.B(i20 << 3, 8, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 1:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        iB3 = hc.B(i20 << 3, 4, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 2:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        long j11 = unsafe.getLong(o1Var, j10);
                        iF = u1.F(i20 << 3);
                        iG = u1.G(j11);
                        i10 = iG + iF;
                        iB3 += i10;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 3:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        long j12 = unsafe.getLong(o1Var, j10);
                        iF = u1.F(i20 << 3);
                        iG = u1.G(j12);
                        i10 = iG + iF;
                        iB3 += i10;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 4:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        long j13 = unsafe.getInt(o1Var, j10);
                        iF = u1.F(i20 << 3);
                        iG = u1.G(j13);
                        i10 = iG + iF;
                        iB3 += i10;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 5:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        iB3 = hc.B(i20 << 3, 8, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 6:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        iB3 = hc.B(i20 << 3, 4, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 7:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        iB3 = hc.B(i20 << 3, 1, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 8:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        int i27 = i20 << 3;
                        Object object = unsafe.getObject(o1Var, j10);
                        if (object instanceof s1) {
                            int iF10 = u1.F(i27);
                            int iE = ((s1) object).e();
                            iB3 = hc.A(iE, iE, iF10, iB3);
                        } else {
                            int iF11 = u1.F(i27);
                            int iB4 = r3.b((String) object);
                            iB3 = hc.A(iB4, iB4, iF11, iB3);
                        }
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 9:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        Object object2 = unsafe.getObject(o1Var, j10);
                        c3 c3VarZ = z(i18);
                        a2 a2Var = d3.f17972a;
                        int iF12 = u1.F(i20 << 3);
                        int iC3 = ((o1) object2).c(c3VarZ);
                        iB3 = hc.A(iC3, iC3, iF12, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 10:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        s1 s1Var = (s1) unsafe.getObject(o1Var, j10);
                        int iF13 = u1.F(i20 << 3);
                        int iE2 = s1Var.e();
                        iB3 = hc.A(iE2, iE2, iF13, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 11:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        iB3 = hc.B(unsafe.getInt(o1Var, j10), u1.F(i20 << 3), iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 12:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        long j14 = unsafe.getInt(o1Var, j10);
                        iF = u1.F(i20 << 3);
                        iG = u1.G(j14);
                        i10 = iG + iF;
                        iB3 += i10;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 13:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        iB3 = hc.B(i20 << 3, 4, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 14:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        iB3 = hc.B(i20 << 3, 8, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 15:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        int i28 = unsafe.getInt(o1Var, j10);
                        iB3 = hc.B((i28 >> 31) ^ (i28 + i28), u1.F(i20 << 3), iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 16:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        long j15 = unsafe.getLong(o1Var, j10);
                        iF = u1.F(i20 << 3);
                        iG = u1.G((j15 >> 63) ^ (j15 + j15));
                        i10 = iG + iF;
                        iB3 += i10;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 17:
                    if (n(o1Var, i18, i17, i19, i4)) {
                        o1 o1Var2 = (o1) unsafe.getObject(o1Var, j10);
                        c3 c3VarZ2 = z(i18);
                        a2 a2Var2 = d3.f17972a;
                        int iF14 = u1.F(i20 << 3);
                        i11 = iF14 + iF14;
                        iC = o1Var2.c(c3VarZ2);
                        i10 = iC + i11;
                        iB3 += i10;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 18:
                    i12 = d3.i(i20, (List) unsafe.getObject(o1Var, j10));
                    iB3 += i12;
                    i17 = i17;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 19:
                    i12 = d3.h(i20, (List) unsafe.getObject(o1Var, j10));
                    iB3 += i12;
                    i17 = i17;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 20:
                    i13 = i17;
                    i14 = i19;
                    List list = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var3 = d3.f17972a;
                    if (list.size() == 0) {
                        iF2 = 0;
                    } else {
                        iF2 = (u1.F(i20 << 3) * list.size()) + d3.k(list);
                    }
                    iB3 += iF2;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 21:
                    i13 = i17;
                    i14 = i19;
                    List list2 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var4 = d3.f17972a;
                    size = list2.size();
                    if (size == 0) {
                        iF4 = 0;
                    } else {
                        iO = d3.o(list2);
                        iF3 = u1.F(i20 << 3);
                        iF4 = (iF3 * size) + iO;
                    }
                    iB3 += iF4;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 22:
                    i13 = i17;
                    i14 = i19;
                    List list3 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var5 = d3.f17972a;
                    size = list3.size();
                    if (size == 0) {
                        iF4 = 0;
                    } else {
                        iO = d3.j(list3);
                        iF3 = u1.F(i20 << 3);
                        iF4 = (iF3 * size) + iO;
                    }
                    iB3 += iF4;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 23:
                    i12 = d3.i(i20, (List) unsafe.getObject(o1Var, j10));
                    iB3 += i12;
                    i17 = i17;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 24:
                    i12 = d3.h(i20, (List) unsafe.getObject(o1Var, j10));
                    iB3 += i12;
                    i17 = i17;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 25:
                    i13 = i17;
                    i14 = i19;
                    List list4 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var6 = d3.f17972a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iF2 = 0;
                    } else {
                        iF2 = (u1.F(i20 << 3) + 1) * size2;
                    }
                    iB3 += iF2;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 26:
                    i13 = i17;
                    i14 = i19;
                    List list5 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var7 = d3.f17972a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iF4 = 0;
                    } else {
                        iF4 = u1.F(i20 << 3) * size3;
                        for (int i29 = 0; i29 < size3; i29++) {
                            Object obj = list5.get(i29);
                            if (obj instanceof s1) {
                                int iE3 = ((s1) obj).e();
                                iF4 = hc.B(iE3, iE3, iF4);
                            } else {
                                int iB5 = r3.b((String) obj);
                                iF4 = hc.B(iB5, iB5, iF4);
                            }
                        }
                    }
                    iB3 += iF4;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 27:
                    i13 = i17;
                    i14 = i19;
                    List list6 = (List) unsafe.getObject(o1Var, j10);
                    c3 c3VarZ3 = z(i18);
                    a2 a2Var8 = d3.f17972a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iF5 = 0;
                    } else {
                        iF5 = u1.F(i20 << 3) * size4;
                        for (int i30 = 0; i30 < size4; i30++) {
                            int iC4 = ((o1) list6.get(i30)).c(c3VarZ3);
                            iF5 = hc.B(iC4, iC4, iF5);
                        }
                    }
                    iB3 += iF5;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 28:
                    i13 = i17;
                    i14 = i19;
                    List list7 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var9 = d3.f17972a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iF4 = 0;
                    } else {
                        iF4 = u1.F(i20 << 3) * size5;
                        for (int i31 = 0; i31 < list7.size(); i31++) {
                            int iE4 = ((s1) list7.get(i31)).e();
                            iF4 = hc.B(iE4, iE4, iF4);
                        }
                    }
                    iB3 += iF4;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 29:
                    i13 = i17;
                    i14 = i19;
                    List list8 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var10 = d3.f17972a;
                    size = list8.size();
                    if (size == 0) {
                        iF4 = 0;
                    } else {
                        iO = d3.n(list8);
                        iF3 = u1.F(i20 << 3);
                        iF4 = (iF3 * size) + iO;
                    }
                    iB3 += iF4;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 30:
                    i13 = i17;
                    i14 = i19;
                    List list9 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var11 = d3.f17972a;
                    size = list9.size();
                    if (size == 0) {
                        iF4 = 0;
                    } else {
                        iO = d3.g(list9);
                        iF3 = u1.F(i20 << 3);
                        iF4 = (iF3 * size) + iO;
                    }
                    iB3 += iF4;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 31:
                    i12 = d3.h(i20, (List) unsafe.getObject(o1Var, j10));
                    iB3 += i12;
                    i17 = i17;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 32:
                    i12 = d3.i(i20, (List) unsafe.getObject(o1Var, j10));
                    iB3 += i12;
                    i17 = i17;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 33:
                    i13 = i17;
                    i14 = i19;
                    List list10 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var12 = d3.f17972a;
                    size = list10.size();
                    if (size == 0) {
                        iF4 = 0;
                    } else {
                        iO = d3.l(list10);
                        iF3 = u1.F(i20 << 3);
                        iF4 = (iF3 * size) + iO;
                    }
                    iB3 += iF4;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 34:
                    i13 = i17;
                    i14 = i19;
                    List list11 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var13 = d3.f17972a;
                    size = list11.size();
                    if (size == 0) {
                        iF4 = 0;
                    } else {
                        iO = d3.m(list11);
                        iF3 = u1.F(i20 << 3);
                        iF4 = (iF3 * size) + iO;
                    }
                    iB3 += iF4;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    i13 = i17;
                    i14 = i19;
                    List list12 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var14 = d3.f17972a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        iB3 = hc.A(size6, u1.F(i20 << 3), size6, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 36:
                    i13 = i17;
                    i14 = i19;
                    List list13 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var15 = d3.f17972a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        iB3 = hc.A(size7, u1.F(i20 << 3), size7, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 37:
                    i13 = i17;
                    i14 = i19;
                    int iK = d3.k((List) unsafe.getObject(o1Var, j10));
                    if (iK > 0) {
                        iB3 = hc.A(iK, u1.F(i20 << 3), iK, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    i13 = i17;
                    i14 = i19;
                    int iO2 = d3.o((List) unsafe.getObject(o1Var, j10));
                    if (iO2 > 0) {
                        iB3 = hc.A(iO2, u1.F(i20 << 3), iO2, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 39:
                    i13 = i17;
                    i14 = i19;
                    int iJ = d3.j((List) unsafe.getObject(o1Var, j10));
                    if (iJ > 0) {
                        iB3 = hc.A(iJ, u1.F(i20 << 3), iJ, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 40:
                    i13 = i17;
                    i14 = i19;
                    List list14 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var16 = d3.f17972a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        iB3 = hc.A(size8, u1.F(i20 << 3), size8, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 41:
                    i13 = i17;
                    i14 = i19;
                    List list15 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var17 = d3.f17972a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        iB3 = hc.A(size9, u1.F(i20 << 3), size9, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 42:
                    i13 = i17;
                    i14 = i19;
                    List list16 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var18 = d3.f17972a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        iB3 = hc.A(size10, u1.F(i20 << 3), size10, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    i13 = i17;
                    i14 = i19;
                    int iN = d3.n((List) unsafe.getObject(o1Var, j10));
                    if (iN > 0) {
                        iB3 = hc.A(iN, u1.F(i20 << 3), iN, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 44:
                    i13 = i17;
                    i14 = i19;
                    int iG5 = d3.g((List) unsafe.getObject(o1Var, j10));
                    if (iG5 > 0) {
                        iB3 = hc.A(iG5, u1.F(i20 << 3), iG5, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 45:
                    i13 = i17;
                    i14 = i19;
                    List list17 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var19 = d3.f17972a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        iB3 = hc.A(size11, u1.F(i20 << 3), size11, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    i13 = i17;
                    i14 = i19;
                    List list18 = (List) unsafe.getObject(o1Var, j10);
                    a2 a2Var20 = d3.f17972a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        iB3 = hc.A(size12, u1.F(i20 << 3), size12, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    i13 = i17;
                    i14 = i19;
                    int iL = d3.l((List) unsafe.getObject(o1Var, j10));
                    if (iL > 0) {
                        iB3 = hc.A(iL, u1.F(i20 << 3), iL, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    i13 = i17;
                    i14 = i19;
                    int iM = d3.m((List) unsafe.getObject(o1Var, j10));
                    if (iM > 0) {
                        iB3 = hc.A(iM, u1.F(i20 << 3), iM, iB3);
                    }
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    i13 = i17;
                    i14 = i19;
                    List list19 = (List) unsafe.getObject(o1Var, j10);
                    c3 c3VarZ4 = z(i18);
                    a2 a2Var21 = d3.f17972a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        iC2 = 0;
                    } else {
                        iC2 = 0;
                        for (int i32 = 0; i32 < size13; i32++) {
                            o1 o1Var3 = (o1) list19.get(i32);
                            int iF15 = u1.F(i20 << 3);
                            iC2 += o1Var3.c(c3VarZ4) + iF15 + iF15;
                        }
                    }
                    iB3 += iC2;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case 50:
                    int i33 = i18 / 3;
                    r2 r2Var = (r2) unsafe.getObject(o1Var, j10);
                    q2 q2Var = (q2) this.f18135b[i33 + i33];
                    if (r2Var.isEmpty()) {
                        iA = 0;
                    } else {
                        iA = 0;
                        for (Map.Entry entry : r2Var.entrySet()) {
                            char c11 = c10;
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i34 = i23;
                            bf.x0 x0Var = q2Var.f18082a;
                            int i35 = i25;
                            int iF16 = u1.F(i20 << 3);
                            int i36 = i26;
                            u3 u3Var = (u3) x0Var.f2795b;
                            u3 u3Var2 = (u3) x0Var.f2796c;
                            int i37 = y1.f18149c;
                            int iF17 = u1.F(i36);
                            int i38 = i17;
                            u3 u3Var3 = u3.f18113d;
                            if (u3Var == u3Var3) {
                                iF17 += iF17;
                            }
                            v3 v3Var = v3.f18123a;
                            int i39 = i19;
                            switch (u3Var.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    iG2 = i36;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i40 = iG3 + iF7 + i15;
                                            iA = hc.A(i40, i40, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i41 = iG3 + iF7 + i15;
                                            iA = hc.A(i41, i41, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i42 = iG3 + iF7 + i15;
                                            iA = hc.A(i42, i42, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i43 = iG3 + iF7 + i15;
                                            iA = hc.A(i43, i43, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i44 = iG3 + iF7 + i15;
                                            iA = hc.A(i44, i44, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i45 = iG3 + iF7 + i15;
                                            iA = hc.A(i45, i45, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i46 = iG3 + iF7 + i15;
                                            iA = hc.A(i46, i46, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i47 = iG3 + iF7 + i15;
                                            iA = hc.A(i47, i47, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i48 = iG3 + iF7 + i15;
                                            iA = hc.A(i48, i48, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i49 = iG3 + iF7 + i15;
                                            iA = hc.A(i49, i49, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i410 = iG3 + iF7 + i15;
                                            iA = hc.A(i410, i410, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411 = iG3 + iF7 + i15;
                                            iA = hc.A(i411, i411, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i412 = iG3 + iF7 + i15;
                                            iA = hc.A(i412, i412, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i413 = iG3 + iF7 + i15;
                                            iA = hc.A(i413, i413, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i414 = iG3 + iF7 + i15;
                                            iA = hc.A(i414, i414, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i415 = iG3 + iF7 + i15;
                                            iA = hc.A(i415, i415, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue >> 31) ^ (iIntValue + iIntValue));
                                            int i416 = iG3 + iF7 + i15;
                                            iA = hc.A(i416, i416, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue >> c11) ^ (jLongValue + jLongValue));
                                            int i417 = iG3 + iF7 + i15;
                                            iA = hc.A(i417, i417, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 1:
                                    ((Float) key).getClass();
                                    iG2 = i35;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i418 = iG3 + iF7 + i15;
                                            iA = hc.A(i418, i418, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i419 = iG3 + iF7 + i15;
                                            iA = hc.A(i419, i419, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4110, i4110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111, i4111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i4112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4112, i4112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4113, i4113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4114, i4114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i4115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4115, i4115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4116, i4116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i4117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4117, i4117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i4118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4118, i4118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4119, i4119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i41110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41110, i41110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i41111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111, i41111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41112, i41112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41113, i41113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
                                            int i41114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41114, i41114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue2 >> c11) ^ (jLongValue2 + jLongValue2));
                                            int i41115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41115, i41115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 2:
                                    q2Var = q2Var;
                                    iG2 = u1.G(((Long) key).longValue());
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i41116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41116, i41116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i41117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41117, i41117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41118, i41118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41119, i41119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i411110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411110, i411110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111, i411111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411112, i411112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i411113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411113, i411113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411114, i411114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i411115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411115, i411115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i411116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411116, i411116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411117, i411117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i411118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411118, i411118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i411119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411119, i411119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111110, i4111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111, i4111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                                            int i4111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111112, i4111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue3 >> c11) ^ (jLongValue3 + jLongValue3));
                                            int i4111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111113, i4111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 3:
                                    q2Var = q2Var;
                                    iG2 = u1.G(((Long) key).longValue());
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i4111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111114, i4111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i4111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111115, i4111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111116, i4111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111117, i4111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i4111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111118, i4111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111119, i4111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111110, i41111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i41111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111, i41111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111112, i41111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i41111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111113, i41111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i41111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111114, i41111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111115, i41111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i41111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111116, i41111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i41111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111117, i41111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111118, i41111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111119, i41111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue4 >> 31) ^ (iIntValue4 + iIntValue4));
                                            int i411111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111110, i411111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue4 >> c11) ^ (jLongValue4 + jLongValue4));
                                            int i411111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111, i411111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 4:
                                    q2Var = q2Var;
                                    iG2 = u1.G(((Integer) key).intValue());
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i411111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111112, i411111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i411111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111113, i411111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i411111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111114, i411111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i411111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111115, i411111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i411111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111116, i411111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111117, i411111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111118, i411111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i411111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111119, i411111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111110, i4111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i4111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111, i4111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i4111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111112, i4111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111113, i4111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i4111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111114, i4111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i4111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111115, i4111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111116, i4111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111117, i4111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue5 >> 31) ^ (iIntValue5 + iIntValue5));
                                            int i4111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111118, i4111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue5 >> c11) ^ (jLongValue5 + jLongValue5));
                                            int i4111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111119, i4111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    iG2 = i36;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i41111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111110, i41111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i41111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111, i41111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111112, i41111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111113, i41111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i41111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111114, i41111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111115, i41111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111116, i41111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i41111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111117, i41111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111118, i41111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i41111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111119, i41111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i411111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111110, i411111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111, i411111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i411111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111112, i411111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i411111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111113, i411111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111114, i411111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111115, i411111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue6 >> 31) ^ (iIntValue6 + iIntValue6));
                                            int i411111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111116, i411111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue6 >> c11) ^ (jLongValue6 + jLongValue6));
                                            int i411111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111117, i411111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    iG2 = i35;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i411111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111118, i411111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i411111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111119, i411111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111110, i4111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111, i4111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i4111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111112, i4111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111113, i4111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111114, i4111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i4111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111115, i4111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111116, i4111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i4111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111117, i4111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i4111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111118, i4111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111119, i4111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i41111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111110, i41111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i41111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111, i41111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111112, i41111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111113, i41111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue7 >> 31) ^ (iIntValue7 + iIntValue7));
                                            int i41111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111114, i41111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue7 >> c11) ^ (jLongValue7 + jLongValue7));
                                            int i41111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111115, i41111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 7:
                                    q2Var = q2Var;
                                    ((Boolean) key).getClass();
                                    iG2 = i34;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i41111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111116, i41111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i41111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111117, i41111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111118, i41111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111119, i41111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i411111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111110, i411111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111, i411111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111112, i411111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i411111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111113, i411111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111114, i411111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i411111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111115, i411111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i411111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111116, i411111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111117, i411111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i411111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111118, i411111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i411111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111119, i411111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111110, i4111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111, i4111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue8 >> 31) ^ (iIntValue8 + iIntValue8));
                                            int i4111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111112, i4111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue8 >> c11) ^ (jLongValue8 + jLongValue8));
                                            int i4111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111113, i4111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 8:
                                    q2Var = q2Var;
                                    if (key instanceof s1) {
                                        iB = ((s1) key).e();
                                        iF6 = u1.F(iB);
                                    } else {
                                        iB = r3.b((String) key);
                                        iF6 = u1.F(iB);
                                    }
                                    iG2 = iB + iF6;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111114, i4111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111115, i4111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111116, i4111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111117, i4111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i4111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111118, i4111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111119, i4111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111110, i41111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i41111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111, i41111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111112, i41111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i41111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111113, i41111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i41111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111114, i41111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111115, i41111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i41111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111116, i41111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i41111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111117, i41111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111118, i41111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111119, i41111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue9 >> 31) ^ (iIntValue9 + iIntValue9));
                                            int i411111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111110, i411111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue9 >> c11) ^ (jLongValue9 + jLongValue9));
                                            int i411111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111, i411111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 9:
                                    q2Var = q2Var;
                                    iG2 = ((o1) key).d();
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111112, i411111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111113, i411111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i411111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111114, i411111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i411111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111115, i411111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i411111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111116, i411111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111117, i411111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111118, i411111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i411111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111119, i411111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111110, i4111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i4111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111, i4111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111112, i4111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111113, i4111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i4111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111114, i4111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i4111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111115, i4111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111116, i4111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111117, i4111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue10 >> 31) ^ (iIntValue10 + iIntValue10));
                                            int i4111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111118, i4111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue10 >> c11) ^ (jLongValue10 + jLongValue10));
                                            int i4111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111119, i4111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 10:
                                    q2Var = q2Var;
                                    iB = ((o1) key).d();
                                    iF6 = u1.F(iB);
                                    iG2 = iB + iF6;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111110, i41111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111, i41111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111112, i41111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111113, i41111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i41111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111114, i41111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111115, i41111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111116, i41111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i41111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111117, i41111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111118, i41111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i41111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111119, i41111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111110, i411111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111, i411111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i411111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111112, i411111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i411111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111113, i411111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111114, i411111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111115, i411111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue11 >> 31) ^ (iIntValue11 + iIntValue11));
                                            int i411111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111116, i411111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue11 >> c11) ^ (jLongValue11 + jLongValue11));
                                            int i411111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111117, i411111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 11:
                                    q2Var = q2Var;
                                    if (key instanceof s1) {
                                        iB = ((s1) key).e();
                                        iF6 = u1.F(iB);
                                    } else {
                                        iB = ((byte[]) key).length;
                                        iF6 = u1.F(iB);
                                    }
                                    iG2 = iB + iF6;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111118, i411111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111119, i411111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111110, i4111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111, i4111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i4111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111112, i4111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111113, i4111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111114, i4111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i4111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111115, i4111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111116, i4111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i4111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111117, i4111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111118, i4111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111119, i4111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i41111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111110, i41111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i41111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111, i41111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111112, i41111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111113, i41111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue12 >> 31) ^ (iIntValue12 + iIntValue12));
                                            int i41111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111114, i41111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue12 >> c11) ^ (jLongValue12 + jLongValue12));
                                            int i41111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111115, i41111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 12:
                                    q2Var = q2Var;
                                    iG2 = u1.F(((Integer) key).intValue());
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111116, i41111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111117, i41111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111118, i41111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111119, i41111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i411111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111110, i411111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111, i411111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111112, i411111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i411111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111113, i411111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111114, i411111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i411111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111115, i411111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111116, i411111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111117, i411111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i411111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111118, i411111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i411111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111119, i411111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111110, i4111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111, i4111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue13 >> 31) ^ (iIntValue13 + iIntValue13));
                                            int i4111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111112, i4111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue13 >> c11) ^ (jLongValue13 + jLongValue13));
                                            int i4111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111113, i4111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 13:
                                    if (key instanceof e2) {
                                        q2Var = q2Var;
                                        iG2 = u1.G(((e2) key).zza());
                                    } else {
                                        q2Var = q2Var;
                                        iG2 = u1.G(((Integer) key).intValue());
                                    }
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111114, i4111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111115, i4111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111116, i4111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111117, i4111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i4111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111118, i4111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111119, i4111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111110, i41111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i41111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111, i41111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111112, i41111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i41111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111113, i41111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i41111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111114, i41111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111115, i41111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i41111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111116, i41111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i41111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111117, i41111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111118, i41111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111119, i41111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue14 >> 31) ^ (iIntValue14 + iIntValue14));
                                            int i411111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111110, i411111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue14 >> c11) ^ (jLongValue14 + jLongValue14));
                                            int i411111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111, i411111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iG2 = i35;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111112, i411111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111113, i411111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i411111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111114, i411111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i411111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111115, i411111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i411111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111116, i411111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111117, i411111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111118, i411111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i411111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111119, i411111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111110, i4111111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i4111111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111, i4111111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111112, i4111111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111113, i4111111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i4111111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111114, i4111111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i4111111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111115, i4111111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111116, i4111111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111117, i4111111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue15 >> 31) ^ (iIntValue15 + iIntValue15));
                                            int i4111111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111118, i4111111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue15 >> c11) ^ (jLongValue15 + jLongValue15));
                                            int i4111111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111119, i4111111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iG2 = i36;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111110, i41111111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111, i41111111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111112, i41111111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111113, i41111111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i41111111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111114, i41111111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111115, i41111111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111116, i41111111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i41111111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111117, i41111111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i41111111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111118, i41111111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i41111111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111119, i41111111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111110, i411111111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111, i411111111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i411111111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111112, i411111111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i411111111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111113, i411111111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111114, i411111111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111115, i411111111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue16 >> 31) ^ (iIntValue16 + iIntValue16));
                                            int i411111111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111116, i411111111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue16 >> c11) ^ (jLongValue16 + jLongValue16));
                                            int i411111111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111117, i411111111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    iG2 = u1.F((iIntValue17 >> 31) ^ (iIntValue17 + iIntValue17));
                                    q2Var = q2Var;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111118, i411111111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111119, i411111111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111110, i4111111111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i4111111111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111111, i4111111111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i4111111111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111112, i4111111111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111113, i4111111111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111114, i4111111111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i4111111111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111115, i4111111111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111116, i4111111111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i4111111111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111117, i4111111111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111118, i4111111111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i4111111111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111119, i4111111111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i41111111111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111110, i41111111111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i41111111111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111111, i41111111111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111112, i41111111111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111113, i41111111111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue18 >> 31) ^ (iIntValue18 + iIntValue18));
                                            int i41111111111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111114, i41111111111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue17 >> c11) ^ (jLongValue17 + jLongValue17));
                                            int i41111111111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111115, i41111111111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    iG2 = u1.G((jLongValue18 + jLongValue18) ^ (jLongValue18 >> c11));
                                    q2Var = q2Var;
                                    i15 = iG2 + iF17;
                                    iF7 = u1.F(16);
                                    if (u3Var2 == u3Var3) {
                                        iF7 += iF7;
                                    }
                                    switch (u3Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG3 = i36;
                                            int i41111111111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111116, i41111111111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG3 = i35;
                                            int i41111111111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111117, i41111111111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 2:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111118, i41111111111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 3:
                                            iG3 = u1.G(((Long) value).longValue());
                                            int i41111111111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i41111111111111111111111111111119, i41111111111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 4:
                                            iG3 = u1.G(((Integer) value).intValue());
                                            int i411111111111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111110, i411111111111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i411111111111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111111, i411111111111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i411111111111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111112, i411111111111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG3 = i34;
                                            int i411111111111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111113, i411111111111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111111111111114 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111114, i411111111111111111111111111111114, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 9:
                                            iG3 = ((o1) value).d();
                                            int i411111111111111111111111111111115 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111115, i411111111111111111111111111111115, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF8 = u1.F(iB2);
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111111111111116 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111116, i411111111111111111111111111111116, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF8 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF8 = u1.F(iB2);
                                            }
                                            iG3 = iB2 + iF8;
                                            int i411111111111111111111111111111117 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111117, i411111111111111111111111111111117, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 12:
                                            iG3 = u1.F(((Integer) value).intValue());
                                            int i411111111111111111111111111111118 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111118, i411111111111111111111111111111118, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG3 = u1.G(((e2) value).zza());
                                            } else {
                                                iG3 = u1.G(((Integer) value).intValue());
                                            }
                                            int i411111111111111111111111111111119 = iG3 + iF7 + i15;
                                            iA = hc.A(i411111111111111111111111111111119, i411111111111111111111111111111119, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG3 = i35;
                                            int i4111111111111111111111111111111110 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111111110, i4111111111111111111111111111111110, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG3 = i36;
                                            int i4111111111111111111111111111111111 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111111111, i4111111111111111111111111111111111, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            iG3 = u1.F((iIntValue19 >> 31) ^ (iIntValue19 + iIntValue19));
                                            int i4111111111111111111111111111111112 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111111112, i4111111111111111111111111111111112, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            iG3 = u1.G((jLongValue19 >> c11) ^ (jLongValue19 + jLongValue19));
                                            int i4111111111111111111111111111111113 = iG3 + iF7 + i15;
                                            iA = hc.A(i4111111111111111111111111111111113, i4111111111111111111111111111111113, iF16, iA);
                                            c10 = c11;
                                            i23 = i34;
                                            i26 = i36;
                                            i25 = i35;
                                            i17 = i38;
                                            i19 = i39;
                                            q2Var = q2Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                default:
                                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                            }
                        }
                    }
                    i13 = i17;
                    i14 = i19;
                    iB3 += iA;
                    i17 = i13;
                    i19 = i14;
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (p(i20, o1Var, i18)) {
                        iB3 = hc.B(i20 << 3, 8, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (p(i20, o1Var, i18)) {
                        iB3 = hc.B(i20 << 3, 4, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (p(i20, o1Var, i18)) {
                        long jX = x(j10, o1Var);
                        iF9 = u1.F(i20 << 3);
                        iG4 = u1.G(jX);
                        iB3 += iG4 + iF9;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (p(i20, o1Var, i18)) {
                        long jX2 = x(j10, o1Var);
                        iF9 = u1.F(i20 << 3);
                        iG4 = u1.G(jX2);
                        iB3 += iG4 + iF9;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (p(i20, o1Var, i18)) {
                        long jT = t(j10, o1Var);
                        iF9 = u1.F(i20 << 3);
                        iG4 = u1.G(jT);
                        iB3 += iG4 + iF9;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (p(i20, o1Var, i18)) {
                        iB3 = hc.B(i20 << 3, 8, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (p(i20, o1Var, i18)) {
                        iB3 = hc.B(i20 << 3, 4, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (p(i20, o1Var, i18)) {
                        iB3 = hc.B(i20 << 3, 1, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (p(i20, o1Var, i18)) {
                        int i50 = i20 << 3;
                        Object object3 = unsafe.getObject(o1Var, j10);
                        if (object3 instanceof s1) {
                            int iF18 = u1.F(i50);
                            int iE5 = ((s1) object3).e();
                            iB3 = hc.A(iE5, iE5, iF18, iB3);
                        } else {
                            int iF19 = u1.F(i50);
                            int iB6 = r3.b((String) object3);
                            iB3 = hc.A(iB6, iB6, iF19, iB3);
                        }
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (p(i20, o1Var, i18)) {
                        Object object4 = unsafe.getObject(o1Var, j10);
                        c3 c3VarZ5 = z(i18);
                        a2 a2Var22 = d3.f17972a;
                        int iF20 = u1.F(i20 << 3);
                        int iC5 = ((o1) object4).c(c3VarZ5);
                        iB3 = hc.A(iC5, iC5, iF20, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (p(i20, o1Var, i18)) {
                        s1 s1Var2 = (s1) unsafe.getObject(o1Var, j10);
                        int iF21 = u1.F(i20 << 3);
                        int iE6 = s1Var2.e();
                        iB3 = hc.A(iE6, iE6, iF21, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (p(i20, o1Var, i18)) {
                        iB3 = hc.B(t(j10, o1Var), u1.F(i20 << 3), iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (p(i20, o1Var, i18)) {
                        long jT2 = t(j10, o1Var);
                        iF9 = u1.F(i20 << 3);
                        iG4 = u1.G(jT2);
                        iB3 += iG4 + iF9;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (p(i20, o1Var, i18)) {
                        iB3 = hc.B(i20 << 3, 4, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (p(i20, o1Var, i18)) {
                        iB3 = hc.B(i20 << 3, 8, iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (p(i20, o1Var, i18)) {
                        int iT = t(j10, o1Var);
                        iB3 = hc.B((iT >> 31) ^ (iT + iT), u1.F(i20 << 3), iB3);
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (p(i20, o1Var, i18)) {
                        long jX3 = x(j10, o1Var);
                        iF9 = u1.F(i20 << 3);
                        iG4 = u1.G((jX3 >> 63) ^ (jX3 + jX3));
                        iB3 += iG4 + iF9;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (p(i20, o1Var, i18)) {
                        o1 o1Var4 = (o1) unsafe.getObject(o1Var, j10);
                        c3 c3VarZ6 = z(i18);
                        a2 a2Var23 = d3.f17972a;
                        int iF22 = u1.F(i20 << 3);
                        i11 = iF22 + iF22;
                        iC = o1Var4.c(c3VarZ6);
                        i10 = iC + i11;
                        iB3 += i10;
                    }
                    i18 += 3;
                    i16 = 1048575;
                    break;
                default:
                    i18 += 3;
                    i16 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:120:0x0357  */
    /* JADX WARN: Code duplicated, block: B:125:0x0365  */
    /* JADX WARN: Code duplicated, block: B:126:0x0377  */
    /* JADX WARN: Code duplicated, block: B:127:0x0388  */
    /* JADX WARN: Code duplicated, block: B:129:0x0391  */
    /* JADX WARN: Code duplicated, block: B:131:0x0399  */
    /* JADX WARN: Code duplicated, block: B:133:0x039d  */
    /* JADX WARN: Code duplicated, block: B:134:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:135:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:138:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:140:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:141:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:145:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:146:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:147:0x0408  */
    /* JADX WARN: Code duplicated, block: B:148:0x040f  */
    /* JADX WARN: Code duplicated, block: B:149:0x0415  */
    /* JADX WARN: Code duplicated, block: B:150:0x041c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0428  */
    /* JADX WARN: Code duplicated, block: B:152:0x0433  */
    /* JADX WARN: Code duplicated, block: B:153:0x043e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0445  */
    /* JADX WARN: Code duplicated, block: B:281:0x035f A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.c3
    public final void d(Object obj, p2 p2Var) throws androidx.datastore.preferences.protobuf.l {
        int i4;
        int i10;
        int i11;
        boolean z2;
        int iG;
        int iB;
        int iF;
        int iF2;
        int i12;
        int iF3;
        int iG2;
        int iB2;
        int iF4;
        u1 u1Var = (u1) p2Var.f18072a;
        Unsafe unsafe = f18133k;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int[] iArr = this.f18134a;
            if (i15 >= iArr.length) {
                ((c2) obj).zzc.d(p2Var);
                return;
            }
            int iW = w(i15);
            int iV = v(iW);
            int i17 = iArr[i15];
            if (iV <= 17) {
                int i18 = iArr[i15 + 2];
                int i19 = i18 & i13;
                if (i19 != i14) {
                    i16 = i19 == i13 ? 0 : unsafe.getInt(obj, i19);
                    i14 = i19;
                }
                i4 = 1 << (i18 >>> 20);
            } else {
                i4 = 0;
            }
            long j10 = iW & i13;
            int i20 = 2;
            switch (iV) {
                case 0:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.v(i17, Double.doubleToRawLongBits(p3.f18075c.a(obj, j10)));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 1:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.t(i17, Float.floatToRawIntBits(p3.f18075c.b(obj, j10)));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 2:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.D(i17, unsafe.getLong(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 3:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.D(i17, unsafe.getLong(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 4:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.x(i17, unsafe.getInt(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 5:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.v(i17, unsafe.getLong(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 6:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.t(i17, unsafe.getInt(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 7:
                    if (n(obj, i15, i14, i16, i4)) {
                        boolean zG = p3.f18075c.g(obj, j10);
                        u1Var.C(i17 << 3);
                        u1Var.r(zG ? (byte) 1 : (byte) 0);
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 8:
                    if (n(obj, i15, i14, i16, i4)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            u1Var.C((i17 << 3) | 2);
                            u1Var.z((String) object);
                        } else {
                            s1 s1Var = (s1) object;
                            u1Var.C((i17 << 3) | 2);
                            u1Var.C(s1Var.e());
                            s1Var.g(u1Var);
                        }
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 9:
                    if (n(obj, i15, i14, i16, i4)) {
                        p2Var.a(i17, unsafe.getObject(obj, j10), z(i15));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 10:
                    if (n(obj, i15, i14, i16, i4)) {
                        s1 s1Var2 = (s1) unsafe.getObject(obj, j10);
                        u1Var.C((i17 << 3) | 2);
                        u1Var.C(s1Var2.e());
                        s1Var2.g(u1Var);
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 11:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.B(i17, unsafe.getInt(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 12:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.x(i17, unsafe.getInt(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 13:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.t(i17, unsafe.getInt(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 14:
                    if (n(obj, i15, i14, i16, i4)) {
                        u1Var.v(i17, unsafe.getLong(obj, j10));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 15:
                    if (n(obj, i15, i14, i16, i4)) {
                        int i21 = unsafe.getInt(obj, j10);
                        u1Var.B(i17, (i21 >> 31) ^ (i21 + i21));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 16:
                    if (n(obj, i15, i14, i16, i4)) {
                        long j11 = unsafe.getLong(obj, j10);
                        u1Var.D(i17, (j11 >> 63) ^ (j11 + j11));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 17:
                    if (n(obj, i15, i14, i16, i4)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        u1Var.A(i17, 3);
                        z(i15).d((o1) object2, p2Var);
                        u1Var.A(i17, 4);
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 18:
                    i14 = i14;
                    i16 = i16;
                    d3.r(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 19:
                    i14 = i14;
                    i16 = i16;
                    d3.v(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 20:
                    i14 = i14;
                    i16 = i16;
                    d3.x(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 21:
                    i14 = i14;
                    i16 = i16;
                    d3.e(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 22:
                    i14 = i14;
                    i16 = i16;
                    d3.w(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 23:
                    i14 = i14;
                    i16 = i16;
                    d3.u(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 24:
                    i14 = i14;
                    i16 = i16;
                    d3.t(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 25:
                    i14 = i14;
                    i16 = i16;
                    d3.q(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 26:
                    i10 = i14;
                    i11 = i16;
                    int i22 = iArr[i15];
                    List list = (List) unsafe.getObject(obj, j10);
                    a2 a2Var = d3.f17972a;
                    if (list != null && !list.isEmpty()) {
                        for (int i23 = 0; i23 < list.size(); i23++) {
                            String str = (String) list.get(i23);
                            u1Var.C((i22 << 3) | 2);
                            u1Var.z(str);
                        }
                    }
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 27:
                    i10 = i14;
                    i11 = i16;
                    int i24 = iArr[i15];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    c3 c3VarZ = z(i15);
                    a2 a2Var2 = d3.f17972a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i25 = 0; i25 < list2.size(); i25++) {
                            p2Var.a(i24, list2.get(i25), c3VarZ);
                        }
                    }
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 28:
                    i10 = i14;
                    i11 = i16;
                    int i26 = iArr[i15];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    a2 a2Var3 = d3.f17972a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i27 = 0; i27 < list3.size(); i27++) {
                            s1 s1Var3 = (s1) list3.get(i27);
                            u1Var.C((i26 << 3) | 2);
                            u1Var.C(s1Var3.e());
                            s1Var3.g(u1Var);
                        }
                    }
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 29:
                    z2 = false;
                    d3.d(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 30:
                    z2 = false;
                    d3.s(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 31:
                    z2 = false;
                    d3.y(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 32:
                    z2 = false;
                    d3.a(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 33:
                    z2 = false;
                    d3.b(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 34:
                    z2 = false;
                    d3.c(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, false);
                    i16 = i16;
                    i14 = i14;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    i10 = i14;
                    i11 = i16;
                    d3.r(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 36:
                    i10 = i14;
                    i11 = i16;
                    d3.v(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 37:
                    i10 = i14;
                    i11 = i16;
                    d3.x(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    i10 = i14;
                    i11 = i16;
                    d3.e(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 39:
                    i10 = i14;
                    i11 = i16;
                    d3.w(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 40:
                    i10 = i14;
                    i11 = i16;
                    d3.u(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 41:
                    i10 = i14;
                    i11 = i16;
                    d3.t(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 42:
                    i10 = i14;
                    i11 = i16;
                    d3.q(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    i10 = i14;
                    i11 = i16;
                    d3.d(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 44:
                    i10 = i14;
                    i11 = i16;
                    d3.s(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 45:
                    i10 = i14;
                    i11 = i16;
                    d3.y(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    i10 = i14;
                    i11 = i16;
                    d3.a(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    i10 = i14;
                    i11 = i16;
                    d3.b(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    i10 = i14;
                    i11 = i16;
                    d3.c(iArr[i15], (List) unsafe.getObject(obj, j10), p2Var, true);
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    i10 = i14;
                    i11 = i16;
                    int i28 = iArr[i15];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    c3 c3VarZ2 = z(i15);
                    a2 a2Var4 = d3.f17972a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i29 = 0; i29 < list4.size(); i29++) {
                            o1 o1Var = (o1) list4.get(i29);
                            u1Var.A(i28, 3);
                            c3VarZ2.d(o1Var, p2Var);
                            u1Var.A(i28, 4);
                        }
                    }
                    i16 = i11;
                    i14 = i10;
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j10);
                    if (object3 != null) {
                        int i30 = i15 / 3;
                        bf.x0 x0Var = ((q2) this.f18135b[i30 + i30]).f18082a;
                        u3 u3Var = (u3) x0Var.f2796c;
                        u3 u3Var2 = (u3) x0Var.f2795b;
                        Iterator it = ((r2) object3).entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            u1Var.A(i17, i20);
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i31 = y1.f18149c;
                            int iF5 = u1.F(8);
                            u3 u3Var3 = u3.f18113d;
                            if (u3Var2 == u3Var3) {
                                iF5 += iF5;
                            }
                            v3 v3Var = v3.f18123a;
                            int i32 = i14;
                            switch (u3Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    iG = 8;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key2);
                                            y1.b(u1Var, u3Var, 2, value2);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key3 = entry.getKey();
                                            Object value3 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key3);
                                            y1.b(u1Var, u3Var, 2, value3);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key4 = entry.getKey();
                                            Object value4 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key4);
                                            y1.b(u1Var, u3Var, 2, value4);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key5 = entry.getKey();
                                            Object value5 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key5);
                                            y1.b(u1Var, u3Var, 2, value5);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key6 = entry.getKey();
                                            Object value6 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key6);
                                            y1.b(u1Var, u3Var, 2, value6);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key7 = entry.getKey();
                                            Object value7 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key7);
                                            y1.b(u1Var, u3Var, 2, value7);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key8 = entry.getKey();
                                            Object value8 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key8);
                                            y1.b(u1Var, u3Var, 2, value8);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key9 = entry.getKey();
                                            Object value9 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key9);
                                            y1.b(u1Var, u3Var, 2, value9);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key10 = entry.getKey();
                                            Object value10 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key10);
                                            y1.b(u1Var, u3Var, 2, value10);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11 = entry.getKey();
                                            Object value11 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11);
                                            y1.b(u1Var, u3Var, 2, value11);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key12 = entry.getKey();
                                            Object value12 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key12);
                                            y1.b(u1Var, u3Var, 2, value12);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key13 = entry.getKey();
                                            Object value13 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key13);
                                            y1.b(u1Var, u3Var, 2, value13);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key14 = entry.getKey();
                                            Object value14 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key14);
                                            y1.b(u1Var, u3Var, 2, value14);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key15 = entry.getKey();
                                            Object value15 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key15);
                                            y1.b(u1Var, u3Var, 2, value15);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key16 = entry.getKey();
                                            Object value16 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key16);
                                            y1.b(u1Var, u3Var, 2, value16);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key17 = entry.getKey();
                                            Object value17 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key17);
                                            y1.b(u1Var, u3Var, 2, value17);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue >> 31) ^ (iIntValue + iIntValue));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key18 = entry.getKey();
                                            Object value18 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key18);
                                            y1.b(u1Var, u3Var, 2, value18);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue + jLongValue) ^ (jLongValue >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key19 = entry.getKey();
                                            Object value19 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key19);
                                            y1.b(u1Var, u3Var, 2, value19);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 1:
                                    ((Float) key).getClass();
                                    iG = 4;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key110 = entry.getKey();
                                            Object value110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key110);
                                            y1.b(u1Var, u3Var, 2, value110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111 = entry.getKey();
                                            Object value111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111);
                                            y1.b(u1Var, u3Var, 2, value111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key112 = entry.getKey();
                                            Object value112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key112);
                                            y1.b(u1Var, u3Var, 2, value112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key113 = entry.getKey();
                                            Object value113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key113);
                                            y1.b(u1Var, u3Var, 2, value113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key114 = entry.getKey();
                                            Object value114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key114);
                                            y1.b(u1Var, u3Var, 2, value114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key115 = entry.getKey();
                                            Object value115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key115);
                                            y1.b(u1Var, u3Var, 2, value115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key116 = entry.getKey();
                                            Object value116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key116);
                                            y1.b(u1Var, u3Var, 2, value116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key117 = entry.getKey();
                                            Object value117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key117);
                                            y1.b(u1Var, u3Var, 2, value117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key118 = entry.getKey();
                                            Object value118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key118);
                                            y1.b(u1Var, u3Var, 2, value118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key119 = entry.getKey();
                                            Object value119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key119);
                                            y1.b(u1Var, u3Var, 2, value119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1110 = entry.getKey();
                                            Object value1110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1110);
                                            y1.b(u1Var, u3Var, 2, value1110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111 = entry.getKey();
                                            Object value1111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111);
                                            y1.b(u1Var, u3Var, 2, value1111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1112 = entry.getKey();
                                            Object value1112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1112);
                                            y1.b(u1Var, u3Var, 2, value1112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1113 = entry.getKey();
                                            Object value1113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1113);
                                            y1.b(u1Var, u3Var, 2, value1113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1114 = entry.getKey();
                                            Object value1114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1114);
                                            y1.b(u1Var, u3Var, 2, value1114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1115 = entry.getKey();
                                            Object value1115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1115);
                                            y1.b(u1Var, u3Var, 2, value1115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1116 = entry.getKey();
                                            Object value1116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1116);
                                            y1.b(u1Var, u3Var, 2, value1116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue2 + jLongValue2) ^ (jLongValue2 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1117 = entry.getKey();
                                            Object value1117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1117);
                                            y1.b(u1Var, u3Var, 2, value1117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 2:
                                    i16 = i16;
                                    it = it;
                                    iG = u1.G(((Long) key).longValue());
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1118 = entry.getKey();
                                            Object value1118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1118);
                                            y1.b(u1Var, u3Var, 2, value1118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1119 = entry.getKey();
                                            Object value1119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1119);
                                            y1.b(u1Var, u3Var, 2, value1119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11110 = entry.getKey();
                                            Object value11110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11110);
                                            y1.b(u1Var, u3Var, 2, value11110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111 = entry.getKey();
                                            Object value11111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111);
                                            y1.b(u1Var, u3Var, 2, value11111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11112 = entry.getKey();
                                            Object value11112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11112);
                                            y1.b(u1Var, u3Var, 2, value11112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11113 = entry.getKey();
                                            Object value11113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11113);
                                            y1.b(u1Var, u3Var, 2, value11113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11114 = entry.getKey();
                                            Object value11114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11114);
                                            y1.b(u1Var, u3Var, 2, value11114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11115 = entry.getKey();
                                            Object value11115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11115);
                                            y1.b(u1Var, u3Var, 2, value11115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11116 = entry.getKey();
                                            Object value11116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11116);
                                            y1.b(u1Var, u3Var, 2, value11116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11117 = entry.getKey();
                                            Object value11117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11117);
                                            y1.b(u1Var, u3Var, 2, value11117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11118 = entry.getKey();
                                            Object value11118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11118);
                                            y1.b(u1Var, u3Var, 2, value11118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11119 = entry.getKey();
                                            Object value11119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11119);
                                            y1.b(u1Var, u3Var, 2, value11119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111110 = entry.getKey();
                                            Object value111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111110);
                                            y1.b(u1Var, u3Var, 2, value111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111 = entry.getKey();
                                            Object value111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111);
                                            y1.b(u1Var, u3Var, 2, value111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111112 = entry.getKey();
                                            Object value111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111112);
                                            y1.b(u1Var, u3Var, 2, value111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111113 = entry.getKey();
                                            Object value111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111113);
                                            y1.b(u1Var, u3Var, 2, value111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111114 = entry.getKey();
                                            Object value111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111114);
                                            y1.b(u1Var, u3Var, 2, value111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue3 + jLongValue3) ^ (jLongValue3 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111115 = entry.getKey();
                                            Object value111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111115);
                                            y1.b(u1Var, u3Var, 2, value111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 3:
                                    i16 = i16;
                                    it = it;
                                    iG = u1.G(((Long) key).longValue());
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111116 = entry.getKey();
                                            Object value111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111116);
                                            y1.b(u1Var, u3Var, 2, value111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111117 = entry.getKey();
                                            Object value111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111117);
                                            y1.b(u1Var, u3Var, 2, value111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111118 = entry.getKey();
                                            Object value111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111118);
                                            y1.b(u1Var, u3Var, 2, value111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111119 = entry.getKey();
                                            Object value111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111119);
                                            y1.b(u1Var, u3Var, 2, value111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111110 = entry.getKey();
                                            Object value1111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111110);
                                            y1.b(u1Var, u3Var, 2, value1111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111 = entry.getKey();
                                            Object value1111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111);
                                            y1.b(u1Var, u3Var, 2, value1111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111112 = entry.getKey();
                                            Object value1111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111112);
                                            y1.b(u1Var, u3Var, 2, value1111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111113 = entry.getKey();
                                            Object value1111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111113);
                                            y1.b(u1Var, u3Var, 2, value1111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111114 = entry.getKey();
                                            Object value1111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111114);
                                            y1.b(u1Var, u3Var, 2, value1111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111115 = entry.getKey();
                                            Object value1111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111115);
                                            y1.b(u1Var, u3Var, 2, value1111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111116 = entry.getKey();
                                            Object value1111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111116);
                                            y1.b(u1Var, u3Var, 2, value1111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111117 = entry.getKey();
                                            Object value1111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111117);
                                            y1.b(u1Var, u3Var, 2, value1111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111118 = entry.getKey();
                                            Object value1111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111118);
                                            y1.b(u1Var, u3Var, 2, value1111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111119 = entry.getKey();
                                            Object value1111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111119);
                                            y1.b(u1Var, u3Var, 2, value1111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111110 = entry.getKey();
                                            Object value11111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111110);
                                            y1.b(u1Var, u3Var, 2, value11111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111 = entry.getKey();
                                            Object value11111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111);
                                            y1.b(u1Var, u3Var, 2, value11111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue4 >> 31) ^ (iIntValue4 + iIntValue4));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111112 = entry.getKey();
                                            Object value11111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111112);
                                            y1.b(u1Var, u3Var, 2, value11111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue4 + jLongValue4) ^ (jLongValue4 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111113 = entry.getKey();
                                            Object value11111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111113);
                                            y1.b(u1Var, u3Var, 2, value11111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 4:
                                    i16 = i16;
                                    it = it;
                                    iG = u1.G(((Integer) key).intValue());
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111114 = entry.getKey();
                                            Object value11111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111114);
                                            y1.b(u1Var, u3Var, 2, value11111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111115 = entry.getKey();
                                            Object value11111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111115);
                                            y1.b(u1Var, u3Var, 2, value11111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111116 = entry.getKey();
                                            Object value11111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111116);
                                            y1.b(u1Var, u3Var, 2, value11111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111117 = entry.getKey();
                                            Object value11111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111117);
                                            y1.b(u1Var, u3Var, 2, value11111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111118 = entry.getKey();
                                            Object value11111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111118);
                                            y1.b(u1Var, u3Var, 2, value11111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111119 = entry.getKey();
                                            Object value11111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111119);
                                            y1.b(u1Var, u3Var, 2, value11111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111110 = entry.getKey();
                                            Object value111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111110);
                                            y1.b(u1Var, u3Var, 2, value111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111 = entry.getKey();
                                            Object value111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111112 = entry.getKey();
                                            Object value111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111112);
                                            y1.b(u1Var, u3Var, 2, value111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111113 = entry.getKey();
                                            Object value111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111113);
                                            y1.b(u1Var, u3Var, 2, value111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111114 = entry.getKey();
                                            Object value111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111114);
                                            y1.b(u1Var, u3Var, 2, value111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111115 = entry.getKey();
                                            Object value111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111115);
                                            y1.b(u1Var, u3Var, 2, value111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111116 = entry.getKey();
                                            Object value111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111116);
                                            y1.b(u1Var, u3Var, 2, value111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111117 = entry.getKey();
                                            Object value111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111117);
                                            y1.b(u1Var, u3Var, 2, value111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111118 = entry.getKey();
                                            Object value111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111118);
                                            y1.b(u1Var, u3Var, 2, value111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111119 = entry.getKey();
                                            Object value111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111119);
                                            y1.b(u1Var, u3Var, 2, value111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue5 >> 31) ^ (iIntValue5 + iIntValue5));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111110 = entry.getKey();
                                            Object value1111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111110);
                                            y1.b(u1Var, u3Var, 2, value1111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue5 + jLongValue5) ^ (jLongValue5 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111 = entry.getKey();
                                            Object value1111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111);
                                            y1.b(u1Var, u3Var, 2, value1111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    iG = 8;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111112 = entry.getKey();
                                            Object value1111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111112);
                                            y1.b(u1Var, u3Var, 2, value1111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111113 = entry.getKey();
                                            Object value1111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111113);
                                            y1.b(u1Var, u3Var, 2, value1111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111114 = entry.getKey();
                                            Object value1111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111114);
                                            y1.b(u1Var, u3Var, 2, value1111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111115 = entry.getKey();
                                            Object value1111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111115);
                                            y1.b(u1Var, u3Var, 2, value1111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111116 = entry.getKey();
                                            Object value1111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111116);
                                            y1.b(u1Var, u3Var, 2, value1111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111117 = entry.getKey();
                                            Object value1111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111117);
                                            y1.b(u1Var, u3Var, 2, value1111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111118 = entry.getKey();
                                            Object value1111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111118);
                                            y1.b(u1Var, u3Var, 2, value1111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111119 = entry.getKey();
                                            Object value1111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111119);
                                            y1.b(u1Var, u3Var, 2, value1111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111110 = entry.getKey();
                                            Object value11111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111110);
                                            y1.b(u1Var, u3Var, 2, value11111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111 = entry.getKey();
                                            Object value11111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111);
                                            y1.b(u1Var, u3Var, 2, value11111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111112 = entry.getKey();
                                            Object value11111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111112);
                                            y1.b(u1Var, u3Var, 2, value11111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111113 = entry.getKey();
                                            Object value11111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111113);
                                            y1.b(u1Var, u3Var, 2, value11111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111114 = entry.getKey();
                                            Object value11111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111114);
                                            y1.b(u1Var, u3Var, 2, value11111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111115 = entry.getKey();
                                            Object value11111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111115);
                                            y1.b(u1Var, u3Var, 2, value11111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111116 = entry.getKey();
                                            Object value11111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111116);
                                            y1.b(u1Var, u3Var, 2, value11111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111117 = entry.getKey();
                                            Object value11111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111117);
                                            y1.b(u1Var, u3Var, 2, value11111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue6 >> 31) ^ (iIntValue6 + iIntValue6));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111118 = entry.getKey();
                                            Object value11111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111118);
                                            y1.b(u1Var, u3Var, 2, value11111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue6 + jLongValue6) ^ (jLongValue6 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111119 = entry.getKey();
                                            Object value11111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111119);
                                            y1.b(u1Var, u3Var, 2, value11111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    iG = 4;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111110 = entry.getKey();
                                            Object value111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111110);
                                            y1.b(u1Var, u3Var, 2, value111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111 = entry.getKey();
                                            Object value111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111112 = entry.getKey();
                                            Object value111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111112);
                                            y1.b(u1Var, u3Var, 2, value111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111113 = entry.getKey();
                                            Object value111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111113);
                                            y1.b(u1Var, u3Var, 2, value111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111114 = entry.getKey();
                                            Object value111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111114);
                                            y1.b(u1Var, u3Var, 2, value111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111115 = entry.getKey();
                                            Object value111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111115);
                                            y1.b(u1Var, u3Var, 2, value111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111116 = entry.getKey();
                                            Object value111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111116);
                                            y1.b(u1Var, u3Var, 2, value111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111117 = entry.getKey();
                                            Object value111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111117);
                                            y1.b(u1Var, u3Var, 2, value111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111118 = entry.getKey();
                                            Object value111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111118);
                                            y1.b(u1Var, u3Var, 2, value111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111119 = entry.getKey();
                                            Object value111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111119);
                                            y1.b(u1Var, u3Var, 2, value111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111110 = entry.getKey();
                                            Object value1111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111110);
                                            y1.b(u1Var, u3Var, 2, value1111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111 = entry.getKey();
                                            Object value1111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111);
                                            y1.b(u1Var, u3Var, 2, value1111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111112 = entry.getKey();
                                            Object value1111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111112);
                                            y1.b(u1Var, u3Var, 2, value1111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111113 = entry.getKey();
                                            Object value1111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111113);
                                            y1.b(u1Var, u3Var, 2, value1111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111114 = entry.getKey();
                                            Object value1111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111114);
                                            y1.b(u1Var, u3Var, 2, value1111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111115 = entry.getKey();
                                            Object value1111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111115);
                                            y1.b(u1Var, u3Var, 2, value1111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue7 >> 31) ^ (iIntValue7 + iIntValue7));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111116 = entry.getKey();
                                            Object value1111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111116);
                                            y1.b(u1Var, u3Var, 2, value1111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue7 + jLongValue7) ^ (jLongValue7 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111117 = entry.getKey();
                                            Object value1111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111117);
                                            y1.b(u1Var, u3Var, 2, value1111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 7:
                                    i16 = i16;
                                    it = it;
                                    ((Boolean) key).getClass();
                                    iG = 1;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111118 = entry.getKey();
                                            Object value1111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111118);
                                            y1.b(u1Var, u3Var, 2, value1111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111119 = entry.getKey();
                                            Object value1111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111119);
                                            y1.b(u1Var, u3Var, 2, value1111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111110 = entry.getKey();
                                            Object value11111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111110);
                                            y1.b(u1Var, u3Var, 2, value11111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111 = entry.getKey();
                                            Object value11111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111);
                                            y1.b(u1Var, u3Var, 2, value11111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111112 = entry.getKey();
                                            Object value11111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111112);
                                            y1.b(u1Var, u3Var, 2, value11111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111113 = entry.getKey();
                                            Object value11111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111113);
                                            y1.b(u1Var, u3Var, 2, value11111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111114 = entry.getKey();
                                            Object value11111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111114);
                                            y1.b(u1Var, u3Var, 2, value11111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111115 = entry.getKey();
                                            Object value11111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111115);
                                            y1.b(u1Var, u3Var, 2, value11111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111116 = entry.getKey();
                                            Object value11111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111116);
                                            y1.b(u1Var, u3Var, 2, value11111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111117 = entry.getKey();
                                            Object value11111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111117);
                                            y1.b(u1Var, u3Var, 2, value11111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111118 = entry.getKey();
                                            Object value11111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111118);
                                            y1.b(u1Var, u3Var, 2, value11111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111119 = entry.getKey();
                                            Object value11111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111119);
                                            y1.b(u1Var, u3Var, 2, value11111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111110 = entry.getKey();
                                            Object value111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111110);
                                            y1.b(u1Var, u3Var, 2, value111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111 = entry.getKey();
                                            Object value111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111112 = entry.getKey();
                                            Object value111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111112);
                                            y1.b(u1Var, u3Var, 2, value111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111113 = entry.getKey();
                                            Object value111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111113);
                                            y1.b(u1Var, u3Var, 2, value111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue8 >> 31) ^ (iIntValue8 + iIntValue8));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111114 = entry.getKey();
                                            Object value111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111114);
                                            y1.b(u1Var, u3Var, 2, value111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue8 + jLongValue8) ^ (jLongValue8 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111115 = entry.getKey();
                                            Object value111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111115);
                                            y1.b(u1Var, u3Var, 2, value111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 8:
                                    i16 = i16;
                                    it = it;
                                    if (key instanceof s1) {
                                        iB = ((s1) key).e();
                                        iF = u1.F(iB);
                                    } else {
                                        iB = r3.b((String) key);
                                        iF = u1.F(iB);
                                    }
                                    iG = iB + iF;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111116 = entry.getKey();
                                            Object value111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111116);
                                            y1.b(u1Var, u3Var, 2, value111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111117 = entry.getKey();
                                            Object value111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111117);
                                            y1.b(u1Var, u3Var, 2, value111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111118 = entry.getKey();
                                            Object value111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111118);
                                            y1.b(u1Var, u3Var, 2, value111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111119 = entry.getKey();
                                            Object value111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111119);
                                            y1.b(u1Var, u3Var, 2, value111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111110 = entry.getKey();
                                            Object value1111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111110);
                                            y1.b(u1Var, u3Var, 2, value1111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111 = entry.getKey();
                                            Object value1111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111112 = entry.getKey();
                                            Object value1111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111112);
                                            y1.b(u1Var, u3Var, 2, value1111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111113 = entry.getKey();
                                            Object value1111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111113);
                                            y1.b(u1Var, u3Var, 2, value1111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111114 = entry.getKey();
                                            Object value1111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111114);
                                            y1.b(u1Var, u3Var, 2, value1111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111115 = entry.getKey();
                                            Object value1111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111115);
                                            y1.b(u1Var, u3Var, 2, value1111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111116 = entry.getKey();
                                            Object value1111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111116);
                                            y1.b(u1Var, u3Var, 2, value1111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111117 = entry.getKey();
                                            Object value1111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111117);
                                            y1.b(u1Var, u3Var, 2, value1111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111118 = entry.getKey();
                                            Object value1111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111118);
                                            y1.b(u1Var, u3Var, 2, value1111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111119 = entry.getKey();
                                            Object value1111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111119);
                                            y1.b(u1Var, u3Var, 2, value1111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111110 = entry.getKey();
                                            Object value11111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111110);
                                            y1.b(u1Var, u3Var, 2, value11111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111 = entry.getKey();
                                            Object value11111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue9 >> 31) ^ (iIntValue9 + iIntValue9));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111112 = entry.getKey();
                                            Object value11111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111112);
                                            y1.b(u1Var, u3Var, 2, value11111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue9 + jLongValue9) ^ (jLongValue9 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111113 = entry.getKey();
                                            Object value11111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111113);
                                            y1.b(u1Var, u3Var, 2, value11111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 9:
                                    i16 = i16;
                                    it = it;
                                    iG = ((o1) key).d();
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111114 = entry.getKey();
                                            Object value11111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111114);
                                            y1.b(u1Var, u3Var, 2, value11111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111115 = entry.getKey();
                                            Object value11111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111115);
                                            y1.b(u1Var, u3Var, 2, value11111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111116 = entry.getKey();
                                            Object value11111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111116);
                                            y1.b(u1Var, u3Var, 2, value11111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111117 = entry.getKey();
                                            Object value11111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111117);
                                            y1.b(u1Var, u3Var, 2, value11111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111118 = entry.getKey();
                                            Object value11111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111118);
                                            y1.b(u1Var, u3Var, 2, value11111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111119 = entry.getKey();
                                            Object value11111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111119);
                                            y1.b(u1Var, u3Var, 2, value11111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111110 = entry.getKey();
                                            Object value111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111 = entry.getKey();
                                            Object value111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111112 = entry.getKey();
                                            Object value111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111113 = entry.getKey();
                                            Object value111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111114 = entry.getKey();
                                            Object value111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111115 = entry.getKey();
                                            Object value111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111116 = entry.getKey();
                                            Object value111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111117 = entry.getKey();
                                            Object value111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111118 = entry.getKey();
                                            Object value111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111119 = entry.getKey();
                                            Object value111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue10 >> 31) ^ (iIntValue10 + iIntValue10));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111110 = entry.getKey();
                                            Object value1111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue10 + jLongValue10) ^ (jLongValue10 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111 = entry.getKey();
                                            Object value1111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 10:
                                    i16 = i16;
                                    it = it;
                                    iB = ((o1) key).d();
                                    iF = u1.F(iB);
                                    iG = iB + iF;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111112 = entry.getKey();
                                            Object value1111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111113 = entry.getKey();
                                            Object value1111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111114 = entry.getKey();
                                            Object value1111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111115 = entry.getKey();
                                            Object value1111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111116 = entry.getKey();
                                            Object value1111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111117 = entry.getKey();
                                            Object value1111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111118 = entry.getKey();
                                            Object value1111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111119 = entry.getKey();
                                            Object value1111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111110 = entry.getKey();
                                            Object value11111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111 = entry.getKey();
                                            Object value11111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111112 = entry.getKey();
                                            Object value11111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111113 = entry.getKey();
                                            Object value11111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111114 = entry.getKey();
                                            Object value11111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111115 = entry.getKey();
                                            Object value11111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111116 = entry.getKey();
                                            Object value11111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111117 = entry.getKey();
                                            Object value11111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue11 >> 31) ^ (iIntValue11 + iIntValue11));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111118 = entry.getKey();
                                            Object value11111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue11 + jLongValue11) ^ (jLongValue11 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111119 = entry.getKey();
                                            Object value11111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 11:
                                    i16 = i16;
                                    it = it;
                                    if (key instanceof s1) {
                                        iB = ((s1) key).e();
                                        iF = u1.F(iB);
                                    } else {
                                        iB = ((byte[]) key).length;
                                        iF = u1.F(iB);
                                    }
                                    iG = iB + iF;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111110 = entry.getKey();
                                            Object value111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111112 = entry.getKey();
                                            Object value111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111113 = entry.getKey();
                                            Object value111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111114 = entry.getKey();
                                            Object value111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111115 = entry.getKey();
                                            Object value111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111116 = entry.getKey();
                                            Object value111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111117 = entry.getKey();
                                            Object value111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111118 = entry.getKey();
                                            Object value111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111119 = entry.getKey();
                                            Object value111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue12 >> 31) ^ (iIntValue12 + iIntValue12));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue12 + jLongValue12) ^ (jLongValue12 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 12:
                                    i16 = i16;
                                    it = it;
                                    iG = u1.F(((Integer) key).intValue());
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue13 >> 31) ^ (iIntValue13 + iIntValue13));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue13 + jLongValue13) ^ (jLongValue13 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 13:
                                    i16 = i16;
                                    if (key instanceof e2) {
                                        it = it;
                                        iG = u1.G(((e2) key).zza());
                                    } else {
                                        it = it;
                                        iG = u1.G(((Integer) key).intValue());
                                    }
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue14 >> 31) ^ (iIntValue14 + iIntValue14));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue14 + jLongValue14) ^ (jLongValue14 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iG = 4;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue15 >> 31) ^ (iIntValue15 + iIntValue15));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue15 + jLongValue15) ^ (jLongValue15 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iG = 8;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue16 >> 31) ^ (iIntValue16 + iIntValue16));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue16 + jLongValue16) ^ (jLongValue16 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    iF2 = u1.F((iIntValue17 + iIntValue17) ^ (iIntValue17 >> 31));
                                    i16 = i16;
                                    it = it;
                                    iG = iF2;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue18 >> 31) ^ (iIntValue18 + iIntValue18));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue17 + jLongValue17) ^ (jLongValue17 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    iF2 = u1.G((jLongValue18 + jLongValue18) ^ (jLongValue18 >> 63));
                                    i16 = i16;
                                    it = it;
                                    iG = iF2;
                                    i12 = iG + iF5;
                                    iF3 = u1.F(16);
                                    if (u3Var == u3Var3) {
                                        iF3 += iF3;
                                    }
                                    switch (u3Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key1111111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key1111111111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value1111111111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 2:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 3:
                                            iG2 = u1.G(((Long) value).longValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 4:
                                            iG2 = u1.G(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iG2 = 1;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 8:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = r3.b((String) value);
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111111116 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111116);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111116);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 9:
                                            iG2 = ((o1) value).d();
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111111117 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111117);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111117);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 10:
                                            iB2 = ((o1) value).d();
                                            iF4 = u1.F(iB2);
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111111118 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111118);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111118);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 11:
                                            if (value instanceof s1) {
                                                iB2 = ((s1) value).e();
                                                iF4 = u1.F(iB2);
                                            } else {
                                                iB2 = ((byte[]) value).length;
                                                iF4 = u1.F(iB2);
                                            }
                                            iG2 = iB2 + iF4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key11111111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111111119 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key11111111111111111111111111111119);
                                            y1.b(u1Var, u3Var, 2, value11111111111111111111111111111119);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 12:
                                            iG2 = u1.F(((Integer) value).intValue());
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111111110 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111111110);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111111110);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 13:
                                            if (value instanceof e2) {
                                                iG2 = u1.G(((e2) value).zza());
                                            } else {
                                                iG2 = u1.G(((Integer) value).intValue());
                                            }
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111111 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111111111);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111111111);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iG2 = 4;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111111112 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111111112);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111111112);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iG2 = 8;
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111111113 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111111113);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111111113);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            iG2 = u1.F((iIntValue19 >> 31) ^ (iIntValue19 + iIntValue19));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111111114 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111111114);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111111114);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            iG2 = u1.G((jLongValue19 + jLongValue19) ^ (jLongValue19 >> 63));
                                            u1Var.C(iG2 + iF3 + i12);
                                            Object key111111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111111115 = entry.getValue();
                                            y1.b(u1Var, u3Var2, 1, key111111111111111111111111111111115);
                                            y1.b(u1Var, u3Var, 2, value111111111111111111111111111111115);
                                            i20 = 2;
                                            i16 = i16;
                                            i14 = i32;
                                            it = it;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                default:
                                    throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                            }
                        }
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.v(i17, Double.doubleToRawLongBits(((Double) p3.h(obj, j10)).doubleValue()));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.t(i17, Float.floatToRawIntBits(((Float) p3.h(obj, j10)).floatValue()));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.D(i17, x(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.D(i17, x(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.x(i17, t(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.v(i17, x(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.t(i17, t(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (p(i17, obj, i15)) {
                        boolean zBooleanValue = ((Boolean) p3.h(obj, j10)).booleanValue();
                        u1Var.C(i17 << 3);
                        u1Var.r(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (p(i17, obj, i15)) {
                        Object object4 = unsafe.getObject(obj, j10);
                        if (object4 instanceof String) {
                            u1Var.C((i17 << 3) | 2);
                            u1Var.z((String) object4);
                        } else {
                            s1 s1Var4 = (s1) object4;
                            u1Var.C((i17 << 3) | 2);
                            u1Var.C(s1Var4.e());
                            s1Var4.g(u1Var);
                        }
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (p(i17, obj, i15)) {
                        p2Var.a(i17, unsafe.getObject(obj, j10), z(i15));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (p(i17, obj, i15)) {
                        s1 s1Var5 = (s1) unsafe.getObject(obj, j10);
                        u1Var.C((i17 << 3) | 2);
                        u1Var.C(s1Var5.e());
                        s1Var5.g(u1Var);
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.B(i17, t(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.x(i17, t(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.t(i17, t(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (p(i17, obj, i15)) {
                        u1Var.v(i17, x(j10, obj));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (p(i17, obj, i15)) {
                        int iT = t(j10, obj);
                        u1Var.B(i17, (iT >> 31) ^ (iT + iT));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (p(i17, obj, i15)) {
                        long jX = x(j10, obj);
                        u1Var.D(i17, (jX >> 63) ^ (jX + jX));
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (p(i17, obj, i15)) {
                        Object object5 = unsafe.getObject(obj, j10);
                        u1Var.A(i17, 3);
                        z(i15).d((o1) object5, p2Var);
                        u1Var.A(i17, 4);
                    }
                    i15 += 3;
                    i13 = 1048575;
                    break;
                default:
                    i15 += 3;
                    i13 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.c3
    public final int e(c2 c2Var) {
        int i4;
        long jDoubleToLongBits;
        int i10;
        int iFloatToIntBits;
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.f18134a;
            if (i13 >= iArr.length) {
                return c2Var.zzc.hashCode() + (i14 * 53);
            }
            int iW = w(i13);
            int i15 = 1048575 & iW;
            int iV = v(iW);
            int i16 = iArr[i13];
            long j10 = i15;
            int i17 = 1237;
            int iHashCode = 37;
            switch (iV) {
                case 0:
                    i4 = i14 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(p3.f18075c.a(c2Var, j10));
                    Charset charset = j2.f18014a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i10 = i14 * 53;
                    iFloatToIntBits = Float.floatToIntBits(p3.f18075c.b(c2Var, j10));
                    i14 = iFloatToIntBits + i10;
                    break;
                case 2:
                    i4 = i14 * 53;
                    jDoubleToLongBits = p3.f(c2Var, j10);
                    Charset charset2 = j2.f18014a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i4 = i14 * 53;
                    jDoubleToLongBits = p3.f(c2Var, j10);
                    Charset charset3 = j2.f18014a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.e(c2Var, j10);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 5:
                    i4 = i14 * 53;
                    jDoubleToLongBits = p3.f(c2Var, j10);
                    Charset charset4 = j2.f18014a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.e(c2Var, j10);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 7:
                    i11 = i14 * 53;
                    boolean zG = p3.f18075c.g(c2Var, j10);
                    Charset charset5 = j2.f18014a;
                    if (zG) {
                        i17 = 1231;
                    }
                    i14 = i17 + i11;
                    break;
                case 8:
                    i10 = i14 * 53;
                    iFloatToIntBits = ((String) p3.h(c2Var, j10)).hashCode();
                    i14 = iFloatToIntBits + i10;
                    break;
                case 9:
                    i12 = i14 * 53;
                    Object objH = p3.h(c2Var, j10);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i14 = i12 + iHashCode;
                    break;
                case 10:
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.h(c2Var, j10).hashCode();
                    i14 = iFloatToIntBits + i10;
                    break;
                case 11:
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.e(c2Var, j10);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 12:
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.e(c2Var, j10);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 13:
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.e(c2Var, j10);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 14:
                    i4 = i14 * 53;
                    jDoubleToLongBits = p3.f(c2Var, j10);
                    Charset charset6 = j2.f18014a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.e(c2Var, j10);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 16:
                    i4 = i14 * 53;
                    jDoubleToLongBits = p3.f(c2Var, j10);
                    Charset charset7 = j2.f18014a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i12 = i14 * 53;
                    Object objH2 = p3.h(c2Var, j10);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i14 = i12 + iHashCode;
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
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.h(c2Var, j10).hashCode();
                    i14 = iFloatToIntBits + i10;
                    break;
                case 50:
                    i10 = i14 * 53;
                    iFloatToIntBits = p3.h(c2Var, j10).hashCode();
                    i14 = iFloatToIntBits + i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) p3.h(c2Var, j10)).doubleValue());
                        Charset charset8 = j2.f18014a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) p3.h(c2Var, j10)).floatValue());
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = x(j10, c2Var);
                        Charset charset9 = j2.f18014a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = x(j10, c2Var);
                        Charset charset10 = j2.f18014a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = t(j10, c2Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = x(j10, c2Var);
                        Charset charset11 = j2.f18014a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = t(j10, c2Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i11 = i14 * 53;
                        boolean zBooleanValue = ((Boolean) p3.h(c2Var, j10)).booleanValue();
                        Charset charset12 = j2.f18014a;
                        if (zBooleanValue) {
                            i17 = 1231;
                        }
                        i14 = i17 + i11;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = ((String) p3.h(c2Var, j10)).hashCode();
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = p3.h(c2Var, j10).hashCode();
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = p3.h(c2Var, j10).hashCode();
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = t(j10, c2Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = t(j10, c2Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = t(j10, c2Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = x(j10, c2Var);
                        Charset charset13 = j2.f18014a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = t(j10, c2Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = x(j10, c2Var);
                        Charset charset14 = j2.f18014a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (p(i16, c2Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = p3.h(c2Var, j10).hashCode();
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
            }
            i13 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final boolean f(c2 c2Var, c2 c2Var2) {
        boolean zF;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f18134a;
            if (i4 < iArr.length) {
                int iW = w(i4);
                long j10 = iW & 1048575;
                switch (v(iW)) {
                    case 0:
                        if (l(c2Var, c2Var2, i4)) {
                            o3 o3Var = p3.f18075c;
                            if (Double.doubleToLongBits(o3Var.a(c2Var, j10)) == Double.doubleToLongBits(o3Var.a(c2Var2, j10))) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case 1:
                        if (l(c2Var, c2Var2, i4)) {
                            o3 o3Var2 = p3.f18075c;
                            if (Float.floatToIntBits(o3Var2.b(c2Var, j10)) == Float.floatToIntBits(o3Var2.b(c2Var2, j10))) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case 2:
                        if (l(c2Var, c2Var2, i4) && p3.f(c2Var, j10) == p3.f(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 3:
                        if (l(c2Var, c2Var2, i4) && p3.f(c2Var, j10) == p3.f(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 4:
                        if (l(c2Var, c2Var2, i4) && p3.e(c2Var, j10) == p3.e(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 5:
                        if (l(c2Var, c2Var2, i4) && p3.f(c2Var, j10) == p3.f(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 6:
                        if (l(c2Var, c2Var2, i4) && p3.e(c2Var, j10) == p3.e(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 7:
                        if (l(c2Var, c2Var2, i4)) {
                            o3 o3Var3 = p3.f18075c;
                            if (o3Var3.g(c2Var, j10) == o3Var3.g(c2Var2, j10)) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case 8:
                        if (l(c2Var, c2Var2, i4) && d3.f(p3.h(c2Var, j10), p3.h(c2Var2, j10))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 9:
                        if (l(c2Var, c2Var2, i4) && d3.f(p3.h(c2Var, j10), p3.h(c2Var2, j10))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 10:
                        if (l(c2Var, c2Var2, i4) && d3.f(p3.h(c2Var, j10), p3.h(c2Var2, j10))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 11:
                        if (l(c2Var, c2Var2, i4) && p3.e(c2Var, j10) == p3.e(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 12:
                        if (l(c2Var, c2Var2, i4) && p3.e(c2Var, j10) == p3.e(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 13:
                        if (l(c2Var, c2Var2, i4) && p3.e(c2Var, j10) == p3.e(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 14:
                        if (l(c2Var, c2Var2, i4) && p3.f(c2Var, j10) == p3.f(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 15:
                        if (l(c2Var, c2Var2, i4) && p3.e(c2Var, j10) == p3.e(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 16:
                        if (l(c2Var, c2Var2, i4) && p3.f(c2Var, j10) == p3.f(c2Var2, j10)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 17:
                        if (l(c2Var, c2Var2, i4) && d3.f(p3.h(c2Var, j10), p3.h(c2Var2, j10))) {
                            continue;
                            i4 += 3;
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
                        zF = d3.f(p3.h(c2Var, j10), p3.h(c2Var2, j10));
                        break;
                    case 50:
                        zF = d3.f(p3.h(c2Var, j10), p3.h(c2Var2, j10));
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
                        long j11 = iArr[i4 + 2] & 1048575;
                        if (p3.e(c2Var, j11) == p3.e(c2Var2, j11) && d3.f(p3.h(c2Var, j10), p3.h(c2Var2, j10))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    default:
                        continue;
                        i4 += 3;
                        break;
                }
                if (zF) {
                    i4 += 3;
                }
            } else if (c2Var.zzc.equals(c2Var2.zzc)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i4, Object obj, Object obj2) {
        if (m(i4, obj2)) {
            int iW = w(i4) & 1048575;
            Unsafe unsafe = f18133k;
            long j10 = iW;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f18134a[i4] + " is present but null: " + obj2.toString());
            }
            c3 c3VarZ = z(i4);
            if (!m(i4, obj)) {
                if (o(object)) {
                    c2 c2VarZze = c3VarZ.zze();
                    c3VarZ.zzg(c2VarZze, object);
                    unsafe.putObject(obj, j10, c2VarZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                i(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!o(object2)) {
                c2 c2VarZze2 = c3VarZ.zze();
                c3VarZ.zzg(c2VarZze2, object2);
                unsafe.putObject(obj, j10, c2VarZze2);
                object2 = c2VarZze2;
            }
            c3VarZ.zzg(object2, object);
        }
    }

    public final void h(int i4, Object obj, Object obj2) {
        int[] iArr = this.f18134a;
        int i10 = iArr[i4];
        if (p(i10, obj2, i4)) {
            int iW = w(i4) & 1048575;
            Unsafe unsafe = f18133k;
            long j10 = iW;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + obj2.toString());
            }
            c3 c3VarZ = z(i4);
            if (!p(i10, obj, i4)) {
                if (o(object)) {
                    c2 c2VarZze = c3VarZ.zze();
                    c3VarZ.zzg(c2VarZze, object);
                    unsafe.putObject(obj, j10, c2VarZze);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                p3.j(obj, iArr[i4 + 2] & 1048575, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!o(object2)) {
                c2 c2VarZze2 = c3VarZ.zze();
                c3VarZ.zzg(c2VarZze2, object2);
                unsafe.putObject(obj, j10, c2VarZze2);
                object2 = c2VarZze2;
            }
            c3VarZ.zzg(object2, object);
        }
    }

    public final void i(int i4, Object obj) {
        int i10 = this.f18134a[i4 + 2];
        long j10 = 1048575 & i10;
        if (j10 == 1048575) {
            return;
        }
        p3.j(obj, j10, (1 << (i10 >>> 20)) | p3.e(obj, j10));
    }

    public final void j(int i4, Object obj, Object obj2) {
        f18133k.putObject(obj, w(i4) & 1048575, obj2);
        i(i4, obj);
    }

    public final void k(Object obj, int i4, int i10, Object obj2) {
        f18133k.putObject(obj, w(i10) & 1048575, obj2);
        p3.j(obj, this.f18134a[i10 + 2] & 1048575, i4);
    }

    public final boolean l(c2 c2Var, c2 c2Var2, int i4) {
        return m(i4, c2Var) == m(i4, c2Var2);
    }

    public final boolean m(int i4, Object obj) {
        int i10 = this.f18134a[i4 + 2];
        long j10 = i10 & 1048575;
        if (j10 == 1048575) {
            int iW = w(i4);
            long j11 = iW & 1048575;
            switch (v(iW)) {
                case 0:
                    if (Double.doubleToRawLongBits(p3.f18075c.a(obj, j11)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(p3.f18075c.b(obj, j11)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (p3.f(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (p3.f(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (p3.e(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (p3.f(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (p3.e(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return p3.f18075c.g(obj, j11);
                case 8:
                    Object objH = p3.h(obj, j11);
                    if (objH instanceof String) {
                        if (((String) objH).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objH instanceof s1)) {
                            throw new IllegalArgumentException();
                        }
                        if (s1.f18090b.equals(objH)) {
                            return false;
                        }
                    }
                case 9:
                    if (p3.h(obj, j11) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (s1.f18090b.equals(p3.h(obj, j11))) {
                        return false;
                    }
                    break;
                case 11:
                    if (p3.e(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (p3.e(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (p3.e(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (p3.f(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (p3.e(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (p3.f(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (p3.h(obj, j11) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & p3.e(obj, j10)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean n(Object obj, int i4, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return m(i4, obj);
        }
        return (i11 & i12) != 0;
    }

    public final boolean p(int i4, Object obj, int i10) {
        return p3.e(obj, (long) (this.f18134a[i10 + 2] & 1048575)) == i4;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 48901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int r(java.lang.Object r42, byte[] r43, int r44, int r45, int r46, com.google.android.gms.internal.ads.ko1 r47) {
        /*
            Method dump skipped, instruction units count: 4890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.w2.r(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.ko1):int");
    }

    public final int u(int i4, int i10) {
        int[] iArr = this.f18134a;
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

    public final int w(int i4) {
        return this.f18134a[i4 + 1];
    }

    public final f2 y(int i4) {
        int i10 = i4 / 3;
        return (f2) this.f18135b[i10 + i10 + 1];
    }

    public final c3 z(int i4) {
        int i10 = i4 / 3;
        int i11 = i10 + i10;
        Object[] objArr = this.f18135b;
        c3 c3Var = (c3) objArr[i11];
        if (c3Var != null) {
            return c3Var;
        }
        c3 c3VarA = z2.f18164c.a((Class) objArr[i11 + 1]);
        objArr[i11] = c3VarA;
        return c3VarA;
    }

    @Override // com.google.android.gms.internal.play_billing.c3
    public final c2 zze() {
        return (c2) ((c2) this.f18138e).j(4);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.c3
    public final void zzf(Object obj) {
        if (!o(obj)) {
            return;
        }
        if (obj instanceof c2) {
            c2 c2Var = (c2) obj;
            c2Var.g();
            c2Var.zza = 0;
            c2Var.e();
        }
        int i4 = 0;
        while (true) {
            int[] iArr = this.f18134a;
            if (i4 >= iArr.length) {
                this.f18142i.getClass();
                k3 k3Var = ((c2) obj).zzc;
                if (k3Var.f18025e) {
                    k3Var.f18025e = false;
                    return;
                }
                return;
            }
            int iW = w(i4);
            int i10 = 1048575 & iW;
            int iV = v(iW);
            long j10 = i10;
            if (iV != 9) {
                if (iV != 60 && iV != 68) {
                    switch (iV) {
                        case 17:
                            if (m(i4, obj)) {
                                z(i4).zzf(f18133k.getObject(obj, j10));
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
                            p1 p1Var = (p1) ((h2) p3.h(obj, j10));
                            if (p1Var.f18070a) {
                                p1Var.f18070a = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = f18133k;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((r2) object).f18087a = false;
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (p(iArr[i4], obj, i4)) {
                    z(i4).zzf(f18133k.getObject(obj, j10));
                }
            } else if (m(i4, obj)) {
                z(i4).zzf(f18133k.getObject(obj, j10));
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.play_billing.c3
    public final void zzg(Object obj, Object obj2) {
        Object obj3;
        if (!o(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f18134a;
            if (i4 >= iArr.length) {
                d3.p(obj, obj2);
                return;
            }
            int iW = w(i4);
            int i10 = iW & 1048575;
            int iV = v(iW);
            int i11 = iArr[i4];
            long j10 = i10;
            switch (iV) {
                case 0:
                    if (!m(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        o3 o3Var = p3.f18075c;
                        obj3 = obj;
                        o3Var.e(obj3, j10, o3Var.a(obj2, j10));
                        i(i4, obj3);
                    }
                    break;
                case 1:
                    if (m(i4, obj2)) {
                        o3 o3Var2 = p3.f18075c;
                        o3Var2.f(obj, j10, o3Var2.b(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (m(i4, obj2)) {
                        p3.k(obj, j10, p3.f(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (m(i4, obj2)) {
                        p3.k(obj, j10, p3.f(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (m(i4, obj2)) {
                        p3.j(obj, j10, p3.e(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (m(i4, obj2)) {
                        p3.k(obj, j10, p3.f(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (m(i4, obj2)) {
                        p3.j(obj, j10, p3.e(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (m(i4, obj2)) {
                        o3 o3Var3 = p3.f18075c;
                        o3Var3.c(obj, j10, o3Var3.g(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (m(i4, obj2)) {
                        p3.l(obj, j10, p3.h(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    g(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (m(i4, obj2)) {
                        p3.l(obj, j10, p3.h(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (m(i4, obj2)) {
                        p3.j(obj, j10, p3.e(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (m(i4, obj2)) {
                        p3.j(obj, j10, p3.e(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (m(i4, obj2)) {
                        p3.j(obj, j10, p3.e(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (m(i4, obj2)) {
                        p3.k(obj, j10, p3.f(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (m(i4, obj2)) {
                        p3.j(obj, j10, p3.e(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (m(i4, obj2)) {
                        p3.k(obj, j10, p3.f(obj2, j10));
                        i(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    g(i4, obj, obj2);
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
                    h2 h2VarZzd = (h2) p3.h(obj, j10);
                    h2 h2Var = (h2) p3.h(obj2, j10);
                    int size = h2VarZzd.size();
                    int size2 = h2Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((p1) h2VarZzd).f18070a) {
                            h2VarZzd = h2VarZzd.zzd(size2 + size);
                        }
                        h2VarZzd.addAll(h2Var);
                    }
                    if (size > 0) {
                        h2Var = h2VarZzd;
                    }
                    p3.l(obj, j10, h2Var);
                    obj3 = obj;
                    break;
                case 50:
                    a2 a2Var = d3.f17972a;
                    p3.l(obj, j10, a2.a(p3.h(obj, j10), p3.h(obj2, j10)));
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
                    if (p(i11, obj2, i4)) {
                        p3.l(obj, j10, p3.h(obj2, j10));
                        p3.j(obj, iArr[i4 + 2] & 1048575, i11);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    h(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (p(i11, obj2, i4)) {
                        p3.l(obj, j10, p3.h(obj2, j10));
                        p3.j(obj, iArr[i4 + 2] & 1048575, i11);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    h(i4, obj, obj2);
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
}
