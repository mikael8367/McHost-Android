package com.google.android.gms.internal.ads;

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
public final class zp1 implements jq1 {
    public static final int[] j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Unsafe f15735k = uq1.h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f15736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f15737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ho1 f15740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f15741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f15742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f15743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f15744i;

    public zp1(int[] iArr, Object[] objArr, int i4, int i10, ho1 ho1Var, int[] iArr2, int i11, int i12, en1 en1Var) {
        this.f15736a = iArr;
        this.f15737b = objArr;
        this.f15738c = i4;
        this.f15739d = i10;
        this.f15741f = ho1Var instanceof fp1;
        this.f15742g = iArr2;
        this.f15743h = i11;
        this.f15744i = i12;
        this.f15740e = ho1Var;
    }

    public static boolean j(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof fp1) {
            return ((fp1) obj).h();
        }
        return true;
    }

    public static void k(Object obj) {
        if (!j(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static int l(long j10, Object obj) {
        return ((Integer) uq1.f(j10, obj)).intValue();
    }

    public static long m(long j10, Object obj) {
        return ((Long) uq1.f(j10, obj)).longValue();
    }

    public static final int u(byte[] bArr, int i4, int i10, xq1 xq1Var, Class cls, ko1 ko1Var) throws qp1 {
        xq1 xq1Var2 = xq1.f14622c;
        switch (xq1Var.ordinal()) {
            case 0:
                int i11 = i4 + 8;
                ko1Var.f9897c = Double.valueOf(Double.longBitsToDouble(ft1.i(i4, bArr)));
                return i11;
            case 1:
                int i12 = i4 + 4;
                ko1Var.f9897c = Float.valueOf(Float.intBitsToFloat(ft1.h(i4, bArr)));
                return i12;
            case 2:
            case 3:
                int iG = ft1.g(bArr, i4, ko1Var);
                ko1Var.f9897c = Long.valueOf(ko1Var.f9896b);
                return iG;
            case 4:
            case 12:
            case 13:
                int iA = ft1.a(bArr, i4, ko1Var);
                ko1Var.f9897c = Integer.valueOf(ko1Var.f9895a);
                return iA;
            case 5:
            case 15:
                int i13 = i4 + 8;
                ko1Var.f9897c = Long.valueOf(ft1.i(i4, bArr));
                return i13;
            case 6:
            case 14:
                int i14 = i4 + 4;
                ko1Var.f9897c = Integer.valueOf(ft1.h(i4, bArr));
                return i14;
            case 7:
                int iG2 = ft1.g(bArr, i4, ko1Var);
                ko1Var.f9897c = Boolean.valueOf(ko1Var.f9896b != 0);
                return iG2;
            case 8:
                int iF = ft1.f(i4, bArr.length, ko1Var, bArr);
                int i15 = ko1Var.f9895a;
                if (i15 == 0) {
                    ko1Var.f9897c = "";
                    return iF;
                }
                ko1Var.f9897c = wq1.d(bArr, iF, i15);
                return iF + i15;
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                jq1 jq1VarA = dq1.f7363b.a(cls);
                fp1 fp1VarZza = jq1VarA.zza();
                int iK = ft1.k(fp1VarZza, jq1VarA, bArr, i4, i10, ko1Var);
                jq1VarA.a(fp1VarZza);
                ko1Var.f9897c = fp1VarZza;
                return iK;
            case 11:
                return ft1.j(bArr, i4, ko1Var);
            case 16:
                int iA2 = ft1.a(bArr, i4, ko1Var);
                int i16 = ko1Var.f9895a;
                ko1Var.f9897c = Integer.valueOf((-(i16 & 1)) ^ (i16 >>> 1));
                return iA2;
            case 17:
                int iG3 = ft1.g(bArr, i4, ko1Var);
                long j10 = ko1Var.f9896b;
                ko1Var.f9897c = Long.valueOf((-(j10 & 1)) ^ (j10 >>> 1));
                return iG3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0339  */
    /* JADX WARN: Code duplicated, block: B:185:0x038c  */
    public static zp1 w(fq1 fq1Var, en1 en1Var) {
        int i4;
        int iCharAt;
        int iCharAt2;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        int i14;
        char cCharAt;
        int i15;
        int i16;
        char cCharAt2;
        int i17;
        char cCharAt3;
        int i18;
        char cCharAt4;
        int i19;
        char cCharAt5;
        int i20;
        char cCharAt6;
        int i21;
        char cCharAt7;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i25;
        Field fieldX;
        int i26;
        char cCharAt8;
        int i27;
        int i28;
        int i29;
        Field fieldX2;
        Field fieldX3;
        int i30;
        char cCharAt9;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        Unsafe unsafe = f15735k;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(fq1Var instanceof fq1)) {
            fq1Var.getClass();
            throw new ClassCastException();
        }
        String str = fq1Var.f8073b;
        int length = str.length();
        int i34 = 0;
        char c10 = 55296;
        if (str.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i4 = i35 + 1;
                if (str.charAt(i35) < 55296) {
                    break;
                }
                i35 = i4;
            }
        } else {
            i4 = 1;
        }
        int i36 = i4 + 1;
        int iCharAt3 = str.charAt(i4);
        if (iCharAt3 >= 55296) {
            int i37 = iCharAt3 & 8191;
            int i38 = 13;
            while (true) {
                i33 = i36 + 1;
                cCharAt12 = str.charAt(i36);
                if (cCharAt12 < 55296) {
                    break;
                }
                i37 |= (cCharAt12 & 8191) << i38;
                i38 += 13;
                i36 = i33;
            }
            iCharAt3 = i37 | (cCharAt12 << i38);
            i36 = i33;
        }
        if (iCharAt3 == 0) {
            iArr = j;
            iCharAt = 0;
            iCharAt2 = 0;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            i13 = 0;
        } else {
            int i39 = i36 + 1;
            int iCharAt4 = str.charAt(i36);
            if (iCharAt4 >= 55296) {
                int i40 = iCharAt4 & 8191;
                int i41 = 13;
                while (true) {
                    i21 = i39 + 1;
                    cCharAt7 = str.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i21;
                }
                iCharAt4 = i40 | (cCharAt7 << i41);
                i39 = i21;
            }
            int i42 = i39 + 1;
            int iCharAt5 = str.charAt(i39);
            if (iCharAt5 >= 55296) {
                int i43 = iCharAt5 & 8191;
                int i44 = 13;
                while (true) {
                    i20 = i42 + 1;
                    cCharAt6 = str.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i20;
                }
                iCharAt5 = i43 | (cCharAt6 << i44);
                i42 = i20;
            }
            int i45 = i42 + 1;
            int iCharAt6 = str.charAt(i42);
            if (iCharAt6 >= 55296) {
                int i46 = iCharAt6 & 8191;
                int i47 = 13;
                while (true) {
                    i19 = i45 + 1;
                    cCharAt5 = str.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i19;
                }
                iCharAt6 = i46 | (cCharAt5 << i47);
                i45 = i19;
            }
            int i48 = i45 + 1;
            int iCharAt7 = str.charAt(i45);
            if (iCharAt7 >= 55296) {
                int i49 = iCharAt7 & 8191;
                int i50 = 13;
                while (true) {
                    i18 = i48 + 1;
                    cCharAt4 = str.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i18;
                }
                iCharAt7 = i49 | (cCharAt4 << i50);
                i48 = i18;
            }
            int i51 = i48 + 1;
            iCharAt = str.charAt(i48);
            if (iCharAt >= 55296) {
                int i52 = iCharAt & 8191;
                int i53 = 13;
                while (true) {
                    i17 = i51 + 1;
                    cCharAt3 = str.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i17;
                }
                iCharAt = i52 | (cCharAt3 << i53);
                i51 = i17;
            }
            int i54 = i51 + 1;
            iCharAt2 = str.charAt(i51);
            if (iCharAt2 >= 55296) {
                int i55 = iCharAt2 & 8191;
                int i56 = 13;
                while (true) {
                    i16 = i54 + 1;
                    cCharAt2 = str.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i16;
                }
                iCharAt2 = i55 | (cCharAt2 << i56);
                i54 = i16;
            }
            int i57 = i54 + 1;
            if (str.charAt(i54) >= 55296) {
                while (true) {
                    i15 = i57 + 1;
                    if (str.charAt(i57) < 55296) {
                        break;
                    }
                    i57 = i15;
                }
                i57 = i15;
            }
            int i58 = i57 + 1;
            int iCharAt8 = str.charAt(i57);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & 8191;
                int i60 = 13;
                while (true) {
                    i14 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i14;
                }
                iCharAt8 = i59 | (cCharAt << i60);
                i58 = i14;
            }
            i10 = iCharAt4 + iCharAt4 + iCharAt5;
            iArr = new int[iCharAt8 + iCharAt2 + iCharAt4];
            i34 = iCharAt4;
            i11 = iCharAt6;
            i12 = iCharAt7;
            i36 = i58;
            i13 = iCharAt8;
        }
        int[] iArr2 = iArr;
        Object[] objArr = fq1Var.f8074c;
        Class<?> cls = fq1Var.f8072a.getClass();
        int i61 = i13 + iCharAt2;
        int i62 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i62];
        int i63 = i13;
        int i64 = i61;
        int i65 = 0;
        int i66 = 0;
        while (i36 < length) {
            int i67 = i36 + 1;
            int iCharAt9 = str.charAt(i36);
            if (iCharAt9 >= c10) {
                int i68 = iCharAt9 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i32 = i69 + 1;
                    cCharAt11 = str.charAt(i69);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i32;
                }
                iCharAt9 = i68 | (cCharAt11 << i70);
                i22 = i32;
            } else {
                i22 = i67;
            }
            int i71 = i22 + 1;
            int iCharAt10 = str.charAt(i22);
            if (iCharAt10 >= c10) {
                int i72 = iCharAt10 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i31 = i73 + 1;
                    cCharAt10 = str.charAt(i73);
                    if (cCharAt10 < c10) {
                        break;
                    }
                    i72 |= (cCharAt10 & 8191) << i74;
                    i74 += 13;
                    i73 = i31;
                }
                iCharAt10 = i72 | (cCharAt10 << i74);
                i23 = i31;
            } else {
                i23 = i71;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr2[i65] = i66;
                i65++;
            }
            int i75 = iCharAt10 & 255;
            int i76 = iCharAt10 & 2048;
            int i77 = length;
            if (i75 >= 51) {
                int i78 = i23 + 1;
                int iCharAt11 = str.charAt(i23);
                char c11 = 55296;
                if (iCharAt11 >= 55296) {
                    int i79 = iCharAt11 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i30 = i80 + 1;
                        cCharAt9 = str.charAt(i80);
                        if (cCharAt9 < c11) {
                            break;
                        }
                        i79 |= (cCharAt9 & 8191) << i81;
                        i81 += 13;
                        i80 = i30;
                        c11 = 55296;
                    }
                    iCharAt11 = i79 | (cCharAt9 << i81);
                    i29 = i30;
                } else {
                    i29 = i78;
                }
                int i82 = i29;
                int i83 = i75 - 51;
                i24 = i34;
                if (i83 == 9 || i83 == 17) {
                    objArr2[hc.p(i66, 3, 1)] = objArr[i10];
                    i10++;
                } else if (i83 == 12) {
                    if (fq1Var.a() == 1 || i76 != 0) {
                        objArr2[hc.p(i66, 3, 1)] = objArr[i10];
                        i10++;
                    } else {
                        i76 = 0;
                    }
                }
                int i84 = iCharAt11 + iCharAt11;
                Object obj = objArr[i84];
                if (obj instanceof Field) {
                    fieldX2 = (Field) obj;
                } else {
                    fieldX2 = x(cls, (String) obj);
                    objArr[i84] = fieldX2;
                    iArr2[i64] = i66;
                    i64++;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldX2);
                int i85 = i84 + 1;
                Object obj2 = objArr[i85];
                if (obj2 instanceof Field) {
                    fieldX3 = (Field) obj2;
                } else {
                    fieldX3 = x(cls, (String) obj2);
                    objArr[i85] = fieldX3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldX3);
                iObjectFieldOffset = iObjectFieldOffset3;
                i25 = 0;
                iCharAt9 = iCharAt9;
                i36 = i82;
            } else {
                i24 = i34;
                int i86 = i10 + 1;
                Field fieldX4 = x(cls, (String) objArr[i10]);
                if (i75 == 9 || i75 == 17) {
                    objArr2[hc.p(i66, 3, 1)] = fieldX4.getType();
                } else {
                    if (i75 != 27) {
                        if (i75 == 49) {
                            i10 += 2;
                            i27 = 3;
                            i28 = 1;
                        } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                            iCharAt9 = iCharAt9;
                            if (fq1Var.a() == 1 || i76 != 0) {
                                i10 += 2;
                                objArr2[hc.p(i66, 3, 1)] = objArr[i86];
                            } else {
                                i10 = i86;
                                i76 = 0;
                            }
                        } else if (i75 == 50) {
                            int i87 = i10 + 2;
                            i63++;
                            iArr2[i63] = i66;
                            int i88 = i66 / 3;
                            int i89 = i88 + i88;
                            objArr2[i89] = objArr[i86];
                            if (i76 != 0) {
                                i10 += 3;
                                objArr2[i89 + 1] = objArr[i87];
                            } else {
                                i10 = i87;
                                i76 = 0;
                            }
                            iCharAt9 = iCharAt9;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 || i75 > 17) {
                            i36 = i23;
                            i25 = 0;
                        } else {
                            int i90 = i23 + 1;
                            int iCharAt12 = str.charAt(i23);
                            if (iCharAt12 >= 55296) {
                                int i91 = iCharAt12 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i26 = i90 + 1;
                                    cCharAt8 = str.charAt(i90);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i91 |= (cCharAt8 & 8191) << i92;
                                    i92 += 13;
                                    i90 = i26;
                                }
                                iCharAt12 = i91 | (cCharAt8 << i92);
                                i90 = i26;
                            }
                            int i93 = (iCharAt12 / 32) + i24 + i24;
                            Object obj3 = objArr[i93];
                            if (obj3 instanceof Field) {
                                fieldX = (Field) obj3;
                            } else {
                                fieldX = x(cls, (String) obj3);
                                objArr[i93] = fieldX;
                            }
                            i25 = iCharAt12 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldX);
                            i36 = i90;
                            iObjectFieldOffset = iObjectFieldOffset;
                        }
                    } else {
                        i27 = 3;
                        i28 = 1;
                        i10 += 2;
                    }
                    objArr2[hc.p(i66, i27, i28)] = objArr[i86];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        i36 = i23;
                        i25 = 0;
                    } else {
                        i36 = i23;
                        i25 = 0;
                    }
                }
                i10 = i86;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldX4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    i36 = i23;
                    i25 = 0;
                } else {
                    i36 = i23;
                    i25 = 0;
                }
            }
            int i94 = i66 + 1;
            iArr3[i66] = iCharAt9;
            int i95 = i66 + 2;
            Unsafe unsafe2 = unsafe;
            iArr3[i94] = ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | (i76 != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | iObjectFieldOffset;
            i66 += 3;
            iArr3[i95] = (i25 << 20) | iObjectFieldOffset2;
            unsafe = unsafe2;
            length = i77;
            str = str;
            i34 = i24;
            c10 = 55296;
        }
        return new zp1(iArr3, objArr2, i11, i12, fq1Var.f8072a, iArr2, i13, i61, en1Var);
    }

    public static Field x(Class cls, String str) {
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

    public final jq1 A(int i4) {
        int i10 = i4 / 3;
        int i11 = i10 + i10;
        Object[] objArr = this.f15737b;
        jq1 jq1Var = (jq1) objArr[i11];
        if (jq1Var != null) {
            return jq1Var;
        }
        jq1 jq1VarA = dq1.f7363b.a((Class) objArr[i11 + 1]);
        objArr[i11] = jq1VarA;
        return jq1VarA;
    }

    public final Object B(int i4) {
        int i10 = i4 / 3;
        return this.f15737b[i10 + i10];
    }

    public final ip1 C(int i4) {
        int i10 = i4 / 3;
        return (ip1) this.f15737b[i10 + i10 + 1];
    }

    public final Object D(int i4, Object obj) {
        jq1 jq1VarA = A(i4);
        int i10 = i(i4) & 1048575;
        if (!p(i4, obj)) {
            return jq1VarA.zza();
        }
        Object object = f15735k.getObject(obj, i10);
        if (j(object)) {
            return object;
        }
        fp1 fp1VarZza = jq1VarA.zza();
        if (object != null) {
            jq1VarA.b(fp1VarZza, object);
        }
        return fp1VarZza;
    }

    public final void E(int i4, Object obj, Object obj2) {
        f15735k.putObject(obj, i(i4) & 1048575, obj2);
        q(i4, obj);
    }

    public final Object F(int i4, Object obj, int i10) {
        jq1 jq1VarA = A(i10);
        if (!r(i4, obj, i10)) {
            return jq1VarA.zza();
        }
        Object object = f15735k.getObject(obj, i(i10) & 1048575);
        if (j(object)) {
            return object;
        }
        fp1 fp1VarZza = jq1VarA.zza();
        if (object != null) {
            jq1VarA.b(fp1VarZza, object);
        }
        return fp1VarZza;
    }

    public final void G(Object obj, int i4, int i10, Object obj2) {
        f15735k.putObject(obj, i(i10) & 1048575, obj2);
        s(i4, obj, i10);
    }

    public final Object H(int i4, Object obj, Object obj2, Object obj3) {
        ip1 ip1VarC;
        int i10 = this.f15736a[i4];
        Object objF = uq1.f(i(i4) & 1048575, obj);
        if (objF == null || (ip1VarC = C(i4)) == null) {
            return obj2;
        }
        ju0 ju0Var = ((wp1) B(i4)).f14287a;
        xq1 xq1Var = (xq1) ju0Var.f9495c;
        xq1 xq1Var2 = (xq1) ju0Var.f9494b;
        Iterator it = ((xp1) objF).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!ip1VarC.zza(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = bc1.t(obj3);
                }
                int iC = zo1.c(xq1Var, 2, entry.getValue()) + zo1.c(xq1Var2, 1, entry.getKey());
                oo1 oo1Var = qo1.f12119b;
                byte[] bArr = new byte[iC];
                vo1 vo1Var = new vo1(bArr, iC);
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    zo1.b(vo1Var, xq1Var2, 1, key);
                    zo1.b(vo1Var, xq1Var, 2, value);
                    vo1Var.C();
                    ((qq1) obj2).d((i10 << 3) | 2, new oo1(bArr));
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj2;
    }

    public final void I(int i4, androidx.datastore.preferences.protobuf.k kVar, Object obj) {
        uo1 uo1Var = (uo1) kVar.f1326e;
        long j10 = i4 & 1048575;
        if ((536870912 & i4) != 0) {
            kVar.j0(2);
            uq1.g(obj, j10, uo1Var.T());
        } else if (!this.f15741f) {
            uq1.g(obj, j10, kVar.W0());
        } else {
            kVar.j0(2);
            uq1.g(obj, j10, uo1Var.S());
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.jq1
    public final void a(Object obj) {
        if (!j(obj)) {
            return;
        }
        if (obj instanceof fp1) {
            fp1 fp1Var = (fp1) obj;
            fp1Var.g(Integer.MAX_VALUE);
            fp1Var.zzq = 0;
            fp1Var.i();
        }
        int i4 = 0;
        while (true) {
            int[] iArr = this.f15736a;
            if (i4 >= iArr.length) {
                qq1 qq1Var = ((fp1) obj).zzt;
                if (qq1Var.f12153e) {
                    qq1Var.f12153e = false;
                    return;
                }
                return;
            }
            int i10 = i(i4);
            int i11 = 1048575 & i10;
            int i12 = (i10 >>> 20) & 255;
            long j10 = i11;
            if (i12 != 9) {
                if (i12 != 60 && i12 != 68) {
                    switch (i12) {
                        case 17:
                            if (p(i4, obj)) {
                                A(i4).a(f15735k.getObject(obj, j10));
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
                            io1 io1Var = (io1) ((mp1) uq1.f(j10, obj));
                            if (io1Var.f9117a) {
                                io1Var.f9117a = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = f15735k;
                            Object object = unsafe.getObject(obj, j10);
                            if (object != null) {
                                ((xp1) object).f14617a = false;
                                unsafe.putObject(obj, j10, object);
                            }
                            break;
                    }
                } else if (r(iArr[i4], obj, i4)) {
                    A(i4).a(f15735k.getObject(obj, j10));
                }
            } else if (p(i4, obj)) {
                A(i4).a(f15735k.getObject(obj, j10));
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // com.google.android.gms.internal.ads.jq1
    public final void b(Object obj, Object obj2) {
        Object obj3;
        k(obj);
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f15736a;
            if (i4 >= iArr.length) {
                s80.e(obj, obj2);
                return;
            }
            int i10 = i(i4);
            int i11 = iArr[i4];
            long j10 = 1048575 & i10;
            switch ((i10 >>> 20) & 255) {
                case 0:
                    if (!p(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        xo1 xo1Var = uq1.f13663c;
                        obj3 = obj;
                        xo1Var.b1(obj3, j10, xo1Var.Y0(j10, obj2));
                        q(i4, obj3);
                    }
                    break;
                case 1:
                    if (p(i4, obj2)) {
                        xo1 xo1Var2 = uq1.f13663c;
                        xo1Var2.M(obj, j10, xo1Var2.H(j10, obj2));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (p(i4, obj2)) {
                        uq1.e(obj, j10, uq1.d(obj2, j10));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (p(i4, obj2)) {
                        uq1.e(obj, j10, uq1.d(obj2, j10));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (p(i4, obj2)) {
                        uq1.c(obj, uq1.b(j10, obj2), j10);
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (p(i4, obj2)) {
                        uq1.e(obj, j10, uq1.d(obj2, j10));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (p(i4, obj2)) {
                        uq1.c(obj, uq1.b(j10, obj2), j10);
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (p(i4, obj2)) {
                        xo1 xo1Var3 = uq1.f13663c;
                        xo1Var3.G(obj, j10, xo1Var3.E(j10, obj2));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (p(i4, obj2)) {
                        uq1.g(obj, j10, uq1.f(j10, obj2));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    y(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (p(i4, obj2)) {
                        uq1.g(obj, j10, uq1.f(j10, obj2));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (p(i4, obj2)) {
                        uq1.c(obj, uq1.b(j10, obj2), j10);
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (p(i4, obj2)) {
                        uq1.c(obj, uq1.b(j10, obj2), j10);
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (p(i4, obj2)) {
                        uq1.c(obj, uq1.b(j10, obj2), j10);
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (p(i4, obj2)) {
                        uq1.e(obj, j10, uq1.d(obj2, j10));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (p(i4, obj2)) {
                        uq1.c(obj, uq1.b(j10, obj2), j10);
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (p(i4, obj2)) {
                        uq1.e(obj, j10, uq1.d(obj2, j10));
                        q(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    y(i4, obj, obj2);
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
                    mp1 mp1VarZzh = (mp1) uq1.f(j10, obj);
                    mp1 mp1Var = (mp1) uq1.f(j10, obj2);
                    int size = mp1VarZzh.size();
                    int size2 = mp1Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((io1) mp1VarZzh).f9117a) {
                            mp1VarZzh = mp1VarZzh.zzh(size2 + size);
                        }
                        mp1VarZzh.addAll(mp1Var);
                    }
                    if (size > 0) {
                        mp1Var = mp1VarZzh;
                    }
                    uq1.g(obj, j10, mp1Var);
                    obj3 = obj;
                    break;
                case 50:
                    uq1.g(obj, j10, nn1.a(uq1.f(j10, obj), uq1.f(j10, obj2)));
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
                    if (r(i11, obj2, i4)) {
                        uq1.g(obj, j10, uq1.f(j10, obj2));
                        s(i11, obj, i4);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    z(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (r(i11, obj2, i4)) {
                        uq1.g(obj, j10, uq1.f(j10, obj2));
                        s(i11, obj, i4);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    z(i4, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:133:0x056c  */
    /* JADX WARN: Code duplicated, block: B:311:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.jq1
    public final void c(Object obj, androidx.datastore.preferences.protobuf.k kVar, yo1 yo1Var) {
        uo1 uo1Var = (uo1) kVar.f1326e;
        int[] iArr = this.f15742g;
        int i4 = this.f15744i;
        int i10 = this.f15743h;
        yo1Var.getClass();
        k(obj);
        Object objH = null;
        while (true) {
            try {
                int iZ0 = kVar.z0();
                int iT = (iZ0 < this.f15738c || iZ0 > this.f15739d) ? -1 : t(iZ0, 0);
                if (iT >= 0) {
                    int i11 = i(iT);
                    switch ((i11 >>> 20) & 255) {
                        case 0:
                            kVar.j0(1);
                            uq1.f13663c.b1(obj, i11 & 1048575, uo1Var.C());
                            q(iT, obj);
                            break;
                        case 1:
                            kVar.j0(5);
                            uq1.f13663c.M(obj, i11 & 1048575, uo1Var.F());
                            q(iT, obj);
                            break;
                        case 2:
                            kVar.j0(0);
                            uq1.e(obj, i11 & 1048575, uo1Var.K());
                            q(iT, obj);
                            break;
                        case 3:
                            kVar.j0(0);
                            uq1.e(obj, i11 & 1048575, uo1Var.I());
                            q(iT, obj);
                            break;
                        case 4:
                            kVar.j0(0);
                            uq1.c(obj, uo1Var.L(), i11 & 1048575);
                            q(iT, obj);
                            break;
                        case 5:
                            kVar.j0(1);
                            uq1.e(obj, i11 & 1048575, uo1Var.N());
                            q(iT, obj);
                            break;
                        case 6:
                            kVar.j0(5);
                            uq1.c(obj, uo1Var.O(), i11 & 1048575);
                            q(iT, obj);
                            break;
                        case 7:
                            kVar.j0(0);
                            uq1.f13663c.G(obj, i11 & 1048575, uo1Var.Q());
                            q(iT, obj);
                            break;
                        case 8:
                            I(i11, kVar, obj);
                            q(iT, obj);
                            break;
                        case 9:
                            ho1 ho1Var = (ho1) D(iT, obj);
                            jq1 jq1VarA = A(iT);
                            kVar.j0(2);
                            kVar.k0(ho1Var, jq1VarA, yo1Var);
                            E(iT, obj, ho1Var);
                            break;
                        case 10:
                            uq1.g(obj, i11 & 1048575, kVar.W0());
                            q(iT, obj);
                            break;
                        case 11:
                            kVar.j0(0);
                            uq1.c(obj, uo1Var.X(), i11 & 1048575);
                            q(iT, obj);
                            break;
                        case 12:
                            kVar.j0(0);
                            int iA0 = uo1Var.a0();
                            ip1 ip1VarC = C(iT);
                            if (ip1VarC == null || ip1VarC.zza(iA0)) {
                                uq1.c(obj, iA0, i11 & 1048575);
                                q(iT, obj);
                            } else {
                                objH = s80.g(obj, iZ0, iA0, objH);
                            }
                            break;
                        case 13:
                            kVar.j0(5);
                            uq1.c(obj, uo1Var.c0(), i11 & 1048575);
                            q(iT, obj);
                            break;
                        case 14:
                            kVar.j0(1);
                            uq1.e(obj, i11 & 1048575, uo1Var.f0());
                            q(iT, obj);
                            break;
                        case 15:
                            kVar.j0(0);
                            uq1.c(obj, uo1Var.h0(), i11 & 1048575);
                            q(iT, obj);
                            break;
                        case 16:
                            kVar.j0(0);
                            uq1.e(obj, i11 & 1048575, uo1Var.l0());
                            q(iT, obj);
                            break;
                        case 17:
                            ho1 ho1Var2 = (ho1) D(iT, obj);
                            jq1 jq1VarA2 = A(iT);
                            kVar.j0(3);
                            kVar.m0(ho1Var2, jq1VarA2, yo1Var);
                            E(iT, obj, ho1Var2);
                            break;
                        case 18:
                            kVar.Z0(hn1.b(i11 & 1048575, obj));
                            break;
                        case 19:
                            kVar.b1(hn1.b(i11 & 1048575, obj));
                            break;
                        case 20:
                            kVar.D(hn1.b(i11 & 1048575, obj));
                            break;
                        case 21:
                            kVar.d1(hn1.b(i11 & 1048575, obj));
                            break;
                        case 22:
                            kVar.F(hn1.b(i11 & 1048575, obj));
                            break;
                        case 23:
                            kVar.H(hn1.b(i11 & 1048575, obj));
                            break;
                        case 24:
                            kVar.J(hn1.b(i11 & 1048575, obj));
                            break;
                        case 25:
                            kVar.L(hn1.b(i11 & 1048575, obj));
                            break;
                        case 26:
                            if ((536870912 & i11) != 0) {
                                kVar.N(hn1.b(i11 & 1048575, obj), true);
                            } else {
                                kVar.N(hn1.b(i11 & 1048575, obj), false);
                            }
                            break;
                        case 27:
                            kVar.P(hn1.b(i11 & 1048575, obj), A(iT), yo1Var);
                            break;
                        case 28:
                            kVar.T(hn1.b(i11 & 1048575, obj));
                            break;
                        case 29:
                            kVar.V(hn1.b(i11 & 1048575, obj));
                            break;
                        case 30:
                            mp1 mp1VarB = hn1.b(i11 & 1048575, obj);
                            kVar.X(mp1VarB);
                            objH = s80.f(obj, iZ0, mp1VarB, C(iT), objH);
                            break;
                        case 31:
                            kVar.Z(hn1.b(i11 & 1048575, obj));
                            break;
                        case 32:
                            kVar.b0(hn1.b(i11 & 1048575, obj));
                            break;
                        case 33:
                            kVar.d0(hn1.b(i11 & 1048575, obj));
                            break;
                        case 34:
                            kVar.f0(hn1.b(i11 & 1048575, obj));
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                            kVar.Z0(hn1.b(i11 & 1048575, obj));
                            break;
                        case 36:
                            kVar.b1(hn1.b(i11 & 1048575, obj));
                            break;
                        case 37:
                            kVar.D(hn1.b(i11 & 1048575, obj));
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                            kVar.d1(hn1.b(i11 & 1048575, obj));
                            break;
                        case 39:
                            kVar.F(hn1.b(i11 & 1048575, obj));
                            break;
                        case 40:
                            kVar.H(hn1.b(i11 & 1048575, obj));
                            break;
                        case 41:
                            kVar.J(hn1.b(i11 & 1048575, obj));
                            break;
                        case 42:
                            kVar.L(hn1.b(i11 & 1048575, obj));
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                            kVar.V(hn1.b(i11 & 1048575, obj));
                            break;
                        case 44:
                            mp1 mp1VarB2 = hn1.b(i11 & 1048575, obj);
                            kVar.X(mp1VarB2);
                            objH = s80.f(obj, iZ0, mp1VarB2, C(iT), objH);
                            break;
                        case 45:
                            kVar.Z(hn1.b(i11 & 1048575, obj));
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                            kVar.b0(hn1.b(i11 & 1048575, obj));
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                            kVar.d0(hn1.b(i11 & 1048575, obj));
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                            kVar.f0(hn1.b(i11 & 1048575, obj));
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                            kVar.R(hn1.b(i11 & 1048575, obj), A(iT), yo1Var);
                            break;
                        case 50:
                            Object objB = B(iT);
                            long jI = i(iT) & 1048575;
                            Object objF = uq1.f(jI, obj);
                            if (objF == null) {
                                objF = xp1.f14616b.c();
                                uq1.g(obj, jI, objF);
                            } else if (!((xp1) objF).f14617a) {
                                Object objC = xp1.f14616b.c();
                                nn1.a(objC, objF);
                                uq1.g(obj, jI, objC);
                                objF = objC;
                            }
                            kVar.h0((xp1) objF, ((wp1) objB).f14287a, yo1Var);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                            kVar.j0(1);
                            uq1.g(obj, i11 & 1048575, Double.valueOf(uo1Var.C()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                            kVar.j0(5);
                            uq1.g(obj, i11 & 1048575, Float.valueOf(uo1Var.F()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                            kVar.j0(0);
                            uq1.g(obj, i11 & 1048575, Long.valueOf(uo1Var.K()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                            kVar.j0(0);
                            uq1.g(obj, i11 & 1048575, Long.valueOf(uo1Var.I()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                            kVar.j0(0);
                            uq1.g(obj, i11 & 1048575, Integer.valueOf(uo1Var.L()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                            kVar.j0(1);
                            uq1.g(obj, i11 & 1048575, Long.valueOf(uo1Var.N()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                            kVar.j0(5);
                            uq1.g(obj, i11 & 1048575, Integer.valueOf(uo1Var.O()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                            kVar.j0(0);
                            uq1.g(obj, i11 & 1048575, Boolean.valueOf(uo1Var.Q()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                            I(i11, kVar, obj);
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                            ho1 ho1Var3 = (ho1) F(iZ0, obj, iT);
                            jq1 jq1VarA3 = A(iT);
                            kVar.j0(2);
                            kVar.k0(ho1Var3, jq1VarA3, yo1Var);
                            G(obj, iZ0, iT, ho1Var3);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                            uq1.g(obj, i11 & 1048575, kVar.W0());
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                            kVar.j0(0);
                            uq1.g(obj, i11 & 1048575, Integer.valueOf(uo1Var.X()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                            kVar.j0(0);
                            int iA1 = uo1Var.a0();
                            ip1 ip1VarC2 = C(iT);
                            if (ip1VarC2 == null || ip1VarC2.zza(iA1)) {
                                uq1.g(obj, i11 & 1048575, Integer.valueOf(iA1));
                                s(iZ0, obj, iT);
                            } else {
                                objH = s80.g(obj, iZ0, iA1, objH);
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                            kVar.j0(5);
                            uq1.g(obj, i11 & 1048575, Integer.valueOf(uo1Var.c0()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                            kVar.j0(1);
                            uq1.g(obj, i11 & 1048575, Long.valueOf(uo1Var.f0()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                            kVar.j0(0);
                            uq1.g(obj, i11 & 1048575, Integer.valueOf(uo1Var.h0()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                            kVar.j0(0);
                            uq1.g(obj, i11 & 1048575, Long.valueOf(uo1Var.l0()));
                            s(iZ0, obj, iT);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                            ho1 ho1Var4 = (ho1) F(iZ0, obj, iT);
                            jq1 jq1VarA4 = A(iT);
                            kVar.j0(3);
                            kVar.m0(ho1Var4, jq1VarA4, yo1Var);
                            G(obj, iZ0, iT, ho1Var4);
                            break;
                        default:
                            if (objH == null) {
                                try {
                                    objH = bc1.t(obj);
                                } catch (pp1 unused) {
                                    if (objH == null) {
                                        objH = bc1.t(obj);
                                    }
                                    if (!bc1.s(0, kVar, objH)) {
                                        while (i10 < i4) {
                                            objH = H(iArr[i10], obj, objH, obj);
                                            i10++;
                                        }
                                        if (objH != null) {
                                            ((fp1) obj).zzt = (qq1) objH;
                                        }
                                    }
                                }
                            }
                            if (!bc1.s(0, kVar, objH)) {
                                while (i10 < i4) {
                                    objH = H(iArr[i10], obj, objH, obj);
                                    i10++;
                                }
                            }
                            break;
                    }
                } else if (iZ0 == Integer.MAX_VALUE) {
                    while (i10 < i4) {
                        objH = H(iArr[i10], obj, objH, obj);
                        i10++;
                    }
                } else {
                    if (objH == null) {
                        objH = bc1.t(obj);
                    }
                    if (!bc1.s(0, kVar, objH)) {
                        while (i10 < i4) {
                            objH = H(iArr[i10], obj, objH, obj);
                            i10++;
                        }
                    }
                }
            } catch (Throwable th2) {
                while (i10 < i4) {
                    objH = H(iArr[i10], obj, objH, obj);
                    i10++;
                }
                if (objH != null) {
                    ((fp1) obj).zzt = (qq1) objH;
                }
                throw th2;
            }
        }
        if (objH != null) {
            ((fp1) obj).zzt = (qq1) objH;
        }
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final void d(Object obj, byte[] bArr, int i4, int i10, ko1 ko1Var) {
        v(obj, bArr, i4, i10, 0, ko1Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.ads.jq1
    public final void e(Object obj, fl0 fl0Var) {
        int i4;
        int i10;
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        Unsafe unsafe = f15735k;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.f15736a;
            if (i13 >= iArr.length) {
                ((fp1) obj).zzt.b(fl0Var);
                return;
            }
            int i15 = i(i13);
            int i16 = iArr[i13];
            int i17 = (i15 >>> 20) & 255;
            if (i17 <= 17) {
                int i18 = iArr[i13 + 2];
                int i19 = i18 & i11;
                if (i19 != i12) {
                    i14 = i19 == i11 ? 0 : unsafe.getInt(obj, i19);
                    i12 = i19;
                }
                i4 = 1 << (i18 >>> 20);
            } else {
                i4 = 0;
            }
            long j10 = i15 & i11;
            switch (i17) {
                case 0:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.c1(i16, Double.doubleToRawLongBits(uq1.f13663c.Y0(j10, obj)));
                    }
                    break;
                case 1:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.Z0(i16, Float.floatToRawIntBits(uq1.f13663c.H(j10, obj)));
                    }
                    break;
                case 2:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.a1(i16, unsafe.getLong(obj, j10));
                    }
                    break;
                case 3:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.a1(i16, unsafe.getLong(obj, j10));
                    }
                    break;
                case 4:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.I(i16, unsafe.getInt(obj, j10));
                    }
                    break;
                case 5:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.c1(i16, unsafe.getLong(obj, j10));
                    }
                    break;
                case 6:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.Z0(i16, unsafe.getInt(obj, j10));
                    }
                    break;
                case 7:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.e1(i16, uq1.f13663c.E(j10, obj));
                    }
                    break;
                case 8:
                    if (o(obj, i13, i12, i14, i4)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            xo1Var.h1(i16, (String) object);
                        } else {
                            xo1Var.i1(i16, (qo1) object);
                        }
                    }
                    break;
                case 9:
                    if (o(obj, i13, i12, i14, i4)) {
                        fl0Var.q(i16, unsafe.getObject(obj, j10), A(i13));
                    }
                    break;
                case 10:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.i1(i16, (qo1) unsafe.getObject(obj, j10));
                    }
                    break;
                case 11:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.K(i16, unsafe.getInt(obj, j10));
                    }
                    break;
                case 12:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.I(i16, unsafe.getInt(obj, j10));
                    }
                    break;
                case 13:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.Z0(i16, unsafe.getInt(obj, j10));
                    }
                    break;
                case 14:
                    if (o(obj, i13, i12, i14, i4)) {
                        xo1Var.c1(i16, unsafe.getLong(obj, j10));
                    }
                    break;
                case 15:
                    if (o(obj, i13, i12, i14, i4)) {
                        int i20 = unsafe.getInt(obj, j10);
                        xo1Var.K(i16, (i20 >> 31) ^ (i20 + i20));
                    }
                    break;
                case 16:
                    if (o(obj, i13, i12, i14, i4)) {
                        long j11 = unsafe.getLong(obj, j10);
                        xo1Var.a1(i16, (j11 >> 63) ^ (j11 + j11));
                    }
                    break;
                case 17:
                    if (o(obj, i13, i12, i14, i4)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        xo1Var.F(i16, 3);
                        A(i13).e((ho1) object2, fl0Var);
                        xo1Var.F(i16, 4);
                    }
                    break;
                case 18:
                    s80.m(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 19:
                    s80.w(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 20:
                    s80.H(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 21:
                    s80.N(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 22:
                    s80.c0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 23:
                    s80.X(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 24:
                    s80.f0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 25:
                    s80.i0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 26:
                    i10 = i12;
                    int i21 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    if (list != null && !list.isEmpty()) {
                        for (int i22 = 0; i22 < list.size(); i22++) {
                            xo1Var.h1(i21, (String) list.get(i22));
                        }
                    }
                    i12 = i10;
                    break;
                case 27:
                    i10 = i12;
                    int i23 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    jq1 jq1VarA = A(i13);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i24 = 0; i24 < list2.size(); i24++) {
                            fl0Var.q(i23, list2.get(i24), jq1VarA);
                        }
                    }
                    i12 = i10;
                    break;
                case 28:
                    i10 = i12;
                    int i25 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i26 = 0; i26 < list3.size(); i26++) {
                            xo1Var.i1(i25, (qo1) list3.get(i26));
                        }
                    }
                    i12 = i10;
                    break;
                case 29:
                    s80.d0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 30:
                    s80.h0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 31:
                    s80.g0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 32:
                    s80.a0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 33:
                    s80.e0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case 34:
                    s80.T(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, false);
                    i12 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    i10 = i12;
                    s80.m(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case 36:
                    i10 = i12;
                    s80.w(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case 37:
                    i10 = i12;
                    s80.H(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    i10 = i12;
                    s80.N(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case 39:
                    i10 = i12;
                    s80.c0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case 40:
                    i10 = i12;
                    s80.X(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case 41:
                    i10 = i12;
                    s80.f0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case 42:
                    i10 = i12;
                    s80.i0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    i10 = i12;
                    s80.d0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case 44:
                    i10 = i12;
                    s80.h0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case 45:
                    i10 = i12;
                    s80.g0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    i10 = i12;
                    s80.a0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    i10 = i12;
                    s80.e0(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    i10 = i12;
                    s80.T(iArr[i13], (List) unsafe.getObject(obj, j10), fl0Var, true);
                    i12 = i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    i10 = i12;
                    int i27 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    jq1 jq1VarA2 = A(i13);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i28 = 0; i28 < list4.size(); i28++) {
                            ho1 ho1Var = (ho1) list4.get(i28);
                            xo1Var.F(i27, 3);
                            jq1VarA2.e(ho1Var, fl0Var);
                            xo1Var.F(i27, 4);
                        }
                    }
                    i12 = i10;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j10);
                    if (object3 != null) {
                        ju0 ju0Var = ((wp1) B(i13)).f14287a;
                        xq1 xq1Var = (xq1) ju0Var.f9495c;
                        xq1 xq1Var2 = (xq1) ju0Var.f9494b;
                        for (Map.Entry entry : ((xp1) object3).entrySet()) {
                            xo1Var.F(i16, 2);
                            xo1Var.s1(zo1.c(xq1Var, 2, entry.getValue()) + zo1.c(xq1Var2, 1, entry.getKey()));
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            zo1.b(xo1Var, xq1Var2, 1, key);
                            zo1.b(xo1Var, xq1Var, 2, value);
                            i12 = i12;
                        }
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.c1(i16, Double.doubleToRawLongBits(((Double) uq1.f(j10, obj)).doubleValue()));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.Z0(i16, Float.floatToRawIntBits(((Float) uq1.f(j10, obj)).floatValue()));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.a1(i16, m(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.a1(i16, m(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.I(i16, l(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.c1(i16, m(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.Z0(i16, l(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.e1(i16, ((Boolean) uq1.f(j10, obj)).booleanValue());
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (r(i16, obj, i13)) {
                        Object object4 = unsafe.getObject(obj, j10);
                        if (object4 instanceof String) {
                            xo1Var.h1(i16, (String) object4);
                        } else {
                            xo1Var.i1(i16, (qo1) object4);
                        }
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (r(i16, obj, i13)) {
                        fl0Var.q(i16, unsafe.getObject(obj, j10), A(i13));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.i1(i16, (qo1) unsafe.getObject(obj, j10));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.K(i16, l(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.I(i16, l(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.Z0(i16, l(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (r(i16, obj, i13)) {
                        xo1Var.c1(i16, m(j10, obj));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (r(i16, obj, i13)) {
                        int iL = l(j10, obj);
                        xo1Var.K(i16, (iL >> 31) ^ (iL + iL));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (r(i16, obj, i13)) {
                        long jM = m(j10, obj);
                        xo1Var.a1(i16, (jM >> 63) ^ (jM + jM));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (r(i16, obj, i13)) {
                        Object object5 = unsafe.getObject(obj, j10);
                        xo1Var.F(i16, 3);
                        A(i13).e((ho1) object5, fl0Var);
                        xo1Var.F(i16, 4);
                    }
                    break;
                default:
                    break;
            }
            i13 += 3;
            i11 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x0538 A[PHI: r18
      0x0538: PHI (r18v19 int) = (r18v3 int), (r18v4 int), (r18v7 int), (r18v10 int), (r18v11 int), (r18v12 int), (r18v16 int), (r18v20 int) binds: [B:200:0x06fe, B:196:0x06de, B:190:0x069f, B:165:0x05d1, B:161:0x05b3, B:157:0x0595, B:150:0x055b, B:144:0x0536] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.ads.jq1
    public final int f(fp1 fp1Var) {
        int i4;
        int iA;
        int iA2;
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iA3;
        int iA4;
        int iNumberOfLeadingZeros3;
        int iB;
        int iA5;
        int iA6;
        int iNumberOfLeadingZeros4;
        int iNumberOfLeadingZeros5;
        int i10;
        int i11;
        int iA7;
        int size;
        int iK0;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iB2;
        int iA12;
        int iA13;
        int iA14;
        int iNumberOfLeadingZeros6;
        int iNumberOfLeadingZeros7;
        int iNumberOfLeadingZeros8;
        int iB3;
        int iA15;
        int iNumberOfLeadingZeros9;
        int iNumberOfLeadingZeros10;
        int i12;
        int i13;
        fp1 fp1Var2 = fp1Var;
        Unsafe unsafe = f15735k;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int size2 = 0;
        while (true) {
            int[] iArr = this.f15736a;
            if (i16 >= iArr.length) {
                return fp1Var2.zzt.c() + size2;
            }
            int i18 = i(i16);
            int i19 = iArr[i16];
            int i20 = iArr[i16 + 2];
            int i21 = i20 & i14;
            int i22 = (i18 >>> 20) & 255;
            if (i22 <= 17) {
                if (i21 != i15) {
                    i17 = i21 == i14 ? 0 : unsafe.getInt(fp1Var2, i21);
                    i15 = i21;
                }
                i4 = 1 << (i20 >>> 20);
            } else {
                i4 = 0;
            }
            int i23 = i18 & i14;
            if (i22 >= ap1.f6303b.f6307a) {
                ap1.f6304c.getClass();
            }
            long j10 = i23;
            switch (i22) {
                case 0:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        iA = (a4.a.a(i19 << 3, 9, 352) >>> 6) + 8;
                        size2 += iA;
                    }
                    break;
                case 1:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        iA2 = a4.a.a(i19 << 3, 9, 352);
                        iA4 = (iA2 >>> 6) + 4;
                        size2 += iA4;
                    }
                    fp1Var2 = fp1Var;
                    break;
                case 2:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        long j11 = unsafe.getLong(fp1Var2, j10);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j11);
                        i10 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i11 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA = i10 + i11;
                        size2 += iA;
                    }
                    break;
                case 3:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        long j12 = unsafe.getLong(fp1Var2, j10);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(j12);
                        i10 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i11 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA = i10 + i11;
                        size2 += iA;
                    }
                    break;
                case 4:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        int i24 = unsafe.getInt(fp1Var2, j10);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(i24);
                        i10 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i11 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA = i10 + i11;
                        size2 += iA;
                    }
                    break;
                case 5:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        iA3 = a4.a.a(i19 << 3, 9, 352);
                        iA4 = (iA3 >>> 6) + 8;
                        size2 += iA4;
                    }
                    fp1Var2 = fp1Var;
                    break;
                case 6:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        iA2 = a4.a.a(i19 << 3, 9, 352);
                        iA4 = (iA2 >>> 6) + 4;
                        size2 += iA4;
                    }
                    fp1Var2 = fp1Var;
                    break;
                case 7:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        iA4 = (a4.a.a(i19 << 3, 9, 352) >>> 6) + 1;
                        size2 += iA4;
                    }
                    fp1Var2 = fp1Var;
                    break;
                case 8:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        int i25 = i19 << 3;
                        Object object = unsafe.getObject(fp1Var2, j10);
                        if (object instanceof qo1) {
                            iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i25) * 9;
                            iB = ((qo1) object).f();
                            iA5 = a4.a.a(iB, 9, 352);
                        } else {
                            iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i25) * 9;
                            iB = wq1.b((String) object);
                            iA5 = a4.a.a(iB, 9, 352);
                        }
                        iA = ((352 - iNumberOfLeadingZeros3) >>> 6) + (iA5 >>> 6) + iB;
                        size2 += iA;
                    }
                    break;
                case 9:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        Object object2 = unsafe.getObject(fp1Var2, j10);
                        jq1 jq1VarA = A(i16);
                        int iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        int iD = ((ho1) object2).d(jq1VarA);
                        iA6 = ((352 - iNumberOfLeadingZeros11) >>> 6) + (a4.a.a(iD, 9, 352) >>> 6) + iD;
                        size2 += iA6;
                    }
                    break;
                case 10:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        qo1 qo1Var = (qo1) unsafe.getObject(fp1Var2, j10);
                        iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iB = qo1Var.f();
                        iA5 = a4.a.a(iB, 9, 352);
                        iA = ((352 - iNumberOfLeadingZeros3) >>> 6) + (iA5 >>> 6) + iB;
                        size2 += iA;
                    }
                    break;
                case 11:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        int i26 = unsafe.getInt(fp1Var2, j10);
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros(i26);
                        i10 = (352 - iNumberOfLeadingZeros4) >>> 6;
                        i11 = (352 - (iNumberOfLeadingZeros5 * 9)) >>> 6;
                        iA = i10 + i11;
                        size2 += iA;
                    }
                    break;
                case 12:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        int i27 = unsafe.getInt(fp1Var2, j10);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros(i27);
                        i10 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i11 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA = i10 + i11;
                        size2 += iA;
                    }
                    break;
                case 13:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        iA2 = a4.a.a(i19 << 3, 9, 352);
                        iA4 = (iA2 >>> 6) + 4;
                        size2 += iA4;
                    }
                    fp1Var2 = fp1Var;
                    break;
                case 14:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        iA3 = a4.a.a(i19 << 3, 9, 352);
                        iA4 = (iA3 >>> 6) + 8;
                        size2 += iA4;
                    }
                    fp1Var2 = fp1Var;
                    break;
                case 15:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        int i28 = unsafe.getInt(fp1Var2, j10);
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros5 = Integer.numberOfLeadingZeros((i28 >> 31) ^ (i28 + i28));
                        i10 = (352 - iNumberOfLeadingZeros4) >>> 6;
                        i11 = (352 - (iNumberOfLeadingZeros5 * 9)) >>> 6;
                        iA = i10 + i11;
                        size2 += iA;
                    }
                    break;
                case 16:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        long j13 = unsafe.getLong(fp1Var2, j10);
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros2 = Long.numberOfLeadingZeros((j13 >> 63) ^ (j13 + j13));
                        i10 = (352 - iNumberOfLeadingZeros) >>> 6;
                        i11 = (640 - (iNumberOfLeadingZeros2 * 9)) >>> 6;
                        iA = i10 + i11;
                        size2 += iA;
                    }
                    break;
                case 17:
                    if (o(fp1Var2, i16, i15, i17, i4)) {
                        iA6 = s80.b(i19, (ho1) unsafe.getObject(fp1Var2, j10), A(i16));
                        size2 += iA6;
                    }
                    break;
                case 18:
                    iA7 = s80.a(i19, (List) unsafe.getObject(fp1Var2, j10));
                    size2 += iA7;
                    i15 = i15;
                    break;
                case 19:
                    iA7 = s80.q0(i19, (List) unsafe.getObject(fp1Var2, j10));
                    size2 += iA7;
                    i15 = i15;
                    break;
                case 20:
                    i15 = i15;
                    List list = (List) unsafe.getObject(fp1Var2, j10);
                    size2 += list.size() == 0 ? 0 : (list.size() * (a4.a.a(i19 << 3, 9, 352) >>> 6)) + s80.j0(list);
                    i15 = i15;
                    break;
                case 21:
                    i15 = i15;
                    List list2 = (List) unsafe.getObject(fp1Var2, j10);
                    size = list2.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iK0 = s80.k0(list2);
                        iA8 = a4.a.a(i19 << 3, 9, 352);
                        iA9 = (size * (iA8 >>> 6)) + iK0;
                    }
                    size2 += iA9;
                    i15 = i15;
                    break;
                case 22:
                    i15 = i15;
                    List list3 = (List) unsafe.getObject(fp1Var2, j10);
                    size = list3.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iK0 = s80.n0(list3);
                        iA8 = a4.a.a(i19 << 3, 9, 352);
                        iA9 = (size * (iA8 >>> 6)) + iK0;
                    }
                    size2 += iA9;
                    i15 = i15;
                    break;
                case 23:
                    iA7 = s80.a(i19, (List) unsafe.getObject(fp1Var2, j10));
                    size2 += iA7;
                    i15 = i15;
                    break;
                case 24:
                    iA7 = s80.q0(i19, (List) unsafe.getObject(fp1Var2, j10));
                    size2 += iA7;
                    i15 = i15;
                    break;
                case 25:
                    i15 = i15;
                    int size3 = ((List) unsafe.getObject(fp1Var2, j10)).size();
                    if (size3 == 0) {
                        iA9 = 0;
                    } else {
                        iA9 = ((a4.a.a(i19 << 3, 9, 352) >>> 6) + 1) * size3;
                    }
                    size2 += iA9;
                    i15 = i15;
                    break;
                case 26:
                    i15 = i15;
                    List list4 = (List) unsafe.getObject(fp1Var2, j10);
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iA10 = 0;
                    } else {
                        int i29 = 352;
                        int i30 = 9;
                        iA10 = (a4.a.a(i19 << 3, 9, 352) >>> 6) * size4;
                        int i31 = 0;
                        while (i31 < size4) {
                            Object obj = list4.get(i31);
                            if (obj instanceof qo1) {
                                int iF = ((qo1) obj).f();
                                iA10 = (a4.a.a(iF, i30, i29) >>> 6) + iF + iA10;
                            } else {
                                int iB4 = wq1.b((String) obj);
                                iA10 = (a4.a.a(iB4, i30, i29) >>> 6) + iB4 + iA10;
                            }
                            i31++;
                            i29 = 352;
                            i30 = 9;
                        }
                    }
                    size2 += iA10;
                    i15 = i15;
                    break;
                case 27:
                    i15 = i15;
                    List list5 = (List) unsafe.getObject(fp1Var2, j10);
                    jq1 jq1VarA2 = A(i16);
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iA11 = 0;
                    } else {
                        int i32 = 352;
                        int i33 = 9;
                        iA11 = (a4.a.a(i19 << 3, 9, 352) >>> 6) * size5;
                        int i34 = 0;
                        while (i34 < size5) {
                            int iD2 = ((ho1) list5.get(i34)).d(jq1VarA2);
                            iA11 += (a4.a.a(iD2, i33, i32) >>> 6) + iD2;
                            i34++;
                            i32 = 352;
                            i33 = 9;
                        }
                    }
                    size2 += iA11;
                    i15 = i15;
                    break;
                case 28:
                    i15 = i15;
                    List list6 = (List) unsafe.getObject(fp1Var2, j10);
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iA9 = 0;
                    } else {
                        int i35 = 352;
                        int i36 = 9;
                        iA9 = size6 * (a4.a.a(i19 << 3, 9, 352) >>> 6);
                        int i37 = 0;
                        while (i37 < list6.size()) {
                            int iF2 = ((qo1) list6.get(i37)).f();
                            iA9 += (a4.a.a(iF2, i36, i35) >>> 6) + iF2;
                            i37++;
                            i35 = 352;
                            i36 = 9;
                        }
                    }
                    size2 += iA9;
                    i15 = i15;
                    break;
                case 29:
                    i15 = i15;
                    List list7 = (List) unsafe.getObject(fp1Var2, j10);
                    size = list7.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iK0 = s80.o0(list7);
                        iA8 = a4.a.a(i19 << 3, 9, 352);
                        iA9 = (size * (iA8 >>> 6)) + iK0;
                    }
                    size2 += iA9;
                    i15 = i15;
                    break;
                case 30:
                    i15 = i15;
                    List list8 = (List) unsafe.getObject(fp1Var2, j10);
                    size = list8.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iK0 = s80.m0(list8);
                        iA8 = a4.a.a(i19 << 3, 9, 352);
                        iA9 = (size * (iA8 >>> 6)) + iK0;
                    }
                    size2 += iA9;
                    i15 = i15;
                    break;
                case 31:
                    iA7 = s80.q0(i19, (List) unsafe.getObject(fp1Var2, j10));
                    size2 += iA7;
                    i15 = i15;
                    break;
                case 32:
                    iA7 = s80.a(i19, (List) unsafe.getObject(fp1Var2, j10));
                    size2 += iA7;
                    i15 = i15;
                    break;
                case 33:
                    i15 = i15;
                    List list9 = (List) unsafe.getObject(fp1Var2, j10);
                    size = list9.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iK0 = s80.p0(list9);
                        iA8 = a4.a.a(i19 << 3, 9, 352);
                        iA9 = (size * (iA8 >>> 6)) + iK0;
                    }
                    size2 += iA9;
                    i15 = i15;
                    break;
                case 34:
                    i15 = i15;
                    List list10 = (List) unsafe.getObject(fp1Var2, j10);
                    size = list10.size();
                    if (size == 0) {
                        iA9 = 0;
                    } else {
                        iK0 = s80.l0(list10);
                        iA8 = a4.a.a(i19 << 3, 9, 352);
                        iA9 = (size * (iA8 >>> 6)) + iK0;
                    }
                    size2 += iA9;
                    i15 = i15;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    i15 = i15;
                    int size7 = ((List) unsafe.getObject(fp1Var2, j10)).size() * 8;
                    if (size7 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size7) * 9)) >>> 6, size7, size2);
                    }
                    i15 = i15;
                    break;
                case 36:
                    i15 = i15;
                    int size8 = ((List) unsafe.getObject(fp1Var2, j10)).size() * 4;
                    if (size8 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size8) * 9)) >>> 6, size8, size2);
                    }
                    i15 = i15;
                    break;
                case 37:
                    i15 = i15;
                    int iJ0 = s80.j0((List) unsafe.getObject(fp1Var2, j10));
                    if (iJ0 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iJ0) * 9)) >>> 6, iJ0, size2);
                    }
                    i15 = i15;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    i15 = i15;
                    int iK1 = s80.k0((List) unsafe.getObject(fp1Var2, j10));
                    if (iK1 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iK1) * 9)) >>> 6, iK1, size2);
                    }
                    i15 = i15;
                    break;
                case 39:
                    i15 = i15;
                    int iN0 = s80.n0((List) unsafe.getObject(fp1Var2, j10));
                    if (iN0 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iN0) * 9)) >>> 6, iN0, size2);
                    }
                    i15 = i15;
                    break;
                case 40:
                    i15 = i15;
                    int size9 = ((List) unsafe.getObject(fp1Var2, j10)).size() * 8;
                    if (size9 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size9) * 9)) >>> 6, size9, size2);
                    }
                    i15 = i15;
                    break;
                case 41:
                    i15 = i15;
                    int size10 = ((List) unsafe.getObject(fp1Var2, j10)).size() * 4;
                    if (size10 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size10) * 9)) >>> 6, size10, size2);
                    }
                    i15 = i15;
                    break;
                case 42:
                    i15 = i15;
                    int size11 = ((List) unsafe.getObject(fp1Var2, j10)).size();
                    if (size11 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size11) * 9)) >>> 6, size11, size2);
                    }
                    i15 = i15;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    i15 = i15;
                    int iO0 = s80.o0((List) unsafe.getObject(fp1Var2, j10));
                    if (iO0 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iO0) * 9)) >>> 6, iO0, size2);
                    }
                    i15 = i15;
                    break;
                case 44:
                    i15 = i15;
                    int iM0 = s80.m0((List) unsafe.getObject(fp1Var2, j10));
                    if (iM0 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iM0) * 9)) >>> 6, iM0, size2);
                    }
                    i15 = i15;
                    break;
                case 45:
                    i15 = i15;
                    int size12 = ((List) unsafe.getObject(fp1Var2, j10)).size() * 4;
                    if (size12 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size12) * 9)) >>> 6, size12, size2);
                    }
                    i15 = i15;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    i15 = i15;
                    int size13 = ((List) unsafe.getObject(fp1Var2, j10)).size() * 8;
                    if (size13 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(size13) * 9)) >>> 6, size13, size2);
                    }
                    i15 = i15;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    i15 = i15;
                    int iP0 = s80.p0((List) unsafe.getObject(fp1Var2, j10));
                    if (iP0 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iP0) * 9)) >>> 6, iP0, size2);
                    }
                    i15 = i15;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    i15 = i15;
                    int iL0 = s80.l0((List) unsafe.getObject(fp1Var2, j10));
                    if (iL0 > 0) {
                        size2 = l.c.b((352 - (Integer.numberOfLeadingZeros(i19 << 3) * 9)) >>> 6, (352 - (Integer.numberOfLeadingZeros(iL0) * 9)) >>> 6, iL0, size2);
                    }
                    i15 = i15;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    i15 = i15;
                    List list11 = (List) unsafe.getObject(fp1Var2, j10);
                    jq1 jq1VarA3 = A(i16);
                    int size14 = list11.size();
                    if (size14 == 0) {
                        iB2 = 0;
                    } else {
                        iB2 = 0;
                        for (int i38 = 0; i38 < size14; i38++) {
                            iB2 += s80.b(i19, (ho1) list11.get(i38), jq1VarA3);
                        }
                    }
                    size2 += iB2;
                    i15 = i15;
                    break;
                case 50:
                    xp1 xp1Var = (xp1) unsafe.getObject(fp1Var2, j10);
                    wp1 wp1Var = (wp1) B(i16);
                    if (xp1Var.isEmpty()) {
                        iA12 = 0;
                    } else {
                        iA12 = 0;
                        for (Map.Entry entry : xp1Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            wp1Var.getClass();
                            int iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                            ju0 ju0Var = wp1Var.f14287a;
                            int i39 = i15;
                            int iC = zo1.c((xq1) ju0Var.f9495c, 2, value) + zo1.c((xq1) ju0Var.f9494b, 1, key);
                            iA12 += ((352 - iNumberOfLeadingZeros12) >>> 6) + (a4.a.a(iC, 9, 352) >>> 6) + iC;
                            i15 = i39;
                        }
                    }
                    i15 = i15;
                    size2 += iA12;
                    i15 = i15;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        iA13 = a4.a.a(i19 << 3, 9, 352);
                        iA6 = (iA13 >>> 6) + 8;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        iA14 = a4.a.a(i19 << 3, 9, 352);
                        iA6 = (iA14 >>> 6) + 4;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        long jM = m(j10, fp1Var2);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros7 = Long.numberOfLeadingZeros(jM);
                        i12 = (352 - iNumberOfLeadingZeros6) >>> 6;
                        i13 = 640 - (iNumberOfLeadingZeros7 * 9);
                        iA6 = i12 + (i13 >>> 6);
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        long jM2 = m(j10, fp1Var2);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros7 = Long.numberOfLeadingZeros(jM2);
                        i12 = (352 - iNumberOfLeadingZeros6) >>> 6;
                        i13 = 640 - (iNumberOfLeadingZeros7 * 9);
                        iA6 = i12 + (i13 >>> 6);
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        int iL = l(j10, fp1Var2);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros7 = Long.numberOfLeadingZeros(iL);
                        i12 = (352 - iNumberOfLeadingZeros6) >>> 6;
                        i13 = 640 - (iNumberOfLeadingZeros7 * 9);
                        iA6 = i12 + (i13 >>> 6);
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        iA13 = a4.a.a(i19 << 3, 9, 352);
                        iA6 = (iA13 >>> 6) + 8;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        iA14 = a4.a.a(i19 << 3, 9, 352);
                        iA6 = (iA14 >>> 6) + 4;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        iA6 = (a4.a.a(i19 << 3, 9, 352) >>> 6) + 1;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        int i40 = i19 << 3;
                        Object object3 = unsafe.getObject(fp1Var2, j10);
                        if (object3 instanceof qo1) {
                            iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i40) * 9;
                            iB3 = ((qo1) object3).f();
                            iA15 = a4.a.a(iB3, 9, 352);
                        } else {
                            iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i40) * 9;
                            iB3 = wq1.b((String) object3);
                            iA15 = a4.a.a(iB3, 9, 352);
                        }
                        iA6 = ((352 - iNumberOfLeadingZeros8) >>> 6) + (iA15 >>> 6) + iB3;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        Object object4 = unsafe.getObject(fp1Var2, j10);
                        jq1 jq1VarA4 = A(i16);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iB3 = ((ho1) object4).d(jq1VarA4);
                        iA15 = a4.a.a(iB3, 9, 352);
                        iA6 = ((352 - iNumberOfLeadingZeros8) >>> 6) + (iA15 >>> 6) + iB3;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        qo1 qo1Var2 = (qo1) unsafe.getObject(fp1Var2, j10);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iB3 = qo1Var2.f();
                        iA15 = a4.a.a(iB3, 9, 352);
                        iA6 = ((352 - iNumberOfLeadingZeros8) >>> 6) + (iA15 >>> 6) + iB3;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        int iL2 = l(j10, fp1Var2);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(iL2);
                        i12 = (352 - iNumberOfLeadingZeros9) >>> 6;
                        i13 = 352 - (iNumberOfLeadingZeros10 * 9);
                        iA6 = i12 + (i13 >>> 6);
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        int iL3 = l(j10, fp1Var2);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros7 = Long.numberOfLeadingZeros(iL3);
                        i12 = (352 - iNumberOfLeadingZeros6) >>> 6;
                        i13 = 640 - (iNumberOfLeadingZeros7 * 9);
                        iA6 = i12 + (i13 >>> 6);
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        iA14 = a4.a.a(i19 << 3, 9, 352);
                        iA6 = (iA14 >>> 6) + 4;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        iA13 = a4.a.a(i19 << 3, 9, 352);
                        iA6 = (iA13 >>> 6) + 8;
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        int iL4 = l(j10, fp1Var2);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros((iL4 >> 31) ^ (iL4 + iL4));
                        i12 = (352 - iNumberOfLeadingZeros9) >>> 6;
                        i13 = 352 - (iNumberOfLeadingZeros10 * 9);
                        iA6 = i12 + (i13 >>> 6);
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        long jM3 = m(j10, fp1Var2);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i19 << 3) * 9;
                        iNumberOfLeadingZeros7 = Long.numberOfLeadingZeros((jM3 >> 63) ^ (jM3 + jM3));
                        i12 = (352 - iNumberOfLeadingZeros6) >>> 6;
                        i13 = 640 - (iNumberOfLeadingZeros7 * 9);
                        iA6 = i12 + (i13 >>> 6);
                        size2 += iA6;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (r(i19, fp1Var2, i16)) {
                        iA6 = s80.b(i19, (ho1) unsafe.getObject(fp1Var2, j10), A(i16));
                        size2 += iA6;
                    }
                    break;
            }
            i16 += 3;
            i14 = 1048575;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x021d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x01d1 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.jq1
    public final boolean g(fp1 fp1Var, fp1 fp1Var2) {
        boolean zC;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f15736a;
            if (i4 < iArr.length) {
                int i10 = i(i4);
                int i11 = (i10 >>> 20) & 255;
                if (i11 <= 50 || i11 >= 69) {
                    long j10 = i10 & 1048575;
                    switch (i11) {
                        case 0:
                            if (n(fp1Var, fp1Var2, i4)) {
                                xo1 xo1Var = uq1.f13663c;
                                if (Double.doubleToLongBits(xo1Var.Y0(j10, fp1Var)) != Double.doubleToLongBits(xo1Var.Y0(j10, fp1Var2))) {
                                }
                            }
                            break;
                        case 1:
                            if (n(fp1Var, fp1Var2, i4)) {
                                xo1 xo1Var2 = uq1.f13663c;
                                if (Float.floatToIntBits(xo1Var2.H(j10, fp1Var)) != Float.floatToIntBits(xo1Var2.H(j10, fp1Var2))) {
                                }
                            }
                            break;
                        case 2:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.d(fp1Var, j10) != uq1.d(fp1Var2, j10)) {
                            }
                            break;
                        case 3:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.d(fp1Var, j10) != uq1.d(fp1Var2, j10)) {
                            }
                            break;
                        case 4:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.b(j10, fp1Var) != uq1.b(j10, fp1Var2)) {
                            }
                            break;
                        case 5:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.d(fp1Var, j10) != uq1.d(fp1Var2, j10)) {
                            }
                            break;
                        case 6:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.b(j10, fp1Var) != uq1.b(j10, fp1Var2)) {
                            }
                            break;
                        case 7:
                            if (n(fp1Var, fp1Var2, i4)) {
                                xo1 xo1Var3 = uq1.f13663c;
                                if (xo1Var3.E(j10, fp1Var) != xo1Var3.E(j10, fp1Var2)) {
                                }
                            }
                            break;
                        case 8:
                            if (!n(fp1Var, fp1Var2, i4) || !s80.c(uq1.f(j10, fp1Var), uq1.f(j10, fp1Var2))) {
                            }
                            break;
                        case 9:
                            if (!n(fp1Var, fp1Var2, i4) || !s80.c(uq1.f(j10, fp1Var), uq1.f(j10, fp1Var2))) {
                            }
                            break;
                        case 10:
                            if (!n(fp1Var, fp1Var2, i4) || !s80.c(uq1.f(j10, fp1Var), uq1.f(j10, fp1Var2))) {
                            }
                            break;
                        case 11:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.b(j10, fp1Var) != uq1.b(j10, fp1Var2)) {
                            }
                            break;
                        case 12:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.b(j10, fp1Var) != uq1.b(j10, fp1Var2)) {
                            }
                            break;
                        case 13:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.b(j10, fp1Var) != uq1.b(j10, fp1Var2)) {
                            }
                            break;
                        case 14:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.d(fp1Var, j10) != uq1.d(fp1Var2, j10)) {
                            }
                            break;
                        case 15:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.b(j10, fp1Var) != uq1.b(j10, fp1Var2)) {
                            }
                            break;
                        case 16:
                            if (!n(fp1Var, fp1Var2, i4) || uq1.d(fp1Var, j10) != uq1.d(fp1Var2, j10)) {
                            }
                            break;
                        case 17:
                            if (!n(fp1Var, fp1Var2, i4) || !s80.c(uq1.f(j10, fp1Var), uq1.f(j10, fp1Var2))) {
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
                            zC = s80.c(uq1.f(j10, fp1Var), uq1.f(j10, fp1Var2));
                            if (zC) {
                            }
                            break;
                        case 50:
                            zC = s80.c(uq1.f(j10, fp1Var), uq1.f(j10, fp1Var2));
                            if (zC) {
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
                            long j11 = iArr[i4 + 2] & 1048575;
                            if (uq1.b(j11, fp1Var) == uq1.b(j11, fp1Var2) && s80.c(uq1.f(j10, fp1Var), uq1.f(j10, fp1Var2))) {
                            }
                            break;
                        default:
                            continue;
                    }
                }
                i4 += 3;
            } else {
                int i12 = this.f15744i;
                while (true) {
                    int[] iArr2 = this.f15742g;
                    if (i12 < iArr2.length) {
                        int i13 = iArr2[i12];
                        long j12 = iArr[i13 + 2] & 1048575;
                        if (uq1.b(j12, fp1Var) == uq1.b(j12, fp1Var2)) {
                            if (!r(0, fp1Var, i13)) {
                                long jI = i(i13) & 1048575;
                                if (!s80.c(uq1.f(jI, fp1Var), uq1.f(jI, fp1Var2))) {
                                }
                            }
                            i12++;
                        }
                    } else if (fp1Var.zzt.equals(fp1Var2.zzt)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final int h(fp1 fp1Var) {
        int i4;
        long jDoubleToLongBits;
        int i10;
        int iFloatToIntBits;
        int i11;
        int i12;
        int iHashCode = 0;
        for (int i13 = 0; i13 < this.f15736a.length; i13 += 3) {
            int i14 = i(i13);
            int i15 = (i14 >>> 20) & 255;
            if (i15 <= 50 || i15 >= 69) {
                long j10 = i14 & 1048575;
                int iHashCode2 = 37;
                switch (i15) {
                    case 0:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(uq1.f13663c.Y0(j10, fp1Var));
                        byte[] bArr = np1.f10964a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 1:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(uq1.f13663c.H(j10, fp1Var));
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 2:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = uq1.d(fp1Var, j10);
                        byte[] bArr2 = np1.f10964a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 3:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = uq1.d(fp1Var, j10);
                        byte[] bArr3 = np1.f10964a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 4:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = uq1.b(j10, fp1Var);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 5:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = uq1.d(fp1Var, j10);
                        byte[] bArr4 = np1.f10964a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 6:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = uq1.b(j10, fp1Var);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 7:
                        i4 = iHashCode * 53;
                        boolean zE = uq1.f13663c.E(j10, fp1Var);
                        byte[] bArr5 = np1.f10964a;
                        i11 = zE ? 1231 : 1237;
                        iHashCode = i4 + i11;
                        break;
                    case 8:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = ((String) uq1.f(j10, fp1Var)).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 9:
                        i12 = iHashCode * 53;
                        Object objF = uq1.f(j10, fp1Var);
                        if (objF != null) {
                            iHashCode2 = objF.hashCode();
                        }
                        iHashCode = i12 + iHashCode2;
                        break;
                    case 10:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = uq1.f(j10, fp1Var).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 11:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = uq1.b(j10, fp1Var);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 12:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = uq1.b(j10, fp1Var);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 13:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = uq1.b(j10, fp1Var);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 14:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = uq1.d(fp1Var, j10);
                        byte[] bArr6 = np1.f10964a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 15:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = uq1.b(j10, fp1Var);
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 16:
                        i4 = iHashCode * 53;
                        jDoubleToLongBits = uq1.d(fp1Var, j10);
                        byte[] bArr7 = np1.f10964a;
                        i11 = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i4 + i11;
                        break;
                    case 17:
                        i12 = iHashCode * 53;
                        Object objF2 = uq1.f(j10, fp1Var);
                        if (objF2 != null) {
                            iHashCode2 = objF2.hashCode();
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
                        iFloatToIntBits = uq1.f(j10, fp1Var).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                    case 50:
                        i10 = iHashCode * 53;
                        iFloatToIntBits = uq1.f(j10, fp1Var).hashCode();
                        iHashCode = i10 + iFloatToIntBits;
                        break;
                }
            }
        }
        int i16 = this.f15744i;
        while (true) {
            int[] iArr = this.f15742g;
            if (i16 >= iArr.length) {
                return fp1Var.zzt.hashCode() + (iHashCode * 53);
            }
            int i17 = iArr[i16];
            if (!r(0, fp1Var, i17)) {
                iHashCode = uq1.f(i(i17) & 1048575, fp1Var).hashCode() + (iHashCode * 53);
            }
            i16++;
        }
    }

    public final int i(int i4) {
        return this.f15736a[i4 + 1];
    }

    public final boolean n(fp1 fp1Var, fp1 fp1Var2, int i4) {
        return p(i4, fp1Var) == p(i4, fp1Var2);
    }

    public final boolean o(Object obj, int i4, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return p(i4, obj);
        }
        return (i11 & i12) != 0;
    }

    public final boolean p(int i4, Object obj) {
        int i10 = this.f15736a[i4 + 2];
        long j10 = i10 & 1048575;
        if (j10 == 1048575) {
            int i11 = i(i4);
            long j11 = i11 & 1048575;
            switch ((i11 >>> 20) & 255) {
                case 0:
                    if (Double.doubleToRawLongBits(uq1.f13663c.Y0(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(uq1.f13663c.H(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (uq1.d(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (uq1.d(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (uq1.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (uq1.d(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (uq1.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return uq1.f13663c.E(j11, obj);
                case 8:
                    Object objF = uq1.f(j11, obj);
                    if (objF instanceof String) {
                        if (((String) objF).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objF instanceof qo1)) {
                            throw new IllegalArgumentException();
                        }
                        if (qo1.f12119b.equals(objF)) {
                            return false;
                        }
                    }
                case 9:
                    if (uq1.f(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (qo1.f12119b.equals(uq1.f(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (uq1.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (uq1.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (uq1.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (uq1.d(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (uq1.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (uq1.d(obj, j11) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (uq1.f(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & uq1.b(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final void q(int i4, Object obj) {
        int i10 = this.f15736a[i4 + 2];
        long j10 = 1048575 & i10;
        if (j10 == 1048575) {
            return;
        }
        uq1.c(obj, (1 << (i10 >>> 20)) | uq1.b(j10, obj), j10);
    }

    public final boolean r(int i4, Object obj, int i10) {
        return uq1.b((long) (this.f15736a[i10 + 2] & 1048575), obj) == i4;
    }

    public final void s(int i4, Object obj, int i10) {
        uq1.c(obj, i4, this.f15736a[i10 + 2] & 1048575);
    }

    public final int t(int i4, int i10) {
        int[] iArr = this.f15736a;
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
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38921. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int v(java.lang.Object r37, byte[] r38, int r39, int r40, int r41, com.google.android.gms.internal.ads.ko1 r42) {
        /*
            Method dump skipped, instruction units count: 3892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zp1.v(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.ko1):int");
    }

    public final void y(int i4, Object obj, Object obj2) {
        if (p(i4, obj2)) {
            int i10 = i(i4) & 1048575;
            Unsafe unsafe = f15735k;
            long j10 = i10;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.f15736a[i4];
                String string = obj2.toString();
                StringBuilder sb2 = new StringBuilder(s.f0.e(i11, 38) + string.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(string);
                throw new IllegalStateException(sb2.toString());
            }
            jq1 jq1VarA = A(i4);
            if (!p(i4, obj)) {
                if (j(object)) {
                    fp1 fp1VarZza = jq1VarA.zza();
                    jq1VarA.b(fp1VarZza, object);
                    unsafe.putObject(obj, j10, fp1VarZza);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                q(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!j(object2)) {
                fp1 fp1VarZza2 = jq1VarA.zza();
                jq1VarA.b(fp1VarZza2, object2);
                unsafe.putObject(obj, j10, fp1VarZza2);
                object2 = fp1VarZza2;
            }
            jq1VarA.b(object2, object);
        }
    }

    public final void z(int i4, Object obj, Object obj2) {
        int[] iArr = this.f15736a;
        int i10 = iArr[i4];
        if (r(i10, obj2, i4)) {
            int i11 = i(i4) & 1048575;
            Unsafe unsafe = f15735k;
            long j10 = i11;
            Object object = unsafe.getObject(obj2, j10);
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
            jq1 jq1VarA = A(i4);
            if (!r(i10, obj, i4)) {
                if (j(object)) {
                    fp1 fp1VarZza = jq1VarA.zza();
                    jq1VarA.b(fp1VarZza, object);
                    unsafe.putObject(obj, j10, fp1VarZza);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                s(i10, obj, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!j(object2)) {
                fp1 fp1VarZza2 = jq1VarA.zza();
                jq1VarA.b(fp1VarZza2, object2);
                unsafe.putObject(obj, j10, fp1VarZza2);
                object2 = fp1VarZza2;
            }
            jq1VarA.b(object2, object);
        }
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final fp1 zza() {
        return ((fp1) this.f15740e).o();
    }

    @Override // com.google.android.gms.internal.ads.jq1
    public final boolean zzl(Object obj) {
        int i4;
        int i10;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i11 < this.f15743h) {
            int i14 = this.f15742g[i11];
            int i15 = i(i14);
            int[] iArr = this.f15736a;
            int i16 = iArr[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i13) {
                if (i17 != 1048575) {
                    i12 = f15735k.getInt(obj, i17);
                }
                i10 = i12;
                i4 = i17;
            } else {
                i4 = i13;
                i10 = i12;
            }
            Object obj2 = obj;
            if ((268435456 & i15) == 0 || o(obj2, i14, i4, i10, i18)) {
                int i19 = (i15 >>> 20) & 255;
                if (i19 != 9 && i19 != 17) {
                    if (i19 != 27) {
                        if (i19 == 60 || i19 == 68) {
                            if (!r(iArr[i14], obj2, i14) || A(i14).zzl(uq1.f(i15 & 1048575, obj2))) {
                                i11++;
                                obj = obj2;
                                i13 = i4;
                                i12 = i10;
                            }
                        } else if (i19 != 49) {
                            if (i19 != 50) {
                                continue;
                            } else {
                                xp1 xp1Var = (xp1) uq1.f(i15 & 1048575, obj2);
                                if (!xp1Var.isEmpty() && ((xq1) ((wp1) B(i14)).f14287a.f9495c).f14626a == yq1.E) {
                                    jq1 jq1VarA = null;
                                    for (Object obj3 : xp1Var.values()) {
                                        if (jq1VarA == null) {
                                            jq1VarA = dq1.f7363b.a(((fp1) obj3).getClass());
                                        }
                                        if (!jq1VarA.zzl(obj3)) {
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
                    List list = (List) uq1.f(i15 & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        jq1 jq1VarA2 = A(i14);
                        for (int i20 = 0; i20 < list.size(); i20++) {
                            if (jq1VarA2.zzl(list.get(i20))) {
                            }
                        }
                    }
                    i11++;
                    obj = obj2;
                    i13 = i4;
                    i12 = i10;
                } else if (!o(obj2, i14, i4, i10, i18) || A(i14).zzl(uq1.f(i15 & 1048575, obj2))) {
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
