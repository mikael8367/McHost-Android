package com.google.android.gms.internal.p000firebaseauthapi;

import a4.a;
import androidx.datastore.preferences.protobuf.k;
import com.google.android.gms.internal.ads.hc;
import com.google.android.gms.internal.ads.ko1;
import com.google.android.gms.internal.ads.uo1;
import com.google.protobuf.CodedOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;
import t.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e2 implements l2 {
    public static final int[] j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Unsafe f16342k = u2.f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f16343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f16344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c1 f16347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f16348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f16349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f16351i;

    public e2(int[] iArr, Object[] objArr, int i4, int i10, c1 c1Var, int[] iArr2, int i11, int i12, p3 p3Var) {
        this.f16343a = iArr;
        this.f16344b = objArr;
        this.f16345c = i4;
        this.f16346d = i10;
        this.f16348f = c1Var instanceof u1;
        this.f16349g = iArr2;
        this.f16350h = i11;
        this.f16351i = i12;
        this.f16347e = c1Var;
    }

    public static void H(Object obj) {
        if (!I(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static boolean I(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof u1) {
            return ((u1) obj).r();
        }
        return true;
    }

    public static int k(long j10, Object obj) {
        return ((Integer) u2.l(j10, obj)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0257  */
    /* JADX WARN: Code duplicated, block: B:126:0x025a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0277  */
    /* JADX WARN: Code duplicated, block: B:131:0x027c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0335  */
    /* JADX WARN: Code duplicated, block: B:183:0x0389  */
    public static e2 m(m2 m2Var, p3 p3Var) {
        int i4;
        int iCharAt;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr;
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
        int i24;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        Field fieldP;
        int i30;
        char cCharAt8;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldP2;
        int i34;
        Object obj2;
        Field fieldP3;
        int i35;
        char cCharAt9;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        if (f16342k == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(m2Var instanceof m2)) {
            if (m2Var == null) {
                throw new NoSuchMethodError();
            }
            throw new ClassCastException();
        }
        String str = m2Var.f16638b;
        int length = str.length();
        int i39 = 55296;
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
                i38 = i41 + 1;
                cCharAt12 = str.charAt(i41);
                if (cCharAt12 < 55296) {
                    break;
                }
                i42 |= (cCharAt12 & 8191) << i43;
                i43 += 13;
                i41 = i38;
            }
            iCharAt2 = i42 | (cCharAt12 << i43);
            i41 = i38;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i14 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i16 = 0;
            iArr = j;
            i15 = 0;
        } else {
            int i44 = i41 + 1;
            int iCharAt3 = str.charAt(i41);
            if (iCharAt3 >= 55296) {
                int i45 = iCharAt3 & 8191;
                int i46 = 13;
                while (true) {
                    i23 = i44 + 1;
                    cCharAt7 = str.charAt(i44);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt7 & 8191) << i46;
                    i46 += 13;
                    i44 = i23;
                }
                iCharAt3 = i45 | (cCharAt7 << i46);
                i44 = i23;
            }
            int i47 = i44 + 1;
            int iCharAt4 = str.charAt(i44);
            if (iCharAt4 >= 55296) {
                int i48 = iCharAt4 & 8191;
                int i49 = 13;
                while (true) {
                    i22 = i47 + 1;
                    cCharAt6 = str.charAt(i47);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = i22;
                }
                iCharAt4 = i48 | (cCharAt6 << i49);
                i47 = i22;
            }
            int i50 = i47 + 1;
            int iCharAt5 = str.charAt(i47);
            if (iCharAt5 >= 55296) {
                int i51 = iCharAt5 & 8191;
                int i52 = 13;
                while (true) {
                    i21 = i50 + 1;
                    cCharAt5 = str.charAt(i50);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt5 & 8191) << i52;
                    i52 += 13;
                    i50 = i21;
                }
                iCharAt5 = i51 | (cCharAt5 << i52);
                i50 = i21;
            }
            int i53 = i50 + 1;
            int iCharAt6 = str.charAt(i50);
            if (iCharAt6 >= 55296) {
                int i54 = iCharAt6 & 8191;
                int i55 = 13;
                while (true) {
                    i20 = i53 + 1;
                    cCharAt4 = str.charAt(i53);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i20;
                }
                iCharAt6 = i54 | (cCharAt4 << i55);
                i53 = i20;
            }
            int i56 = i53 + 1;
            iCharAt = str.charAt(i53);
            if (iCharAt >= 55296) {
                int i57 = iCharAt & 8191;
                int i58 = 13;
                while (true) {
                    i19 = i56 + 1;
                    cCharAt3 = str.charAt(i56);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i19;
                }
                iCharAt = i57 | (cCharAt3 << i58);
                i56 = i19;
            }
            int i59 = i56 + 1;
            int iCharAt7 = str.charAt(i56);
            if (iCharAt7 >= 55296) {
                int i60 = iCharAt7 & 8191;
                int i61 = 13;
                while (true) {
                    i18 = i59 + 1;
                    cCharAt2 = str.charAt(i59);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt2 & 8191) << i61;
                    i61 += 13;
                    i59 = i18;
                }
                iCharAt7 = i60 | (cCharAt2 << i61);
                i59 = i18;
            }
            int i62 = i59 + 1;
            if (str.charAt(i59) >= 55296) {
                while (true) {
                    i17 = i62 + 1;
                    if (str.charAt(i62) < 55296) {
                        break;
                    }
                    i62 = i17;
                }
                i62 = i17;
            }
            int i63 = i62 + 1;
            int iCharAt8 = str.charAt(i62);
            if (iCharAt8 >= 55296) {
                int i64 = iCharAt8 & 8191;
                int i65 = 13;
                while (true) {
                    i10 = i63 + 1;
                    cCharAt = str.charAt(i63);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i64 |= (cCharAt & 8191) << i65;
                    i65 += 13;
                    i63 = i10;
                }
                iCharAt8 = i64 | (cCharAt << i65);
            } else {
                i10 = i63;
            }
            int[] iArr2 = new int[iCharAt8 + iCharAt7 + iCharAt3];
            int i66 = (iCharAt3 << 1) + iCharAt4;
            int i67 = iCharAt7;
            i11 = iCharAt5;
            i12 = i67;
            i13 = iCharAt6;
            i14 = i66;
            iArr = iArr2;
            i15 = iCharAt3;
            i41 = i10;
            i16 = iCharAt8;
        }
        Unsafe unsafe = f16342k;
        Object[] objArr = m2Var.f16639c;
        Class<?> cls = m2Var.f16637a.getClass();
        int i68 = 1;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt << 1];
        int i69 = i16 + i12;
        int i70 = i69;
        int i71 = i16;
        int i72 = 0;
        int i73 = 0;
        while (i41 < length) {
            int i74 = i41 + 1;
            int iCharAt9 = str.charAt(i41);
            if (iCharAt9 >= i39) {
                int i75 = iCharAt9 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i37 = i76 + 1;
                    cCharAt11 = str.charAt(i76);
                    i24 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i37;
                    length = i24;
                }
                iCharAt9 = i75 | (cCharAt11 << i77);
                i25 = i37;
            } else {
                i24 = length;
                i25 = i74;
            }
            int i78 = i25 + 1;
            int iCharAt10 = str.charAt(i25);
            Object[] objArr3 = objArr;
            char c10 = 55296;
            if (iCharAt10 >= 55296) {
                int i79 = iCharAt10 & 8191;
                int i80 = 13;
                while (true) {
                    i36 = i78 + 1;
                    cCharAt10 = str.charAt(i78);
                    if (cCharAt10 < c10) {
                        break;
                    }
                    i79 |= (cCharAt10 & 8191) << i80;
                    i80 += 13;
                    i78 = i36;
                    c10 = 55296;
                }
                iCharAt10 = i79 | (cCharAt10 << i80);
                i78 = i36;
            }
            int i81 = iCharAt10 & 255;
            int i82 = iCharAt9;
            if ((iCharAt10 & 1024) != 0) {
                iArr[i73] = i72;
                i73++;
            }
            int[] iArr4 = iArr3;
            if (i81 >= 51) {
                int i83 = i78 + 1;
                int iCharAt11 = str.charAt(i78);
                char c11 = 55296;
                if (iCharAt11 >= 55296) {
                    int i84 = iCharAt11 & 8191;
                    int i85 = 13;
                    while (true) {
                        i35 = i83 + 1;
                        cCharAt9 = str.charAt(i83);
                        if (cCharAt9 < c11) {
                            break;
                        }
                        i84 |= (cCharAt9 & 8191) << i85;
                        i85 += 13;
                        i83 = i35;
                        c11 = 55296;
                    }
                    iCharAt11 = i84 | (cCharAt9 << i85);
                    i83 = i35;
                }
                int i86 = i81 - 51;
                i28 = i83;
                if (i86 == 9 || i86 == 17) {
                    int i87 = i68;
                    i32 = i14 + 1;
                    objArr2[((i72 / 3) << i87) + i87] = objArr3[i14];
                } else {
                    if (i86 == 12) {
                        int i88 = i68;
                        if (f.b(m2Var.a(), i88) || (iCharAt10 & 2048) != 0) {
                            i32 = i14 + 1;
                            objArr2[((i72 / 3) << i88) + i88] = objArr3[i14];
                        }
                    }
                    i33 = iCharAt11 << 1;
                    obj = objArr3[i33];
                    if (obj instanceof Field) {
                        fieldP2 = (Field) obj;
                    } else {
                        fieldP2 = p(cls, (String) obj);
                        objArr3[i33] = fieldP2;
                        iArr[i70] = i72;
                        i70++;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP2);
                    i34 = i33 + 1;
                    obj2 = objArr3[i34];
                    if (obj2 instanceof Field) {
                        fieldP3 = (Field) obj2;
                    } else {
                        fieldP3 = p(cls, (String) obj2);
                        objArr3[i34] = fieldP3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i29 = 0;
                    i68 = 1;
                    i26 = i15;
                }
                i14 = i32;
                i33 = iCharAt11 << 1;
                obj = objArr3[i33];
                if (obj instanceof Field) {
                    fieldP2 = (Field) obj;
                } else {
                    fieldP2 = p(cls, (String) obj);
                    objArr3[i33] = fieldP2;
                    iArr[i70] = i72;
                    i70++;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldP2);
                i34 = i33 + 1;
                obj2 = objArr3[i34];
                if (obj2 instanceof Field) {
                    fieldP3 = (Field) obj2;
                } else {
                    fieldP3 = p(cls, (String) obj2);
                    objArr3[i34] = fieldP3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i29 = 0;
                i68 = 1;
                i26 = i15;
            } else {
                int i89 = i14 + 1;
                Field fieldP4 = p(cls, (String) objArr3[i14]);
                if (i81 == 9 || i81 == 17) {
                    i26 = i15;
                    objArr2[((i72 / 3) << 1) + 1] = fieldP4.getType();
                } else {
                    if (i81 == 27 || i81 == 49) {
                        i26 = i15;
                        i31 = i14 + 2;
                        objArr2[((i72 / 3) << 1) + 1] = objArr3[i89];
                    } else if (i81 == 12 || i81 == 30 || i81 == 44) {
                        i26 = i15;
                        if (m2Var.a() == 1 || (iCharAt10 & 2048) != 0) {
                            i31 = i14 + 2;
                            objArr2[((i72 / 3) << 1) + 1] = objArr3[i89];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                        if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 || i81 > 17) {
                            i68 = 1;
                            iObjectFieldOffset2 = 1048575;
                            i28 = i78;
                            i14 = i27;
                            i29 = 0;
                        } else {
                            int i90 = i78 + 1;
                            int iCharAt12 = str.charAt(i78);
                            if (iCharAt12 >= 55296) {
                                int i91 = iCharAt12 & 8191;
                                int i92 = 13;
                                while (true) {
                                    i30 = i90 + 1;
                                    cCharAt8 = str.charAt(i90);
                                    if (cCharAt8 < 55296) {
                                        break;
                                    }
                                    i91 |= (cCharAt8 & 8191) << i92;
                                    i92 += 13;
                                    i90 = i30;
                                }
                                iCharAt12 = i91 | (cCharAt8 << i92);
                                i90 = i30;
                            }
                            i68 = 1;
                            int i93 = (iCharAt12 / 32) + (i26 << 1);
                            Object obj3 = objArr3[i93];
                            if (obj3 instanceof Field) {
                                fieldP = (Field) obj3;
                            } else {
                                fieldP = p(cls, (String) obj3);
                                objArr3[i93] = fieldP;
                            }
                            int i94 = i90;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP);
                            i29 = iCharAt12 % 32;
                            i14 = i27;
                            i28 = i94;
                        }
                    } else {
                        if (i81 == 50) {
                            int i95 = i71 + 1;
                            iArr[i71] = i72;
                            int i96 = (i72 / 3) << 1;
                            int i97 = i14 + 2;
                            objArr2[i96] = objArr3[i89];
                            if ((iCharAt10 & 2048) != 0) {
                                objArr2[i96 + 1] = objArr3[i97];
                                i26 = i15;
                                i71 = i95;
                                i27 = i14 + 3;
                            } else {
                                i26 = i15;
                                i27 = i97;
                                i71 = i95;
                            }
                        } else {
                            i26 = i15;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                        if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                            i68 = 1;
                            iObjectFieldOffset2 = 1048575;
                            i28 = i78;
                            i14 = i27;
                            i29 = 0;
                        } else {
                            i68 = 1;
                            iObjectFieldOffset2 = 1048575;
                            i28 = i78;
                            i14 = i27;
                            i29 = 0;
                        }
                    }
                    i27 = i31;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                    if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        i68 = 1;
                        iObjectFieldOffset2 = 1048575;
                        i28 = i78;
                        i14 = i27;
                        i29 = 0;
                    } else {
                        i68 = 1;
                        iObjectFieldOffset2 = 1048575;
                        i28 = i78;
                        i14 = i27;
                        i29 = 0;
                    }
                }
                i27 = i89;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                if ((iCharAt10 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    i68 = 1;
                    iObjectFieldOffset2 = 1048575;
                    i28 = i78;
                    i14 = i27;
                    i29 = 0;
                } else {
                    i68 = 1;
                    iObjectFieldOffset2 = 1048575;
                    i28 = i78;
                    i14 = i27;
                    i29 = 0;
                }
            }
            int i98 = i72 + 1;
            iArr4[i72] = i82;
            int i99 = i72 + 2;
            iArr4[i98] = ((iCharAt10 & 512) != 0 ? 536870912 : 0) | ((iCharAt10 & 256) != 0 ? 268435456 : 0) | ((iCharAt10 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i81 << 20) | iObjectFieldOffset;
            i72 += 3;
            iArr4[i99] = (i29 << 20) | iObjectFieldOffset2;
            objArr = objArr3;
            length = i24;
            i15 = i26;
            iArr3 = iArr4;
            str = str;
            i41 = i28;
            i39 = 55296;
        }
        return new e2(iArr3, objArr2, i11, i13, m2Var.f16637a, iArr, i16, i69, p3Var);
    }

    public static Field p(Class cls, String str) {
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
            StringBuilder sbL = a.l("Field ", str, " for ", name, " not found. Known fields are ");
            sbL.append(string);
            throw new RuntimeException(sbL.toString(), e10);
        }
    }

    public static long w(long j10, Object obj) {
        return ((Long) u2.l(j10, obj)).longValue();
    }

    public final int A(int i4) {
        return this.f16343a[i4 + 1];
    }

    public final boolean B(int i4, Object obj) {
        int i10 = this.f16343a[i4 + 2];
        long j10 = i10 & 1048575;
        if (j10 == 1048575) {
            int iA = A(i4);
            long j11 = iA & 1048575;
            switch ((iA & 267386880) >>> 20) {
                case 0:
                    if (Double.doubleToRawLongBits(u2.f16858c.a(obj, j11)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(u2.f16858c.g(obj, j11)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (u2.f16858c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (u2.f16858c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (u2.f16858c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (u2.f16858c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (u2.f16858c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return u2.f16858c.h(j11, obj);
                case 8:
                    Object objL = u2.l(j11, obj);
                    if (objL instanceof String) {
                        if (((String) objL).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objL instanceof f1)) {
                            throw new IllegalArgumentException();
                        }
                        if (f1.f16410b.equals(objL)) {
                            return false;
                        }
                    }
                case 9:
                    if (u2.l(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (f1.f16410b.equals(u2.l(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (u2.f16858c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (u2.f16858c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (u2.f16858c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (u2.f16858c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (u2.f16858c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (u2.f16858c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (u2.l(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & u2.f16858c.i(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean C(int i4, Object obj, int i10) {
        return u2.f16858c.i((long) (this.f16343a[i10 + 2] & 1048575), obj) == i4;
    }

    public final boolean D(u1 u1Var, u1 u1Var2, int i4) {
        return B(i4, u1Var) == B(i4, u1Var2);
    }

    public final void E(int i4) {
        if (this.f16344b[((i4 / 3) << 1) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final l2 F(int i4) {
        int i10 = (i4 / 3) << 1;
        Object[] objArr = this.f16344b;
        l2 l2Var = (l2) objArr[i10];
        if (l2Var != null) {
            return l2Var;
        }
        l2 l2VarA = k2.f16567c.a((Class) objArr[i10 + 1]);
        objArr[i10] = l2VarA;
        return l2VarA;
    }

    public final Object G(int i4) {
        return this.f16344b[(i4 / 3) << 1];
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void a(Object obj) {
        if (I(obj)) {
            if (obj instanceof u1) {
                u1 u1Var = (u1) obj;
                u1Var.j(Integer.MAX_VALUE);
                u1Var.zza = 0;
                u1Var.q();
            }
            int[] iArr = this.f16343a;
            int length = iArr.length;
            for (int i4 = 0; i4 < length; i4 += 3) {
                int iA = A(i4);
                long j10 = 1048575 & iA;
                int i10 = (iA & 267386880) >>> 20;
                if (i10 != 9) {
                    if (i10 != 60 && i10 != 68) {
                        switch (i10) {
                            case 17:
                                if (B(i4, obj)) {
                                    F(i4).a(f16342k.getObject(obj, j10));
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
                                d1 d1Var = (d1) ((x1) u2.l(j10, obj));
                                if (d1Var.f16302a) {
                                    d1Var.f16302a = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = f16342k;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((d2) object).f16304a = false;
                                    unsafe.putObject(obj, j10, object);
                                }
                                break;
                        }
                    } else if (C(iArr[i4], obj, i4)) {
                        F(i4).a(f16342k.getObject(obj, j10));
                    }
                } else if (B(i4, obj)) {
                    F(i4).a(f16342k.getObject(obj, j10));
                }
            }
            r2 r2Var = ((u1) obj).zzb;
            if (r2Var.f16768e) {
                r2Var.f16768e = false;
            }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final int b(u1 u1Var) {
        int i4;
        int iB;
        int length = this.f16343a.length;
        int iHashCode = 0;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iA = A(i10);
            int i11 = (267386880 & iA) >>> 20;
            if (i11 <= 50 || i11 >= 69) {
                long j10 = 1048575 & iA;
                int iHashCode2 = 37;
                switch (i11) {
                    case 0:
                        i4 = iHashCode * 53;
                        iB = w1.b(Double.doubleToLongBits(u2.f16858c.a(u1Var, j10)));
                        iHashCode = i4 + iB;
                        break;
                    case 1:
                        i4 = iHashCode * 53;
                        iB = Float.floatToIntBits(u2.f16858c.g(u1Var, j10));
                        iHashCode = i4 + iB;
                        break;
                    case 2:
                        i4 = iHashCode * 53;
                        iB = w1.b(u2.f16858c.j(j10, u1Var));
                        iHashCode = i4 + iB;
                        break;
                    case 3:
                        i4 = iHashCode * 53;
                        iB = w1.b(u2.f16858c.j(j10, u1Var));
                        iHashCode = i4 + iB;
                        break;
                    case 4:
                        i4 = iHashCode * 53;
                        iB = u2.f16858c.i(j10, u1Var);
                        iHashCode = i4 + iB;
                        break;
                    case 5:
                        i4 = iHashCode * 53;
                        iB = w1.b(u2.f16858c.j(j10, u1Var));
                        iHashCode = i4 + iB;
                        break;
                    case 6:
                        i4 = iHashCode * 53;
                        iB = u2.f16858c.i(j10, u1Var);
                        iHashCode = i4 + iB;
                        break;
                    case 7:
                        int i12 = iHashCode * 53;
                        boolean zH = u2.f16858c.h(j10, u1Var);
                        byte[] bArr = w1.f16916a;
                        iHashCode = i12 + (zH ? 1231 : 1237);
                        break;
                    case 8:
                        i4 = iHashCode * 53;
                        iB = ((String) u2.l(j10, u1Var)).hashCode();
                        iHashCode = i4 + iB;
                        break;
                    case 9:
                        Object objL = u2.l(j10, u1Var);
                        if (objL != null) {
                            iHashCode2 = objL.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
                        break;
                    case 10:
                        i4 = iHashCode * 53;
                        iB = u2.l(j10, u1Var).hashCode();
                        iHashCode = i4 + iB;
                        break;
                    case 11:
                        i4 = iHashCode * 53;
                        iB = u2.f16858c.i(j10, u1Var);
                        iHashCode = i4 + iB;
                        break;
                    case 12:
                        i4 = iHashCode * 53;
                        iB = u2.f16858c.i(j10, u1Var);
                        iHashCode = i4 + iB;
                        break;
                    case 13:
                        i4 = iHashCode * 53;
                        iB = u2.f16858c.i(j10, u1Var);
                        iHashCode = i4 + iB;
                        break;
                    case 14:
                        i4 = iHashCode * 53;
                        iB = w1.b(u2.f16858c.j(j10, u1Var));
                        iHashCode = i4 + iB;
                        break;
                    case 15:
                        i4 = iHashCode * 53;
                        iB = u2.f16858c.i(j10, u1Var);
                        iHashCode = i4 + iB;
                        break;
                    case 16:
                        i4 = iHashCode * 53;
                        iB = w1.b(u2.f16858c.j(j10, u1Var));
                        iHashCode = i4 + iB;
                        break;
                    case 17:
                        Object objL2 = u2.l(j10, u1Var);
                        if (objL2 != null) {
                            iHashCode2 = objL2.hashCode();
                        }
                        iHashCode = (iHashCode * 53) + iHashCode2;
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
                        i4 = iHashCode * 53;
                        iB = u2.l(j10, u1Var).hashCode();
                        iHashCode = i4 + iB;
                        break;
                    case 50:
                        i4 = iHashCode * 53;
                        iB = u2.l(j10, u1Var).hashCode();
                        iHashCode = i4 + iB;
                        break;
                }
            }
        }
        int i13 = this.f16351i;
        while (true) {
            int[] iArr = this.f16349g;
            if (i13 >= iArr.length) {
                return u1Var.zzb.hashCode() + (iHashCode * 53);
            }
            int i14 = iArr[i13];
            if (!C(0, u1Var, i14)) {
                iHashCode = u2.l(A(i14) & 1048575, u1Var).hashCode() + (iHashCode * 53);
            }
            i13++;
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final boolean c(Object obj) {
        int i4;
        int i10;
        e2 e2Var;
        Object obj2;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i12 < this.f16350h) {
            int i14 = this.f16349g[i12];
            int iA = A(i14);
            int[] iArr = this.f16343a;
            int i15 = iArr[i14 + 2];
            int i16 = i15 & 1048575;
            int i17 = 1 << (i15 >>> 20);
            if (i16 != i11) {
                if (i16 != 1048575) {
                    i13 = f16342k.getInt(obj, i16);
                }
                i10 = i13;
                i4 = i16;
            } else {
                i4 = i11;
                i10 = i13;
            }
            if ((268435456 & iA) != 0) {
                e2Var = this;
                obj2 = obj;
                if (!e2Var.u(obj2, i14, i4, i10, i17)) {
                }
                return false;
            }
            e2Var = this;
            obj2 = obj;
            int i18 = (267386880 & iA) >>> 20;
            if (i18 == 9 || i18 == 17) {
                if (e2Var.u(obj2, i14, i4, i10, i17) && !F(i14).c(u2.l(iA & 1048575, obj2))) {
                    return false;
                }
                i12++;
                obj = obj2;
                i11 = i4;
                i13 = i10;
            } else {
                if (i18 != 27) {
                    if (i18 == 60 || i18 == 68) {
                        if (C(iArr[i14], obj2, i14) && !F(i14).c(u2.l(iA & 1048575, obj2))) {
                            return false;
                        }
                    } else if (i18 != 49) {
                        if (i18 == 50 && !((d2) u2.l(iA & 1048575, obj2)).isEmpty()) {
                            if (G(i14) == null) {
                                throw new NoSuchMethodError();
                            }
                            throw new ClassCastException();
                        }
                    }
                    i12++;
                    obj = obj2;
                    i11 = i4;
                    i13 = i10;
                }
                List list = (List) u2.l(iA & 1048575, obj2);
                if (list.isEmpty()) {
                    continue;
                } else {
                    l2 l2VarF = F(i14);
                    for (int i19 = 0; i19 < list.size(); i19++) {
                        if (!l2VarF.c(list.get(i19))) {
                            return false;
                        }
                    }
                }
                i12++;
                obj = obj2;
                i11 = i4;
                i13 = i10;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0394  */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final int d(u1 u1Var) {
        int i4;
        int iR;
        int iO;
        int iR2;
        int iO2;
        int iR3;
        int iR4;
        int iN;
        int iR5;
        int iB;
        int iR6;
        int iE;
        int iR7;
        int size;
        int iV0;
        int iR8;
        int iR9;
        int size2;
        int iR10;
        int iR11;
        int iR12;
        int iE2;
        int iR13;
        int iO3;
        int i10;
        u1 u1Var2 = u1Var;
        Unsafe unsafe = f16342k;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int iX = 0;
        while (true) {
            int[] iArr = this.f16343a;
            if (i12 >= iArr.length) {
                return u1Var2.zzb.a() + iX;
            }
            int iA = A(i12);
            int i14 = (267386880 & iA) >>> 20;
            int i15 = iArr[i12];
            int i16 = iArr[i12 + 2];
            int i17 = i16 & 1048575;
            if (i14 <= 17) {
                if (i17 != i11) {
                    i13 = i17 == 1048575 ? 0 : unsafe.getInt(u1Var2, i17);
                    i11 = i17;
                }
                i4 = 1 << (i16 >>> 20);
            } else {
                i4 = 0;
            }
            long j10 = iA & 1048575;
            if (i14 >= q1.f16740b.f16744a) {
                int i18 = q1.f16741c.f16744a;
            }
            switch (i14) {
                case 0:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iX = hc.x(i15 << 3, 8, iX);
                    }
                    i12 += 3;
                    break;
                case 1:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iX = hc.x(i15 << 3, 4, iX);
                    }
                    u1Var2 = u1Var;
                    i12 += 3;
                    break;
                case 2:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        long j11 = unsafe.getLong(u1Var2, j10);
                        iR = m1.r(i15 << 3);
                        iO = m1.o(j11);
                        iE = iO + iR;
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                case 3:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        long j12 = unsafe.getLong(u1Var2, j10);
                        iR = m1.r(i15 << 3);
                        iO = m1.o(j12);
                        iE = iO + iR;
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                case 4:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        int i19 = unsafe.getInt(u1Var2, j10);
                        iR2 = m1.r(i15 << 3);
                        iO2 = m1.o(i19);
                        iN = iO2 + iR2;
                        iX += iN;
                    }
                    i12 += 3;
                    break;
                case 5:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iX = hc.x(i15 << 3, 8, iX);
                    }
                    u1Var2 = u1Var;
                    i12 += 3;
                    break;
                case 6:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iX = hc.x(i15 << 3, 4, iX);
                    }
                    u1Var2 = u1Var;
                    i12 += 3;
                    break;
                case 7:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iX = hc.x(i15 << 3, 1, iX);
                    }
                    u1Var2 = u1Var;
                    i12 += 3;
                    break;
                case 8:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        Object object = unsafe.getObject(u1Var2, j10);
                        if (object instanceof f1) {
                            iN = m1.n(i15, (f1) object);
                            iX += iN;
                        } else {
                            iR3 = m1.r(i15 << 3);
                            int iC = b8.c((String) object);
                            iR4 = m1.r(iC) + iC;
                            i10 = iR4 + iR3;
                            iX += i10;
                        }
                    }
                    i12 += 3;
                    break;
                case 9:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        Object object2 = unsafe.getObject(u1Var2, j10);
                        l2 l2VarF = F(i12);
                        iR5 = m1.r(i15 << 3);
                        iB = ((c1) object2).b(l2VarF);
                        iR6 = m1.r(iB);
                        i10 = iR6 + iB + iR5;
                        iX += i10;
                    }
                    i12 += 3;
                    break;
                case 10:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iN = m1.n(i15, (f1) unsafe.getObject(u1Var2, j10));
                        iX += iN;
                    }
                    i12 += 3;
                    break;
                case 11:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iX = hc.x(unsafe.getInt(u1Var2, j10), m1.r(i15 << 3), iX);
                    }
                    i12 += 3;
                    break;
                case 12:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        int i20 = unsafe.getInt(u1Var2, j10);
                        iR2 = m1.r(i15 << 3);
                        iO2 = m1.o(i20);
                        iN = iO2 + iR2;
                        iX += iN;
                    }
                    i12 += 3;
                    break;
                case 13:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iX = hc.x(i15 << 3, 4, iX);
                    }
                    u1Var2 = u1Var;
                    i12 += 3;
                    break;
                case 14:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iX = hc.x(i15 << 3, 8, iX);
                    }
                    u1Var2 = u1Var;
                    i12 += 3;
                    break;
                case 15:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        int i21 = unsafe.getInt(u1Var2, j10);
                        iR2 = m1.r(i15 << 3);
                        iO2 = m1.r(m1.u(i21));
                        iN = iO2 + iR2;
                        iX += iN;
                    }
                    i12 += 3;
                    break;
                case 16:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        long j13 = unsafe.getLong(u1Var2, j10);
                        iR = m1.r(i15 << 3);
                        iO = m1.o(m1.s(j13));
                        iE = iO + iR;
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                case 17:
                    if (u(u1Var2, i12, i11, i13, i4)) {
                        iE = g3.e(i15, (c1) unsafe.getObject(u1Var2, j10), F(i12));
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                case 18:
                    iE = g3.g0(i15, (List) unsafe.getObject(u1Var2, j10));
                    iX += iE;
                    i12 += 3;
                    break;
                case 19:
                    iE = g3.c0(i15, (List) unsafe.getObject(u1Var2, j10));
                    iX += iE;
                    i12 += 3;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(u1Var2, j10);
                    if (list.size() == 0) {
                        iR7 = 0;
                    } else {
                        iR7 = (m1.r(i15 << 3) * list.size()) + g3.n0(list);
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(u1Var2, j10);
                    size = list2.size();
                    if (size == 0) {
                        iR7 = 0;
                    } else {
                        iV0 = g3.v0(list2);
                        iR8 = m1.r(i15 << 3);
                        iR7 = (iR8 * size) + iV0;
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(u1Var2, j10);
                    size = list3.size();
                    if (size == 0) {
                        iR7 = 0;
                    } else {
                        iV0 = g3.k0(list3);
                        iR8 = m1.r(i15 << 3);
                        iR7 = (iR8 * size) + iV0;
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case 23:
                    iE = g3.g0(i15, (List) unsafe.getObject(u1Var2, j10));
                    iX += iE;
                    i12 += 3;
                    break;
                case 24:
                    iE = g3.c0(i15, (List) unsafe.getObject(u1Var2, j10));
                    iX += iE;
                    i12 += 3;
                    break;
                case 25:
                    int size3 = ((List) unsafe.getObject(u1Var2, j10)).size();
                    iX += size3 == 0 ? 0 : (m1.r(i15 << 3) + 1) * size3;
                    i12 += 3;
                    break;
                case 26:
                    List list4 = (List) unsafe.getObject(u1Var2, j10);
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iR7 = 0;
                    } else {
                        iR7 = m1.r(i15 << 3) * size4;
                        for (int i22 = 0; i22 < size4; i22++) {
                            Object obj = list4.get(i22);
                            if (obj instanceof f1) {
                                int iB2 = ((f1) obj).b();
                                iR7 = hc.x(iB2, iB2, iR7);
                            } else {
                                int iC2 = b8.c((String) obj);
                                iR7 = hc.x(iC2, iC2, iR7);
                            }
                        }
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case 27:
                    List list5 = (List) unsafe.getObject(u1Var2, j10);
                    l2 l2VarF2 = F(i12);
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iR9 = 0;
                    } else {
                        iR9 = m1.r(i15 << 3) * size5;
                        for (int i23 = 0; i23 < size5; i23++) {
                            int iB3 = ((c1) list5.get(i23)).b(l2VarF2);
                            iR9 = hc.x(iB3, iB3, iR9);
                        }
                    }
                    iX += iR9;
                    i12 += 3;
                    break;
                case 28:
                    List list6 = (List) unsafe.getObject(u1Var2, j10);
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iR7 = 0;
                    } else {
                        iR7 = m1.r(i15 << 3) * size6;
                        for (int i24 = 0; i24 < list6.size(); i24++) {
                            int iB4 = ((f1) list6.get(i24)).b();
                            iR7 = hc.x(iB4, iB4, iR7);
                        }
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case 29:
                    List list7 = (List) unsafe.getObject(u1Var2, j10);
                    size = list7.size();
                    if (size == 0) {
                        iR7 = 0;
                    } else {
                        iV0 = g3.t0(list7);
                        iR8 = m1.r(i15 << 3);
                        iR7 = (iR8 * size) + iV0;
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case 30:
                    List list8 = (List) unsafe.getObject(u1Var2, j10);
                    size = list8.size();
                    if (size == 0) {
                        iR7 = 0;
                    } else {
                        iV0 = g3.V(list8);
                        iR8 = m1.r(i15 << 3);
                        iR7 = (iR8 * size) + iV0;
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case 31:
                    iE = g3.c0(i15, (List) unsafe.getObject(u1Var2, j10));
                    iX += iE;
                    i12 += 3;
                    break;
                case 32:
                    iE = g3.g0(i15, (List) unsafe.getObject(u1Var2, j10));
                    iX += iE;
                    i12 += 3;
                    break;
                case 33:
                    List list9 = (List) unsafe.getObject(u1Var2, j10);
                    size = list9.size();
                    if (size == 0) {
                        iR7 = 0;
                    } else {
                        iV0 = g3.p0(list9);
                        iR8 = m1.r(i15 << 3);
                        iR7 = (iR8 * size) + iV0;
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case 34:
                    List list10 = (List) unsafe.getObject(u1Var2, j10);
                    size = list10.size();
                    if (size == 0) {
                        iR7 = 0;
                    } else {
                        iV0 = g3.r0(list10);
                        iR8 = m1.r(i15 << 3);
                        iR7 = (iR8 * size) + iV0;
                    }
                    iX += iR7;
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    size2 = ((List) unsafe.getObject(u1Var2, j10)).size() << 3;
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case 36:
                    size2 = ((List) unsafe.getObject(u1Var2, j10)).size() << 2;
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case 37:
                    size2 = g3.n0((List) unsafe.getObject(u1Var2, j10));
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    size2 = g3.v0((List) unsafe.getObject(u1Var2, j10));
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case 39:
                    size2 = g3.k0((List) unsafe.getObject(u1Var2, j10));
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case 40:
                    size2 = ((List) unsafe.getObject(u1Var2, j10)).size() << 3;
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case 41:
                    size2 = ((List) unsafe.getObject(u1Var2, j10)).size() << 2;
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case 42:
                    size2 = ((List) unsafe.getObject(u1Var2, j10)).size();
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    size2 = g3.t0((List) unsafe.getObject(u1Var2, j10));
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case 44:
                    size2 = g3.V((List) unsafe.getObject(u1Var2, j10));
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case 45:
                    size2 = ((List) unsafe.getObject(u1Var2, j10)).size() << 2;
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    size2 = ((List) unsafe.getObject(u1Var2, j10)).size() << 3;
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    size2 = g3.p0((List) unsafe.getObject(u1Var2, j10));
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    size2 = g3.r0((List) unsafe.getObject(u1Var2, j10));
                    if (size2 > 0) {
                        iR10 = m1.r(i15 << 3);
                        iR11 = m1.r(size2);
                        iR12 = iR11 + iR10 + size2;
                        iX += iR12;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    List list11 = (List) unsafe.getObject(u1Var2, j10);
                    l2 l2VarF3 = F(i12);
                    int size7 = list11.size();
                    if (size7 == 0) {
                        iE2 = 0;
                    } else {
                        iE2 = 0;
                        for (int i25 = 0; i25 < size7; i25++) {
                            iE2 += g3.e(i15, (c1) list11.get(i25), l2VarF3);
                        }
                    }
                    iX += iE2;
                    i12 += 3;
                    break;
                case 50:
                    d2 d2Var = (d2) unsafe.getObject(u1Var2, j10);
                    if (G(i12) != null) {
                        throw new ClassCastException();
                    }
                    if (d2Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = d2Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw new NoSuchMethodError();
                        }
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iX = hc.x(i15 << 3, 8, iX);
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iX = hc.x(i15 << 3, 4, iX);
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        long jW = w(j10, u1Var2);
                        iR3 = m1.r(i15 << 3);
                        iR4 = m1.o(jW);
                        i10 = iR4 + iR3;
                        iX += i10;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        long jW2 = w(j10, u1Var2);
                        iR3 = m1.r(i15 << 3);
                        iR4 = m1.o(jW2);
                        i10 = iR4 + iR3;
                        iX += i10;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        int iK = k(j10, u1Var2);
                        iR13 = m1.r(i15 << 3);
                        iO3 = m1.o(iK);
                        iE = iO3 + iR13;
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iX = hc.x(i15 << 3, 8, iX);
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iX = hc.x(i15 << 3, 4, iX);
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iX = hc.x(i15 << 3, 1, iX);
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        Object object3 = unsafe.getObject(u1Var2, j10);
                        if (object3 instanceof f1) {
                            iE = m1.n(i15, (f1) object3);
                            iX += iE;
                        } else {
                            int iR14 = m1.r(i15 << 3);
                            int iC3 = b8.c((String) object3);
                            iR12 = m1.r(iC3) + iC3 + iR14;
                            iX += iR12;
                        }
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        Object object4 = unsafe.getObject(u1Var2, j10);
                        l2 l2VarF4 = F(i12);
                        iR5 = m1.r(i15 << 3);
                        iB = ((c1) object4).b(l2VarF4);
                        iR6 = m1.r(iB);
                        i10 = iR6 + iB + iR5;
                        iX += i10;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iE = m1.n(i15, (f1) unsafe.getObject(u1Var2, j10));
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iX = hc.x(k(j10, u1Var2), m1.r(i15 << 3), iX);
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        int iK2 = k(j10, u1Var2);
                        iR13 = m1.r(i15 << 3);
                        iO3 = m1.o(iK2);
                        iE = iO3 + iR13;
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iX = hc.x(i15 << 3, 4, iX);
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iX = hc.x(i15 << 3, 8, iX);
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        int iK3 = k(j10, u1Var2);
                        iR13 = m1.r(i15 << 3);
                        iO3 = m1.r(m1.u(iK3));
                        iE = iO3 + iR13;
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        long jW3 = w(j10, u1Var2);
                        iR3 = m1.r(i15 << 3);
                        iR4 = m1.o(m1.s(jW3));
                        i10 = iR4 + iR3;
                        iX += i10;
                    }
                    i12 += 3;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (C(i15, u1Var2, i12)) {
                        iE = g3.e(i15, (c1) unsafe.getObject(u1Var2, j10), F(i12));
                        iX += iE;
                    }
                    i12 += 3;
                    break;
                default:
                    i12 += 3;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void e(Object obj, byte[] bArr, int i4, int i10, ko1 ko1Var) {
        l(obj, bArr, i4, i10, 0, ko1Var);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x05d0 A[LOOP:5: B:134:0x05ce->B:135:0x05d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x05da  */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void f(Object obj, k kVar, p1 p1Var) {
        int[] iArr = this.f16349g;
        int i4 = this.f16351i;
        int i10 = this.f16350h;
        byte[] bArr = w1.f16916a;
        p1Var.getClass();
        H(obj);
        r2 r2VarJ = null;
        while (true) {
            try {
                int iD0 = kVar.D0();
                int iJ = (iD0 < this.f16345c || iD0 > this.f16346d) ? -1 : j(iD0, 0);
                if (iJ >= 0) {
                    int iA = A(iJ);
                    boolean z2 = true;
                    switch ((267386880 & iA) >>> 20) {
                        case 0:
                            kVar.A0(1);
                            u2.f16858c.c(obj, iA & 1048575, ((uo1) kVar.f1326e).s());
                            x(iJ, obj);
                            continue;
                        case 1:
                            kVar.A0(5);
                            u2.f16858c.d(obj, iA & 1048575, ((uo1) kVar.f1326e).w());
                            x(iJ, obj);
                            continue;
                        case 2:
                            kVar.A0(0);
                            u2.c(obj, iA & 1048575, ((uo1) kVar.f1326e).R());
                            x(iJ, obj);
                            continue;
                        case 3:
                            kVar.A0(0);
                            u2.c(obj, iA & 1048575, ((uo1) kVar.f1326e).b0());
                            x(iJ, obj);
                            continue;
                        case 4:
                            kVar.A0(0);
                            u2.b(obj, ((uo1) kVar.f1326e).H(), iA & 1048575);
                            x(iJ, obj);
                            continue;
                        case 5:
                            kVar.A0(1);
                            u2.c(obj, iA & 1048575, ((uo1) kVar.f1326e).P());
                            x(iJ, obj);
                            continue;
                        case 6:
                            kVar.A0(5);
                            u2.b(obj, ((uo1) kVar.f1326e).G(), iA & 1048575);
                            x(iJ, obj);
                            continue;
                        case 7:
                            kVar.A0(0);
                            u2.f16858c.f(obj, iA & 1048575, ((uo1) kVar.f1326e).q0());
                            x(iJ, obj);
                            continue;
                        case 8:
                            q(iA, kVar, obj);
                            x(iJ, obj);
                            continue;
                        case 9:
                            Object obj2 = (c1) n(iJ, obj);
                            l2 l2VarF = F(iJ);
                            kVar.A0(2);
                            kVar.H0(obj2, l2VarF, p1Var);
                            v(iJ, obj, obj2);
                            continue;
                        case 10:
                            u2.d(obj, iA & 1048575, kVar.U0());
                            x(iJ, obj);
                            continue;
                        case 11:
                            kVar.A0(0);
                            u2.b(obj, ((uo1) kVar.f1326e).O(), iA & 1048575);
                            x(iJ, obj);
                            continue;
                        case 12:
                            kVar.A0(0);
                            int iD = ((uo1) kVar.f1326e).D();
                            E(iJ);
                            u2.b(obj, iD, iA & 1048575);
                            x(iJ, obj);
                            continue;
                        case 13:
                            kVar.A0(5);
                            u2.b(obj, ((uo1) kVar.f1326e).J(), iA & 1048575);
                            x(iJ, obj);
                            continue;
                        case 14:
                            kVar.A0(1);
                            u2.c(obj, iA & 1048575, ((uo1) kVar.f1326e).U());
                            x(iJ, obj);
                            continue;
                        case 15:
                            kVar.A0(0);
                            u2.b(obj, ((uo1) kVar.f1326e).L(), iA & 1048575);
                            x(iJ, obj);
                            continue;
                        case 16:
                            kVar.A0(0);
                            u2.c(obj, iA & 1048575, ((uo1) kVar.f1326e).Y());
                            x(iJ, obj);
                            continue;
                        case 17:
                            Object obj3 = (c1) n(iJ, obj);
                            l2 l2VarF2 = F(iJ);
                            kVar.A0(3);
                            kVar.F0(obj3, l2VarF2, p1Var);
                            v(iJ, obj, obj3);
                            continue;
                        case 18:
                            kVar.E0(b8.j(iA & 1048575, obj));
                            continue;
                        case 19:
                            kVar.L0(b8.j(iA & 1048575, obj));
                            continue;
                        case 20:
                            kVar.N0(b8.j(iA & 1048575, obj));
                            continue;
                        case 21:
                            kVar.Y0(b8.j(iA & 1048575, obj));
                            continue;
                        case 22:
                            kVar.M0(b8.j(iA & 1048575, obj));
                            continue;
                        case 23:
                            kVar.K0(b8.j(iA & 1048575, obj));
                            continue;
                        case 24:
                            kVar.I0(b8.j(iA & 1048575, obj));
                            continue;
                        case 25:
                            kVar.w0(b8.j(iA & 1048575, obj));
                            continue;
                        case 26:
                            if ((536870912 & iA) == 0) {
                                z2 = false;
                            }
                            if (!z2) {
                                kVar.S0(b8.j(iA & 1048575, obj));
                                continue;
                            } else {
                                kVar.T0(b8.j(iA & 1048575, obj));
                            }
                            break;
                        case 27:
                            kVar.C0(b8.j(iA & 1048575, obj), F(iJ), p1Var);
                            continue;
                        case 28:
                            kVar.B0(b8.j(iA & 1048575, obj));
                            continue;
                        case 29:
                            kVar.V0(b8.j(iA & 1048575, obj));
                            continue;
                        case 30:
                            kVar.G0(b8.j(iA & 1048575, obj));
                            E(iJ);
                            continue;
                        case 31:
                            kVar.O0(b8.j(iA & 1048575, obj));
                            continue;
                        case 32:
                            kVar.P0(b8.j(iA & 1048575, obj));
                            continue;
                        case 33:
                            kVar.Q0(b8.j(iA & 1048575, obj));
                            continue;
                        case 34:
                            kVar.R0(b8.j(iA & 1048575, obj));
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                            kVar.E0(b8.j(iA & 1048575, obj));
                            continue;
                        case 36:
                            kVar.L0(b8.j(iA & 1048575, obj));
                            continue;
                        case 37:
                            kVar.N0(b8.j(iA & 1048575, obj));
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                            kVar.Y0(b8.j(iA & 1048575, obj));
                            continue;
                        case 39:
                            kVar.M0(b8.j(iA & 1048575, obj));
                            continue;
                        case 40:
                            kVar.K0(b8.j(iA & 1048575, obj));
                            continue;
                        case 41:
                            kVar.I0(b8.j(iA & 1048575, obj));
                            continue;
                        case 42:
                            kVar.w0(b8.j(iA & 1048575, obj));
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                            kVar.V0(b8.j(iA & 1048575, obj));
                            continue;
                        case 44:
                            kVar.G0(b8.j(iA & 1048575, obj));
                            E(iJ);
                            continue;
                        case 45:
                            kVar.O0(b8.j(iA & 1048575, obj));
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                            kVar.P0(b8.j(iA & 1048575, obj));
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                            kVar.Q0(b8.j(iA & 1048575, obj));
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                            kVar.R0(b8.j(iA & 1048575, obj));
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                            kVar.x0(b8.j(iA & 1048575, obj), F(iJ), p1Var);
                            continue;
                        case 50:
                            Object objG = G(iJ);
                            long jA = A(iJ) & 1048575;
                            Object objL = u2.l(jA, obj);
                            if (objL == null) {
                                objL = d2.f16303b.d();
                                u2.d(obj, jA, objL);
                            } else if (!((d2) objL).f16304a) {
                                d2 d2VarD = d2.f16303b.d();
                                g3.l(d2VarD, objL);
                                u2.d(obj, jA, d2VarD);
                                objL = d2VarD;
                            }
                            g3.m0(objL);
                            if (objG != null) {
                                throw new ClassCastException();
                            }
                            throw new NoSuchMethodError();
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                            kVar.A0(1);
                            u2.d(obj, iA & 1048575, Double.valueOf(((uo1) kVar.f1326e).s()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                            kVar.A0(5);
                            u2.d(obj, iA & 1048575, Float.valueOf(((uo1) kVar.f1326e).w()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                            kVar.A0(0);
                            u2.d(obj, iA & 1048575, Long.valueOf(((uo1) kVar.f1326e).R()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                            kVar.A0(0);
                            u2.d(obj, iA & 1048575, Long.valueOf(((uo1) kVar.f1326e).b0()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                            kVar.A0(0);
                            u2.d(obj, iA & 1048575, Integer.valueOf(((uo1) kVar.f1326e).H()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                            kVar.A0(1);
                            u2.d(obj, iA & 1048575, Long.valueOf(((uo1) kVar.f1326e).P()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                            kVar.A0(5);
                            u2.d(obj, iA & 1048575, Integer.valueOf(((uo1) kVar.f1326e).G()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                            kVar.A0(0);
                            u2.d(obj, iA & 1048575, Boolean.valueOf(((uo1) kVar.f1326e).q0()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                            q(iA, kVar, obj);
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                            Object obj4 = (c1) o(iD0, obj, iJ);
                            l2 l2VarF3 = F(iJ);
                            kVar.A0(2);
                            kVar.H0(obj4, l2VarF3, p1Var);
                            r(obj, iD0, iJ, obj4);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                            u2.d(obj, iA & 1048575, kVar.U0());
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                            kVar.A0(0);
                            u2.d(obj, iA & 1048575, Integer.valueOf(((uo1) kVar.f1326e).O()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                            kVar.A0(0);
                            int iD2 = ((uo1) kVar.f1326e).D();
                            E(iJ);
                            u2.d(obj, iA & 1048575, Integer.valueOf(iD2));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                            kVar.A0(5);
                            u2.d(obj, iA & 1048575, Integer.valueOf(((uo1) kVar.f1326e).J()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                            kVar.A0(1);
                            u2.d(obj, iA & 1048575, Long.valueOf(((uo1) kVar.f1326e).U()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                            kVar.A0(0);
                            u2.d(obj, iA & 1048575, Integer.valueOf(((uo1) kVar.f1326e).L()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                            kVar.A0(0);
                            u2.d(obj, iA & 1048575, Long.valueOf(((uo1) kVar.f1326e).Y()));
                            y(iD0, obj, iJ);
                            continue;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                            Object obj5 = (c1) o(iD0, obj, iJ);
                            l2 l2VarF4 = F(iJ);
                            kVar.A0(3);
                            kVar.F0(obj5, l2VarF4, p1Var);
                            r(obj, iD0, iJ, obj5);
                            continue;
                        default:
                            if (r2VarJ == null) {
                                try {
                                    r2VarJ = p3.j(obj);
                                } catch (b2 unused) {
                                    if (r2VarJ == null) {
                                        r2VarJ = p3.j(obj);
                                    }
                                    if (!p3.i(0, kVar, r2VarJ)) {
                                        while (i10 < i4) {
                                            s(obj, iArr[i10], r2VarJ);
                                            i10++;
                                        }
                                        if (r2VarJ != null) {
                                            ((u1) obj).zzb = r2VarJ;
                                            return;
                                        }
                                        return;
                                    }
                                }
                                break;
                            }
                            if (!p3.i(0, kVar, r2VarJ)) {
                                while (i10 < i4) {
                                    s(obj, iArr[i10], r2VarJ);
                                    i10++;
                                }
                                if (r2VarJ != null) {
                                    ((u1) obj).zzb = r2VarJ;
                                    return;
                                }
                                return;
                            }
                            break;
                            break;
                    }
                    while (i10 < i4) {
                        s(obj, iArr[i10], r2VarJ);
                        i10++;
                    }
                    if (r2VarJ != null) {
                        ((u1) obj).zzb = r2VarJ;
                    }
                    throw th;
                }
                if (iD0 == Integer.MAX_VALUE) {
                    while (i10 < i4) {
                        s(obj, iArr[i10], r2VarJ);
                        i10++;
                    }
                    if (r2VarJ != null) {
                        ((u1) obj).zzb = r2VarJ;
                        return;
                    }
                    return;
                }
                if (r2VarJ == null) {
                    r2VarJ = p3.j(obj);
                }
                if (!p3.i(0, kVar, r2VarJ)) {
                    while (i10 < i4) {
                        s(obj, iArr[i10], r2VarJ);
                        i10++;
                    }
                    if (r2VarJ != null) {
                        ((u1) obj).zzb = r2VarJ;
                        return;
                    }
                    return;
                }
            } catch (Throwable th2) {
                while (i10 < i4) {
                    s(obj, iArr[i10], r2VarJ);
                    i10++;
                }
                if (r2VarJ != null) {
                    ((u1) obj).zzb = r2VarJ;
                }
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void g(Object obj, i7 i7Var) {
        boolean z2;
        int i4;
        boolean z8;
        e2 e2Var = this;
        m1 m1Var = (m1) i7Var.f16515b;
        int[] iArr = e2Var.f16343a;
        int length = iArr.length;
        Unsafe unsafe = f16342k;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            int iA = e2Var.A(i12);
            int i14 = iArr[i12];
            int i15 = (267386880 & iA) >>> 20;
            if (i15 <= 17) {
                int i16 = iArr[i12 + 2];
                z2 = true;
                int i17 = i16 & i10;
                if (i17 != i11) {
                    i13 = i17 == i10 ? 0 : unsafe.getInt(obj, i17);
                    i11 = i17;
                }
                i4 = 1 << (i16 >>> 20);
            } else {
                z2 = true;
                i4 = 0;
            }
            long j10 = iA & i10;
            switch (i15) {
                case 0:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        double dA = u2.f16858c.a(obj, j10);
                        m1Var.getClass();
                        m1Var.d(i14, Double.doubleToRawLongBits(dA));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 1:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        float fG = u2.f16858c.g(obj, j10);
                        m1Var.getClass();
                        m1Var.c(i14, Float.floatToRawIntBits(fG));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 2:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.l(i14, unsafe.getLong(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 3:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.l(i14, unsafe.getLong(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 4:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.k(i14, unsafe.getInt(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 5:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.d(i14, unsafe.getLong(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 6:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.c(i14, unsafe.getInt(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 7:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.g(i14, u2.f16858c.h(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 8:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            m1Var.f(i14, (String) object);
                        } else {
                            m1Var.e(i14, (f1) object);
                        }
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 9:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        i7Var.s(i14, unsafe.getObject(obj, j10), e2Var.F(i12));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 10:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.e(i14, (f1) unsafe.getObject(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 11:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.t(i14, unsafe.getInt(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 12:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.k(i14, unsafe.getInt(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 13:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.c(i14, unsafe.getInt(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 14:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.d(i14, unsafe.getLong(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 15:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.t(i14, m1.u(unsafe.getInt(obj, j10)));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 16:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        m1Var.l(i14, m1.s(unsafe.getLong(obj, j10)));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 17:
                    if (e2Var.u(obj, i12, i11, i13, i4)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        m1Var.q(i14, 3);
                        e2Var.F(i12).g((c1) object2, i7Var);
                        m1Var.q(i14, 4);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 18:
                    g3.Z(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 19:
                    g3.o0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 20:
                    g3.s0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 21:
                    g3.A0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 22:
                    g3.q0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 23:
                    g3.l0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 24:
                    g3.j0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 25:
                    g3.w(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 26:
                    int i18 = iArr[i12];
                    List list = (List) unsafe.getObject(obj, j10);
                    if (list != null && !list.isEmpty()) {
                        for (int i19 = 0; i19 < list.size(); i19++) {
                            m1Var.f(i18, (String) list.get(i19));
                        }
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 27:
                    int i20 = iArr[i12];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    l2 l2VarF = e2Var.F(i12);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i21 = 0; i21 < list2.size(); i21++) {
                            i7Var.s(i20, list2.get(i21), l2VarF);
                        }
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 28:
                    int i22 = iArr[i12];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i23 = 0; i23 < list3.size(); i23++) {
                            m1Var.e(i22, (f1) list3.get(i23));
                        }
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 29:
                    z8 = false;
                    g3.z0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 30:
                    z8 = false;
                    g3.f0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 31:
                    z8 = false;
                    g3.u0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 32:
                    z8 = false;
                    g3.w0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 33:
                    z8 = false;
                    g3.x0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 34:
                    z8 = false;
                    g3.y0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, false);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    g3.Z(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 36:
                    g3.o0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 37:
                    g3.s0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    g3.A0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 39:
                    g3.q0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 40:
                    g3.l0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 41:
                    g3.j0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 42:
                    g3.w(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    g3.z0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 44:
                    g3.f0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 45:
                    g3.u0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    g3.w0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    g3.x0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    g3.y0(iArr[i12], (List) unsafe.getObject(obj, j10), i7Var, z2);
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    int i24 = iArr[i12];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    l2 l2VarF2 = e2Var.F(i12);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i25 = 0; i25 < list4.size(); i25++) {
                            c1 c1Var = (c1) list4.get(i25);
                            m1Var.q(i24, 3);
                            l2VarF2.g(c1Var, i7Var);
                            m1Var.q(i24, 4);
                        }
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        if (e2Var.G(i12) != null) {
                            throw new ClassCastException();
                        }
                        throw new NoSuchMethodError();
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        double dDoubleValue = ((Double) u2.l(j10, obj)).doubleValue();
                        m1Var.getClass();
                        m1Var.d(i14, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        float fFloatValue = ((Float) u2.l(j10, obj)).floatValue();
                        m1Var.getClass();
                        m1Var.c(i14, Float.floatToRawIntBits(fFloatValue));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.l(i14, w(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.l(i14, w(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.k(i14, k(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.d(i14, w(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.c(i14, k(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.g(i14, ((Boolean) u2.l(j10, obj)).booleanValue());
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof String) {
                            m1Var.f(i14, (String) object3);
                        } else {
                            m1Var.e(i14, (f1) object3);
                        }
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        i7Var.s(i14, unsafe.getObject(obj, j10), e2Var.F(i12));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.e(i14, (f1) unsafe.getObject(obj, j10));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.t(i14, k(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.k(i14, k(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.c(i14, k(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.d(i14, w(j10, obj));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.t(i14, m1.u(k(j10, obj)));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        m1Var.l(i14, m1.s(w(j10, obj)));
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (e2Var.C(i14, obj, i12)) {
                        Object object4 = unsafe.getObject(obj, j10);
                        m1Var.q(i14, 3);
                        e2Var.F(i12).g((c1) object4, i7Var);
                        m1Var.q(i14, 4);
                    }
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
                default:
                    i12 += 3;
                    i10 = 1048575;
                    e2Var = this;
                    break;
            }
        }
        ((u1) obj).zzb.d(i7Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final void h(Object obj, Object obj2) {
        Object obj3;
        H(obj);
        byte[] bArr = w1.f16916a;
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f16343a;
            if (i4 >= iArr.length) {
                g3.x(obj, obj2);
                return;
            }
            int iA = A(i4);
            long j10 = 1048575 & iA;
            int i10 = iArr[i4];
            switch ((iA & 267386880) >>> 20) {
                case 0:
                    if (!B(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        t2 t2Var = u2.f16858c;
                        obj3 = obj;
                        t2Var.c(obj3, j10, t2Var.a(obj2, j10));
                        x(i4, obj3);
                    }
                    break;
                case 1:
                    if (B(i4, obj2)) {
                        t2 t2Var2 = u2.f16858c;
                        t2Var2.d(obj, j10, t2Var2.g(obj2, j10));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (B(i4, obj2)) {
                        u2.c(obj, j10, u2.f16858c.j(j10, obj2));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (B(i4, obj2)) {
                        u2.c(obj, j10, u2.f16858c.j(j10, obj2));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (B(i4, obj2)) {
                        u2.b(obj, u2.f16858c.i(j10, obj2), j10);
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (B(i4, obj2)) {
                        u2.c(obj, j10, u2.f16858c.j(j10, obj2));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (B(i4, obj2)) {
                        u2.b(obj, u2.f16858c.i(j10, obj2), j10);
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (B(i4, obj2)) {
                        t2 t2Var3 = u2.f16858c;
                        t2Var3.f(obj, j10, t2Var3.h(j10, obj2));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (B(i4, obj2)) {
                        u2.d(obj, j10, u2.l(j10, obj2));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    t(obj, obj2, i4);
                    obj3 = obj;
                    break;
                case 10:
                    if (B(i4, obj2)) {
                        u2.d(obj, j10, u2.l(j10, obj2));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (B(i4, obj2)) {
                        u2.b(obj, u2.f16858c.i(j10, obj2), j10);
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (B(i4, obj2)) {
                        u2.b(obj, u2.f16858c.i(j10, obj2), j10);
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (B(i4, obj2)) {
                        u2.b(obj, u2.f16858c.i(j10, obj2), j10);
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (B(i4, obj2)) {
                        u2.c(obj, j10, u2.f16858c.j(j10, obj2));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (B(i4, obj2)) {
                        u2.b(obj, u2.f16858c.i(j10, obj2), j10);
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (B(i4, obj2)) {
                        u2.c(obj, j10, u2.f16858c.j(j10, obj2));
                        x(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    t(obj, obj2, i4);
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
                    x1 x1VarB = (x1) u2.l(j10, obj);
                    x1 x1Var = (x1) u2.l(j10, obj2);
                    j2 j2Var = (j2) x1VarB;
                    int i11 = j2Var.f16533c;
                    int i12 = ((j2) x1Var).f16533c;
                    if (i11 > 0 && i12 > 0) {
                        if (!((d1) x1VarB).f16302a) {
                            x1VarB = j2Var.b(i12 + i11);
                        }
                        ((d1) x1VarB).addAll(x1Var);
                    }
                    if (i11 > 0) {
                        x1Var = x1VarB;
                    }
                    u2.d(obj, j10, x1Var);
                    obj3 = obj;
                    break;
                case 50:
                    u2.d(obj, j10, g3.l(u2.l(j10, obj), u2.l(j10, obj2)));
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
                    if (C(i10, obj2, i4)) {
                        u2.d(obj, j10, u2.l(j10, obj2));
                        y(i10, obj, i4);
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
                    if (C(i10, obj2, i4)) {
                        u2.d(obj, j10, u2.l(j10, obj2));
                        y(i10, obj, i4);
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

    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final boolean i(u1 u1Var, u1 u1Var2) {
        int[] iArr = this.f16343a;
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            boolean zC = true;
            if (i4 < length) {
                int iA = A(i4);
                int i10 = (267386880 & iA) >>> 20;
                if (i10 <= 50 || i10 >= 69) {
                    long j10 = iA & 1048575;
                    switch (i10) {
                        case 0:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var = u2.f16858c;
                                if (Double.doubleToLongBits(t2Var.a(u1Var, j10)) != Double.doubleToLongBits(t2Var.a(u1Var2, j10))) {
                                    zC = false;
                                }
                            }
                            break;
                        case 1:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var2 = u2.f16858c;
                                if (Float.floatToIntBits(t2Var2.g(u1Var, j10)) != Float.floatToIntBits(t2Var2.g(u1Var2, j10))) {
                                    zC = false;
                                }
                            }
                            break;
                        case 2:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var3 = u2.f16858c;
                                if (t2Var3.j(j10, u1Var) != t2Var3.j(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 3:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var4 = u2.f16858c;
                                if (t2Var4.j(j10, u1Var) != t2Var4.j(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 4:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var5 = u2.f16858c;
                                if (t2Var5.i(j10, u1Var) != t2Var5.i(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 5:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var6 = u2.f16858c;
                                if (t2Var6.j(j10, u1Var) != t2Var6.j(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 6:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var7 = u2.f16858c;
                                if (t2Var7.i(j10, u1Var) != t2Var7.i(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 7:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var8 = u2.f16858c;
                                if (t2Var8.h(j10, u1Var) != t2Var8.h(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 8:
                            if (!D(u1Var, u1Var2, i4) || !g3.C(u2.l(j10, u1Var), u2.l(j10, u1Var2))) {
                                zC = false;
                            }
                            break;
                        case 9:
                            if (!D(u1Var, u1Var2, i4) || !g3.C(u2.l(j10, u1Var), u2.l(j10, u1Var2))) {
                                zC = false;
                            }
                            break;
                        case 10:
                            if (!D(u1Var, u1Var2, i4) || !g3.C(u2.l(j10, u1Var), u2.l(j10, u1Var2))) {
                                zC = false;
                            }
                            break;
                        case 11:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var9 = u2.f16858c;
                                if (t2Var9.i(j10, u1Var) != t2Var9.i(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 12:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var10 = u2.f16858c;
                                if (t2Var10.i(j10, u1Var) != t2Var10.i(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 13:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var11 = u2.f16858c;
                                if (t2Var11.i(j10, u1Var) != t2Var11.i(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 14:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var12 = u2.f16858c;
                                if (t2Var12.j(j10, u1Var) != t2Var12.j(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 15:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var13 = u2.f16858c;
                                if (t2Var13.i(j10, u1Var) != t2Var13.i(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 16:
                            if (!D(u1Var, u1Var2, i4)) {
                                zC = false;
                            } else {
                                t2 t2Var14 = u2.f16858c;
                                if (t2Var14.j(j10, u1Var) != t2Var14.j(j10, u1Var2)) {
                                    zC = false;
                                }
                            }
                            break;
                        case 17:
                            if (!D(u1Var, u1Var2, i4) || !g3.C(u2.l(j10, u1Var), u2.l(j10, u1Var2))) {
                                zC = false;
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
                            zC = g3.C(u2.l(j10, u1Var), u2.l(j10, u1Var2));
                            break;
                        case 50:
                            zC = g3.C(u2.l(j10, u1Var), u2.l(j10, u1Var2));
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
                            long j11 = 1048575 & iArr[i4 + 2];
                            t2 t2Var15 = u2.f16858c;
                            if (t2Var15.i(j11, u1Var) != t2Var15.i(j11, u1Var2) || !g3.C(u2.l(j10, u1Var), u2.l(j10, u1Var2))) {
                                zC = false;
                            }
                            break;
                    }
                    if (!zC) {
                    }
                }
                i4 += 3;
            } else {
                int i11 = this.f16351i;
                while (true) {
                    int[] iArr2 = this.f16349g;
                    if (i11 < iArr2.length) {
                        int i12 = iArr2[i11];
                        long j12 = iArr[i12 + 2] & 1048575;
                        t2 t2Var16 = u2.f16858c;
                        if (t2Var16.i(j12, u1Var) == t2Var16.i(j12, u1Var2)) {
                            if (!C(0, u1Var, i12)) {
                                long jA = A(i12) & 1048575;
                                if (!g3.C(u2.l(jA, u1Var), u2.l(jA, u1Var2))) {
                                }
                            }
                            i11++;
                        }
                    } else if (u1Var.zzb.equals(u1Var2.zzb)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int j(int i4, int i10) {
        int[] iArr = this.f16343a;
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
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 28521. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int l(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.ads.ko1 r37) {
        /*
            Method dump skipped, instruction units count: 2852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p000firebaseauthapi.e2.l(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.ads.ko1):int");
    }

    public final Object n(int i4, Object obj) {
        l2 l2VarF = F(i4);
        long jA = A(i4) & 1048575;
        if (!B(i4, obj)) {
            return l2VarF.zza();
        }
        Object object = f16342k.getObject(obj, jA);
        if (I(object)) {
            return object;
        }
        u1 u1VarZza = l2VarF.zza();
        if (object != null) {
            l2VarF.h(u1VarZza, object);
        }
        return u1VarZza;
    }

    public final Object o(int i4, Object obj, int i10) {
        l2 l2VarF = F(i10);
        if (!C(i4, obj, i10)) {
            return l2VarF.zza();
        }
        Object object = f16342k.getObject(obj, A(i10) & 1048575);
        if (I(object)) {
            return object;
        }
        u1 u1VarZza = l2VarF.zza();
        if (object != null) {
            l2VarF.h(u1VarZza, object);
        }
        return u1VarZza;
    }

    public final void q(int i4, k kVar, Object obj) {
        if ((536870912 & i4) != 0) {
            kVar.A0(2);
            u2.d(obj, i4 & 1048575, ((uo1) kVar.f1326e).j0());
        } else if (!this.f16348f) {
            u2.d(obj, i4 & 1048575, kVar.U0());
        } else {
            kVar.A0(2);
            u2.d(obj, i4 & 1048575, ((uo1) kVar.f1326e).g0());
        }
    }

    public final void r(Object obj, int i4, int i10, Object obj2) {
        f16342k.putObject(obj, A(i10) & 1048575, obj2);
        y(i4, obj, i10);
    }

    public final void s(Object obj, int i4, Object obj2) {
        int i10 = this.f16343a[i4];
        if (u2.l(A(i4) & 1048575, obj) == null) {
            return;
        }
        E(i4);
    }

    public final void t(Object obj, Object obj2, int i4) {
        if (B(i4, obj2)) {
            long jA = A(i4) & 1048575;
            Unsafe unsafe = f16342k;
            Object object = unsafe.getObject(obj2, jA);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f16343a[i4] + " is present but null: " + String.valueOf(obj2));
            }
            l2 l2VarF = F(i4);
            if (!B(i4, obj)) {
                if (I(object)) {
                    u1 u1VarZza = l2VarF.zza();
                    l2VarF.h(u1VarZza, object);
                    unsafe.putObject(obj, jA, u1VarZza);
                } else {
                    unsafe.putObject(obj, jA, object);
                }
                x(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jA);
            if (!I(object2)) {
                u1 u1VarZza2 = l2VarF.zza();
                l2VarF.h(u1VarZza2, object2);
                unsafe.putObject(obj, jA, u1VarZza2);
                object2 = u1VarZza2;
            }
            l2VarF.h(object2, object);
        }
    }

    public final boolean u(Object obj, int i4, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return B(i4, obj);
        }
        return (i11 & i12) != 0;
    }

    public final void v(int i4, Object obj, Object obj2) {
        f16342k.putObject(obj, A(i4) & 1048575, obj2);
        x(i4, obj);
    }

    public final void x(int i4, Object obj) {
        int i10 = this.f16343a[i4 + 2];
        long j10 = 1048575 & i10;
        if (j10 == 1048575) {
            return;
        }
        u2.b(obj, (1 << (i10 >>> 20)) | u2.f16858c.i(j10, obj), j10);
    }

    public final void y(int i4, Object obj, int i10) {
        u2.b(obj, i4, this.f16343a[i10 + 2] & 1048575);
    }

    public final void z(int i4, Object obj, Object obj2) {
        int[] iArr = this.f16343a;
        int i10 = iArr[i4];
        if (C(i10, obj2, i4)) {
            long jA = A(i4) & 1048575;
            Unsafe unsafe = f16342k;
            Object object = unsafe.getObject(obj2, jA);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + String.valueOf(obj2));
            }
            l2 l2VarF = F(i4);
            if (!C(i10, obj, i4)) {
                if (I(object)) {
                    u1 u1VarZza = l2VarF.zza();
                    l2VarF.h(u1VarZza, object);
                    unsafe.putObject(obj, jA, u1VarZza);
                } else {
                    unsafe.putObject(obj, jA, object);
                }
                y(i10, obj, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, jA);
            if (!I(object2)) {
                u1 u1VarZza2 = l2VarF.zza();
                l2VarF.h(u1VarZza2, object2);
                unsafe.putObject(obj, jA, u1VarZza2);
                object2 = u1VarZza2;
            }
            l2VarF.h(object2, object);
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.l2
    public final u1 zza() {
        return ((u1) this.f16347e).p();
    }
}
