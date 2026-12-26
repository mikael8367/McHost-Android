package androidx.datastore.preferences.protobuf;

import com.google.protobuf.CodedOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements x0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f1352n = new int[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Unsafe f1353o = k1.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f1354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f1355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1357d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f1358e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1359f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f1360g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1361h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1362i;
    public final q0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d0 f1363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f1 f1364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k0 f1365m;

    public o0(int[] iArr, Object[] objArr, int i4, int i10, a aVar, int[] iArr2, int i11, int i12, q0 q0Var, d0 d0Var, f1 f1Var, p pVar, k0 k0Var) {
        this.f1354a = iArr;
        this.f1355b = objArr;
        this.f1356c = i4;
        this.f1357d = i10;
        this.f1359f = aVar instanceof w;
        this.f1360g = iArr2;
        this.f1361h = i11;
        this.f1362i = i12;
        this.j = q0Var;
        this.f1363k = d0Var;
        this.f1364l = f1Var;
        this.f1358e = aVar;
        this.f1365m = k0Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbO = com.google.android.recaptcha.internal.a.o("Field ", str, " for ");
            sbO.append(cls.getName());
            sbO.append(" not found. Known fields are ");
            sbO.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbO.toString());
        }
    }

    public static int K(int i4) {
        return (i4 & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof w) {
            return ((w) obj).g();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x025b  */
    /* JADX WARN: Code duplicated, block: B:121:0x025e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0275  */
    /* JADX WARN: Code duplicated, block: B:125:0x0278  */
    /* JADX WARN: Code duplicated, block: B:162:0x0334  */
    /* JADX WARN: Code duplicated, block: B:177:0x037e  */
    /* JADX WARN: Code duplicated, block: B:180:0x0388  */
    /* JADX WARN: Code duplicated, block: B:183:0x0398  */
    public static o0 w(w0 w0Var, q0 q0Var, d0 d0Var, f1 f1Var, p pVar, k0 k0Var) {
        int i4;
        int iCharAt;
        int i10;
        int i11;
        int i12;
        int[] iArr;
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
        int i24;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        int i30;
        int i31;
        Field fieldF;
        char cCharAt9;
        int i32;
        int i33;
        int i34;
        Object obj;
        Field fieldF2;
        int i35;
        Object obj2;
        Field fieldF3;
        int i36;
        char cCharAt10;
        int i37;
        char cCharAt11;
        int i38;
        char cCharAt12;
        int i39;
        char cCharAt13;
        String str = w0Var.f1404b;
        int length = str.length();
        int i40 = 55296;
        if (str.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i4 = i41 + 1;
                if (str.charAt(i41) < 55296) {
                    break;
                }
                i41 = i4;
            }
        } else {
            i4 = 1;
        }
        int i42 = i4 + 1;
        int iCharAt2 = str.charAt(i4);
        if (iCharAt2 >= 55296) {
            int i43 = iCharAt2 & 8191;
            int i44 = 13;
            while (true) {
                i39 = i42 + 1;
                cCharAt13 = str.charAt(i42);
                if (cCharAt13 < 55296) {
                    break;
                }
                i43 |= (cCharAt13 & 8191) << i44;
                i44 += 13;
                i42 = i39;
            }
            iCharAt2 = i43 | (cCharAt13 << i44);
            i42 = i39;
        }
        if (iCharAt2 == 0) {
            i11 = 0;
            i14 = 0;
            iCharAt = 0;
            i10 = 0;
            i13 = 0;
            i15 = 0;
            iArr = f1352n;
            i12 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt3 = str.charAt(i42);
            if (iCharAt3 >= 55296) {
                int i46 = iCharAt3 & 8191;
                int i47 = 13;
                while (true) {
                    i23 = i45 + 1;
                    cCharAt8 = str.charAt(i45);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i23;
                }
                iCharAt3 = i46 | (cCharAt8 << i47);
                i45 = i23;
            }
            int i48 = i45 + 1;
            int iCharAt4 = str.charAt(i45);
            if (iCharAt4 >= 55296) {
                int i49 = iCharAt4 & 8191;
                int i50 = 13;
                while (true) {
                    i22 = i48 + 1;
                    cCharAt7 = str.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i22;
                }
                iCharAt4 = i49 | (cCharAt7 << i50);
                i48 = i22;
            }
            int i51 = i48 + 1;
            int iCharAt5 = str.charAt(i48);
            if (iCharAt5 >= 55296) {
                int i52 = iCharAt5 & 8191;
                int i53 = 13;
                while (true) {
                    i21 = i51 + 1;
                    cCharAt6 = str.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i21;
                }
                iCharAt5 = i52 | (cCharAt6 << i53);
                i51 = i21;
            }
            int i54 = i51 + 1;
            int iCharAt6 = str.charAt(i51);
            if (iCharAt6 >= 55296) {
                int i55 = iCharAt6 & 8191;
                int i56 = 13;
                while (true) {
                    i20 = i54 + 1;
                    cCharAt5 = str.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i20;
                }
                iCharAt6 = i55 | (cCharAt5 << i56);
                i54 = i20;
            }
            int i57 = i54 + 1;
            iCharAt = str.charAt(i54);
            if (iCharAt >= 55296) {
                int i58 = iCharAt & 8191;
                int i59 = 13;
                while (true) {
                    i19 = i57 + 1;
                    cCharAt4 = str.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i19;
                }
                iCharAt = i58 | (cCharAt4 << i59);
                i57 = i19;
            }
            int i60 = i57 + 1;
            int iCharAt7 = str.charAt(i57);
            if (iCharAt7 >= 55296) {
                int i61 = iCharAt7 & 8191;
                int i62 = 13;
                while (true) {
                    i18 = i60 + 1;
                    cCharAt3 = str.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i18;
                }
                iCharAt7 = i61 | (cCharAt3 << i62);
                i60 = i18;
            }
            int i63 = i60 + 1;
            int iCharAt8 = str.charAt(i60);
            if (iCharAt8 >= 55296) {
                int i64 = iCharAt8 & 8191;
                int i65 = 13;
                while (true) {
                    i17 = i63 + 1;
                    cCharAt2 = str.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i17;
                }
                iCharAt8 = i64 | (cCharAt2 << i65);
                i63 = i17;
            }
            int i66 = i63 + 1;
            int iCharAt9 = str.charAt(i63);
            if (iCharAt9 >= 55296) {
                int i67 = iCharAt9 & 8191;
                int i68 = 13;
                while (true) {
                    i16 = i66 + 1;
                    cCharAt = str.charAt(i66);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i67 |= (cCharAt & 8191) << i68;
                    i68 += 13;
                    i66 = i16;
                }
                iCharAt9 = i67 | (cCharAt << i68);
                i66 = i16;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i69 = (iCharAt3 * 2) + iCharAt4;
            int i70 = iCharAt7;
            i10 = iCharAt5;
            i11 = i70;
            i12 = iCharAt3;
            i42 = i66;
            iArr = iArr2;
            i13 = iCharAt6;
            i14 = i69;
            i15 = iCharAt9;
        }
        Unsafe unsafe = f1353o;
        Object[] objArr = w0Var.f1405c;
        Class<?> cls = w0Var.f1403a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i71 = i15 + i11;
        int i72 = i71;
        int i73 = i15;
        int i74 = 0;
        int i75 = 0;
        while (i42 < length) {
            int i76 = i42 + 1;
            int iCharAt10 = str.charAt(i42);
            if (iCharAt10 >= i40) {
                int i77 = iCharAt10 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i38 = i78 + 1;
                    cCharAt12 = str.charAt(i78);
                    i24 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt12 & 8191) << i79;
                    i79 += 13;
                    i78 = i38;
                    length = i24;
                }
                iCharAt10 = i77 | (cCharAt12 << i79);
                i25 = i38;
            } else {
                i24 = length;
                i25 = i76;
            }
            int i80 = i25 + 1;
            int iCharAt11 = str.charAt(i25);
            Object[] objArr3 = objArr;
            char c10 = 55296;
            if (iCharAt11 >= 55296) {
                int i81 = iCharAt11 & 8191;
                int i82 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt11 = str.charAt(i80);
                    if (cCharAt11 < c10) {
                        break;
                    }
                    i81 |= (cCharAt11 & 8191) << i82;
                    i82 += 13;
                    i80 = i37;
                    c10 = 55296;
                }
                iCharAt11 = i81 | (cCharAt11 << i82);
                i80 = i37;
            }
            int i83 = iCharAt11 & 255;
            int i84 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i74] = i75;
                i74++;
            }
            int[] iArr4 = iArr3;
            if (i83 >= 51) {
                int i85 = i80 + 1;
                int iCharAt12 = str.charAt(i80);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i86 = iCharAt12 & 8191;
                    int i87 = 13;
                    while (true) {
                        i36 = i85 + 1;
                        cCharAt10 = str.charAt(i85);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i86 |= (cCharAt10 & 8191) << i87;
                        i87 += 13;
                        i85 = i36;
                        c11 = 55296;
                    }
                    iCharAt12 = i86 | (cCharAt10 << i87);
                    i85 = i36;
                }
                int i88 = i83 - 51;
                int i89 = i85;
                if (i88 == 9 || i88 == 17) {
                    i33 = i14 + 1;
                    objArr2[((i75 / 3) * 2) + 1] = objArr3[i14];
                } else {
                    if (i88 == 12 && (t.f.b(w0Var.a(), 1) || (iCharAt11 & 2048) != 0)) {
                        i33 = i14 + 1;
                        objArr2[((i75 / 3) * 2) + 1] = objArr3[i14];
                    }
                    i34 = iCharAt12 * 2;
                    obj = objArr3[i34];
                    if (obj instanceof Field) {
                        fieldF2 = (Field) obj;
                    } else {
                        fieldF2 = F(cls, (String) obj);
                        objArr3[i34] = fieldF2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF2);
                    i35 = i34 + 1;
                    obj2 = objArr3[i35];
                    if (obj2 instanceof Field) {
                        fieldF3 = (Field) obj2;
                    } else {
                        fieldF3 = F(cls, (String) obj2);
                        objArr3[i35] = fieldF3;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldF3);
                    int i90 = i12;
                    iObjectFieldOffset2 = iObjectFieldOffset4;
                    i31 = iObjectFieldOffset3;
                    i26 = i90;
                    i30 = i14;
                    i28 = i89;
                    i29 = 0;
                    cls = cls;
                }
                i14 = i33;
                i34 = iCharAt12 * 2;
                obj = objArr3[i34];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = F(cls, (String) obj);
                    objArr3[i34] = fieldF2;
                }
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldF2);
                i35 = i34 + 1;
                obj2 = objArr3[i35];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = F(cls, (String) obj2);
                    objArr3[i35] = fieldF3;
                }
                int iObjectFieldOffset6 = (int) unsafe.objectFieldOffset(fieldF3);
                int i91 = i12;
                iObjectFieldOffset2 = iObjectFieldOffset6;
                i31 = iObjectFieldOffset5;
                i26 = i91;
                i30 = i14;
                i28 = i89;
                i29 = 0;
                cls = cls;
            } else {
                int i92 = i14 + 1;
                Field fieldF4 = F(cls, (String) objArr3[i14]);
                if (i83 == 9 || i83 == 17) {
                    i26 = i12;
                    objArr2[((i75 / 3) * 2) + 1] = fieldF4.getType();
                } else {
                    if (i83 == 27 || i83 == 49) {
                        i26 = i12;
                        i32 = i14 + 2;
                        objArr2[((i75 / 3) * 2) + 1] = objArr3[i92];
                    } else if (i83 == 12 || i83 == 30 || i83 == 44) {
                        i26 = i12;
                        if (w0Var.a() == 1 || (iCharAt11 & 2048) != 0) {
                            i32 = i14 + 2;
                            objArr2[((i75 / 3) * 2) + 1] = objArr3[i92];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 || i83 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i28 = i80;
                            i29 = 0;
                        } else {
                            int i93 = i80 + 1;
                            int iCharAt13 = str.charAt(i80);
                            if (iCharAt13 >= 55296) {
                                int i94 = iCharAt13 & 8191;
                                int i95 = 13;
                                while (true) {
                                    i28 = i93 + 1;
                                    cCharAt9 = str.charAt(i93);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i94 |= (cCharAt9 & 8191) << i95;
                                    i95 += 13;
                                    i93 = i28;
                                }
                                iCharAt13 = i94 | (cCharAt9 << i95);
                            } else {
                                i28 = i93;
                            }
                            int i96 = (iCharAt13 / 32) + (i26 * 2);
                            Object obj3 = objArr3[i96];
                            if (obj3 instanceof Field) {
                                fieldF = (Field) obj3;
                            } else {
                                fieldF = F(cls, (String) obj3);
                                objArr3[i96] = fieldF;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
                            i29 = iCharAt13 % 32;
                        }
                        if (i83 >= 18 || i83 > 49) {
                            i30 = i27;
                            i31 = iObjectFieldOffset;
                        } else {
                            iArr[i72] = iObjectFieldOffset;
                            i30 = i27;
                            i31 = iObjectFieldOffset;
                            i72++;
                        }
                    } else {
                        if (i83 == 50) {
                            int i97 = i73 + 1;
                            iArr[i73] = i75;
                            int i98 = (i75 / 3) * 2;
                            int i99 = i14 + 2;
                            objArr2[i98] = objArr3[i92];
                            if ((iCharAt11 & 2048) != 0) {
                                i27 = i14 + 3;
                                objArr2[i98 + 1] = objArr3[i99];
                                i26 = i12;
                                i73 = i97;
                            } else {
                                i27 = i99;
                                i73 = i97;
                                i26 = i12;
                            }
                        } else {
                            i26 = i12;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                        if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i28 = i80;
                            i29 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i28 = i80;
                            i29 = 0;
                        }
                        if (i83 >= 18) {
                            i30 = i27;
                            i31 = iObjectFieldOffset;
                        } else {
                            i30 = i27;
                            i31 = iObjectFieldOffset;
                        }
                    }
                    i27 = i32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                    if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i28 = i80;
                        i29 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i28 = i80;
                        i29 = 0;
                    }
                    if (i83 >= 18) {
                        i30 = i27;
                        i31 = iObjectFieldOffset;
                    } else {
                        i30 = i27;
                        i31 = iObjectFieldOffset;
                    }
                }
                i27 = i92;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
                if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i28 = i80;
                    i29 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i28 = i80;
                    i29 = 0;
                }
                if (i83 >= 18) {
                    i30 = i27;
                    i31 = iObjectFieldOffset;
                } else {
                    i30 = i27;
                    i31 = iObjectFieldOffset;
                }
            }
            int i100 = i75 + 1;
            iArr4[i75] = i84;
            int i101 = i75 + 2;
            String str2 = str;
            iArr4[i100] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i83 << 20) | i31;
            i75 += 3;
            iArr4[i101] = (i29 << 20) | iObjectFieldOffset2;
            cls = cls;
            objArr = objArr3;
            str = str2;
            length = i24;
            i12 = i26;
            i42 = i28;
            i40 = 55296;
            i14 = i30;
            iArr3 = iArr4;
        }
        return new o0(iArr3, objArr2, i10, i13, w0Var.f1403a, iArr, i15, i71, q0Var, d0Var, f1Var, pVar, k0Var);
    }

    public static long x(int i4) {
        return i4 & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) k1.f1329c.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) k1.f1329c.h(j, obj)).longValue();
    }

    public final int A(int i4) {
        if (i4 >= this.f1356c && i4 <= this.f1357d) {
            int[] iArr = this.f1354a;
            int length = (iArr.length / 3) - 1;
            int i10 = 0;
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
        }
        return -1;
    }

    public final void B(Object obj, long j, k kVar, x0 x0Var, o oVar) throws z {
        int iU;
        this.f1363k.getClass();
        x xVarA = d0.a(j, obj);
        j jVar = (j) kVar.f1326e;
        int i4 = kVar.f1323b;
        if ((i4 & 7) != 3) {
            throw a0.b();
        }
        do {
            w wVarD = x0Var.d();
            kVar.g(wVarD, x0Var, oVar);
            x0Var.b(wVarD);
            ((v0) xVarA).add(wVarD);
            if (jVar.c() || kVar.f1325d != 0) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == i4);
        kVar.f1325d = iU;
    }

    public final void C(Object obj, int i4, k kVar, x0 x0Var, o oVar) throws a0 {
        int iU;
        this.f1363k.getClass();
        x xVarA = d0.a(i4 & 1048575, obj);
        j jVar = (j) kVar.f1326e;
        int i10 = kVar.f1323b;
        if ((i10 & 7) != 2) {
            throw a0.b();
        }
        do {
            w wVarD = x0Var.d();
            kVar.h(wVarD, x0Var, oVar);
            x0Var.b(wVarD);
            ((v0) xVarA).add(wVarD);
            if (jVar.c() || kVar.f1325d != 0) {
                return;
            } else {
                iU = jVar.u();
            }
        } while (iU == i10);
        kVar.f1325d = iU;
    }

    public final void D(int i4, k kVar, Object obj) throws z {
        if ((536870912 & i4) != 0) {
            kVar.B(2);
            k1.o(obj, i4 & 1048575, ((j) kVar.f1326e).t());
        } else if (!this.f1359f) {
            k1.o(obj, i4 & 1048575, kVar.j());
        } else {
            kVar.B(2);
            k1.o(obj, i4 & 1048575, ((j) kVar.f1326e).s());
        }
    }

    public final void E(int i4, k kVar, Object obj) throws z {
        int i10 = 536870912 & i4;
        d0 d0Var = this.f1363k;
        if (i10 != 0) {
            d0Var.getClass();
            kVar.x(d0.a(i4 & 1048575, obj), true);
        } else {
            d0Var.getClass();
            kVar.x(d0.a(i4 & 1048575, obj), false);
        }
    }

    public final void G(int i4, Object obj) {
        int i10 = this.f1354a[i4 + 2];
        long j = 1048575 & i10;
        if (j == 1048575) {
            return;
        }
        k1.m(obj, (1 << (i10 >>> 20)) | k1.f1329c.f(j, obj), j);
    }

    public final void H(int i4, Object obj, int i10) {
        k1.m(obj, i4, this.f1354a[i10 + 2] & 1048575);
    }

    public final void I(Object obj, int i4, a aVar) {
        f1353o.putObject(obj, L(i4) & 1048575, aVar);
        G(i4, obj);
    }

    public final void J(Object obj, int i4, int i10, a aVar) {
        f1353o.putObject(obj, L(i10) & 1048575, aVar);
        H(i4, obj, i10);
    }

    public final int L(int i4) {
        return this.f1354a[i4 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x0337  */
    /* JADX WARN: Code duplicated, block: B:123:0x0346  */
    /* JADX WARN: Code duplicated, block: B:124:0x0358  */
    /* JADX WARN: Code duplicated, block: B:125:0x0369  */
    /* JADX WARN: Code duplicated, block: B:127:0x0372  */
    /* JADX WARN: Code duplicated, block: B:129:0x037b  */
    /* JADX WARN: Code duplicated, block: B:130:0x0388  */
    /* JADX WARN: Code duplicated, block: B:131:0x0394  */
    /* JADX WARN: Code duplicated, block: B:133:0x0398  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:136:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:137:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:138:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:141:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:142:0x03db  */
    /* JADX WARN: Code duplicated, block: B:143:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:144:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:145:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:146:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:147:0x0407  */
    /* JADX WARN: Code duplicated, block: B:148:0x0412  */
    /* JADX WARN: Code duplicated, block: B:149:0x0419  */
    /* JADX WARN: Code duplicated, block: B:279:0x0340 A[SYNTHETIC] */
    public final void M(Object obj, g0 g0Var) throws IOException {
        int i4;
        g0 g0Var2;
        int i10;
        int i11;
        boolean z2;
        int iC;
        int size;
        int iB;
        int iA;
        int iB2;
        int i12;
        int iA2;
        int iC2;
        int size2;
        int iB3;
        o0 o0Var = this;
        g0 g0Var3 = g0Var;
        int[] iArr = o0Var.f1354a;
        int length = iArr.length;
        Unsafe unsafe = f1353o;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        while (i15 < length) {
            int iL = o0Var.L(i15);
            int i17 = iArr[i15];
            int iK = K(iL);
            int i18 = 1;
            if (iK <= 17) {
                int i19 = iArr[i15 + 2];
                int i20 = i19 & i13;
                if (i20 != i14) {
                    i16 = i20 == i13 ? 0 : unsafe.getInt(obj, i20);
                    i14 = i20;
                }
                i4 = 1 << (i19 >>> 20);
            } else {
                i4 = 0;
            }
            long j = iL & i13;
            switch (iK) {
                case 0:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        double d10 = k1.f1329c.d(j, obj);
                        m mVar = (m) g0Var2.f1297a;
                        mVar.getClass();
                        mVar.M(i17, Double.doubleToRawLongBits(d10));
                    }
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 1:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        float fE = k1.f1329c.e(j, obj);
                        m mVar2 = (m) g0Var2.f1297a;
                        mVar2.getClass();
                        mVar2.K(i17, Float.floatToRawIntBits(fE));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 2:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).W(i17, unsafe.getLong(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 3:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).W(i17, unsafe.getLong(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 4:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).O(i17, unsafe.getInt(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 5:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).M(i17, unsafe.getLong(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 6:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).K(i17, unsafe.getInt(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 7:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).H(i17, k1.f1329c.c(j, obj));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 8:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((m) g0Var2.f1297a).R(i17, (String) object);
                        } else {
                            ((m) g0Var2.f1297a).I(i17, (g) object);
                        }
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 9:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).Q(i17, (a) unsafe.getObject(obj, j), o0Var.m(i15));
                    }
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 10:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).I(i17, (g) unsafe.getObject(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 11:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).U(i17, unsafe.getInt(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 12:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).O(i17, unsafe.getInt(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 13:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).K(i17, unsafe.getInt(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 14:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        ((m) g0Var2.f1297a).M(i17, unsafe.getLong(obj, j));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 15:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        int i21 = unsafe.getInt(obj, j);
                        ((m) g0Var2.f1297a).U(i17, (i21 >> 31) ^ (i21 << 1));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 16:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        long j10 = unsafe.getLong(obj, j);
                        ((m) g0Var2.f1297a).W(i17, (j10 >> 63) ^ (j10 << 1));
                    }
                    o0Var = this;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 17:
                    g0Var2 = g0Var3;
                    if (o0Var.o(obj, i15, i14, i16, i4)) {
                        g0Var2.a(i17, unsafe.getObject(obj, j), o0Var.m(i15));
                    }
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 18:
                    i14 = i14;
                    i16 = i16;
                    g0Var2 = g0Var3;
                    y0.n(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 19:
                    i14 = i14;
                    i16 = i16;
                    g0Var2 = g0Var3;
                    y0.r(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 20:
                    i14 = i14;
                    i16 = i16;
                    g0Var2 = g0Var3;
                    y0.t(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 21:
                    i14 = i14;
                    i16 = i16;
                    g0Var2 = g0Var3;
                    y0.z(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 22:
                    i14 = i14;
                    i16 = i16;
                    g0Var2 = g0Var3;
                    y0.s(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 23:
                    i14 = i14;
                    i16 = i16;
                    g0Var2 = g0Var3;
                    y0.q(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 24:
                    i14 = i14;
                    i16 = i16;
                    g0Var2 = g0Var3;
                    y0.p(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 25:
                    i14 = i14;
                    i16 = i16;
                    g0Var2 = g0Var3;
                    y0.m(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 26:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    int i22 = iArr[i15];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = y0.f1409a;
                    if (list != null && !list.isEmpty()) {
                        g0Var2.getClass();
                        for (int i23 = 0; i23 < list.size(); i23++) {
                            ((m) g0Var2.f1297a).R(i22, (String) list.get(i23));
                        }
                    }
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 27:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    int i24 = iArr[i15];
                    List list2 = (List) unsafe.getObject(obj, j);
                    x0 x0VarM = o0Var.m(i15);
                    Class cls2 = y0.f1409a;
                    if (list2 != null && !list2.isEmpty()) {
                        g0Var2.getClass();
                        for (int i25 = 0; i25 < list2.size(); i25++) {
                            ((m) g0Var2.f1297a).Q(i24, (a) list2.get(i25), x0VarM);
                        }
                    }
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 28:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    int i26 = iArr[i15];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = y0.f1409a;
                    if (list3 != null && !list3.isEmpty()) {
                        g0Var2.getClass();
                        for (int i27 = 0; i27 < list3.size(); i27++) {
                            ((m) g0Var2.f1297a).I(i26, (g) list3.get(i27));
                        }
                    }
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 29:
                    g0Var2 = g0Var3;
                    z2 = false;
                    y0.y(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 30:
                    g0Var2 = g0Var3;
                    z2 = false;
                    y0.o(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 31:
                    g0Var2 = g0Var3;
                    z2 = false;
                    y0.u(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 32:
                    g0Var2 = g0Var3;
                    z2 = false;
                    y0.v(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 33:
                    g0Var2 = g0Var3;
                    z2 = false;
                    y0.w(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 34:
                    g0Var2 = g0Var3;
                    z2 = false;
                    y0.x(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, false);
                    i14 = i14;
                    i16 = i16;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.n(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 36:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.r(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 37:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.t(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.z(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 39:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.s(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 40:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.q(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 41:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.p(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 42:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.m(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.y(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 44:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.o(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 45:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.u(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.v(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.w(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var3;
                    y0.x(iArr[i15], (List) unsafe.getObject(obj, j), g0Var2, true);
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    i10 = i14;
                    i11 = i16;
                    int i28 = iArr[i15];
                    List list4 = (List) unsafe.getObject(obj, j);
                    x0 x0VarM2 = o0Var.m(i15);
                    Class cls4 = y0.f1409a;
                    if (list4 != null && !list4.isEmpty()) {
                        g0Var.getClass();
                        for (int i29 = 0; i29 < list4.size(); i29++) {
                            g0Var.a(i28, list4.get(i29), x0VarM2);
                        }
                    }
                    g0Var2 = g0Var;
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        int i30 = 2;
                        Object obj2 = o0Var.f1355b[(i15 / 3) * 2];
                        o0Var.f1365m.getClass();
                        h0 h0Var = ((i0) obj2).f1316a;
                        s1 s1Var = h0Var.f1306b;
                        s1 s1Var2 = h0Var.f1305a;
                        m mVar3 = (m) g0Var3.f1297a;
                        mVar3.getClass();
                        Iterator it = ((j0) object2).entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            mVar3.T(i17, i30);
                            int i31 = i30;
                            Object key = entry.getKey();
                            int i32 = i18;
                            Object value = entry.getValue();
                            int i33 = r.f1371c;
                            int iA3 = m.A(i32);
                            int i34 = i14;
                            p1 p1Var = s1.f1382d;
                            if (s1Var2 == p1Var) {
                                iA3 *= 2;
                            }
                            int i35 = i16;
                            Iterator it2 = it;
                            switch (s1Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    iC = 8;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key2);
                                            r.b(mVar3, s1Var, i31, value2);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key3 = entry.getKey();
                                            Object value3 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key3);
                                            r.b(mVar3, s1Var, i31, value3);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key4 = entry.getKey();
                                            Object value4 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key4);
                                            r.b(mVar3, s1Var, i31, value4);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key5 = entry.getKey();
                                            Object value5 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key5);
                                            r.b(mVar3, s1Var, i31, value5);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key6 = entry.getKey();
                                            Object value6 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key6);
                                            r.b(mVar3, s1Var, i31, value6);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key7 = entry.getKey();
                                            Object value7 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key7);
                                            r.b(mVar3, s1Var, i31, value7);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key8 = entry.getKey();
                                            Object value8 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key8);
                                            r.b(mVar3, s1Var, i31, value8);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key9 = entry.getKey();
                                            Object value9 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key9);
                                            r.b(mVar3, s1Var, i31, value9);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key10 = entry.getKey();
                                            Object value10 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key10);
                                            r.b(mVar3, s1Var, i31, value10);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11 = entry.getKey();
                                            Object value11 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11);
                                            r.b(mVar3, s1Var, i31, value11);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key12 = entry.getKey();
                                            Object value12 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key12);
                                            r.b(mVar3, s1Var, i31, value12);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key13 = entry.getKey();
                                            Object value13 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key13);
                                            r.b(mVar3, s1Var, i31, value13);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key14 = entry.getKey();
                                            Object value14 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key14);
                                            r.b(mVar3, s1Var, i31, value14);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key15 = entry.getKey();
                                            Object value15 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key15);
                                            r.b(mVar3, s1Var, i31, value15);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key16 = entry.getKey();
                                            Object value16 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key16);
                                            r.b(mVar3, s1Var, i31, value16);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key17 = entry.getKey();
                                            Object value17 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key17);
                                            r.b(mVar3, s1Var, i31, value17);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue >> 31) ^ (iIntValue << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key18 = entry.getKey();
                                            Object value18 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key18);
                                            r.b(mVar3, s1Var, i31, value18);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue << i32) ^ (jLongValue >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key19 = entry.getKey();
                                            Object value19 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key19);
                                            r.b(mVar3, s1Var, i31, value19);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 1:
                                    ((Float) key).getClass();
                                    iC = 4;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key110 = entry.getKey();
                                            Object value110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key110);
                                            r.b(mVar3, s1Var, i31, value110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111 = entry.getKey();
                                            Object value111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111);
                                            r.b(mVar3, s1Var, i31, value111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key112 = entry.getKey();
                                            Object value112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key112);
                                            r.b(mVar3, s1Var, i31, value112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key113 = entry.getKey();
                                            Object value113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key113);
                                            r.b(mVar3, s1Var, i31, value113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key114 = entry.getKey();
                                            Object value114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key114);
                                            r.b(mVar3, s1Var, i31, value114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key115 = entry.getKey();
                                            Object value115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key115);
                                            r.b(mVar3, s1Var, i31, value115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key116 = entry.getKey();
                                            Object value116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key116);
                                            r.b(mVar3, s1Var, i31, value116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key117 = entry.getKey();
                                            Object value117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key117);
                                            r.b(mVar3, s1Var, i31, value117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key118 = entry.getKey();
                                            Object value118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key118);
                                            r.b(mVar3, s1Var, i31, value118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key119 = entry.getKey();
                                            Object value119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key119);
                                            r.b(mVar3, s1Var, i31, value119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1110 = entry.getKey();
                                            Object value1110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1110);
                                            r.b(mVar3, s1Var, i31, value1110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111 = entry.getKey();
                                            Object value1111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111);
                                            r.b(mVar3, s1Var, i31, value1111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1112 = entry.getKey();
                                            Object value1112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1112);
                                            r.b(mVar3, s1Var, i31, value1112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1113 = entry.getKey();
                                            Object value1113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1113);
                                            r.b(mVar3, s1Var, i31, value1113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1114 = entry.getKey();
                                            Object value1114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1114);
                                            r.b(mVar3, s1Var, i31, value1114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1115 = entry.getKey();
                                            Object value1115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1115);
                                            r.b(mVar3, s1Var, i31, value1115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1116 = entry.getKey();
                                            Object value1116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1116);
                                            r.b(mVar3, s1Var, i31, value1116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue2 << i32) ^ (jLongValue2 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1117 = entry.getKey();
                                            Object value1117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1117);
                                            r.b(mVar3, s1Var, i31, value1117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 2:
                                    iC = m.C(((Long) key).longValue());
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1118 = entry.getKey();
                                            Object value1118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1118);
                                            r.b(mVar3, s1Var, i31, value1118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1119 = entry.getKey();
                                            Object value1119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1119);
                                            r.b(mVar3, s1Var, i31, value1119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11110 = entry.getKey();
                                            Object value11110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11110);
                                            r.b(mVar3, s1Var, i31, value11110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111 = entry.getKey();
                                            Object value11111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111);
                                            r.b(mVar3, s1Var, i31, value11111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11112 = entry.getKey();
                                            Object value11112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11112);
                                            r.b(mVar3, s1Var, i31, value11112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11113 = entry.getKey();
                                            Object value11113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11113);
                                            r.b(mVar3, s1Var, i31, value11113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11114 = entry.getKey();
                                            Object value11114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11114);
                                            r.b(mVar3, s1Var, i31, value11114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11115 = entry.getKey();
                                            Object value11115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11115);
                                            r.b(mVar3, s1Var, i31, value11115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11116 = entry.getKey();
                                            Object value11116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11116);
                                            r.b(mVar3, s1Var, i31, value11116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11117 = entry.getKey();
                                            Object value11117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11117);
                                            r.b(mVar3, s1Var, i31, value11117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11118 = entry.getKey();
                                            Object value11118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11118);
                                            r.b(mVar3, s1Var, i31, value11118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11119 = entry.getKey();
                                            Object value11119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11119);
                                            r.b(mVar3, s1Var, i31, value11119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111110 = entry.getKey();
                                            Object value111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111110);
                                            r.b(mVar3, s1Var, i31, value111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111 = entry.getKey();
                                            Object value111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111);
                                            r.b(mVar3, s1Var, i31, value111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111112 = entry.getKey();
                                            Object value111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111112);
                                            r.b(mVar3, s1Var, i31, value111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111113 = entry.getKey();
                                            Object value111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111113);
                                            r.b(mVar3, s1Var, i31, value111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111114 = entry.getKey();
                                            Object value111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111114);
                                            r.b(mVar3, s1Var, i31, value111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue3 << i32) ^ (jLongValue3 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111115 = entry.getKey();
                                            Object value111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111115);
                                            r.b(mVar3, s1Var, i31, value111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 3:
                                    iC = m.C(((Long) key).longValue());
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111116 = entry.getKey();
                                            Object value111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111116);
                                            r.b(mVar3, s1Var, i31, value111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111117 = entry.getKey();
                                            Object value111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111117);
                                            r.b(mVar3, s1Var, i31, value111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111118 = entry.getKey();
                                            Object value111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111118);
                                            r.b(mVar3, s1Var, i31, value111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111119 = entry.getKey();
                                            Object value111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111119);
                                            r.b(mVar3, s1Var, i31, value111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111110 = entry.getKey();
                                            Object value1111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111110);
                                            r.b(mVar3, s1Var, i31, value1111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111 = entry.getKey();
                                            Object value1111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111);
                                            r.b(mVar3, s1Var, i31, value1111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111112 = entry.getKey();
                                            Object value1111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111112);
                                            r.b(mVar3, s1Var, i31, value1111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111113 = entry.getKey();
                                            Object value1111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111113);
                                            r.b(mVar3, s1Var, i31, value1111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111114 = entry.getKey();
                                            Object value1111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111114);
                                            r.b(mVar3, s1Var, i31, value1111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111115 = entry.getKey();
                                            Object value1111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111115);
                                            r.b(mVar3, s1Var, i31, value1111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111116 = entry.getKey();
                                            Object value1111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111116);
                                            r.b(mVar3, s1Var, i31, value1111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111117 = entry.getKey();
                                            Object value1111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111117);
                                            r.b(mVar3, s1Var, i31, value1111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111118 = entry.getKey();
                                            Object value1111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111118);
                                            r.b(mVar3, s1Var, i31, value1111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111119 = entry.getKey();
                                            Object value1111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111119);
                                            r.b(mVar3, s1Var, i31, value1111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111110 = entry.getKey();
                                            Object value11111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111110);
                                            r.b(mVar3, s1Var, i31, value11111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111 = entry.getKey();
                                            Object value11111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111);
                                            r.b(mVar3, s1Var, i31, value11111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111112 = entry.getKey();
                                            Object value11111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111112);
                                            r.b(mVar3, s1Var, i31, value11111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue4 << i32) ^ (jLongValue4 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111113 = entry.getKey();
                                            Object value11111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111113);
                                            r.b(mVar3, s1Var, i31, value11111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 4:
                                    iC = m.C(((Integer) key).intValue());
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111114 = entry.getKey();
                                            Object value11111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111114);
                                            r.b(mVar3, s1Var, i31, value11111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111115 = entry.getKey();
                                            Object value11111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111115);
                                            r.b(mVar3, s1Var, i31, value11111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111116 = entry.getKey();
                                            Object value11111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111116);
                                            r.b(mVar3, s1Var, i31, value11111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111117 = entry.getKey();
                                            Object value11111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111117);
                                            r.b(mVar3, s1Var, i31, value11111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111118 = entry.getKey();
                                            Object value11111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111118);
                                            r.b(mVar3, s1Var, i31, value11111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111119 = entry.getKey();
                                            Object value11111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111119);
                                            r.b(mVar3, s1Var, i31, value11111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111110 = entry.getKey();
                                            Object value111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111110);
                                            r.b(mVar3, s1Var, i31, value111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111 = entry.getKey();
                                            Object value111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111);
                                            r.b(mVar3, s1Var, i31, value111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111112 = entry.getKey();
                                            Object value111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111112);
                                            r.b(mVar3, s1Var, i31, value111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111113 = entry.getKey();
                                            Object value111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111113);
                                            r.b(mVar3, s1Var, i31, value111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111114 = entry.getKey();
                                            Object value111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111114);
                                            r.b(mVar3, s1Var, i31, value111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111115 = entry.getKey();
                                            Object value111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111115);
                                            r.b(mVar3, s1Var, i31, value111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111116 = entry.getKey();
                                            Object value111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111116);
                                            r.b(mVar3, s1Var, i31, value111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111117 = entry.getKey();
                                            Object value111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111117);
                                            r.b(mVar3, s1Var, i31, value111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111118 = entry.getKey();
                                            Object value111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111118);
                                            r.b(mVar3, s1Var, i31, value111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111119 = entry.getKey();
                                            Object value111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111119);
                                            r.b(mVar3, s1Var, i31, value111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111110 = entry.getKey();
                                            Object value1111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111110);
                                            r.b(mVar3, s1Var, i31, value1111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue5 << i32) ^ (jLongValue5 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111 = entry.getKey();
                                            Object value1111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111);
                                            r.b(mVar3, s1Var, i31, value1111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    iC = 8;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111112 = entry.getKey();
                                            Object value1111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111112);
                                            r.b(mVar3, s1Var, i31, value1111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111113 = entry.getKey();
                                            Object value1111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111113);
                                            r.b(mVar3, s1Var, i31, value1111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111114 = entry.getKey();
                                            Object value1111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111114);
                                            r.b(mVar3, s1Var, i31, value1111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111115 = entry.getKey();
                                            Object value1111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111115);
                                            r.b(mVar3, s1Var, i31, value1111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111116 = entry.getKey();
                                            Object value1111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111116);
                                            r.b(mVar3, s1Var, i31, value1111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111117 = entry.getKey();
                                            Object value1111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111117);
                                            r.b(mVar3, s1Var, i31, value1111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111118 = entry.getKey();
                                            Object value1111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111118);
                                            r.b(mVar3, s1Var, i31, value1111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111119 = entry.getKey();
                                            Object value1111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111119);
                                            r.b(mVar3, s1Var, i31, value1111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111110 = entry.getKey();
                                            Object value11111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111110);
                                            r.b(mVar3, s1Var, i31, value11111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111 = entry.getKey();
                                            Object value11111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111);
                                            r.b(mVar3, s1Var, i31, value11111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111112 = entry.getKey();
                                            Object value11111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111112);
                                            r.b(mVar3, s1Var, i31, value11111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111113 = entry.getKey();
                                            Object value11111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111113);
                                            r.b(mVar3, s1Var, i31, value11111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111114 = entry.getKey();
                                            Object value11111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111114);
                                            r.b(mVar3, s1Var, i31, value11111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111115 = entry.getKey();
                                            Object value11111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111115);
                                            r.b(mVar3, s1Var, i31, value11111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111116 = entry.getKey();
                                            Object value11111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111116);
                                            r.b(mVar3, s1Var, i31, value11111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111117 = entry.getKey();
                                            Object value11111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111117);
                                            r.b(mVar3, s1Var, i31, value11111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111118 = entry.getKey();
                                            Object value11111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111118);
                                            r.b(mVar3, s1Var, i31, value11111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue6 << i32) ^ (jLongValue6 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111119 = entry.getKey();
                                            Object value11111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111119);
                                            r.b(mVar3, s1Var, i31, value11111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    iC = 4;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111110 = entry.getKey();
                                            Object value111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111110);
                                            r.b(mVar3, s1Var, i31, value111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111 = entry.getKey();
                                            Object value111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111);
                                            r.b(mVar3, s1Var, i31, value111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111112 = entry.getKey();
                                            Object value111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111112);
                                            r.b(mVar3, s1Var, i31, value111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111113 = entry.getKey();
                                            Object value111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111113);
                                            r.b(mVar3, s1Var, i31, value111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111114 = entry.getKey();
                                            Object value111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111114);
                                            r.b(mVar3, s1Var, i31, value111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111115 = entry.getKey();
                                            Object value111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111115);
                                            r.b(mVar3, s1Var, i31, value111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111116 = entry.getKey();
                                            Object value111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111116);
                                            r.b(mVar3, s1Var, i31, value111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111117 = entry.getKey();
                                            Object value111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111117);
                                            r.b(mVar3, s1Var, i31, value111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111118 = entry.getKey();
                                            Object value111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111118);
                                            r.b(mVar3, s1Var, i31, value111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111119 = entry.getKey();
                                            Object value111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111119);
                                            r.b(mVar3, s1Var, i31, value111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111110 = entry.getKey();
                                            Object value1111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111110);
                                            r.b(mVar3, s1Var, i31, value1111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111 = entry.getKey();
                                            Object value1111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111);
                                            r.b(mVar3, s1Var, i31, value1111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111112 = entry.getKey();
                                            Object value1111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111112);
                                            r.b(mVar3, s1Var, i31, value1111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111113 = entry.getKey();
                                            Object value1111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111113);
                                            r.b(mVar3, s1Var, i31, value1111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111114 = entry.getKey();
                                            Object value1111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111114);
                                            r.b(mVar3, s1Var, i31, value1111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111115 = entry.getKey();
                                            Object value1111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111115);
                                            r.b(mVar3, s1Var, i31, value1111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111116 = entry.getKey();
                                            Object value1111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111116);
                                            r.b(mVar3, s1Var, i31, value1111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue7 << i32) ^ (jLongValue7 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111117 = entry.getKey();
                                            Object value1111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111117);
                                            r.b(mVar3, s1Var, i31, value1111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 7:
                                    ((Boolean) key).getClass();
                                    iC = i32;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111118 = entry.getKey();
                                            Object value1111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111118);
                                            r.b(mVar3, s1Var, i31, value1111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111119 = entry.getKey();
                                            Object value1111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111119);
                                            r.b(mVar3, s1Var, i31, value1111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111110 = entry.getKey();
                                            Object value11111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111110);
                                            r.b(mVar3, s1Var, i31, value11111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111 = entry.getKey();
                                            Object value11111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111);
                                            r.b(mVar3, s1Var, i31, value11111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111112 = entry.getKey();
                                            Object value11111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111112);
                                            r.b(mVar3, s1Var, i31, value11111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111113 = entry.getKey();
                                            Object value11111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111113);
                                            r.b(mVar3, s1Var, i31, value11111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111114 = entry.getKey();
                                            Object value11111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111114);
                                            r.b(mVar3, s1Var, i31, value11111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111115 = entry.getKey();
                                            Object value11111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111115);
                                            r.b(mVar3, s1Var, i31, value11111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111116 = entry.getKey();
                                            Object value11111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111116);
                                            r.b(mVar3, s1Var, i31, value11111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111117 = entry.getKey();
                                            Object value11111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111117);
                                            r.b(mVar3, s1Var, i31, value11111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111118 = entry.getKey();
                                            Object value11111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111118);
                                            r.b(mVar3, s1Var, i31, value11111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111119 = entry.getKey();
                                            Object value11111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111119);
                                            r.b(mVar3, s1Var, i31, value11111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111110 = entry.getKey();
                                            Object value111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111110);
                                            r.b(mVar3, s1Var, i31, value111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111 = entry.getKey();
                                            Object value111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111);
                                            r.b(mVar3, s1Var, i31, value111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111112 = entry.getKey();
                                            Object value111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111112);
                                            r.b(mVar3, s1Var, i31, value111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111113 = entry.getKey();
                                            Object value111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111113);
                                            r.b(mVar3, s1Var, i31, value111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111114 = entry.getKey();
                                            Object value111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111114);
                                            r.b(mVar3, s1Var, i31, value111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue8 << i32) ^ (jLongValue8 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111115 = entry.getKey();
                                            Object value111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111115);
                                            r.b(mVar3, s1Var, i31, value111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 8:
                                    if (key instanceof g) {
                                        size = ((g) key).size();
                                        iB = m.B(size);
                                        iC = size + iB;
                                    } else {
                                        iC = m.z((String) key);
                                    }
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111116 = entry.getKey();
                                            Object value111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111116);
                                            r.b(mVar3, s1Var, i31, value111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111117 = entry.getKey();
                                            Object value111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111117);
                                            r.b(mVar3, s1Var, i31, value111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111118 = entry.getKey();
                                            Object value111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111118);
                                            r.b(mVar3, s1Var, i31, value111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111119 = entry.getKey();
                                            Object value111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111119);
                                            r.b(mVar3, s1Var, i31, value111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111110 = entry.getKey();
                                            Object value1111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111110);
                                            r.b(mVar3, s1Var, i31, value1111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111 = entry.getKey();
                                            Object value1111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111);
                                            r.b(mVar3, s1Var, i31, value1111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111112 = entry.getKey();
                                            Object value1111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111112);
                                            r.b(mVar3, s1Var, i31, value1111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111113 = entry.getKey();
                                            Object value1111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111113);
                                            r.b(mVar3, s1Var, i31, value1111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111114 = entry.getKey();
                                            Object value1111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111114);
                                            r.b(mVar3, s1Var, i31, value1111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111115 = entry.getKey();
                                            Object value1111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111115);
                                            r.b(mVar3, s1Var, i31, value1111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111116 = entry.getKey();
                                            Object value1111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111116);
                                            r.b(mVar3, s1Var, i31, value1111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111117 = entry.getKey();
                                            Object value1111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111117);
                                            r.b(mVar3, s1Var, i31, value1111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111118 = entry.getKey();
                                            Object value1111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111118);
                                            r.b(mVar3, s1Var, i31, value1111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111119 = entry.getKey();
                                            Object value1111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111119);
                                            r.b(mVar3, s1Var, i31, value1111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111110 = entry.getKey();
                                            Object value11111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111110);
                                            r.b(mVar3, s1Var, i31, value11111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111 = entry.getKey();
                                            Object value11111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111);
                                            r.b(mVar3, s1Var, i31, value11111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111112 = entry.getKey();
                                            Object value11111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111112);
                                            r.b(mVar3, s1Var, i31, value11111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue9 << i32) ^ (jLongValue9 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111113 = entry.getKey();
                                            Object value11111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111113);
                                            r.b(mVar3, s1Var, i31, value11111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 9:
                                    iA = ((w) ((a) key)).a(null);
                                    iC = iA;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111114 = entry.getKey();
                                            Object value11111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111114);
                                            r.b(mVar3, s1Var, i31, value11111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111115 = entry.getKey();
                                            Object value11111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111115);
                                            r.b(mVar3, s1Var, i31, value11111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111116 = entry.getKey();
                                            Object value11111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111116);
                                            r.b(mVar3, s1Var, i31, value11111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111117 = entry.getKey();
                                            Object value11111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111117);
                                            r.b(mVar3, s1Var, i31, value11111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111118 = entry.getKey();
                                            Object value11111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111118);
                                            r.b(mVar3, s1Var, i31, value11111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111119 = entry.getKey();
                                            Object value11111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111119);
                                            r.b(mVar3, s1Var, i31, value11111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111110 = entry.getKey();
                                            Object value111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111110);
                                            r.b(mVar3, s1Var, i31, value111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111 = entry.getKey();
                                            Object value111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111);
                                            r.b(mVar3, s1Var, i31, value111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111112 = entry.getKey();
                                            Object value111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111112);
                                            r.b(mVar3, s1Var, i31, value111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111113 = entry.getKey();
                                            Object value111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111113);
                                            r.b(mVar3, s1Var, i31, value111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111114 = entry.getKey();
                                            Object value111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111114);
                                            r.b(mVar3, s1Var, i31, value111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111115 = entry.getKey();
                                            Object value111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111115);
                                            r.b(mVar3, s1Var, i31, value111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111116 = entry.getKey();
                                            Object value111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111116);
                                            r.b(mVar3, s1Var, i31, value111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111117 = entry.getKey();
                                            Object value111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111117);
                                            r.b(mVar3, s1Var, i31, value111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111118 = entry.getKey();
                                            Object value111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111118);
                                            r.b(mVar3, s1Var, i31, value111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111119 = entry.getKey();
                                            Object value111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111119);
                                            r.b(mVar3, s1Var, i31, value111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111110 = entry.getKey();
                                            Object value1111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111110);
                                            r.b(mVar3, s1Var, i31, value1111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue10 << i32) ^ (jLongValue10 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111 = entry.getKey();
                                            Object value1111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 10:
                                    int iA4 = ((w) ((a) key)).a(null);
                                    iA = iA4 + m.B(iA4);
                                    iC = iA;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111112 = entry.getKey();
                                            Object value1111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111112);
                                            r.b(mVar3, s1Var, i31, value1111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111113 = entry.getKey();
                                            Object value1111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111113);
                                            r.b(mVar3, s1Var, i31, value1111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111114 = entry.getKey();
                                            Object value1111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111114);
                                            r.b(mVar3, s1Var, i31, value1111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111115 = entry.getKey();
                                            Object value1111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111115);
                                            r.b(mVar3, s1Var, i31, value1111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111116 = entry.getKey();
                                            Object value1111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111116);
                                            r.b(mVar3, s1Var, i31, value1111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111117 = entry.getKey();
                                            Object value1111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111117);
                                            r.b(mVar3, s1Var, i31, value1111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111118 = entry.getKey();
                                            Object value1111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111118);
                                            r.b(mVar3, s1Var, i31, value1111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111119 = entry.getKey();
                                            Object value1111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111119);
                                            r.b(mVar3, s1Var, i31, value1111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111110 = entry.getKey();
                                            Object value11111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111110);
                                            r.b(mVar3, s1Var, i31, value11111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111 = entry.getKey();
                                            Object value11111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111112 = entry.getKey();
                                            Object value11111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111112);
                                            r.b(mVar3, s1Var, i31, value11111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111113 = entry.getKey();
                                            Object value11111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111113);
                                            r.b(mVar3, s1Var, i31, value11111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111114 = entry.getKey();
                                            Object value11111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111114);
                                            r.b(mVar3, s1Var, i31, value11111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111115 = entry.getKey();
                                            Object value11111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111115);
                                            r.b(mVar3, s1Var, i31, value11111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111116 = entry.getKey();
                                            Object value11111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111116);
                                            r.b(mVar3, s1Var, i31, value11111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111117 = entry.getKey();
                                            Object value11111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111117);
                                            r.b(mVar3, s1Var, i31, value11111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111118 = entry.getKey();
                                            Object value11111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111118);
                                            r.b(mVar3, s1Var, i31, value11111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue11 << i32) ^ (jLongValue11 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111119 = entry.getKey();
                                            Object value11111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111119);
                                            r.b(mVar3, s1Var, i31, value11111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 11:
                                    if (key instanceof g) {
                                        size = ((g) key).size();
                                        iB = m.B(size);
                                    } else {
                                        size = ((byte[]) key).length;
                                        iB = m.B(size);
                                    }
                                    iC = size + iB;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111110 = entry.getKey();
                                            Object value111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111112 = entry.getKey();
                                            Object value111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111113 = entry.getKey();
                                            Object value111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111114 = entry.getKey();
                                            Object value111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111115 = entry.getKey();
                                            Object value111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111116 = entry.getKey();
                                            Object value111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111117 = entry.getKey();
                                            Object value111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111118 = entry.getKey();
                                            Object value111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111119 = entry.getKey();
                                            Object value111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue12 << i32) ^ (jLongValue12 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 12:
                                    iC = m.B(((Integer) key).intValue());
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue13 << i32) ^ (jLongValue13 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 13:
                                    iC = m.C(((Integer) key).intValue());
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue14 << i32) ^ (jLongValue14 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iC = 4;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue15 << i32) ^ (jLongValue15 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iC = 8;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue16 << i32) ^ (jLongValue16 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    iB2 = m.B((iIntValue17 << 1) ^ (iIntValue17 >> 31));
                                    iC = iB2;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue17 << i32) ^ (jLongValue17 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    iB2 = m.C((jLongValue18 << i32) ^ (jLongValue18 >> 63));
                                    iC = iB2;
                                    i12 = iC + iA3;
                                    iA2 = m.A(i31);
                                    if (s1Var == p1Var) {
                                        iA2 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key1111111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key1111111111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value1111111111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 2:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 3:
                                            iC2 = m.C(((Long) value).longValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 4:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC2 = i32;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                                iC2 = size2 + iB3;
                                            } else {
                                                iC2 = m.z((String) value);
                                            }
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111111116 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111116);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111116);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 9:
                                            iC2 = ((w) ((a) value)).a(null);
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111111117 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111117);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111117);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 10:
                                            size2 = ((w) ((a) value)).a(null);
                                            iB3 = m.B(size2);
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111111118 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111118);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111118);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size2 = ((g) value).size();
                                                iB3 = m.B(size2);
                                            } else {
                                                size2 = ((byte[]) value).length;
                                                iB3 = m.B(size2);
                                            }
                                            iC2 = size2 + iB3;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key11111111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111111119 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key11111111111111111111111111111119);
                                            r.b(mVar3, s1Var, i31, value11111111111111111111111111111119);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 12:
                                            iC2 = m.B(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111111110 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111111110);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111111110);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 13:
                                            iC2 = m.C(((Integer) value).intValue());
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111111 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111111111);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111111111);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC2 = 4;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111111112 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111111112);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111111112);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC2 = 8;
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111111113 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111111113);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111111113);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            iC2 = m.B((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111111114 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111111114);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111111114);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            iC2 = m.C((jLongValue19 << i32) ^ (jLongValue19 >> 63));
                                            mVar3.V(iC2 + iA2 + i12);
                                            Object key111111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111111115 = entry.getValue();
                                            r.b(mVar3, s1Var2, i32, key111111111111111111111111111111115);
                                            r.b(mVar3, s1Var, i31, value111111111111111111111111111111115);
                                            i30 = i31;
                                            i14 = i34;
                                            i16 = i35;
                                            it = it2;
                                            i18 = 1;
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
                    i10 = i14;
                    i11 = i16;
                    g0Var2 = g0Var;
                    i14 = i10;
                    i16 = i11;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        double dDoubleValue = ((Double) k1.f1329c.h(j, obj)).doubleValue();
                        m mVar4 = (m) g0Var3.f1297a;
                        mVar4.getClass();
                        mVar4.M(i17, Double.doubleToRawLongBits(dDoubleValue));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        float fFloatValue = ((Float) k1.f1329c.h(j, obj)).floatValue();
                        m mVar5 = (m) g0Var3.f1297a;
                        mVar5.getClass();
                        mVar5.K(i17, Float.floatToRawIntBits(fFloatValue));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).W(i17, z(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).W(i17, z(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).O(i17, y(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).M(i17, z(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).K(i17, y(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).H(i17, ((Boolean) k1.f1329c.h(j, obj)).booleanValue());
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((m) g0Var3.f1297a).R(i17, (String) object3);
                        } else {
                            ((m) g0Var3.f1297a).I(i17, (g) object3);
                        }
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).Q(i17, (a) unsafe.getObject(obj, j), o0Var.m(i15));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).I(i17, (g) unsafe.getObject(obj, j));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).U(i17, y(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).O(i17, y(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).K(i17, y(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        ((m) g0Var3.f1297a).M(i17, z(j, obj));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        int iY = y(j, obj);
                        ((m) g0Var3.f1297a).U(i17, (iY >> 31) ^ (iY << 1));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        long jZ = z(j, obj);
                        ((m) g0Var3.f1297a).W(i17, (jZ << 1) ^ (jZ >> 63));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (o0Var.q(i17, obj, i15)) {
                        g0Var3.a(i17, unsafe.getObject(obj, j), o0Var.m(i15));
                    }
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
                default:
                    g0Var2 = g0Var3;
                    i15 += 3;
                    g0Var3 = g0Var2;
                    i13 = 1048575;
                    break;
            }
        }
        o0Var.f1364l.getClass();
        ((w) obj).unknownFields.d(g0Var3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // androidx.datastore.preferences.protobuf.x0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: " + obj);
        }
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f1354a;
            if (i4 >= iArr.length) {
                y0.k(this.f1364l, obj, obj2);
                return;
            }
            int iL = L(i4);
            long j = 1048575 & iL;
            int i10 = iArr[i4];
            switch (K(iL)) {
                case 0:
                    if (!n(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        j1 j1Var = k1.f1329c;
                        obj3 = obj;
                        j1Var.l(obj3, j, j1Var.d(j, obj2));
                        G(i4, obj3);
                    }
                    break;
                case 1:
                    if (n(i4, obj2)) {
                        j1 j1Var2 = k1.f1329c;
                        j1Var2.m(obj, j, j1Var2.e(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i4, obj2)) {
                        k1.n(obj, j, k1.f1329c.g(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i4, obj2)) {
                        k1.n(obj, j, k1.f1329c.g(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i4, obj2)) {
                        k1.m(obj, k1.f1329c.f(j, obj2), j);
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i4, obj2)) {
                        k1.n(obj, j, k1.f1329c.g(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i4, obj2)) {
                        k1.m(obj, k1.f1329c.f(j, obj2), j);
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i4, obj2)) {
                        j1 j1Var3 = k1.f1329c;
                        j1Var3.j(obj, j, j1Var3.c(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i4, obj2)) {
                        k1.o(obj, j, k1.f1329c.h(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i4, obj2)) {
                        k1.o(obj, j, k1.f1329c.h(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i4, obj2)) {
                        k1.m(obj, k1.f1329c.f(j, obj2), j);
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i4, obj2)) {
                        k1.m(obj, k1.f1329c.f(j, obj2), j);
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i4, obj2)) {
                        k1.m(obj, k1.f1329c.f(j, obj2), j);
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i4, obj2)) {
                        k1.n(obj, j, k1.f1329c.g(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i4, obj2)) {
                        k1.m(obj, k1.f1329c.f(j, obj2), j);
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i4, obj2)) {
                        k1.n(obj, j, k1.f1329c.g(j, obj2));
                        G(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i4, obj, obj2);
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
                    this.f1363k.getClass();
                    j1 j1Var4 = k1.f1329c;
                    x xVarD = (x) j1Var4.h(j, obj);
                    x xVar = (x) j1Var4.h(j, obj2);
                    v0 v0Var = (v0) xVarD;
                    int i11 = v0Var.f1402c;
                    int i12 = ((v0) xVar).f1402c;
                    if (i11 > 0 && i12 > 0) {
                        if (!((b) xVarD).f1260a) {
                            xVarD = v0Var.d(i12 + i11);
                        }
                        ((b) xVarD).addAll(xVar);
                    }
                    if (i11 > 0) {
                        xVar = xVarD;
                    }
                    k1.o(obj, j, xVar);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = y0.f1409a;
                    j1 j1Var5 = k1.f1329c;
                    Object objH = j1Var5.h(j, obj);
                    Object objH2 = j1Var5.h(j, obj2);
                    this.f1365m.getClass();
                    k1.o(obj, j, k0.a(objH, objH2));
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
                    if (q(i10, obj2, i4)) {
                        k1.o(obj, j, k1.f1329c.h(j, obj2));
                        H(i10, obj, i4);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    t(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (q(i10, obj2, i4)) {
                        k1.o(obj, j, k1.f1329c.h(j, obj2));
                        H(i10, obj, i4);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    t(i4, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0086  */
    /* JADX WARN: Code duplicated, block: B:43:0x0093 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.x0
    public final void b(Object obj) {
        if (p(obj)) {
            if (obj instanceof w) {
                w wVar = (w) obj;
                wVar.k(Integer.MAX_VALUE);
                wVar.memoizedHashCode = 0;
                wVar.h();
            }
            int[] iArr = this.f1354a;
            int length = iArr.length;
            for (int i4 = 0; i4 < length; i4 += 3) {
                int iL = L(i4);
                long j = 1048575 & iL;
                int iK = K(iL);
                if (iK != 9) {
                    if (iK != 60 && iK != 68) {
                        switch (iK) {
                            case 17:
                                if (n(i4, obj)) {
                                    m(i4).b(f1353o.getObject(obj, j));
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
                                this.f1363k.getClass();
                                b bVar = (b) ((x) k1.f1329c.h(j, obj));
                                if (bVar.f1260a) {
                                    bVar.f1260a = false;
                                }
                                break;
                            case 50:
                                Unsafe unsafe = f1353o;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f1365m.getClass();
                                    ((j0) object).f1320a = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (q(iArr[i4], obj, i4)) {
                        m(i4).b(f1353o.getObject(obj, j));
                    }
                } else if (n(i4, obj)) {
                    m(i4).b(f1353o.getObject(obj, j));
                }
            }
            this.f1364l.getClass();
            e1 e1Var = ((w) obj).unknownFields;
            if (e1Var.f1288e) {
                e1Var.f1288e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final boolean c(Object obj) {
        int i4;
        int i10;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i13 < this.f1361h) {
            int i14 = this.f1360g[i13];
            int[] iArr = this.f1354a;
            int i15 = iArr[i14];
            int iL = L(i14);
            int i16 = iArr[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i11) {
                if (i17 != 1048575) {
                    i12 = f1353o.getInt(obj, i17);
                }
                i10 = i12;
                i4 = i17;
            } else {
                int i19 = i12;
                i4 = i11;
                i10 = i19;
            }
            if ((268435456 & iL) == 0 || o(obj, i14, i4, i10, i18)) {
                int iK = K(iL);
                if (iK == 9 || iK == 17) {
                    if (o(obj, i14, i4, i10, i18)) {
                        if (!m(i14).c(k1.f1329c.h(iL & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i13++;
                    i11 = i4;
                    i12 = i10;
                } else {
                    if (iK != 27) {
                        if (iK == 60 || iK == 68) {
                            if (q(i15, obj, i14)) {
                                if (!m(i14).c(k1.f1329c.h(iL & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i13++;
                            i11 = i4;
                            i12 = i10;
                        } else if (iK != 49) {
                            if (iK != 50) {
                                continue;
                            } else {
                                Object objH = k1.f1329c.h(iL & 1048575, obj);
                                this.f1365m.getClass();
                                j0 j0Var = (j0) objH;
                                if (j0Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((i0) this.f1355b[(i14 / 3) * 2]).f1316a.f1306b.f1385a != t1.E) {
                                        continue;
                                    } else {
                                        x0 x0VarA = null;
                                        for (Object obj2 : j0Var.values()) {
                                            if (x0VarA == null) {
                                                x0VarA = u0.f1397c.a(obj2.getClass());
                                            }
                                            if (!x0VarA.c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i13++;
                            i11 = i4;
                            i12 = i10;
                        }
                    }
                    List list = (List) k1.f1329c.h(iL & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        x0 x0VarM = m(i14);
                        for (int i20 = 0; i20 < list.size(); i20++) {
                            if (x0VarM.c(list.get(i20))) {
                            }
                        }
                    }
                    i13++;
                    i11 = i4;
                    i12 = i10;
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final w d() {
        this.j.getClass();
        return ((w) this.f1358e).i();
    }

    @Override // androidx.datastore.preferences.protobuf.x0
    public final void e(Object obj, g0 g0Var) throws IOException {
        g0Var.getClass();
        M(obj, g0Var);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x031d  */
    /* JADX WARN: Code duplicated, block: B:133:0x032c  */
    /* JADX WARN: Code duplicated, block: B:134:0x033d  */
    /* JADX WARN: Code duplicated, block: B:135:0x034e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0357  */
    /* JADX WARN: Code duplicated, block: B:139:0x0360  */
    /* JADX WARN: Code duplicated, block: B:140:0x036d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0379  */
    /* JADX WARN: Code duplicated, block: B:143:0x037d  */
    /* JADX WARN: Code duplicated, block: B:145:0x038a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0392  */
    /* JADX WARN: Code duplicated, block: B:147:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:148:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:151:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:153:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:156:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:158:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:159:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:215:0x05ed A[PHI: r23 r24
      0x05ed: PHI (r23v19 int) = 
      (r23v2 int)
      (r23v3 int)
      (r23v4 int)
      (r23v8 int)
      (r23v10 int)
      (r23v11 int)
      (r23v12 int)
      (r23v16 int)
      (r23v20 int)
     binds: [B:274:0x07a4, B:270:0x0786, B:266:0x0768, B:249:0x06eb, B:235:0x0682, B:231:0x0666, B:227:0x064a, B:220:0x060c, B:214:0x05eb] A[DONT_GENERATE, DONT_INLINE]
      0x05ed: PHI (r24v18 int) = 
      (r24v2 int)
      (r24v3 int)
      (r24v4 int)
      (r24v8 int)
      (r24v10 int)
      (r24v11 int)
      (r24v12 int)
      (r24v15 int)
      (r24v19 int)
     binds: [B:274:0x07a4, B:270:0x0786, B:266:0x0768, B:249:0x06eb, B:235:0x0682, B:231:0x0666, B:227:0x064a, B:220:0x060c, B:214:0x05eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:350:0x0326 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.x0
    public final int f(w wVar) {
        int i4;
        int iA;
        int iA2;
        int iA3;
        int iC;
        int iA4;
        int iC2;
        int iA5;
        int iA6;
        int iY;
        int iA7;
        int iC3;
        int i10;
        int i11;
        int iA8;
        int size;
        int i12;
        int iA9;
        int iA10;
        int size2;
        int iA11;
        int iB;
        int iA12;
        int iB2;
        int iC4;
        int size3;
        int iB3;
        int i13;
        s1 s1Var;
        int iA13;
        int iC5;
        int size4;
        int iB4;
        int iA14;
        int iA15;
        int iC6;
        int iA16;
        int iC7;
        int iB5;
        o0 o0Var = this;
        w wVar2 = wVar;
        Unsafe unsafe = f1353o;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int iY2 = 0;
        while (true) {
            int[] iArr = o0Var.f1354a;
            if (i16 >= iArr.length) {
                o0Var.f1364l.getClass();
                return wVar2.unknownFields.b() + iY2;
            }
            int iL = o0Var.L(i16);
            int iK = K(iL);
            int i18 = iArr[i16];
            int i19 = iArr[i16 + 2];
            int i20 = i19 & i14;
            int i21 = 1;
            if (iK <= 17) {
                if (i20 != i15) {
                    i17 = i20 == i14 ? 0 : unsafe.getInt(wVar2, i20);
                    i15 = i20;
                }
                i4 = 1 << (i19 >>> 20);
            } else {
                i4 = 0;
            }
            long j = iL & i14;
            if (iK >= s.f1376b.f1380a) {
                int i22 = s.f1377c.f1380a;
            }
            char c10 = '?';
            switch (iK) {
                case 0:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iA = m.A(i18);
                        iA7 = iA + 8;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 1:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iA2 = m.A(i18);
                        iA6 = iA2 + 4;
                        iY2 += iA6;
                    }
                    o0Var = this;
                    wVar2 = wVar;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 2:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        long j10 = unsafe.getLong(wVar2, j);
                        iA3 = m.A(i18);
                        iC = m.C(j10);
                        iY2 += iC + iA3;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 3:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        long j11 = unsafe.getLong(wVar2, j);
                        iA3 = m.A(i18);
                        iC = m.C(j11);
                        iY2 += iC + iA3;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 4:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        int i23 = unsafe.getInt(wVar2, j);
                        iA4 = m.A(i18);
                        iC2 = m.C(i23);
                        iY = iC2 + iA4;
                        iY2 += iY;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 5:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iA5 = m.A(i18);
                        iA6 = iA5 + 8;
                        iY2 += iA6;
                    }
                    o0Var = this;
                    wVar2 = wVar;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 6:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iA2 = m.A(i18);
                        iA6 = iA2 + 4;
                        iY2 += iA6;
                    }
                    o0Var = this;
                    wVar2 = wVar;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 7:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iA6 = m.A(i18) + 1;
                        iY2 += iA6;
                    }
                    o0Var = this;
                    wVar2 = wVar;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 8:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        Object object = unsafe.getObject(wVar2, j);
                        iY2 = (object instanceof g ? m.y(i18, (g) object) : m.z((String) object) + m.A(i18)) + iY2;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 9:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        Object object2 = unsafe.getObject(wVar2, j);
                        x0 x0VarM = o0Var.m(i16);
                        Class cls = y0.f1409a;
                        int iA17 = m.A(i18);
                        int iA18 = ((a) object2).a(x0VarM);
                        iY2 += m.B(iA18) + iA18 + iA17;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 10:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iY = m.y(i18, (g) unsafe.getObject(wVar2, j));
                        iY2 += iY;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 11:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        int i24 = unsafe.getInt(wVar2, j);
                        iA4 = m.A(i18);
                        iC2 = m.B(i24);
                        iY = iC2 + iA4;
                        iY2 += iY;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 12:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        int i25 = unsafe.getInt(wVar2, j);
                        iA4 = m.A(i18);
                        iC2 = m.C(i25);
                        iY = iC2 + iA4;
                        iY2 += iY;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 13:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iA2 = m.A(i18);
                        iA6 = iA2 + 4;
                        iY2 += iA6;
                    }
                    o0Var = this;
                    wVar2 = wVar;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 14:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iA5 = m.A(i18);
                        iA6 = iA5 + 8;
                        iY2 += iA6;
                    }
                    o0Var = this;
                    wVar2 = wVar;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 15:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        int i26 = unsafe.getInt(wVar2, j);
                        iA4 = m.A(i18);
                        iC2 = m.B((i26 >> 31) ^ (i26 << 1));
                        iY = iC2 + iA4;
                        iY2 += iY;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 16:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        long j12 = unsafe.getLong(wVar2, j);
                        iA3 = m.A(i18);
                        iC = m.C((j12 >> 63) ^ (j12 << 1));
                        iY2 += iC + iA3;
                    }
                    o0Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 17:
                    if (o0Var.o(wVar2, i16, i15, i17, i4)) {
                        iA7 = ((a) unsafe.getObject(wVar2, j)).a(o0Var.m(i16)) + (m.A(i18) * 2);
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 18:
                    iC3 = y0.c(i18, (List) unsafe.getObject(wVar2, j));
                    iY2 += iC3;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 19:
                    iC3 = y0.b(i18, (List) unsafe.getObject(wVar2, j));
                    iY2 += iC3;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 20:
                    i10 = i15;
                    i11 = i17;
                    List list = (List) unsafe.getObject(wVar2, j);
                    Class cls2 = y0.f1409a;
                    if (list.size() == 0) {
                        iA8 = 0;
                    } else {
                        iA8 = (m.A(i18) * list.size()) + y0.e(list);
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 21:
                    i10 = i15;
                    i11 = i17;
                    List list2 = (List) unsafe.getObject(wVar2, j);
                    Class cls3 = y0.f1409a;
                    size = list2.size();
                    if (size == 0) {
                        iA8 = 0;
                    } else {
                        i12 = y0.i(list2);
                        iA9 = m.A(i18);
                        iA8 = (iA9 * size) + i12;
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 22:
                    i10 = i15;
                    i11 = i17;
                    List list3 = (List) unsafe.getObject(wVar2, j);
                    Class cls4 = y0.f1409a;
                    size = list3.size();
                    if (size == 0) {
                        iA8 = 0;
                    } else {
                        i12 = y0.d(list3);
                        iA9 = m.A(i18);
                        iA8 = (iA9 * size) + i12;
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 23:
                    iC3 = y0.c(i18, (List) unsafe.getObject(wVar2, j));
                    iY2 += iC3;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 24:
                    iC3 = y0.b(i18, (List) unsafe.getObject(wVar2, j));
                    iY2 += iC3;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 25:
                    i10 = i15;
                    i11 = i17;
                    List list4 = (List) unsafe.getObject(wVar2, j);
                    Class cls5 = y0.f1409a;
                    int size5 = list4.size();
                    iY2 += size5 == 0 ? 0 : (m.A(i18) + 1) * size5;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 26:
                    i10 = i15;
                    i11 = i17;
                    List list5 = (List) unsafe.getObject(wVar2, j);
                    Class cls6 = y0.f1409a;
                    int size6 = list5.size();
                    if (size6 == 0) {
                        iA8 = 0;
                    } else {
                        iA8 = m.A(i18) * size6;
                        for (int i27 = 0; i27 < size6; i27++) {
                            Object obj = list5.get(i27);
                            if (obj instanceof g) {
                                int size7 = ((g) obj).size();
                                iA8 = m.B(size7) + size7 + iA8;
                            } else {
                                iA8 = m.z((String) obj) + iA8;
                            }
                        }
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 27:
                    i10 = i15;
                    i11 = i17;
                    List list6 = (List) unsafe.getObject(wVar2, j);
                    x0 x0VarM2 = o0Var.m(i16);
                    Class cls7 = y0.f1409a;
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iA10 = 0;
                    } else {
                        iA10 = m.A(i18) * size8;
                        for (int i28 = 0; i28 < size8; i28++) {
                            int iA19 = ((a) list6.get(i28)).a(x0VarM2);
                            iA10 += m.B(iA19) + iA19;
                        }
                    }
                    iY2 += iA10;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 28:
                    i10 = i15;
                    i11 = i17;
                    List list7 = (List) unsafe.getObject(wVar2, j);
                    Class cls8 = y0.f1409a;
                    int size9 = list7.size();
                    if (size9 == 0) {
                        iA8 = 0;
                    } else {
                        iA8 = m.A(i18) * size9;
                        for (int i29 = 0; i29 < list7.size(); i29++) {
                            int size10 = ((g) list7.get(i29)).size();
                            iA8 += m.B(size10) + size10;
                        }
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 29:
                    i10 = i15;
                    i11 = i17;
                    List list8 = (List) unsafe.getObject(wVar2, j);
                    Class cls9 = y0.f1409a;
                    size = list8.size();
                    if (size == 0) {
                        iA8 = 0;
                    } else {
                        i12 = y0.h(list8);
                        iA9 = m.A(i18);
                        iA8 = (iA9 * size) + i12;
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 30:
                    i10 = i15;
                    i11 = i17;
                    List list9 = (List) unsafe.getObject(wVar2, j);
                    Class cls10 = y0.f1409a;
                    size = list9.size();
                    if (size == 0) {
                        iA8 = 0;
                    } else {
                        i12 = y0.a(list9);
                        iA9 = m.A(i18);
                        iA8 = (iA9 * size) + i12;
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 31:
                    iC3 = y0.b(i18, (List) unsafe.getObject(wVar2, j));
                    iY2 += iC3;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 32:
                    iC3 = y0.c(i18, (List) unsafe.getObject(wVar2, j));
                    iY2 += iC3;
                    i15 = i15;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 33:
                    i10 = i15;
                    i11 = i17;
                    List list10 = (List) unsafe.getObject(wVar2, j);
                    Class cls11 = y0.f1409a;
                    size = list10.size();
                    if (size == 0) {
                        iA8 = 0;
                    } else {
                        i12 = y0.f(list10);
                        iA9 = m.A(i18);
                        iA8 = (iA9 * size) + i12;
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 34:
                    i10 = i15;
                    i11 = i17;
                    List list11 = (List) unsafe.getObject(wVar2, j);
                    Class cls12 = y0.f1409a;
                    size = list11.size();
                    if (size == 0) {
                        iA8 = 0;
                    } else {
                        i12 = y0.g(list11);
                        iA9 = m.A(i18);
                        iA8 = (iA9 * size) + i12;
                    }
                    iY2 += iA8;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    i10 = i15;
                    i11 = i17;
                    List list12 = (List) unsafe.getObject(wVar2, j);
                    Class cls13 = y0.f1409a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 36:
                    i10 = i15;
                    i11 = i17;
                    List list13 = (List) unsafe.getObject(wVar2, j);
                    Class cls14 = y0.f1409a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 37:
                    i10 = i15;
                    i11 = i17;
                    size2 = y0.e((List) unsafe.getObject(wVar2, j));
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    i10 = i15;
                    i11 = i17;
                    size2 = y0.i((List) unsafe.getObject(wVar2, j));
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 39:
                    i10 = i15;
                    i11 = i17;
                    size2 = y0.d((List) unsafe.getObject(wVar2, j));
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 40:
                    i10 = i15;
                    i11 = i17;
                    List list14 = (List) unsafe.getObject(wVar2, j);
                    Class cls15 = y0.f1409a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 41:
                    i10 = i15;
                    i11 = i17;
                    List list15 = (List) unsafe.getObject(wVar2, j);
                    Class cls16 = y0.f1409a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 42:
                    i10 = i15;
                    i11 = i17;
                    List list16 = (List) unsafe.getObject(wVar2, j);
                    Class cls17 = y0.f1409a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    i10 = i15;
                    i11 = i17;
                    size2 = y0.h((List) unsafe.getObject(wVar2, j));
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 44:
                    i10 = i15;
                    i11 = i17;
                    size2 = y0.a((List) unsafe.getObject(wVar2, j));
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 45:
                    i10 = i15;
                    i11 = i17;
                    List list17 = (List) unsafe.getObject(wVar2, j);
                    Class cls18 = y0.f1409a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    i10 = i15;
                    i11 = i17;
                    List list18 = (List) unsafe.getObject(wVar2, j);
                    Class cls19 = y0.f1409a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    i10 = i15;
                    i11 = i17;
                    size2 = y0.f((List) unsafe.getObject(wVar2, j));
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    i10 = i15;
                    i11 = i17;
                    size2 = y0.g((List) unsafe.getObject(wVar2, j));
                    if (size2 > 0) {
                        iA11 = m.A(i18);
                        iB = m.B(size2);
                        iY2 += iB + iA11 + size2;
                    }
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    i10 = i15;
                    i11 = i17;
                    List list19 = (List) unsafe.getObject(wVar2, j);
                    x0 x0VarM3 = o0Var.m(i16);
                    Class cls20 = y0.f1409a;
                    int size11 = list19.size();
                    if (size11 == 0) {
                        iA12 = 0;
                    } else {
                        iA12 = 0;
                        for (int i30 = 0; i30 < size11; i30++) {
                            iA12 += ((a) list19.get(i30)).a(x0VarM3) + (m.A(i18) * 2);
                        }
                    }
                    iY2 += iA12;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(wVar2, j);
                    Object obj2 = o0Var.f1355b[(i16 / 3) * 2];
                    o0Var.f1365m.getClass();
                    j0 j0Var = (j0) object3;
                    i0 i0Var = (i0) obj2;
                    if (j0Var.isEmpty()) {
                        iB2 = 0;
                    } else {
                        Iterator it = j0Var.entrySet().iterator();
                        iB2 = 0;
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            i0Var.getClass();
                            int iA20 = m.A(i18);
                            h0 h0Var = i0Var.f1316a;
                            char c11 = c10;
                            s1 s1Var2 = h0Var.f1305a;
                            int i31 = r.f1371c;
                            int iA21 = m.A(i21);
                            int i32 = i21;
                            p1 p1Var = s1.f1382d;
                            if (s1Var2 == p1Var) {
                                iA21 *= 2;
                            }
                            int i33 = i15;
                            int i34 = i17;
                            switch (s1Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    iC4 = 8;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i35 = iC5 + iA13 + i13;
                                            iB2 += m.B(i35) + i35 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i36 = iC5 + iA13 + i13;
                                            iB2 += m.B(i36) + i36 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i37 = iC5 + iA13 + i13;
                                            iB2 += m.B(i37) + i37 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i38 = iC5 + iA13 + i13;
                                            iB2 += m.B(i38) + i38 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i39 = iC5 + iA13 + i13;
                                            iB2 += m.B(i39) + i39 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i310 = iC5 + iA13 + i13;
                                            iB2 += m.B(i310) + i310 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311) + i311 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i312 = iC5 + iA13 + i13;
                                            iB2 += m.B(i312) + i312 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i313 = iC5 + iA13 + i13;
                                            iB2 += m.B(i313) + i313 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i314 = iC5 + iA13 + i13;
                                            iB2 += m.B(i314) + i314 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i315 = iC5 + iA13 + i13;
                                            iB2 += m.B(i315) + i315 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i316 = iC5 + iA13 + i13;
                                            iB2 += m.B(i316) + i316 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i317 = iC5 + iA13 + i13;
                                            iB2 += m.B(i317) + i317 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i318 = iC5 + iA13 + i13;
                                            iB2 += m.B(i318) + i318 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i319 = iC5 + iA13 + i13;
                                            iB2 += m.B(i319) + i319 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3110) + i3110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue >> 31) ^ (iIntValue << 1));
                                            int i3111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111) + i3111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue >> c11) ^ (jLongValue << i32));
                                            int i3112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3112) + i3112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 1:
                                    ((Float) key).getClass();
                                    iC4 = 4;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i3113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3113) + i3113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i3114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3114) + i3114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3115) + i3115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3116) + i3116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3117) + i3117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3118) + i3118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3119) + i3119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i31110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31110) + i31110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i31111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111) + i31111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i31112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31112) + i31112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i31113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31113) + i31113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i31114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31114) + i31114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i31115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31115) + i31115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31116) + i31116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31117) + i31117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31118) + i31118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                            int i31119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31119) + i31119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue2 >> c11) ^ (jLongValue2 << i32));
                                            int i311110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311110) + i311110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 2:
                                    it = it;
                                    iC4 = m.C(((Long) key).longValue());
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i311111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111) + i311111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i311112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311112) + i311112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311113) + i311113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311114) + i311114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311115) + i311115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311116) + i311116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311117) + i311117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i311118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311118) + i311118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i311119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311119) + i311119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i3111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111110) + i3111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i3111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111) + i3111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i3111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111112) + i3111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i3111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111113) + i3111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111114) + i3111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111115) + i3111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111116) + i3111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                            int i3111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111117) + i3111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue3 >> c11) ^ (jLongValue3 << i32));
                                            int i3111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111118) + i3111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 3:
                                    it = it;
                                    iC4 = m.C(((Long) key).longValue());
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i3111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111119) + i3111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i31111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111110) + i31111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111) + i31111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111112) + i31111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111113) + i31111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111114) + i31111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111115) + i31111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i31111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111116) + i31111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i31111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111117) + i31111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i31111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111118) + i31111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i31111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111119) + i31111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i311111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111110) + i311111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i311111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111) + i311111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111112) + i311111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111113) + i311111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111114) + i311111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                            int i311111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111115) + i311111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue4 >> c11) ^ (jLongValue4 << i32));
                                            int i311111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111116) + i311111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 4:
                                    it = it;
                                    iC4 = m.C(((Integer) key).intValue());
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i311111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111117) + i311111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i311111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111118) + i311111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111119) + i311111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111110) + i3111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111) + i3111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111112) + i3111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111113) + i3111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i3111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111114) + i3111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i3111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111115) + i3111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i3111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111116) + i3111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i3111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111117) + i3111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i3111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111118) + i3111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i3111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111119) + i3111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111110) + i31111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111) + i31111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111112) + i31111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                            int i31111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111113) + i31111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue5 >> c11) ^ (jLongValue5 << i32));
                                            int i31111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111114) + i31111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    iC4 = 8;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i31111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111115) + i31111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i31111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111116) + i31111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111117) + i31111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111118) + i31111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111119) + i31111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111110) + i311111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111) + i311111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i311111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111112) + i311111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i311111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111113) + i311111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i311111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111114) + i311111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i311111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111115) + i311111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i311111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111116) + i311111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i311111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111117) + i311111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111118) + i311111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111119) + i311111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111110) + i3111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                            int i3111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111) + i3111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue6 >> c11) ^ (jLongValue6 << i32));
                                            int i3111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111112) + i3111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    iC4 = 4;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i3111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111113) + i3111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i3111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111114) + i3111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111115) + i3111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111116) + i3111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111117) + i3111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111118) + i3111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111119) + i3111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i31111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111110) + i31111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i31111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111) + i31111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i31111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111112) + i31111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i31111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111113) + i31111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i31111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111114) + i31111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i31111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111115) + i31111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111116) + i31111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111117) + i31111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111118) + i31111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                            int i31111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111119) + i31111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue7 >> c11) ^ (jLongValue7 << i32));
                                            int i311111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111110) + i311111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 7:
                                    it = it;
                                    ((Boolean) key).getClass();
                                    iC4 = i32;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111) + i311111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i311111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111112) + i311111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111113) + i311111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111114) + i311111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111115) + i311111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111116) + i311111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111117) + i311111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i311111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111118) + i311111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i311111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111119) + i311111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i3111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111110) + i3111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i3111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111) + i3111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i3111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111112) + i3111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i3111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111113) + i3111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111114) + i3111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111115) + i3111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111116) + i3111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                            int i3111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111117) + i3111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue8 >> c11) ^ (jLongValue8 << i32));
                                            int i3111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111118) + i3111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 8:
                                    it = it;
                                    if (key instanceof g) {
                                        size3 = ((g) key).size();
                                        iB3 = m.B(size3);
                                        iC4 = iB3 + size3;
                                    } else {
                                        iC4 = m.z((String) key);
                                    }
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111119) + i3111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111110) + i31111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111) + i31111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111112) + i31111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111113) + i31111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111114) + i31111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111115) + i31111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i31111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111116) + i31111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i31111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111117) + i31111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i31111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111118) + i31111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i31111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111119) + i31111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i311111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111110) + i311111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i311111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111) + i311111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111112) + i311111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111113) + i311111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111114) + i311111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                            int i311111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111115) + i311111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue9 >> c11) ^ (jLongValue9 << i32));
                                            int i311111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111116) + i311111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 9:
                                    it = it;
                                    iC4 = ((w) ((a) key)).a(null);
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111117) + i311111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111118) + i311111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111119) + i311111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111110) + i3111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111) + i3111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111112) + i3111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111113) + i3111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i3111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111114) + i3111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i3111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111115) + i3111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i3111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111116) + i3111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i3111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111117) + i3111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i3111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111118) + i3111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i3111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111119) + i3111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111110) + i31111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111) + i31111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111112) + i31111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                            int i31111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111113) + i31111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue10 >> c11) ^ (jLongValue10 << i32));
                                            int i31111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111114) + i31111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 10:
                                    it = it;
                                    int iA22 = ((w) ((a) key)).a(null);
                                    iC4 = m.B(iA22) + iA22;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i31111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111115) + i31111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111116) + i31111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111117) + i31111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111118) + i31111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111119) + i31111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111110) + i311111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111) + i311111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i311111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111112) + i311111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i311111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111113) + i311111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i311111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111114) + i311111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i311111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111115) + i311111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i311111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111116) + i311111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i311111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111117) + i311111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111118) + i311111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111119) + i311111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111110) + i3111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                            int i3111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111) + i3111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue11 >> c11) ^ (jLongValue11 << i32));
                                            int i3111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111112) + i3111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 11:
                                    it = it;
                                    if (key instanceof g) {
                                        size3 = ((g) key).size();
                                        iB3 = m.B(size3);
                                    } else {
                                        size3 = ((byte[]) key).length;
                                        iB3 = m.B(size3);
                                    }
                                    iC4 = iB3 + size3;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111113) + i3111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111114) + i3111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111115) + i3111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111116) + i3111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111117) + i3111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111118) + i3111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111119) + i3111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i31111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111110) + i31111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i31111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111) + i31111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i31111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111112) + i31111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i31111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111113) + i31111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i31111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111114) + i31111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i31111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111115) + i31111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111116) + i31111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111117) + i31111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111118) + i31111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                            int i31111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111119) + i31111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue12 >> c11) ^ (jLongValue12 << i32));
                                            int i311111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111110) + i311111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 12:
                                    it = it;
                                    iC4 = m.B(((Integer) key).intValue());
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111) + i311111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111112) + i311111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111113) + i311111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111114) + i311111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111115) + i311111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111116) + i311111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111117) + i311111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i311111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111118) + i311111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i311111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111119) + i311111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i3111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111110) + i3111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i3111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111) + i3111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i3111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111112) + i3111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i3111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111113) + i3111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111114) + i3111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111115) + i3111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111116) + i3111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                            int i3111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111117) + i3111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue13 >> c11) ^ (jLongValue13 << i32));
                                            int i3111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111118) + i3111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 13:
                                    it = it;
                                    iC4 = m.C(((Integer) key).intValue());
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111119) + i3111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111110) + i31111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111) + i31111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111112) + i31111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111113) + i31111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111114) + i31111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111115) + i31111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i31111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111116) + i31111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i31111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111117) + i31111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i31111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111118) + i31111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i31111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111119) + i31111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i311111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111110) + i311111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i311111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111) + i311111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111112) + i311111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111113) + i311111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111114) + i311111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                            int i311111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111115) + i311111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue14 >> c11) ^ (jLongValue14 << i32));
                                            int i311111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111116) + i311111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    iC4 = 4;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111117) + i311111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111118) + i311111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111119) + i311111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111110) + i3111111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111) + i3111111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111112) + i3111111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111113) + i3111111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i3111111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111114) + i3111111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i3111111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111115) + i3111111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i3111111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111116) + i3111111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i3111111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111117) + i3111111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i3111111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111118) + i3111111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i3111111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111119) + i3111111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111110) + i31111111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111) + i31111111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111112) + i31111111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                            int i31111111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111113) + i31111111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue15 >> c11) ^ (jLongValue15 << i32));
                                            int i31111111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111114) + i31111111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    iC4 = 8;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i31111111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111115) + i31111111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111116) + i31111111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111117) + i31111111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i31111111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111118) + i31111111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111119) + i31111111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111110) + i311111111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111) + i311111111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i311111111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111112) + i311111111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i311111111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111113) + i311111111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i311111111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111114) + i311111111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i311111111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111115) + i311111111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i311111111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111116) + i311111111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i311111111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111117) + i311111111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111118) + i311111111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111119) + i311111111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111110) + i3111111111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                            int i3111111111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111) + i3111111111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue16 >> c11) ^ (jLongValue16 << i32));
                                            int i3111111111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111112) + i3111111111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    iC4 = m.B((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                                    it = it;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111113) + i3111111111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111114) + i3111111111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111115) + i3111111111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i3111111111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111116) + i3111111111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111117) + i3111111111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111118) + i3111111111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111119) + i3111111111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i31111111111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111110) + i31111111111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i31111111111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111111) + i31111111111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i31111111111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111112) + i31111111111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i31111111111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111113) + i31111111111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i31111111111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111114) + i31111111111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i31111111111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111115) + i31111111111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i31111111111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111116) + i31111111111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i31111111111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111117) + i31111111111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i31111111111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111118) + i31111111111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                            int i31111111111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i31111111111111111111111111111119) + i31111111111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue17 >> c11) ^ (jLongValue17 << i32));
                                            int i311111111111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111110) + i311111111111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    iC4 = m.C((jLongValue18 << i32) ^ (jLongValue18 >> c11));
                                    it = it;
                                    i13 = iC4 + iA21;
                                    s1Var = h0Var.f1306b;
                                    iA13 = m.A(2);
                                    if (s1Var == p1Var) {
                                        iA13 *= 2;
                                    }
                                    switch (s1Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111111) + i311111111111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111112) + i311111111111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 2:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111111111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111113) + i311111111111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 3:
                                            iC5 = m.C(((Long) value).longValue());
                                            int i311111111111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111114) + i311111111111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 4:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i311111111111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111115) + i311111111111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i311111111111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111116) + i311111111111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i311111111111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111117) + i311111111111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            iC5 = i32;
                                            int i311111111111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111118) + i311111111111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 8:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                                iC5 = size4 + iB4;
                                            } else {
                                                iC5 = m.z((String) value);
                                            }
                                            int i311111111111111111111111111111119 = iC5 + iA13 + i13;
                                            iB2 += m.B(i311111111111111111111111111111119) + i311111111111111111111111111111119 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 9:
                                            iC5 = ((w) ((a) value)).a(null);
                                            int i3111111111111111111111111111111110 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111110) + i3111111111111111111111111111111110 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 10:
                                            size4 = ((w) ((a) value)).a(null);
                                            iB4 = m.B(size4);
                                            iC5 = size4 + iB4;
                                            int i3111111111111111111111111111111111 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111111) + i3111111111111111111111111111111111 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 11:
                                            if (value instanceof g) {
                                                size4 = ((g) value).size();
                                                iB4 = m.B(size4);
                                            } else {
                                                size4 = ((byte[]) value).length;
                                                iB4 = m.B(size4);
                                            }
                                            iC5 = size4 + iB4;
                                            int i3111111111111111111111111111111112 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111112) + i3111111111111111111111111111111112 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 12:
                                            iC5 = m.B(((Integer) value).intValue());
                                            int i3111111111111111111111111111111113 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111113) + i3111111111111111111111111111111113 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 13:
                                            iC5 = m.C(((Integer) value).intValue());
                                            int i3111111111111111111111111111111114 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111114) + i3111111111111111111111111111111114 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            iC5 = 4;
                                            int i3111111111111111111111111111111115 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111115) + i3111111111111111111111111111111115 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            iC5 = 8;
                                            int i3111111111111111111111111111111116 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111116) + i3111111111111111111111111111111116 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            iC5 = m.B((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                            int i3111111111111111111111111111111117 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111117) + i3111111111111111111111111111111117 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            iC5 = m.C((jLongValue19 >> c11) ^ (jLongValue19 << i32));
                                            int i3111111111111111111111111111111118 = iC5 + iA13 + i13;
                                            iB2 += m.B(i3111111111111111111111111111111118) + i3111111111111111111111111111111118 + iA20;
                                            it = it;
                                            c10 = c11;
                                            i21 = i32;
                                            i15 = i33;
                                            i17 = i34;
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
                    i10 = i15;
                    i11 = i17;
                    iY2 += iB2;
                    i15 = i10;
                    i17 = i11;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA = m.A(i18);
                        iA7 = iA + 8;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA14 = m.A(i18);
                        iA7 = iA14 + 4;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        long jZ = z(j, wVar2);
                        iA15 = m.A(i18);
                        iC6 = m.C(jZ);
                        iB5 = iC6 + iA15;
                        iY2 += iB5;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        long jZ2 = z(j, wVar2);
                        iA15 = m.A(i18);
                        iC6 = m.C(jZ2);
                        iB5 = iC6 + iA15;
                        iY2 += iB5;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        int iY3 = y(j, wVar2);
                        iA16 = m.A(i18);
                        iC7 = m.C(iY3);
                        iA7 = iC7 + iA16;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA = m.A(i18);
                        iA7 = iA + 8;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA14 = m.A(i18);
                        iA7 = iA14 + 4;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA7 = m.A(i18) + 1;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        Object object4 = unsafe.getObject(wVar2, j);
                        iY2 = (object4 instanceof g ? m.y(i18, (g) object4) : m.z((String) object4) + m.A(i18)) + iY2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        Object object5 = unsafe.getObject(wVar2, j);
                        x0 x0VarM4 = o0Var.m(i16);
                        Class cls21 = y0.f1409a;
                        int iA23 = m.A(i18);
                        int iA24 = ((a) object5).a(x0VarM4);
                        iB5 = m.B(iA24) + iA24 + iA23;
                        iY2 += iB5;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA7 = m.y(i18, (g) unsafe.getObject(wVar2, j));
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        int iY4 = y(j, wVar2);
                        iA16 = m.A(i18);
                        iC7 = m.B(iY4);
                        iA7 = iC7 + iA16;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        int iY5 = y(j, wVar2);
                        iA16 = m.A(i18);
                        iC7 = m.C(iY5);
                        iA7 = iC7 + iA16;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA14 = m.A(i18);
                        iA7 = iA14 + 4;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA = m.A(i18);
                        iA7 = iA + 8;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        int iY6 = y(j, wVar2);
                        iA16 = m.A(i18);
                        iC7 = m.B((iY6 >> 31) ^ (iY6 << 1));
                        iA7 = iC7 + iA16;
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        long jZ3 = z(j, wVar2);
                        iA15 = m.A(i18);
                        iC6 = m.C((jZ3 << 1) ^ (jZ3 >> 63));
                        iB5 = iC6 + iA15;
                        iY2 += iB5;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (o0Var.q(i18, wVar2, i16)) {
                        iA7 = ((a) unsafe.getObject(wVar2, j)).a(o0Var.m(i16)) + (m.A(i18) * 2);
                        iY2 += iA7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                default:
                    i16 += 3;
                    i14 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.datastore.preferences.protobuf.x0
    public final int g(w wVar) {
        int i4;
        int iB;
        int i10;
        int[] iArr = this.f1354a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iL = L(i12);
            int i13 = iArr[i12];
            long j = 1048575 & iL;
            int i14 = 1237;
            int iHashCode = 37;
            switch (K(iL)) {
                case 0:
                    i4 = i11 * 53;
                    iB = y.b(Double.doubleToLongBits(k1.f1329c.d(j, wVar)));
                    i11 = iB + i4;
                    break;
                case 1:
                    i4 = i11 * 53;
                    iB = Float.floatToIntBits(k1.f1329c.e(j, wVar));
                    i11 = iB + i4;
                    break;
                case 2:
                    i4 = i11 * 53;
                    iB = y.b(k1.f1329c.g(j, wVar));
                    i11 = iB + i4;
                    break;
                case 3:
                    i4 = i11 * 53;
                    iB = y.b(k1.f1329c.g(j, wVar));
                    i11 = iB + i4;
                    break;
                case 4:
                    i4 = i11 * 53;
                    iB = k1.f1329c.f(j, wVar);
                    i11 = iB + i4;
                    break;
                case 5:
                    i4 = i11 * 53;
                    iB = y.b(k1.f1329c.g(j, wVar));
                    i11 = iB + i4;
                    break;
                case 6:
                    i4 = i11 * 53;
                    iB = k1.f1329c.f(j, wVar);
                    i11 = iB + i4;
                    break;
                case 7:
                    i10 = i11 * 53;
                    boolean zC = k1.f1329c.c(j, wVar);
                    Charset charset = y.f1407a;
                    if (zC) {
                        i14 = 1231;
                    }
                    i11 = i14 + i10;
                    break;
                case 8:
                    i4 = i11 * 53;
                    iB = ((String) k1.f1329c.h(j, wVar)).hashCode();
                    i11 = iB + i4;
                    break;
                case 9:
                    Object objH = k1.f1329c.h(j, wVar);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i4 = i11 * 53;
                    iB = k1.f1329c.h(j, wVar).hashCode();
                    i11 = iB + i4;
                    break;
                case 11:
                    i4 = i11 * 53;
                    iB = k1.f1329c.f(j, wVar);
                    i11 = iB + i4;
                    break;
                case 12:
                    i4 = i11 * 53;
                    iB = k1.f1329c.f(j, wVar);
                    i11 = iB + i4;
                    break;
                case 13:
                    i4 = i11 * 53;
                    iB = k1.f1329c.f(j, wVar);
                    i11 = iB + i4;
                    break;
                case 14:
                    i4 = i11 * 53;
                    iB = y.b(k1.f1329c.g(j, wVar));
                    i11 = iB + i4;
                    break;
                case 15:
                    i4 = i11 * 53;
                    iB = k1.f1329c.f(j, wVar);
                    i11 = iB + i4;
                    break;
                case 16:
                    i4 = i11 * 53;
                    iB = y.b(k1.f1329c.g(j, wVar));
                    i11 = iB + i4;
                    break;
                case 17:
                    Object objH2 = k1.f1329c.h(j, wVar);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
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
                    i4 = i11 * 53;
                    iB = k1.f1329c.h(j, wVar).hashCode();
                    i11 = iB + i4;
                    break;
                case 50:
                    i4 = i11 * 53;
                    iB = k1.f1329c.h(j, wVar).hashCode();
                    i11 = iB + i4;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y.b(Double.doubleToLongBits(((Double) k1.f1329c.h(j, wVar)).doubleValue()));
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = Float.floatToIntBits(((Float) k1.f1329c.h(j, wVar)).floatValue());
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y.b(z(j, wVar));
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y.b(z(j, wVar));
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y(j, wVar);
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y.b(z(j, wVar));
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y(j, wVar);
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (q(i13, wVar, i12)) {
                        i10 = i11 * 53;
                        boolean zBooleanValue = ((Boolean) k1.f1329c.h(j, wVar)).booleanValue();
                        Charset charset2 = y.f1407a;
                        if (zBooleanValue) {
                            i14 = 1231;
                        }
                        i11 = i14 + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = ((String) k1.f1329c.h(j, wVar)).hashCode();
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = k1.f1329c.h(j, wVar).hashCode();
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = k1.f1329c.h(j, wVar).hashCode();
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y(j, wVar);
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y(j, wVar);
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y(j, wVar);
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y.b(z(j, wVar));
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y(j, wVar);
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = y.b(z(j, wVar));
                        i11 = iB + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (q(i13, wVar, i12)) {
                        i4 = i11 * 53;
                        iB = k1.f1329c.h(j, wVar).hashCode();
                        i11 = iB + i4;
                    }
                    break;
            }
        }
        this.f1364l.getClass();
        return wVar.unknownFields.hashCode() + (i11 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // androidx.datastore.preferences.protobuf.x0
    public final boolean h(w wVar, w wVar2) {
        int[] iArr = this.f1354a;
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            boolean zL = true;
            if (i4 < length) {
                int iL = L(i4);
                long j = iL & 1048575;
                switch (K(iL)) {
                    case 0:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var = k1.f1329c;
                            if (Double.doubleToLongBits(j1Var.d(j, wVar)) != Double.doubleToLongBits(j1Var.d(j, wVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var2 = k1.f1329c;
                            if (Float.floatToIntBits(j1Var2.e(j, wVar)) != Float.floatToIntBits(j1Var2.e(j, wVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var3 = k1.f1329c;
                            if (j1Var3.g(j, wVar) != j1Var3.g(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 3:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var4 = k1.f1329c;
                            if (j1Var4.g(j, wVar) != j1Var4.g(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 4:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var5 = k1.f1329c;
                            if (j1Var5.f(j, wVar) != j1Var5.f(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 5:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var6 = k1.f1329c;
                            if (j1Var6.g(j, wVar) != j1Var6.g(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 6:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var7 = k1.f1329c;
                            if (j1Var7.f(j, wVar) != j1Var7.f(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 7:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var8 = k1.f1329c;
                            if (j1Var8.c(j, wVar) != j1Var8.c(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var9 = k1.f1329c;
                            if (!y0.l(j1Var9.h(j, wVar), j1Var9.h(j, wVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 9:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var10 = k1.f1329c;
                            if (!y0.l(j1Var10.h(j, wVar), j1Var10.h(j, wVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 10:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var11 = k1.f1329c;
                            if (!y0.l(j1Var11.h(j, wVar), j1Var11.h(j, wVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 11:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var12 = k1.f1329c;
                            if (j1Var12.f(j, wVar) != j1Var12.f(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 12:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var13 = k1.f1329c;
                            if (j1Var13.f(j, wVar) != j1Var13.f(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 13:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var14 = k1.f1329c;
                            if (j1Var14.f(j, wVar) != j1Var14.f(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 14:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var15 = k1.f1329c;
                            if (j1Var15.g(j, wVar) != j1Var15.g(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 15:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var16 = k1.f1329c;
                            if (j1Var16.f(j, wVar) != j1Var16.f(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 16:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var17 = k1.f1329c;
                            if (j1Var17.g(j, wVar) != j1Var17.g(j, wVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 17:
                        if (!j(wVar, wVar2, i4)) {
                            zL = false;
                        } else {
                            j1 j1Var18 = k1.f1329c;
                            if (!y0.l(j1Var18.h(j, wVar), j1Var18.h(j, wVar2))) {
                                zL = false;
                            }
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
                        j1 j1Var19 = k1.f1329c;
                        zL = y0.l(j1Var19.h(j, wVar), j1Var19.h(j, wVar2));
                        break;
                    case 50:
                        j1 j1Var20 = k1.f1329c;
                        zL = y0.l(j1Var20.h(j, wVar), j1Var20.h(j, wVar2));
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
                        j1 j1Var21 = k1.f1329c;
                        if (j1Var21.f(j10, wVar) != j1Var21.f(j10, wVar2) || !y0.l(j1Var21.h(j, wVar), j1Var21.h(j, wVar2))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i4 += 3;
                }
            } else {
                this.f1364l.getClass();
                if (wVar.unknownFields.equals(wVar2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 19401. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // androidx.datastore.preferences.protobuf.x0
    public final void i(java.lang.Object r19, androidx.datastore.preferences.protobuf.k r20, androidx.datastore.preferences.protobuf.o r21) {
        /*
            Method dump skipped, instruction units count: 1940
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.o0.i(java.lang.Object, androidx.datastore.preferences.protobuf.k, androidx.datastore.preferences.protobuf.o):void");
    }

    public final boolean j(w wVar, w wVar2, int i4) {
        return n(i4, wVar) == n(i4, wVar2);
    }

    public final void k(int i4, Object obj, Object obj2) {
        int i10 = this.f1354a[i4];
        if (k1.f1329c.h(L(i4) & 1048575, obj) == null) {
            return;
        }
        l(i4);
    }

    public final void l(int i4) {
        if (this.f1355b[((i4 / 3) * 2) + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final x0 m(int i4) {
        int i10 = (i4 / 3) * 2;
        Object[] objArr = this.f1355b;
        x0 x0Var = (x0) objArr[i10];
        if (x0Var != null) {
            return x0Var;
        }
        x0 x0VarA = u0.f1397c.a((Class) objArr[i10 + 1]);
        objArr[i10] = x0VarA;
        return x0VarA;
    }

    public final boolean n(int i4, Object obj) {
        int i10 = this.f1354a[i4 + 2];
        long j = i10 & 1048575;
        if (j == 1048575) {
            int iL = L(i4);
            long j10 = iL & 1048575;
            switch (K(iL)) {
                case 0:
                    if (Double.doubleToRawLongBits(k1.f1329c.d(j10, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(k1.f1329c.e(j10, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (k1.f1329c.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (k1.f1329c.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (k1.f1329c.f(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (k1.f1329c.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (k1.f1329c.f(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return k1.f1329c.c(j10, obj);
                case 8:
                    Object objH = k1.f1329c.h(j10, obj);
                    if (objH instanceof String) {
                        return !((String) objH).isEmpty();
                    }
                    if (objH instanceof g) {
                        return !g.f1292c.equals(objH);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (k1.f1329c.h(j10, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !g.f1292c.equals(k1.f1329c.h(j10, obj));
                case 11:
                    if (k1.f1329c.f(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (k1.f1329c.f(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (k1.f1329c.f(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (k1.f1329c.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (k1.f1329c.f(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (k1.f1329c.g(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (k1.f1329c.h(j10, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & k1.f1329c.f(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean o(Object obj, int i4, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return n(i4, obj);
        }
        return (i11 & i12) != 0;
    }

    public final boolean q(int i4, Object obj, int i10) {
        return k1.f1329c.f((long) (this.f1354a[i10 + 2] & 1048575), obj) == i4;
    }

    public final void r(Object obj, int i4, Object obj2, o oVar, k kVar) throws z {
        long jL = L(i4) & 1048575;
        Object objH = k1.f1329c.h(jL, obj);
        k0 k0Var = this.f1365m;
        if (objH == null) {
            k0Var.getClass();
            objH = j0.f1319b.d();
            k1.o(obj, jL, objH);
        } else {
            k0Var.getClass();
            if (!((j0) objH).f1320a) {
                j0 j0VarD = j0.f1319b.d();
                k0.a(j0VarD, objH);
                k1.o(obj, jL, j0VarD);
                objH = j0VarD;
            }
        }
        k0Var.getClass();
        j0 j0Var = (j0) objH;
        h0 h0Var = ((i0) obj2).f1316a;
        kVar.B(2);
        j jVar = (j) kVar.f1326e;
        int iE = jVar.e(jVar.v());
        Object obj3 = h0Var.f1307c;
        Object objN = "";
        Object objN2 = obj3;
        while (true) {
            try {
                int iD = kVar.d();
                if (iD == Integer.MAX_VALUE || jVar.c()) {
                    break;
                }
                if (iD == 1) {
                    objN = kVar.n(h0Var.f1305a, null, null);
                } else if (iD != 2) {
                    try {
                        if (!kVar.C()) {
                            throw new a0("Unable to parse map entry.");
                        }
                    } catch (z unused) {
                        if (!kVar.C()) {
                            throw new a0("Unable to parse map entry.");
                        }
                    }
                } else {
                    objN2 = kVar.n(h0Var.f1306b, obj3.getClass(), oVar);
                }
            } catch (Throwable th2) {
                jVar.d(iE);
                throw th2;
            }
        }
        j0Var.put(objN, objN2);
        jVar.d(iE);
    }

    public final void s(int i4, Object obj, Object obj2) {
        if (n(i4, obj2)) {
            long jL = L(i4) & 1048575;
            Unsafe unsafe = f1353o;
            Object object = unsafe.getObject(obj2, jL);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f1354a[i4] + " is present but null: " + obj2);
            }
            x0 x0VarM = m(i4);
            if (!n(i4, obj)) {
                if (p(object)) {
                    w wVarD = x0VarM.d();
                    x0VarM.a(wVarD, object);
                    unsafe.putObject(obj, jL, wVarD);
                } else {
                    unsafe.putObject(obj, jL, object);
                }
                G(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jL);
            if (!p(object2)) {
                w wVarD2 = x0VarM.d();
                x0VarM.a(wVarD2, object2);
                unsafe.putObject(obj, jL, wVarD2);
                object2 = wVarD2;
            }
            x0VarM.a(object2, object);
        }
    }

    public final void t(int i4, Object obj, Object obj2) {
        int[] iArr = this.f1354a;
        int i10 = iArr[i4];
        if (q(i10, obj2, i4)) {
            long jL = L(i4) & 1048575;
            Unsafe unsafe = f1353o;
            Object object = unsafe.getObject(obj2, jL);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + obj2);
            }
            x0 x0VarM = m(i4);
            if (!q(i10, obj, i4)) {
                if (p(object)) {
                    w wVarD = x0VarM.d();
                    x0VarM.a(wVarD, object);
                    unsafe.putObject(obj, jL, wVarD);
                } else {
                    unsafe.putObject(obj, jL, object);
                }
                H(i10, obj, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, jL);
            if (!p(object2)) {
                w wVarD2 = x0VarM.d();
                x0VarM.a(wVarD2, object2);
                unsafe.putObject(obj, jL, wVarD2);
                object2 = wVarD2;
            }
            x0VarM.a(object2, object);
        }
    }

    public final Object u(int i4, Object obj) {
        x0 x0VarM = m(i4);
        long jL = L(i4) & 1048575;
        if (!n(i4, obj)) {
            return x0VarM.d();
        }
        Object object = f1353o.getObject(obj, jL);
        if (p(object)) {
            return object;
        }
        w wVarD = x0VarM.d();
        if (object != null) {
            x0VarM.a(wVarD, object);
        }
        return wVarD;
    }

    public final Object v(int i4, Object obj, int i10) {
        x0 x0VarM = m(i10);
        if (!q(i4, obj, i10)) {
            return x0VarM.d();
        }
        Object object = f1353o.getObject(obj, L(i10) & 1048575);
        if (p(object)) {
            return object;
        }
        w wVarD = x0VarM.d();
        if (object != null) {
            x0VarM.a(wVarD, object);
        }
        return wVarD;
    }
}
