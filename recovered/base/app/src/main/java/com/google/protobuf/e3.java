package com.google.protobuf;

import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e3 implements x3 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int[] f18435q = new int[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Unsafe f18436r = x4.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f18437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f18438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MessageLite f18441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f18442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f18443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f18444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f18445i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f18446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i3 f18447l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q2 f18448m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final q4 f18449n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i1 f18450o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final y2 f18451p;

    public e3(int[] iArr, Object[] objArr, int i4, int i10, MessageLite messageLite, boolean z2, int[] iArr2, int i11, int i12, i3 i3Var, q2 q2Var, q4 q4Var, i1 i1Var, y2 y2Var) {
        this.f18437a = iArr;
        this.f18438b = objArr;
        this.f18439c = i4;
        this.f18440d = i10;
        this.f18443g = messageLite instanceof GeneratedMessageLite;
        this.f18442f = i1Var != null && (messageLite instanceof GeneratedMessageLite.ExtendableMessage);
        this.f18444h = z2;
        this.f18445i = iArr2;
        this.j = i11;
        this.f18446k = i12;
        this.f18447l = i3Var;
        this.f18448m = q2Var;
        this.f18449n = q4Var;
        this.f18450o = i1Var;
        this.f18441e = messageLite;
        this.f18451p = y2Var;
    }

    public static e3 B(a3 a3Var, i3 i3Var, q2 q2Var, q4 q4Var, i1 i1Var, y2 y2Var) {
        int i4;
        int i10;
        int i11;
        int iN;
        int iNumberOfTrailingZeros;
        boolean z2;
        char c10;
        if (a3Var instanceof s3) {
            return C((s3) a3Var, i3Var, q2Var, q4Var, i1Var, y2Var);
        }
        j4 j4Var = (j4) a3Var;
        s1[] s1VarArr = j4Var.f18510d;
        if (s1VarArr.length == 0) {
            i4 = 0;
            i10 = 0;
        } else {
            i4 = s1VarArr[0].f18569c;
            i10 = s1VarArr[s1VarArr.length - 1].f18569c;
        }
        int length = s1VarArr.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i12 = 0;
        int i13 = 0;
        for (s1 s1Var : s1VarArr) {
            FieldType fieldType = s1Var.f18568b;
            if (fieldType == FieldType.MAP) {
                i12++;
            } else if (fieldType.id() >= 18 && s1Var.f18568b.id() <= 49) {
                i13++;
            }
        }
        int[] iArr2 = i12 > 0 ? new int[i12] : null;
        int[] iArr3 = i13 > 0 ? new int[i13] : null;
        int[] iArr4 = j4Var.f18509c;
        int[] iArr5 = f18435q;
        if (iArr4 == null) {
            iArr4 = iArr5;
        }
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i15 < s1VarArr.length) {
            s1 s1Var2 = s1VarArr[i15];
            int i19 = s1Var2.f18569c;
            java.lang.reflect.Field field = s1Var2.f18567a;
            s1[] s1VarArr2 = s1VarArr;
            FieldType fieldType2 = s1Var2.f18568b;
            int i20 = i4;
            Internal.EnumVerifier enumVerifier = s1Var2.F;
            w4 w4Var = x4.f18650c;
            int i21 = i10;
            Object[] objArr2 = objArr;
            int iN2 = (int) w4Var.n(field);
            int iId = fieldType2.id();
            if (fieldType2.isList() || fieldType2.isMap()) {
                i11 = iN2;
                iId = iId;
                java.lang.reflect.Field field2 = s1Var2.D;
                if (field2 == null) {
                    iNumberOfTrailingZeros = 0;
                    iN = 0;
                } else {
                    iN = (int) w4Var.n(field2);
                    iNumberOfTrailingZeros = 0;
                }
            } else {
                i11 = iN2;
                java.lang.reflect.Field field3 = s1Var2.f18570d;
                int iN3 = field3 == null ? 1048575 : (int) w4Var.n(field3);
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(s1Var2.f18571e);
                iN = iN3;
            }
            iArr[i16] = s1Var2.f18569c;
            iArr[i16 + 1] = (s1Var2.C ? 536870912 : 0) | (s1Var2.f18572f ? 268435456 : 0) | (iId << 20) | i11;
            iArr[i16 + 2] = (iNumberOfTrailingZeros << 20) | iN;
            int i22 = r1.f18561a[fieldType2.ordinal()];
            Class<?> type = ((i22 == 1 || i22 == 2) && field != null) ? field.getType() : null;
            Object obj = s1Var2.E;
            if (obj != null) {
                int i23 = (i16 / 3) * 2;
                objArr2[i23] = obj;
                if (type != null) {
                    objArr2[i23 + 1] = type;
                } else if (enumVerifier != null) {
                    objArr2[i23 + 1] = enumVerifier;
                }
                z2 = true;
            } else if (type != null) {
                z2 = true;
                objArr2[((i16 / 3) * 2) + 1] = type;
            } else {
                z2 = true;
                if (enumVerifier != null) {
                    objArr2[((i16 / 3) * 2) + 1] = enumVerifier;
                }
            }
            if (i14 < iArr4.length && iArr4[i14] == i19) {
                iArr4[i14] = i16;
                i14++;
            }
            if (fieldType2 == FieldType.MAP) {
                iArr2[i17] = i16;
                i17++;
                c10 = 18;
            } else {
                c10 = 18;
                if (fieldType2.id() >= 18 && fieldType2.id() <= 49) {
                    iArr3[i18] = (int) w4Var.n(field);
                    i18++;
                }
            }
            i15++;
            i16 += 3;
            s1VarArr = s1VarArr2;
            i4 = i20;
            i10 = i21;
            objArr = objArr2;
        }
        int i24 = i4;
        int i25 = i10;
        Object[] objArr3 = objArr;
        if (iArr2 == null) {
            iArr2 = iArr5;
        }
        if (iArr3 == null) {
            iArr3 = iArr5;
        }
        int[] iArr6 = new int[iArr4.length + iArr2.length + iArr3.length];
        System.arraycopy(iArr4, 0, iArr6, 0, iArr4.length);
        System.arraycopy(iArr2, 0, iArr6, iArr4.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr6, iArr4.length + iArr2.length, iArr3.length);
        return new e3(iArr, objArr3, i24, i25, j4Var.f18511e, true, iArr6, iArr4.length, iArr4.length + iArr2.length, i3Var, q2Var, q4Var, i1Var, y2Var);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x025f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0263  */
    /* JADX WARN: Code duplicated, block: B:126:0x027d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0280  */
    /* JADX WARN: Code duplicated, block: B:164:0x033b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0389  */
    /* JADX WARN: Code duplicated, block: B:183:0x0394  */
    public static e3 C(s3 s3Var, i3 i3Var, q2 q2Var, q4 q4Var, i1 i1Var, y2 y2Var) {
        int i4;
        int iCharAt;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr;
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
        int i28;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i29;
        int i30;
        java.lang.reflect.Field fieldO;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        Object obj;
        java.lang.reflect.Field fieldO2;
        int i34;
        Object obj2;
        java.lang.reflect.Field fieldO3;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        String str = s3Var.f18577b;
        int length = str.length();
        char c10 = 55296;
        if (str.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i4 = i39 + 1;
                if (str.charAt(i39) < 55296) {
                    break;
                }
                i39 = i4;
            }
        } else {
            i4 = 1;
        }
        int i40 = i4 + 1;
        int iCharAt2 = str.charAt(i4);
        if (iCharAt2 >= 55296) {
            int i41 = iCharAt2 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                cCharAt13 = str.charAt(i40);
                if (cCharAt13 < 55296) {
                    break;
                }
                i41 |= (cCharAt13 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            iCharAt2 = i41 | (cCharAt13 << i42);
            i40 = i38;
        }
        if (iCharAt2 == 0) {
            i11 = 0;
            i13 = 0;
            iCharAt = 0;
            i10 = 0;
            i12 = 0;
            i15 = 0;
            iArr = f18435q;
            i14 = 0;
        } else {
            int i43 = i40 + 1;
            int iCharAt3 = str.charAt(i40);
            if (iCharAt3 >= 55296) {
                int i44 = iCharAt3 & 8191;
                int i45 = 13;
                while (true) {
                    i23 = i43 + 1;
                    cCharAt8 = str.charAt(i43);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i23;
                }
                iCharAt3 = i44 | (cCharAt8 << i45);
                i43 = i23;
            }
            int i46 = i43 + 1;
            int iCharAt4 = str.charAt(i43);
            if (iCharAt4 >= 55296) {
                int i47 = iCharAt4 & 8191;
                int i48 = 13;
                while (true) {
                    i22 = i46 + 1;
                    cCharAt7 = str.charAt(i46);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i22;
                }
                iCharAt4 = i47 | (cCharAt7 << i48);
                i46 = i22;
            }
            int i49 = i46 + 1;
            int iCharAt5 = str.charAt(i46);
            if (iCharAt5 >= 55296) {
                int i50 = iCharAt5 & 8191;
                int i51 = 13;
                while (true) {
                    i21 = i49 + 1;
                    cCharAt6 = str.charAt(i49);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i21;
                }
                iCharAt5 = i50 | (cCharAt6 << i51);
                i49 = i21;
            }
            int i52 = i49 + 1;
            int iCharAt6 = str.charAt(i49);
            if (iCharAt6 >= 55296) {
                int i53 = iCharAt6 & 8191;
                int i54 = 13;
                while (true) {
                    i20 = i52 + 1;
                    cCharAt5 = str.charAt(i52);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i20;
                }
                iCharAt6 = i53 | (cCharAt5 << i54);
                i52 = i20;
            }
            int i55 = i52 + 1;
            iCharAt = str.charAt(i52);
            if (iCharAt >= 55296) {
                int i56 = iCharAt & 8191;
                int i57 = 13;
                while (true) {
                    i19 = i55 + 1;
                    cCharAt4 = str.charAt(i55);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i19;
                }
                iCharAt = i56 | (cCharAt4 << i57);
                i55 = i19;
            }
            int i58 = i55 + 1;
            int iCharAt7 = str.charAt(i55);
            if (iCharAt7 >= 55296) {
                int i59 = iCharAt7 & 8191;
                int i60 = 13;
                while (true) {
                    i18 = i58 + 1;
                    cCharAt3 = str.charAt(i58);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt3 & 8191) << i60;
                    i60 += 13;
                    i58 = i18;
                }
                iCharAt7 = i59 | (cCharAt3 << i60);
                i58 = i18;
            }
            int i61 = i58 + 1;
            int iCharAt8 = str.charAt(i58);
            if (iCharAt8 >= 55296) {
                int i62 = iCharAt8 & 8191;
                int i63 = 13;
                while (true) {
                    i17 = i61 + 1;
                    cCharAt2 = str.charAt(i61);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt2 & 8191) << i63;
                    i63 += 13;
                    i61 = i17;
                }
                iCharAt8 = i62 | (cCharAt2 << i63);
                i61 = i17;
            }
            int i64 = i61 + 1;
            int iCharAt9 = str.charAt(i61);
            if (iCharAt9 >= 55296) {
                int i65 = iCharAt9 & 8191;
                int i66 = 13;
                while (true) {
                    i16 = i64 + 1;
                    cCharAt = str.charAt(i64);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i64 = i16;
                }
                iCharAt9 = i65 | (cCharAt << i66);
                i64 = i16;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i67 = (iCharAt3 * 2) + iCharAt4;
            int i68 = iCharAt7;
            i10 = iCharAt5;
            i11 = i68;
            i12 = iCharAt6;
            i13 = i67;
            iArr = iArr2;
            i14 = iCharAt3;
            i15 = iCharAt9;
            i40 = i64;
        }
        Unsafe unsafe = f18436r;
        Object[] objArr = s3Var.f18578c;
        Class<?> cls = s3Var.f18576a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i69 = i15 + i11;
        int i70 = i69;
        int i71 = i15;
        int i72 = 0;
        int i73 = 0;
        while (i40 < length) {
            int i74 = i40 + 1;
            int iCharAt10 = str.charAt(i40);
            if (iCharAt10 >= c10) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i37 = i76 + 1;
                    cCharAt12 = str.charAt(i76);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i37;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i24 = i37;
            } else {
                i24 = i74;
            }
            int i78 = i24 + 1;
            int iCharAt11 = str.charAt(i24);
            if (iCharAt11 >= c10) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i36 = i80 + 1;
                    cCharAt11 = str.charAt(i80);
                    i25 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i36;
                    length = i25;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i26 = i36;
            } else {
                i25 = length;
                i26 = i78;
            }
            int i82 = iCharAt11 & 255;
            int i83 = iCharAt10;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int[] iArr4 = iArr3;
            if (i82 >= 51) {
                int i84 = i26 + 1;
                int iCharAt12 = str.charAt(i26);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = iCharAt12 & 8191;
                    int i86 = 13;
                    while (true) {
                        i35 = i84 + 1;
                        cCharAt10 = str.charAt(i84);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i85 |= (cCharAt10 & 8191) << i86;
                        i86 += 13;
                        i84 = i35;
                        c11 = 55296;
                    }
                    iCharAt12 = i85 | (cCharAt10 << i86);
                    i84 = i35;
                }
                int i87 = i82 - 51;
                int i88 = iCharAt12;
                if (i87 == 9 || i87 == 17) {
                    i32 = i13 + 1;
                    objArr2[((i73 / 3) * 2) + 1] = objArr[i13];
                } else {
                    if (i87 == 12 && (s3Var.getSyntax().equals(ProtoSyntax.PROTO2) || (iCharAt11 & 2048) != 0)) {
                        i32 = i13 + 1;
                        objArr2[((i73 / 3) * 2) + 1] = objArr[i13];
                    }
                    i33 = i88 * 2;
                    obj = objArr[i33];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldO2 = (java.lang.reflect.Field) obj;
                    } else {
                        fieldO2 = O(cls, (String) obj);
                        objArr[i33] = fieldO2;
                    }
                    int i89 = i84;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO2);
                    i34 = i33 + 1;
                    obj2 = objArr[i34];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldO3 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldO3 = O(cls, (String) obj2);
                        objArr[i34] = fieldO3;
                    }
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i29 = i89;
                    i27 = i14;
                    i28 = i13;
                    str = str;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    i30 = 0;
                }
                i13 = i32;
                i33 = i88 * 2;
                obj = objArr[i33];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldO2 = (java.lang.reflect.Field) obj;
                } else {
                    fieldO2 = O(cls, (String) obj);
                    objArr[i33] = fieldO2;
                }
                int i810 = i84;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldO2);
                i34 = i33 + 1;
                obj2 = objArr[i34];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldO3 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldO3 = O(cls, (String) obj2);
                    objArr[i34] = fieldO3;
                }
                iObjectFieldOffset = iObjectFieldOffset4;
                i29 = i810;
                i27 = i14;
                i28 = i13;
                str = str;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                i30 = 0;
            } else {
                int i90 = i13 + 1;
                java.lang.reflect.Field fieldO4 = O(cls, (String) objArr[i13]);
                if (i82 == 9 || i82 == 17) {
                    i27 = i14;
                    objArr2[((i73 / 3) * 2) + 1] = fieldO4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i27 = i14;
                        i31 = i13 + 2;
                        objArr2[((i73 / 3) * 2) + 1] = objArr[i90];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i27 = i14;
                        if (s3Var.getSyntax() == ProtoSyntax.PROTO2 || (iCharAt11 & 2048) != 0) {
                            i31 = i13 + 2;
                            objArr2[((i73 / 3) * 2) + 1] = objArr[i90];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 || i82 > 17) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            int i91 = i26 + 1;
                            int iCharAt13 = str.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i92 = iCharAt13 & 8191;
                                int i93 = 13;
                                while (true) {
                                    i29 = i91 + 1;
                                    cCharAt9 = str.charAt(i91);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i92 |= (cCharAt9 & 8191) << i93;
                                    i93 += 13;
                                    i91 = i29;
                                }
                                iCharAt13 = i92 | (cCharAt9 << i93);
                            } else {
                                i29 = i91;
                            }
                            int i94 = (iCharAt13 / 32) + (i27 * 2);
                            Object obj3 = objArr[i94];
                            if (obj3 instanceof java.lang.reflect.Field) {
                                fieldO = (java.lang.reflect.Field) obj3;
                            } else {
                                fieldO = O(cls, (String) obj3);
                                objArr[i94] = fieldO;
                            }
                            int i95 = iCharAt13;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO);
                            i30 = i95 % 32;
                        }
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                    } else {
                        if (i82 == 50) {
                            int i96 = i71 + 1;
                            iArr[i71] = i73;
                            int i97 = (i73 / 3) * 2;
                            int i98 = i13 + 2;
                            objArr2[i97] = objArr[i90];
                            if ((iCharAt11 & 2048) != 0) {
                                objArr2[i97 + 1] = objArr[i98];
                                i27 = i14;
                                i71 = i96;
                                i28 = i13 + 3;
                            } else {
                                i27 = i14;
                                i28 = i98;
                                i71 = i96;
                            }
                        } else {
                            i27 = i14;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        } else {
                            iObjectFieldOffset2 = 1048575;
                            i29 = i26;
                            i30 = 0;
                        }
                        if (i82 >= 18) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                    }
                    i28 = i31;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                    if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i29 = i26;
                        i30 = 0;
                    }
                    if (i82 >= 18) {
                        iArr[i70] = iObjectFieldOffset;
                        i70++;
                    }
                }
                i28 = i90;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i29 = i26;
                    i30 = 0;
                }
                if (i82 >= 18) {
                    iArr[i70] = iObjectFieldOffset;
                    i70++;
                }
            }
            int i99 = i73 + 1;
            iArr4[i73] = i83;
            int i100 = i73 + 2;
            int i101 = iObjectFieldOffset2;
            iArr4[i99] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Integer.MIN_VALUE : 0) | (i82 << 20) | iObjectFieldOffset;
            i73 += 3;
            iArr4[i100] = (i30 << 20) | i101;
            str = str;
            length = i25;
            i40 = i29;
            iArr3 = iArr4;
            c10 = 55296;
            i13 = i28;
            i14 = i27;
        }
        MessageLite messageLite = s3Var.f18576a;
        s3Var.getSyntax();
        return new e3(iArr3, objArr2, i10, i12, messageLite, false, iArr, i15, i69, i3Var, q2Var, q4Var, i1Var, y2Var);
    }

    public static long D(int i4) {
        return i4 & 1048575;
    }

    public static int E(long j, Object obj) {
        return ((Integer) x4.f18650c.m(j, obj)).intValue();
    }

    public static long F(long j, Object obj) {
        return ((Long) x4.f18650c.m(j, obj)).longValue();
    }

    public static java.lang.reflect.Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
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

    public static int U(int i4) {
        return (i4 & 267386880) >>> 20;
    }

    public static void Y(int i4, Object obj, l5 l5Var) {
        if (obj instanceof String) {
            ((l0) l5Var).f18529a.writeString(i4, (String) obj);
        } else {
            ((l0) l5Var).a(i4, (ByteString) obj);
        }
    }

    public static void l(Object obj) {
        if (u(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    public static int m(byte[] bArr, int i4, int i10, WireFormat.FieldType fieldType, Class cls, g gVar) throws InvalidProtocolBufferException {
        switch (d3.f18427a[fieldType.ordinal()]) {
            case 1:
                int iT = h.t(bArr, i4, gVar);
                gVar.f18468c = Boolean.valueOf(gVar.f18467b != 0);
                return iT;
            case 2:
                return h.a(bArr, i4, gVar);
            case 3:
                gVar.f18468c = Double.valueOf(Double.longBitsToDouble(h.c(i4, bArr)));
                return i4 + 8;
            case 4:
            case 5:
                gVar.f18468c = Integer.valueOf(h.b(i4, bArr));
                return i4 + 4;
            case 6:
            case 7:
                gVar.f18468c = Long.valueOf(h.c(i4, bArr));
                return i4 + 8;
            case 8:
                gVar.f18468c = Float.valueOf(Float.intBitsToFloat(h.b(i4, bArr)));
                return i4 + 4;
            case 9:
            case 10:
            case 11:
                int iR = h.r(bArr, i4, gVar);
                gVar.f18468c = Integer.valueOf(gVar.f18466a);
                return iR;
            case 12:
            case 13:
                int iT2 = h.t(bArr, i4, gVar);
                gVar.f18468c = Long.valueOf(gVar.f18467b);
                return iT2;
            case 14:
                return h.e(q3.f18556c.a(cls), bArr, i4, i10, gVar);
            case 15:
                int iR2 = h.r(bArr, i4, gVar);
                gVar.f18468c = Integer.valueOf(CodedInputStream.decodeZigZag32(gVar.f18466a));
                return iR2;
            case 16:
                int iT3 = h.t(bArr, i4, gVar);
                gVar.f18468c = Long.valueOf(CodedInputStream.decodeZigZag64(gVar.f18467b));
                return iT3;
            case 17:
                int iR3 = h.r(bArr, i4, gVar);
                int i11 = gVar.f18466a;
                if (i11 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                if (i11 == 0) {
                    gVar.f18468c = "";
                    return iR3;
                }
                gVar.f18468c = a5.f18401a.d(bArr, iR3, i11);
                return iR3 + i11;
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    public static UnknownFieldSetLite r(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    public static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof GeneratedMessageLite) {
            return ((GeneratedMessageLite) obj).isMutable();
        }
        return true;
    }

    public final Object A(int i4, Object obj, int i10) {
        x3 x3VarQ = q(i10);
        if (!v(i4, obj, i10)) {
            return x3VarQ.d();
        }
        Object object = f18436r.getObject(obj, V(i10) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objD = x3VarQ.d();
        if (object != null) {
            x3VarQ.a(objD, object);
        }
        return objD;
    }

    public final int G(Object obj, byte[] bArr, int i4, int i10, int i11, long j, g gVar) throws InvalidProtocolBufferException {
        int iM;
        Unsafe unsafe = f18436r;
        Object objP = p(i11);
        Object object = unsafe.getObject(obj, j);
        this.f18451p.getClass();
        if (!((MapFieldLite) object).isMutable()) {
            MapFieldLite mapFieldLiteMutableCopy = MapFieldLite.emptyMapField().mutableCopy();
            y2.a(mapFieldLiteMutableCopy, object);
            unsafe.putObject(obj, j, mapFieldLiteMutableCopy);
            object = mapFieldLiteMutableCopy;
        }
        x2 metadata = ((MapEntryLite) objP).getMetadata();
        MapFieldLite mapFieldLite = (MapFieldLite) object;
        int iR = h.r(bArr, i4, gVar);
        int i12 = gVar.f18466a;
        if (i12 < 0 || i12 > i10 - iR) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i13 = iR + i12;
        Object obj2 = metadata.f18645b;
        Object obj3 = metadata.f18647d;
        Object obj4 = obj2;
        Object obj5 = obj3;
        while (iR < i13) {
            int iQ = iR + 1;
            int i14 = bArr[iR];
            if (i14 < 0) {
                iQ = h.q(i14, bArr, iQ, gVar);
                i14 = gVar.f18466a;
            }
            int i15 = i14 >>> 3;
            int i16 = i14 & 7;
            if (i15 != 1) {
                if (i15 == 2 && i16 == metadata.f18646c.getWireType()) {
                    iM = m(bArr, iQ, i10, metadata.f18646c, obj3.getClass(), gVar);
                    obj5 = gVar.f18468c;
                    iR = iM;
                } else {
                    iR = h.w(i14, bArr, iQ, i10, gVar);
                }
            } else if (i16 == metadata.f18644a.getWireType()) {
                iM = m(bArr, iQ, i10, metadata.f18644a, null, gVar);
                obj4 = gVar.f18468c;
                iR = iM;
            } else {
                iR = h.w(i14, bArr, iQ, i10, gVar);
            }
        }
        if (iR != i13) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        mapFieldLite.put(obj4, obj5);
        return i13;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 23761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int H(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, com.google.protobuf.g r36) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            Method dump skipped, instruction units count: 2376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.e3.H(java.lang.Object, byte[], int, int, int, com.google.protobuf.g):int");
    }

    public final int I(Object obj, byte[] bArr, int i4, int i10, int i11, int i12, int i13, int i14, int i15, long j, int i16, g gVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = f18436r;
        long j10 = this.f18437a[i16 + 2] & 1048575;
        switch (i15) {
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                if (i13 != 1) {
                    return i4;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(h.c(i4, bArr))));
                int i17 = i4 + 8;
                unsafe.putInt(obj, j10, i12);
                return i17;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                if (i13 != 5) {
                    return i4;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(h.b(i4, bArr))));
                int i18 = i4 + 4;
                unsafe.putInt(obj, j10, i12);
                return i18;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                if (i13 != 0) {
                    return i4;
                }
                int iT = h.t(bArr, i4, gVar);
                unsafe.putObject(obj, j, Long.valueOf(gVar.f18467b));
                unsafe.putInt(obj, j10, i12);
                return iT;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                if (i13 != 0) {
                    return i4;
                }
                int iR = h.r(bArr, i4, gVar);
                unsafe.putObject(obj, j, Integer.valueOf(gVar.f18466a));
                unsafe.putInt(obj, j10, i12);
                return iR;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                if (i13 != 1) {
                    return i4;
                }
                unsafe.putObject(obj, j, Long.valueOf(h.c(i4, bArr)));
                int i19 = i4 + 8;
                unsafe.putInt(obj, j10, i12);
                return i19;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                if (i13 != 5) {
                    return i4;
                }
                unsafe.putObject(obj, j, Integer.valueOf(h.b(i4, bArr)));
                int i20 = i4 + 4;
                unsafe.putInt(obj, j10, i12);
                return i20;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                if (i13 != 0) {
                    return i4;
                }
                int iT2 = h.t(bArr, i4, gVar);
                unsafe.putObject(obj, j, Boolean.valueOf(gVar.f18467b != 0));
                unsafe.putInt(obj, j10, i12);
                return iT2;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                if (i13 != 2) {
                    return i4;
                }
                int iR2 = h.r(bArr, i4, gVar);
                int i21 = gVar.f18466a;
                if (i21 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i14 & 536870912) != 0) {
                        if (!a5.f18401a.j(bArr, iR2, iR2 + i21)) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iR2, i21, Internal.UTF_8));
                    iR2 += i21;
                }
                unsafe.putInt(obj, j10, i12);
                return iR2;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                if (i13 != 2) {
                    return i4;
                }
                Object objA = A(i12, obj, i16);
                int iV = h.v(objA, q(i16), bArr, i4, i10, gVar);
                T(obj, i12, i16, objA);
                return iV;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                if (i13 != 2) {
                    return i4;
                }
                int iA = h.a(bArr, i4, gVar);
                unsafe.putObject(obj, j, gVar.f18468c);
                unsafe.putInt(obj, j10, i12);
                return iA;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                if (i13 != 0) {
                    return i4;
                }
                int iR3 = h.r(bArr, i4, gVar);
                int i22 = gVar.f18466a;
                Internal.EnumVerifier enumVerifierO = o(i16);
                if (enumVerifierO != null && !enumVerifierO.isInRange(i22)) {
                    r(obj).storeField(i11, Long.valueOf(i22));
                    return iR3;
                }
                unsafe.putObject(obj, j, Integer.valueOf(i22));
                unsafe.putInt(obj, j10, i12);
                return iR3;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                if (i13 != 0) {
                    return i4;
                }
                int iR4 = h.r(bArr, i4, gVar);
                unsafe.putObject(obj, j, Integer.valueOf(CodedInputStream.decodeZigZag32(gVar.f18466a)));
                unsafe.putInt(obj, j10, i12);
                return iR4;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                if (i13 != 0) {
                    return i4;
                }
                int iT3 = h.t(bArr, i4, gVar);
                unsafe.putObject(obj, j, Long.valueOf(CodedInputStream.decodeZigZag64(gVar.f18467b)));
                unsafe.putInt(obj, j10, i12);
                return iT3;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                if (i13 == 3) {
                    Object objA2 = A(i12, obj, i16);
                    int iU = h.u(objA2, q(i16), bArr, i4, i10, (i11 & (-8)) | 4, gVar);
                    T(obj, i12, i16, objA2);
                    return iU;
                }
                break;
        }
        return i4;
    }

    public final int J(Object obj, byte[] bArr, int i4, int i10, int i11, int i12, int i13, int i14, long j, int i15, long j10, g gVar) throws InvalidProtocolBufferException {
        int i16;
        int iS;
        Unsafe unsafe = f18436r;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(obj, j10);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j10, protobufListMutableCopyWithCapacity2);
        }
        Internal.ProtobufList protobufList = protobufListMutableCopyWithCapacity2;
        switch (i15) {
            case 18:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                if (i13 == 2) {
                    return h.h(bArr, i4, protobufList, gVar);
                }
                if (i13 != 1) {
                    return i4;
                }
                z0 z0Var = (z0) protobufList;
                z0Var.addDouble(Double.longBitsToDouble(h.c(i4, bArr)));
                int i17 = i4 + 8;
                while (i17 < i10) {
                    int iR = h.r(bArr, i17, gVar);
                    if (i11 != gVar.f18466a) {
                        return i17;
                    }
                    z0Var.addDouble(Double.longBitsToDouble(h.c(iR, bArr)));
                    i17 = iR + 8;
                }
                return i17;
            case 19:
            case 36:
                if (i13 == 2) {
                    return h.k(bArr, i4, protobufList, gVar);
                }
                if (i13 != 5) {
                    return i4;
                }
                y1 y1Var = (y1) protobufList;
                y1Var.addFloat(Float.intBitsToFloat(h.b(i4, bArr)));
                int i18 = i4 + 4;
                while (i18 < i10) {
                    int iR2 = h.r(bArr, i18, gVar);
                    if (i11 != gVar.f18466a) {
                        return i18;
                    }
                    y1Var.addFloat(Float.intBitsToFloat(h.b(iR2, bArr)));
                    i18 = iR2 + 4;
                }
                return i18;
            case 20:
            case 21:
            case 37:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                if (i13 == 2) {
                    s2 s2Var = (s2) protobufList;
                    int iR3 = h.r(bArr, i4, gVar);
                    int i19 = gVar.f18466a + iR3;
                    while (iR3 < i19) {
                        iR3 = h.t(bArr, iR3, gVar);
                        s2Var.addLong(gVar.f18467b);
                    }
                    if (iR3 == i19) {
                        return iR3;
                    }
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i13 != 0) {
                    return i4;
                }
                s2 s2Var2 = (s2) protobufList;
                int iT = h.t(bArr, i4, gVar);
                s2Var2.addLong(gVar.f18467b);
                while (iT < i10) {
                    int iR4 = h.r(bArr, iT, gVar);
                    if (i11 != gVar.f18466a) {
                        return iT;
                    }
                    iT = h.t(bArr, iR4, gVar);
                    s2Var2.addLong(gVar.f18467b);
                }
                return iT;
            case 22:
            case 29:
            case 39:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                if (i13 == 2) {
                    return h.n(bArr, i4, protobufList, gVar);
                }
                return i13 == 0 ? h.s(i11, bArr, i4, i10, protobufList, gVar) : i4;
            case 23:
            case 32:
            case 40:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                if (i13 == 2) {
                    return h.j(bArr, i4, protobufList, gVar);
                }
                if (i13 != 1) {
                    return i4;
                }
                s2 s2Var3 = (s2) protobufList;
                s2Var3.addLong(h.c(i4, bArr));
                int i20 = i4 + 8;
                while (i20 < i10) {
                    int iR5 = h.r(bArr, i20, gVar);
                    if (i11 != gVar.f18466a) {
                        return i20;
                    }
                    s2Var3.addLong(h.c(iR5, bArr));
                    i20 = iR5 + 8;
                }
                return i20;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i13 == 2) {
                    return h.i(bArr, i4, protobufList, gVar);
                }
                if (i13 != 5) {
                    return i4;
                }
                f2 f2Var = (f2) protobufList;
                f2Var.addInt(h.b(i4, bArr));
                int i21 = i4 + 4;
                while (i21 < i10) {
                    int iR6 = h.r(bArr, i21, gVar);
                    if (i11 != gVar.f18466a) {
                        return i21;
                    }
                    f2Var.addInt(h.b(iR6, bArr));
                    i21 = iR6 + 4;
                }
                return i21;
            case 25:
            case 42:
                if (i13 == 2) {
                    return h.g(bArr, i4, protobufList, gVar);
                }
                if (i13 != 0) {
                    return i4;
                }
                j jVar = (j) protobufList;
                int iT2 = h.t(bArr, i4, gVar);
                jVar.addBoolean(gVar.f18467b != 0);
                while (iT2 < i10) {
                    int iR7 = h.r(bArr, iT2, gVar);
                    if (i11 != gVar.f18466a) {
                        return iT2;
                    }
                    iT2 = h.t(bArr, iR7, gVar);
                    jVar.addBoolean(gVar.f18467b != 0);
                }
                return iT2;
            case 26:
                if (i13 != 2) {
                    return i4;
                }
                if ((j & 536870912) == 0) {
                    int iR8 = h.r(bArr, i4, gVar);
                    int i22 = gVar.f18466a;
                    if (i22 < 0) {
                        throw InvalidProtocolBufferException.negativeSize();
                    }
                    if (i22 == 0) {
                        protobufList.add("");
                    } else {
                        protobufList.add(new String(bArr, iR8, i22, Internal.UTF_8));
                        iR8 += i22;
                    }
                    while (iR8 < i10) {
                        int iR9 = h.r(bArr, iR8, gVar);
                        if (i11 != gVar.f18466a) {
                            return iR8;
                        }
                        iR8 = h.r(bArr, iR9, gVar);
                        int i23 = gVar.f18466a;
                        if (i23 < 0) {
                            throw InvalidProtocolBufferException.negativeSize();
                        }
                        if (i23 == 0) {
                            protobufList.add("");
                        } else {
                            protobufList.add(new String(bArr, iR8, i23, Internal.UTF_8));
                            iR8 += i23;
                        }
                    }
                    return iR8;
                }
                int iR10 = h.r(bArr, i4, gVar);
                int i24 = gVar.f18466a;
                if (i24 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                if (i24 == 0) {
                    protobufList.add("");
                } else {
                    int i25 = iR10 + i24;
                    if (!a5.f18401a.j(bArr, iR10, i25)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    protobufList.add(new String(bArr, iR10, i24, Internal.UTF_8));
                    iR10 = i25;
                }
                while (iR10 < i10) {
                    int iR11 = h.r(bArr, iR10, gVar);
                    if (i11 != gVar.f18466a) {
                        return iR10;
                    }
                    iR10 = h.r(bArr, iR11, gVar);
                    int i26 = gVar.f18466a;
                    if (i26 < 0) {
                        throw InvalidProtocolBufferException.negativeSize();
                    }
                    if (i26 == 0) {
                        protobufList.add("");
                    } else {
                        int i27 = iR10 + i26;
                        if (!a5.f18401a.j(bArr, iR10, i27)) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        protobufList.add(new String(bArr, iR10, i26, Internal.UTF_8));
                        iR10 = i27;
                    }
                }
                return iR10;
            case 27:
                i16 = i4;
                if (i13 == 2) {
                    return h.f(q(i14), i11, bArr, i16, i10, protobufList, gVar);
                }
                break;
            case 28:
                i16 = i4;
                if (i13 == 2) {
                    int iR12 = h.r(bArr, i16, gVar);
                    int i28 = gVar.f18466a;
                    if (i28 < 0) {
                        throw InvalidProtocolBufferException.negativeSize();
                    }
                    if (i28 > bArr.length - iR12) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    if (i28 == 0) {
                        protobufList.add(ByteString.EMPTY);
                    } else {
                        protobufList.add(ByteString.copyFrom(bArr, iR12, i28));
                        iR12 += i28;
                    }
                    while (iR12 < i10) {
                        int iR13 = h.r(bArr, iR12, gVar);
                        if (i11 != gVar.f18466a) {
                            return iR12;
                        }
                        iR12 = h.r(bArr, iR13, gVar);
                        int i29 = gVar.f18466a;
                        if (i29 < 0) {
                            throw InvalidProtocolBufferException.negativeSize();
                        }
                        if (i29 > bArr.length - iR12) {
                            throw InvalidProtocolBufferException.truncatedMessage();
                        }
                        if (i29 == 0) {
                            protobufList.add(ByteString.EMPTY);
                        } else {
                            protobufList.add(ByteString.copyFrom(bArr, iR12, i29));
                            iR12 += i29;
                        }
                    }
                    return iR12;
                }
                break;
            case 30:
            case 44:
                if (i13 == 2) {
                    iS = h.n(bArr, i4, protobufList, gVar);
                } else {
                    if (i13 != 0) {
                        return i4;
                    }
                    iS = h.s(i11, bArr, i4, i10, protobufList, gVar);
                }
                y3.k(obj, i12, protobufList, o(i14), null, this.f18449n);
                return iS;
            case 33:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                if (i13 == 2) {
                    return h.l(bArr, i4, protobufList, gVar);
                }
                if (i13 != 0) {
                    return i4;
                }
                f2 f2Var2 = (f2) protobufList;
                int iR14 = h.r(bArr, i4, gVar);
                f2Var2.addInt(CodedInputStream.decodeZigZag32(gVar.f18466a));
                while (iR14 < i10) {
                    int iR15 = h.r(bArr, iR14, gVar);
                    if (i11 != gVar.f18466a) {
                        return iR14;
                    }
                    iR14 = h.r(bArr, iR15, gVar);
                    f2Var2.addInt(CodedInputStream.decodeZigZag32(gVar.f18466a));
                }
                return iR14;
            case 34:
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                if (i13 == 2) {
                    return h.m(bArr, i4, protobufList, gVar);
                }
                if (i13 != 0) {
                    return i4;
                }
                s2 s2Var4 = (s2) protobufList;
                int iT3 = h.t(bArr, i4, gVar);
                s2Var4.addLong(CodedInputStream.decodeZigZag64(gVar.f18467b));
                while (iT3 < i10) {
                    int iR16 = h.r(bArr, iT3, gVar);
                    if (i11 != gVar.f18466a) {
                        return iT3;
                    }
                    iT3 = h.t(bArr, iR16, gVar);
                    s2Var4.addLong(CodedInputStream.decodeZigZag64(gVar.f18467b));
                }
                return iT3;
            case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                if (i13 == 3) {
                    x3 x3VarQ = q(i14);
                    int i30 = (i11 & (-8)) | 4;
                    int iD = h.d(x3VarQ, bArr, i4, i10, i30, gVar);
                    x3 x3Var = x3VarQ;
                    byte[] bArr2 = bArr;
                    protobufList.add(gVar.f18468c);
                    while (iD < i10) {
                        int iR17 = h.r(bArr2, iD, gVar);
                        if (i11 != gVar.f18466a) {
                            return iD;
                        }
                        byte[] bArr3 = bArr2;
                        x3 x3Var2 = x3Var;
                        iD = h.d(x3Var2, bArr3, iR17, i10, i30, gVar);
                        protobufList.add(gVar.f18468c);
                        x3Var = x3Var2;
                        bArr2 = bArr3;
                    }
                    return iD;
                }
            default:
                return i4;
        }
        return i16;
    }

    public final void K(Object obj, long j, b0 b0Var, x3 x3Var, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int tag;
        List listC = this.f18448m.c(j, obj);
        CodedInputStream codedInputStream = b0Var.f18402a;
        if (WireFormat.getTagWireType(b0Var.f18403b) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i4 = b0Var.f18403b;
        do {
            Object objD = x3Var.d();
            b0Var.b(objD, x3Var, extensionRegistryLite);
            x3Var.b(objD);
            listC.add(objD);
            if (codedInputStream.isAtEnd() || b0Var.f18405d != 0) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == i4);
        b0Var.f18405d = tag;
    }

    public final void L(Object obj, int i4, b0 b0Var, x3 x3Var, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int tag;
        List listC = this.f18448m.c(i4 & 1048575, obj);
        CodedInputStream codedInputStream = b0Var.f18402a;
        if (WireFormat.getTagWireType(b0Var.f18403b) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int i10 = b0Var.f18403b;
        do {
            Object objD = x3Var.d();
            b0Var.c(objD, x3Var, extensionRegistryLite);
            x3Var.b(objD);
            listC.add(objD);
            if (codedInputStream.isAtEnd() || b0Var.f18405d != 0) {
                return;
            } else {
                tag = codedInputStream.readTag();
            }
        } while (tag == i10);
        b0Var.f18405d = tag;
    }

    public final void M(Object obj, int i4, b0 b0Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if ((536870912 & i4) != 0) {
            b0Var.x(2);
            x4.s(obj, i4 & 1048575, b0Var.f18402a.readStringRequireUtf8());
        } else if (!this.f18443g) {
            x4.s(obj, i4 & 1048575, b0Var.e());
        } else {
            b0Var.x(2);
            x4.s(obj, i4 & 1048575, b0Var.f18402a.readString());
        }
    }

    public final void N(Object obj, int i4, b0 b0Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int i10 = 536870912 & i4;
        q2 q2Var = this.f18448m;
        if (i10 != 0) {
            b0Var.t(q2Var.c(i4 & 1048575, obj), true);
        } else {
            b0Var.t(q2Var.c(i4 & 1048575, obj), false);
        }
    }

    public final void P(int i4, Object obj) {
        int i10 = this.f18437a[i4 + 2];
        long j = 1048575 & i10;
        if (j == 1048575) {
            return;
        }
        x4.q(obj, (1 << (i10 >>> 20)) | x4.f18650c.j(j, obj), j);
    }

    public final void Q(int i4, Object obj, int i10) {
        x4.q(obj, i4, this.f18437a[i10 + 2] & 1048575);
    }

    public final int R(int i4, int i10) {
        int[] iArr = this.f18437a;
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

    public final void S(int i4, Object obj, Object obj2) {
        f18436r.putObject(obj, V(i4) & 1048575, obj2);
        P(i4, obj);
    }

    public final void T(Object obj, int i4, int i10, Object obj2) {
        f18436r.putObject(obj, V(i10) & 1048575, obj2);
        Q(i4, obj, i10);
    }

    public final int V(int i4) {
        return this.f18437a[i4 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x002b  */
    public final void W(Object obj, l5 l5Var) {
        Map.Entry entry;
        Iterator it;
        boolean z2;
        int i4;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z8;
        e3 e3Var = this;
        boolean z10 = e3Var.f18442f;
        i1 i1Var = e3Var.f18450o;
        if (z10) {
            ((k1) i1Var).getClass();
            v1 v1Var = ((GeneratedMessageLite.ExtendableMessage) obj).extensions;
            if (v1Var.f18593a.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itL = v1Var.l();
                entry = (Map.Entry) itL.next();
                it = itL;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = e3Var.f18437a;
        int length = iArr.length;
        Unsafe unsafe = f18436r;
        int i14 = 0;
        int i15 = 1048575;
        int i16 = 0;
        while (i14 < length) {
            int iV = e3Var.V(i14);
            int i17 = iArr[i14];
            int iU = U(iV);
            Map.Entry entry2 = entry;
            if (iU <= 17) {
                int i18 = iArr[i14 + 2];
                z2 = true;
                int i19 = i18 & 1048575;
                if (i19 != i15) {
                    i16 = i19 == 1048575 ? 0 : unsafe.getInt(obj, i19);
                    i15 = i19;
                }
                int i20 = 1 << (i18 >>> 20);
                int i21 = i16;
                i11 = i20;
                i10 = i15;
                i4 = i21;
            } else {
                int i22 = i15;
                z2 = true;
                i4 = i16;
                i10 = i22;
                i11 = 0;
            }
            while (true) {
                if (entry2 != null) {
                    ((k1) i1Var).getClass();
                    i12 = i10;
                    if (((c2) entry2.getKey()).f18414b <= i17) {
                        i1Var.b(l5Var, entry2);
                        entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                        i10 = i12;
                    }
                } else {
                    i12 = i10;
                }
            }
            int i23 = iV & 1048575;
            Iterator it2 = it;
            int[] iArr2 = iArr;
            long j = i23;
            switch (iU) {
                case 0:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeDouble(i17, x4.f18650c.h(j, obj));
                    }
                    break;
                case 1:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeFloat(i17, x4.f18650c.i(j, obj));
                    }
                    e3Var = this;
                    break;
                case 2:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f(i17, unsafe.getLong(obj, j));
                    }
                    e3Var = this;
                    break;
                case 3:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeUInt64(i17, unsafe.getLong(obj, j));
                    }
                    e3Var = this;
                    break;
                case 4:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).e(i17, unsafe.getInt(obj, j));
                    }
                    e3Var = this;
                    break;
                case 5:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).c(i17, unsafe.getLong(obj, j));
                    }
                    e3Var = this;
                    break;
                case 6:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).b(i17, unsafe.getInt(obj, j));
                    }
                    e3Var = this;
                    break;
                case 7:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeBool(i17, x4.f18650c.e(j, obj));
                    }
                    e3Var = this;
                    break;
                case 8:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        Y(i17, unsafe.getObject(obj, j), l5Var);
                    }
                    e3Var = this;
                    break;
                case 9:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).g(i17, unsafe.getObject(obj, j), e3Var.q(i14));
                    }
                    break;
                case 10:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).a(i17, (ByteString) unsafe.getObject(obj, j));
                    }
                    e3Var = this;
                    break;
                case 11:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeUInt32(i17, unsafe.getInt(obj, j));
                    }
                    e3Var = this;
                    break;
                case 12:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeEnum(i17, unsafe.getInt(obj, j));
                    }
                    e3Var = this;
                    break;
                case 13:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeSFixed32(i17, unsafe.getInt(obj, j));
                    }
                    e3Var = this;
                    break;
                case 14:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeSFixed64(i17, unsafe.getLong(obj, j));
                    }
                    e3Var = this;
                    break;
                case 15:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeSInt32(i17, unsafe.getInt(obj, j));
                    }
                    e3Var = this;
                    break;
                case 16:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).f18529a.writeSInt64(i17, unsafe.getLong(obj, j));
                    }
                    e3Var = this;
                    break;
                case 17:
                    i13 = i12;
                    if (e3Var.t(obj, i14, i13, i4, i11)) {
                        ((l0) l5Var).d(i17, unsafe.getObject(obj, j), e3Var.q(i14));
                    }
                    break;
                case 18:
                    y3.q(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 19:
                    y3.u(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 20:
                    y3.x(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 21:
                    y3.F(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 22:
                    y3.w(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 23:
                    y3.t(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 24:
                    y3.s(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 25:
                    y3.o(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 26:
                    y3.D(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var);
                    i13 = i12;
                    break;
                case 27:
                    y3.y(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, e3Var.q(i14));
                    i13 = i12;
                    break;
                case 28:
                    y3.p(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var);
                    i13 = i12;
                    break;
                case 29:
                    z8 = false;
                    y3.E(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 30:
                    z8 = false;
                    y3.r(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 31:
                    z8 = false;
                    y3.z(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 32:
                    z8 = false;
                    y3.A(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 33:
                    z8 = false;
                    y3.B(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case 34:
                    z8 = false;
                    y3.C(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, false);
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    y3.q(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case 36:
                    y3.u(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case 37:
                    y3.x(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    y3.F(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case 39:
                    y3.w(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case 40:
                    y3.t(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case 41:
                    y3.s(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case 42:
                    y3.o(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    y3.E(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case 44:
                    y3.r(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case 45:
                    y3.z(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    y3.A(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    y3.B(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    y3.C(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, z2);
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    y3.v(iArr2[i14], (List) unsafe.getObject(obj, j), l5Var, e3Var.q(i14));
                    i13 = i12;
                    break;
                case 50:
                    e3Var.X(l5Var, i17, unsafe.getObject(obj, j), i14);
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeDouble(i17, ((Double) x4.f18650c.m(j, obj)).doubleValue());
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeFloat(i17, ((Float) x4.f18650c.m(j, obj)).floatValue());
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f(i17, F(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeUInt64(i17, F(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).e(i17, E(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).c(i17, F(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).b(i17, E(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeBool(i17, ((Boolean) x4.f18650c.m(j, obj)).booleanValue());
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        Y(i17, unsafe.getObject(obj, j), l5Var);
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).g(i17, unsafe.getObject(obj, j), e3Var.q(i14));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).a(i17, (ByteString) unsafe.getObject(obj, j));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeUInt32(i17, E(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeEnum(i17, E(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeSFixed32(i17, E(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeSFixed64(i17, F(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeSInt32(i17, E(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).f18529a.writeSInt64(i17, F(j, obj));
                    }
                    i13 = i12;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (e3Var.v(i17, obj, i14)) {
                        ((l0) l5Var).d(i17, unsafe.getObject(obj, j), e3Var.q(i14));
                    }
                    i13 = i12;
                    break;
                default:
                    i13 = i12;
                    break;
            }
            i14 += 3;
            i16 = i4;
            it = it2;
            iArr = iArr2;
            i15 = i13;
            entry = entry2;
        }
        Iterator it3 = it;
        while (entry != null) {
            i1Var.b(l5Var, entry);
            entry = it3.hasNext() ? (Map.Entry) it3.next() : null;
        }
        ((r4) e3Var.f18449n).getClass();
        ((GeneratedMessageLite) obj).unknownFields.writeTo(l5Var);
    }

    public final void X(l5 l5Var, int i4, Object obj, int i10) {
        if (obj != null) {
            Object objP = p(i10);
            this.f18451p.getClass();
            x2 metadata = ((MapEntryLite) objP).getMetadata();
            MapFieldLite mapFieldLite = (MapFieldLite) obj;
            l0 l0Var = (l0) l5Var;
            CodedOutputStream codedOutputStream = l0Var.f18529a;
            CodedOutputStream codedOutputStream2 = l0Var.f18529a;
            if (!codedOutputStream.isSerializationDeterministic()) {
                Iterator it = mapFieldLite.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    codedOutputStream.writeTag(i4, 2);
                    codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
                    MapEntryLite.writeTo(codedOutputStream, metadata, entry.getKey(), entry.getValue());
                }
                return;
            }
            int i11 = 0;
            switch (k0.f18515a[metadata.f18644a.ordinal()]) {
                case 1:
                    Boolean bool = Boolean.FALSE;
                    V v2 = mapFieldLite.get(bool);
                    if (v2 != 0) {
                        codedOutputStream2.writeTag(i4, 2);
                        codedOutputStream2.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, bool, v2));
                        MapEntryLite.writeTo(codedOutputStream2, metadata, bool, v2);
                    }
                    Boolean bool2 = Boolean.TRUE;
                    V v3 = mapFieldLite.get(bool2);
                    if (v3 != 0) {
                        codedOutputStream2.writeTag(i4, 2);
                        codedOutputStream2.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, bool2, v3));
                        MapEntryLite.writeTo(codedOutputStream2, metadata, bool2, v3);
                        return;
                    }
                    return;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    int size = mapFieldLite.size();
                    int[] iArr = new int[size];
                    Iterator it2 = mapFieldLite.keySet().iterator();
                    int i12 = 0;
                    while (it2.hasNext()) {
                        iArr[i12] = ((Integer) it2.next()).intValue();
                        i12++;
                    }
                    Arrays.sort(iArr);
                    while (i11 < size) {
                        int i13 = iArr[i11];
                        V v10 = mapFieldLite.get(Integer.valueOf(i13));
                        codedOutputStream.writeTag(i4, 2);
                        codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Integer.valueOf(i13), v10));
                        MapEntryLite.writeTo(codedOutputStream, metadata, Integer.valueOf(i13), v10);
                        i11++;
                    }
                    return;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                    int size2 = mapFieldLite.size();
                    long[] jArr = new long[size2];
                    Iterator it3 = mapFieldLite.keySet().iterator();
                    int i14 = 0;
                    while (it3.hasNext()) {
                        jArr[i14] = ((Long) it3.next()).longValue();
                        i14++;
                    }
                    Arrays.sort(jArr);
                    while (i11 < size2) {
                        long j = jArr[i11];
                        V v11 = mapFieldLite.get(Long.valueOf(j));
                        codedOutputStream.writeTag(i4, 2);
                        codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, Long.valueOf(j), v11));
                        MapEntryLite.writeTo(codedOutputStream, metadata, Long.valueOf(j), v11);
                        i11++;
                    }
                    return;
                case 12:
                    int size3 = mapFieldLite.size();
                    String[] strArr = new String[size3];
                    Iterator it4 = mapFieldLite.keySet().iterator();
                    int i15 = 0;
                    while (it4.hasNext()) {
                        strArr[i15] = (String) it4.next();
                        i15++;
                    }
                    Arrays.sort(strArr);
                    while (i11 < size3) {
                        String str = strArr[i11];
                        V v12 = mapFieldLite.get(str);
                        codedOutputStream.writeTag(i4, 2);
                        codedOutputStream.writeUInt32NoTag(MapEntryLite.computeSerializedSize(metadata, str, v12));
                        MapEntryLite.writeTo(codedOutputStream, metadata, str, v12);
                        i11++;
                    }
                    return;
                default:
                    throw new IllegalArgumentException("does not support key type: " + metadata.f18644a);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.protobuf.x3
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f18437a;
            if (i4 >= iArr.length) {
                Object obj4 = obj;
                y3.l(this.f18449n, obj4, obj2);
                if (this.f18442f) {
                    ((k1) this.f18450o).getClass();
                    v1 v1Var = ((GeneratedMessageLite.ExtendableMessage) obj2).extensions;
                    if (v1Var.f18593a.isEmpty()) {
                        return;
                    }
                    ((GeneratedMessageLite.ExtendableMessage) obj4).ensureExtensionsAreMutable().n(v1Var);
                    return;
                }
                return;
            }
            int iV = V(i4);
            long j = 1048575 & iV;
            int i10 = iArr[i4];
            switch (U(iV)) {
                case 0:
                    if (!s(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        w4 w4Var = x4.f18650c;
                        obj3 = obj;
                        w4Var.r(obj3, j, w4Var.h(j, obj2));
                        P(i4, obj3);
                    }
                    break;
                case 1:
                    if (s(i4, obj2)) {
                        w4 w4Var2 = x4.f18650c;
                        w4Var2.s(obj, j, w4Var2.i(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (s(i4, obj2)) {
                        x4.r(obj, j, x4.f18650c.l(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (s(i4, obj2)) {
                        x4.r(obj, j, x4.f18650c.l(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (s(i4, obj2)) {
                        x4.q(obj, x4.f18650c.j(j, obj2), j);
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (s(i4, obj2)) {
                        x4.r(obj, j, x4.f18650c.l(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (s(i4, obj2)) {
                        x4.q(obj, x4.f18650c.j(j, obj2), j);
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (s(i4, obj2)) {
                        w4 w4Var3 = x4.f18650c;
                        w4Var3.o(obj, j, w4Var3.e(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (s(i4, obj2)) {
                        x4.s(obj, j, x4.f18650c.m(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    x(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (s(i4, obj2)) {
                        x4.s(obj, j, x4.f18650c.m(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (s(i4, obj2)) {
                        x4.q(obj, x4.f18650c.j(j, obj2), j);
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (s(i4, obj2)) {
                        x4.q(obj, x4.f18650c.j(j, obj2), j);
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (s(i4, obj2)) {
                        x4.q(obj, x4.f18650c.j(j, obj2), j);
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (s(i4, obj2)) {
                        x4.r(obj, j, x4.f18650c.l(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (s(i4, obj2)) {
                        x4.q(obj, x4.f18650c.j(j, obj2), j);
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (s(i4, obj2)) {
                        x4.r(obj, j, x4.f18650c.l(j, obj2));
                        P(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    x(i4, obj, obj2);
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
                    this.f18448m.b(obj, j, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = y3.f18668a;
                    w4 w4Var4 = x4.f18650c;
                    Object objM = w4Var4.m(j, obj);
                    Object objM2 = w4Var4.m(j, obj2);
                    this.f18451p.getClass();
                    x4.s(obj, j, y2.a(objM, objM2));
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
                    if (v(i10, obj2, i4)) {
                        x4.s(obj, j, x4.f18650c.m(j, obj2));
                        Q(i10, obj, i4);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    y(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (v(i10, obj2, i4)) {
                        x4.s(obj, j, x4.f18650c.m(j, obj2));
                        Q(i10, obj, i4);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    y(i4, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    @Override // com.google.protobuf.x3
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof GeneratedMessageLite) {
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
                generatedMessageLite.clearMemoizedSerializedSize();
                generatedMessageLite.clearMemoizedHashCode();
                generatedMessageLite.markImmutable();
            }
            int[] iArr = this.f18437a;
            int length = iArr.length;
            for (int i4 = 0; i4 < length; i4 += 3) {
                int iV = V(i4);
                long j = 1048575 & iV;
                int iU = U(iV);
                if (iU != 9) {
                    if (iU != 60 && iU != 68) {
                        switch (iU) {
                            case 17:
                                if (s(i4, obj)) {
                                    q(i4).b(f18436r.getObject(obj, j));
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
                                this.f18448m.a(j, obj);
                                break;
                            case 50:
                                Unsafe unsafe = f18436r;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.f18451p.getClass();
                                    ((MapFieldLite) object).makeImmutable();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (v(iArr[i4], obj, i4)) {
                        q(i4).b(f18436r.getObject(obj, j));
                    }
                } else if (s(i4, obj)) {
                    q(i4).b(f18436r.getObject(obj, j));
                }
            }
            ((r4) this.f18449n).getClass();
            ((GeneratedMessageLite) obj).unknownFields.makeImmutable();
            if (this.f18442f) {
                ((k1) this.f18450o).getClass();
                ((GeneratedMessageLite.ExtendableMessage) obj).extensions.m();
            }
        }
    }

    @Override // com.google.protobuf.x3
    public final boolean c(Object obj) {
        int i4;
        int i10;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        while (i13 < this.j) {
            int i14 = this.f18445i[i13];
            int[] iArr = this.f18437a;
            int i15 = iArr[i14];
            int iV = V(i14);
            int i16 = iArr[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i11) {
                if (i17 != 1048575) {
                    i12 = f18436r.getInt(obj, i17);
                }
                i10 = i12;
                i4 = i17;
            } else {
                int i19 = i12;
                i4 = i11;
                i10 = i19;
            }
            if ((268435456 & iV) == 0 || t(obj, i14, i4, i10, i18)) {
                int iU = U(iV);
                if (iU == 9 || iU == 17) {
                    if (t(obj, i14, i4, i10, i18)) {
                        if (!q(i14).c(x4.f18650c.m(iV & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i13++;
                    i11 = i4;
                    i12 = i10;
                } else {
                    if (iU != 27) {
                        if (iU == 60 || iU == 68) {
                            if (v(i15, obj, i14)) {
                                if (!q(i14).c(x4.f18650c.m(iV & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i13++;
                            i11 = i4;
                            i12 = i10;
                        } else if (iU != 49) {
                            if (iU != 50) {
                                continue;
                            } else {
                                Object objM = x4.f18650c.m(iV & 1048575, obj);
                                this.f18451p.getClass();
                                MapFieldLite mapFieldLite = (MapFieldLite) objM;
                                if (!mapFieldLite.isEmpty() && ((MapEntryLite) p(i14)).getMetadata().f18646c.getJavaType() == WireFormat.JavaType.MESSAGE) {
                                    x3 x3VarA = null;
                                    for (Object obj2 : mapFieldLite.values()) {
                                        if (x3VarA == null) {
                                            x3VarA = q3.f18556c.a(obj2.getClass());
                                        }
                                        if (!x3VarA.c(obj2)) {
                                        }
                                    }
                                }
                            }
                            i13++;
                            i11 = i4;
                            i12 = i10;
                        }
                    }
                    List list = (List) x4.f18650c.m(iV & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        x3 x3VarQ = q(i14);
                        for (int i20 = 0; i20 < list.size(); i20++) {
                            if (x3VarQ.c(list.get(i20))) {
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
        if (this.f18442f) {
            ((k1) this.f18450o).getClass();
            if (!((GeneratedMessageLite.ExtendableMessage) obj).extensions.j()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.x3
    public final Object d() {
        this.f18447l.getClass();
        return ((GeneratedMessageLite) this.f18441e).newMutableInstance();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 23741. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.google.protobuf.x3
    public final void e(java.lang.Object r21, com.google.protobuf.b0 r22, com.google.protobuf.ExtensionRegistryLite r23) {
        /*
            Method dump skipped, instruction units count: 2374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.e3.e(java.lang.Object, com.google.protobuf.b0, com.google.protobuf.ExtensionRegistryLite):void");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:101:0x0309  */
    /* JADX WARN: Code duplicated, block: B:102:0x031a  */
    /* JADX WARN: Code duplicated, block: B:103:0x032b  */
    /* JADX WARN: Code duplicated, block: B:104:0x033c  */
    /* JADX WARN: Code duplicated, block: B:105:0x034d  */
    /* JADX WARN: Code duplicated, block: B:106:0x035e  */
    /* JADX WARN: Code duplicated, block: B:107:0x036f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0380  */
    /* JADX WARN: Code duplicated, block: B:109:0x0391  */
    /* JADX WARN: Code duplicated, block: B:110:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:111:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:112:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:113:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:114:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:115:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:116:0x040c  */
    /* JADX WARN: Code duplicated, block: B:117:0x041d  */
    /* JADX WARN: Code duplicated, block: B:118:0x042e  */
    /* JADX WARN: Code duplicated, block: B:119:0x043f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0450  */
    /* JADX WARN: Code duplicated, block: B:122:0x0456  */
    /* JADX WARN: Code duplicated, block: B:123:0x0467  */
    /* JADX WARN: Code duplicated, block: B:125:0x046d  */
    /* JADX WARN: Code duplicated, block: B:126:0x047c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0482  */
    /* JADX WARN: Code duplicated, block: B:129:0x0491  */
    /* JADX WARN: Code duplicated, block: B:131:0x0497  */
    /* JADX WARN: Code duplicated, block: B:132:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:134:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:135:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:137:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:138:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:140:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:141:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:143:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:144:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:146:0x0500  */
    /* JADX WARN: Code duplicated, block: B:147:0x0511  */
    /* JADX WARN: Code duplicated, block: B:149:0x0517  */
    /* JADX WARN: Code duplicated, block: B:150:0x0524  */
    /* JADX WARN: Code duplicated, block: B:152:0x052a  */
    /* JADX WARN: Code duplicated, block: B:153:0x0539  */
    /* JADX WARN: Code duplicated, block: B:155:0x053f  */
    /* JADX WARN: Code duplicated, block: B:156:0x054c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0552  */
    /* JADX WARN: Code duplicated, block: B:159:0x055e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0564  */
    /* JADX WARN: Code duplicated, block: B:162:0x0570  */
    /* JADX WARN: Code duplicated, block: B:164:0x0576  */
    /* JADX WARN: Code duplicated, block: B:165:0x0584  */
    /* JADX WARN: Code duplicated, block: B:167:0x058a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0596  */
    /* JADX WARN: Code duplicated, block: B:170:0x059c  */
    /* JADX WARN: Code duplicated, block: B:171:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:173:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:185:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:201:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x05bd A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00db  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:47:0x0101  */
    /* JADX WARN: Code duplicated, block: B:48:0x010e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    /* JADX WARN: Code duplicated, block: B:51:0x0121  */
    /* JADX WARN: Code duplicated, block: B:53:0x0127  */
    /* JADX WARN: Code duplicated, block: B:54:0x0134  */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0160  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    /* JADX WARN: Code duplicated, block: B:63:0x0173  */
    /* JADX WARN: Code duplicated, block: B:65:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x018e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0194  */
    /* JADX WARN: Code duplicated, block: B:69:0x019f  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01da  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0200  */
    /* JADX WARN: Code duplicated, block: B:86:0x0206  */
    /* JADX WARN: Code duplicated, block: B:87:0x021b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0228  */
    /* JADX WARN: Code duplicated, block: B:89:0x023d  */
    /* JADX WARN: Code duplicated, block: B:90:0x024e  */
    /* JADX WARN: Code duplicated, block: B:91:0x025f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0270  */
    /* JADX WARN: Code duplicated, block: B:93:0x0281  */
    /* JADX WARN: Code duplicated, block: B:94:0x0292  */
    /* JADX WARN: Code duplicated, block: B:95:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:96:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:98:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e7  */
    @Override // com.google.protobuf.x3
    public final void f(MessageLite messageLite, l5 l5Var) {
        Iterator it;
        Map.Entry entry;
        l0 l0Var = (l0) l5Var;
        l0Var.getClass();
        if (Writer$FieldOrder.ASCENDING != Writer$FieldOrder.DESCENDING) {
            W(messageLite, l5Var);
            return;
        }
        i1 i1Var = this.f18450o;
        int[] iArr = this.f18437a;
        ((r4) this.f18449n).getClass();
        ((GeneratedMessageLite) messageLite).unknownFields.writeTo(l5Var);
        if (this.f18442f) {
            ((k1) i1Var).getClass();
            v1 v1Var = ((GeneratedMessageLite.ExtendableMessage) messageLite).extensions;
            if (v1Var.f18593a.isEmpty()) {
                it = null;
                entry = null;
            } else {
                z3 z3Var = v1Var.f18593a;
                if (v1Var.f18595c) {
                    if (z3Var.C == null) {
                        z3Var.C = new b4(z3Var);
                    }
                    it = new m2(z3Var.C.iterator());
                } else {
                    if (z3Var.C == null) {
                        z3Var.C = new b4(z3Var);
                    }
                    it = z3Var.C.iterator();
                }
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        for (int length = iArr.length - 3; length >= 0; length -= 3) {
            int iV = V(length);
            int i4 = iArr[length];
            while (entry != null) {
                ((k1) i1Var).getClass();
                if (((c2) entry.getKey()).f18414b > i4) {
                    i1Var.b(l5Var, entry);
                    entry = it.hasNext() ? (Map.Entry) it.next() : null;
                } else {
                    switch (U(iV)) {
                        case 0:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeDouble(i4, x4.f18650c.h(iV & 1048575, messageLite));
                            }
                            break;
                        case 1:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeFloat(i4, x4.f18650c.i(iV & 1048575, messageLite));
                            }
                            break;
                        case 2:
                            if (s(length, messageLite)) {
                                l0Var.f(i4, x4.f18650c.l(iV & 1048575, messageLite));
                            }
                            break;
                        case 3:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeUInt64(i4, x4.f18650c.l(iV & 1048575, messageLite));
                            }
                            break;
                        case 4:
                            if (s(length, messageLite)) {
                                l0Var.e(i4, x4.f18650c.j(iV & 1048575, messageLite));
                            }
                            break;
                        case 5:
                            if (s(length, messageLite)) {
                                l0Var.c(i4, x4.f18650c.l(iV & 1048575, messageLite));
                            }
                            break;
                        case 6:
                            if (s(length, messageLite)) {
                                l0Var.b(i4, x4.f18650c.j(iV & 1048575, messageLite));
                            }
                            break;
                        case 7:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeBool(i4, x4.f18650c.e(iV & 1048575, messageLite));
                            }
                            break;
                        case 8:
                            if (s(length, messageLite)) {
                                Y(i4, x4.f18650c.m(iV & 1048575, messageLite), l5Var);
                            }
                            break;
                        case 9:
                            if (s(length, messageLite)) {
                                l0Var.g(i4, x4.f18650c.m(iV & 1048575, messageLite), q(length));
                            }
                            break;
                        case 10:
                            if (s(length, messageLite)) {
                                l0Var.a(i4, (ByteString) x4.f18650c.m(iV & 1048575, messageLite));
                            }
                            break;
                        case 11:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeUInt32(i4, x4.f18650c.j(iV & 1048575, messageLite));
                            }
                            break;
                        case 12:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeEnum(i4, x4.f18650c.j(iV & 1048575, messageLite));
                            }
                            break;
                        case 13:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeSFixed32(i4, x4.f18650c.j(iV & 1048575, messageLite));
                            }
                            break;
                        case 14:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeSFixed64(i4, x4.f18650c.l(iV & 1048575, messageLite));
                            }
                            break;
                        case 15:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeSInt32(i4, x4.f18650c.j(iV & 1048575, messageLite));
                            }
                            break;
                        case 16:
                            if (s(length, messageLite)) {
                                l0Var.f18529a.writeSInt64(i4, x4.f18650c.l(iV & 1048575, messageLite));
                            }
                            break;
                        case 17:
                            if (s(length, messageLite)) {
                                l0Var.d(i4, x4.f18650c.m(iV & 1048575, messageLite), q(length));
                            }
                            break;
                        case 18:
                            y3.q(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 19:
                            y3.u(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 20:
                            y3.x(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 21:
                            y3.F(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 22:
                            y3.w(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 23:
                            y3.t(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 24:
                            y3.s(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 25:
                            y3.o(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 26:
                            y3.D(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var);
                            break;
                        case 27:
                            y3.y(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, q(length));
                            break;
                        case 28:
                            y3.p(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var);
                            break;
                        case 29:
                            y3.E(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 30:
                            y3.r(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 31:
                            y3.z(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 32:
                            y3.A(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 33:
                            y3.B(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case 34:
                            y3.C(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                            y3.q(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case 36:
                            y3.u(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case 37:
                            y3.x(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                            y3.F(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case 39:
                            y3.w(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case 40:
                            y3.t(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case 41:
                            y3.s(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case 42:
                            y3.o(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                            y3.E(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case 44:
                            y3.r(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case 45:
                            y3.z(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                            y3.A(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                            y3.B(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                            y3.C(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                            y3.v(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, q(length));
                            break;
                        case 50:
                            X(l5Var, i4, x4.f18650c.m(iV & 1048575, messageLite), length);
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeDouble(i4, ((Double) x4.f18650c.m(iV & 1048575, messageLite)).doubleValue());
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeFloat(i4, ((Float) x4.f18650c.m(iV & 1048575, messageLite)).floatValue());
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f(i4, F(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeUInt64(i4, F(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.e(i4, E(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.c(i4, F(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.b(i4, E(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeBool(i4, ((Boolean) x4.f18650c.m(iV & 1048575, messageLite)).booleanValue());
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                            if (v(i4, messageLite, length)) {
                                Y(i4, x4.f18650c.m(iV & 1048575, messageLite), l5Var);
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.g(i4, x4.f18650c.m(iV & 1048575, messageLite), q(length));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.a(i4, (ByteString) x4.f18650c.m(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeUInt32(i4, E(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeEnum(i4, E(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeSFixed32(i4, E(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeSFixed64(i4, F(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeSInt32(i4, E(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.f18529a.writeSInt64(i4, F(iV & 1048575, messageLite));
                            }
                            break;
                        case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                            if (v(i4, messageLite, length)) {
                                l0Var.d(i4, x4.f18650c.m(iV & 1048575, messageLite), q(length));
                            }
                            break;
                    }
                }
            }
            switch (U(iV)) {
                case 0:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeDouble(i4, x4.f18650c.h(iV & 1048575, messageLite));
                    }
                    break;
                case 1:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeFloat(i4, x4.f18650c.i(iV & 1048575, messageLite));
                    }
                    break;
                case 2:
                    if (s(length, messageLite)) {
                        l0Var.f(i4, x4.f18650c.l(iV & 1048575, messageLite));
                    }
                    break;
                case 3:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeUInt64(i4, x4.f18650c.l(iV & 1048575, messageLite));
                    }
                    break;
                case 4:
                    if (s(length, messageLite)) {
                        l0Var.e(i4, x4.f18650c.j(iV & 1048575, messageLite));
                    }
                    break;
                case 5:
                    if (s(length, messageLite)) {
                        l0Var.c(i4, x4.f18650c.l(iV & 1048575, messageLite));
                    }
                    break;
                case 6:
                    if (s(length, messageLite)) {
                        l0Var.b(i4, x4.f18650c.j(iV & 1048575, messageLite));
                    }
                    break;
                case 7:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeBool(i4, x4.f18650c.e(iV & 1048575, messageLite));
                    }
                    break;
                case 8:
                    if (s(length, messageLite)) {
                        Y(i4, x4.f18650c.m(iV & 1048575, messageLite), l5Var);
                    }
                    break;
                case 9:
                    if (s(length, messageLite)) {
                        l0Var.g(i4, x4.f18650c.m(iV & 1048575, messageLite), q(length));
                    }
                    break;
                case 10:
                    if (s(length, messageLite)) {
                        l0Var.a(i4, (ByteString) x4.f18650c.m(iV & 1048575, messageLite));
                    }
                    break;
                case 11:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeUInt32(i4, x4.f18650c.j(iV & 1048575, messageLite));
                    }
                    break;
                case 12:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeEnum(i4, x4.f18650c.j(iV & 1048575, messageLite));
                    }
                    break;
                case 13:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeSFixed32(i4, x4.f18650c.j(iV & 1048575, messageLite));
                    }
                    break;
                case 14:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeSFixed64(i4, x4.f18650c.l(iV & 1048575, messageLite));
                    }
                    break;
                case 15:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeSInt32(i4, x4.f18650c.j(iV & 1048575, messageLite));
                    }
                    break;
                case 16:
                    if (s(length, messageLite)) {
                        l0Var.f18529a.writeSInt64(i4, x4.f18650c.l(iV & 1048575, messageLite));
                    }
                    break;
                case 17:
                    if (s(length, messageLite)) {
                        l0Var.d(i4, x4.f18650c.m(iV & 1048575, messageLite), q(length));
                    }
                    break;
                case 18:
                    y3.q(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 19:
                    y3.u(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 20:
                    y3.x(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 21:
                    y3.F(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 22:
                    y3.w(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 23:
                    y3.t(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 24:
                    y3.s(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 25:
                    y3.o(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 26:
                    y3.D(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var);
                    break;
                case 27:
                    y3.y(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, q(length));
                    break;
                case 28:
                    y3.p(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var);
                    break;
                case 29:
                    y3.E(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 30:
                    y3.r(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 31:
                    y3.z(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 32:
                    y3.A(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 33:
                    y3.B(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case 34:
                    y3.C(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, false);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    y3.q(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case 36:
                    y3.u(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case 37:
                    y3.x(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    y3.F(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case 39:
                    y3.w(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case 40:
                    y3.t(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case 41:
                    y3.s(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case 42:
                    y3.o(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    y3.E(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case 44:
                    y3.r(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case 45:
                    y3.z(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    y3.A(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    y3.B(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    y3.C(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, true);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    y3.v(iArr[length], (List) x4.f18650c.m(iV & 1048575, messageLite), l5Var, q(length));
                    break;
                case 50:
                    X(l5Var, i4, x4.f18650c.m(iV & 1048575, messageLite), length);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeDouble(i4, ((Double) x4.f18650c.m(iV & 1048575, messageLite)).doubleValue());
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeFloat(i4, ((Float) x4.f18650c.m(iV & 1048575, messageLite)).floatValue());
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f(i4, F(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeUInt64(i4, F(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.e(i4, E(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.c(i4, F(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.b(i4, E(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeBool(i4, ((Boolean) x4.f18650c.m(iV & 1048575, messageLite)).booleanValue());
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (v(i4, messageLite, length)) {
                        Y(i4, x4.f18650c.m(iV & 1048575, messageLite), l5Var);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.g(i4, x4.f18650c.m(iV & 1048575, messageLite), q(length));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.a(i4, (ByteString) x4.f18650c.m(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeUInt32(i4, E(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeEnum(i4, E(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeSFixed32(i4, E(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeSFixed64(i4, F(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeSInt32(i4, E(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.f18529a.writeSInt64(i4, F(iV & 1048575, messageLite));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (v(i4, messageLite, length)) {
                        l0Var.d(i4, x4.f18650c.m(iV & 1048575, messageLite), q(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            i1Var.b(l5Var, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
    }

    @Override // com.google.protobuf.x3
    public final void g(Object obj, byte[] bArr, int i4, int i10, g gVar) throws InvalidProtocolBufferException {
        H(obj, bArr, i4, i10, 0, gVar);
    }

    @Override // com.google.protobuf.x3
    public final int h(GeneratedMessageLite generatedMessageLite) {
        int i4;
        int iHashLong;
        int[] iArr = this.f18437a;
        int length = iArr.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11 += 3) {
            int iV = V(i11);
            int i12 = iArr[i11];
            long j = 1048575 & iV;
            int iHashCode = 37;
            switch (U(iV)) {
                case 0:
                    i4 = i10 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(x4.f18650c.h(j, generatedMessageLite)));
                    i10 = iHashLong + i4;
                    break;
                case 1:
                    i4 = i10 * 53;
                    iHashLong = Float.floatToIntBits(x4.f18650c.i(j, generatedMessageLite));
                    i10 = iHashLong + i4;
                    break;
                case 2:
                    i4 = i10 * 53;
                    iHashLong = Internal.hashLong(x4.f18650c.l(j, generatedMessageLite));
                    i10 = iHashLong + i4;
                    break;
                case 3:
                    i4 = i10 * 53;
                    iHashLong = Internal.hashLong(x4.f18650c.l(j, generatedMessageLite));
                    i10 = iHashLong + i4;
                    break;
                case 4:
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.j(j, generatedMessageLite);
                    i10 = iHashLong + i4;
                    break;
                case 5:
                    i4 = i10 * 53;
                    iHashLong = Internal.hashLong(x4.f18650c.l(j, generatedMessageLite));
                    i10 = iHashLong + i4;
                    break;
                case 6:
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.j(j, generatedMessageLite);
                    i10 = iHashLong + i4;
                    break;
                case 7:
                    i4 = i10 * 53;
                    iHashLong = Internal.hashBoolean(x4.f18650c.e(j, generatedMessageLite));
                    i10 = iHashLong + i4;
                    break;
                case 8:
                    i4 = i10 * 53;
                    iHashLong = ((String) x4.f18650c.m(j, generatedMessageLite)).hashCode();
                    i10 = iHashLong + i4;
                    break;
                case 9:
                    Object objM = x4.f18650c.m(j, generatedMessageLite);
                    if (objM != null) {
                        iHashCode = objM.hashCode();
                    }
                    i10 = (i10 * 53) + iHashCode;
                    break;
                case 10:
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.m(j, generatedMessageLite).hashCode();
                    i10 = iHashLong + i4;
                    break;
                case 11:
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.j(j, generatedMessageLite);
                    i10 = iHashLong + i4;
                    break;
                case 12:
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.j(j, generatedMessageLite);
                    i10 = iHashLong + i4;
                    break;
                case 13:
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.j(j, generatedMessageLite);
                    i10 = iHashLong + i4;
                    break;
                case 14:
                    i4 = i10 * 53;
                    iHashLong = Internal.hashLong(x4.f18650c.l(j, generatedMessageLite));
                    i10 = iHashLong + i4;
                    break;
                case 15:
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.j(j, generatedMessageLite);
                    i10 = iHashLong + i4;
                    break;
                case 16:
                    i4 = i10 * 53;
                    iHashLong = Internal.hashLong(x4.f18650c.l(j, generatedMessageLite));
                    i10 = iHashLong + i4;
                    break;
                case 17:
                    Object objM2 = x4.f18650c.m(j, generatedMessageLite);
                    if (objM2 != null) {
                        iHashCode = objM2.hashCode();
                    }
                    i10 = (i10 * 53) + iHashCode;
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
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.m(j, generatedMessageLite).hashCode();
                    i10 = iHashLong + i4;
                    break;
                case 50:
                    i4 = i10 * 53;
                    iHashLong = x4.f18650c.m(j, generatedMessageLite).hashCode();
                    i10 = iHashLong + i4;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(((Double) x4.f18650c.m(j, generatedMessageLite)).doubleValue()));
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = Float.floatToIntBits(((Float) x4.f18650c.m(j, generatedMessageLite)).floatValue());
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = Internal.hashBoolean(((Boolean) x4.f18650c.m(j, generatedMessageLite)).booleanValue());
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = ((String) x4.f18650c.m(j, generatedMessageLite)).hashCode();
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = x4.f18650c.m(j, generatedMessageLite).hashCode();
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = x4.f18650c.m(j, generatedMessageLite).hashCode();
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = E(j, generatedMessageLite);
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = Internal.hashLong(F(j, generatedMessageLite));
                        i10 = iHashLong + i4;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (v(i12, generatedMessageLite, i11)) {
                        i4 = i10 * 53;
                        iHashLong = x4.f18650c.m(j, generatedMessageLite).hashCode();
                        i10 = iHashLong + i4;
                    }
                    break;
            }
        }
        ((r4) this.f18449n).getClass();
        int iHashCode2 = generatedMessageLite.unknownFields.hashCode() + (i10 * 53);
        if (!this.f18442f) {
            return iHashCode2;
        }
        ((k1) this.f18450o).getClass();
        return ((GeneratedMessageLite.ExtendableMessage) generatedMessageLite).extensions.f18593a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.google.protobuf.x3
    public final boolean i(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2) {
        int[] iArr = this.f18437a;
        int length = iArr.length;
        int i4 = 0;
        while (true) {
            boolean zM = true;
            if (i4 < length) {
                int iV = V(i4);
                long j = iV & 1048575;
                switch (U(iV)) {
                    case 0:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var = x4.f18650c;
                            if (Double.doubleToLongBits(w4Var.h(j, generatedMessageLite)) != Double.doubleToLongBits(w4Var.h(j, generatedMessageLite2))) {
                                zM = false;
                            }
                        }
                        break;
                    case 1:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var2 = x4.f18650c;
                            if (Float.floatToIntBits(w4Var2.i(j, generatedMessageLite)) != Float.floatToIntBits(w4Var2.i(j, generatedMessageLite2))) {
                                zM = false;
                            }
                        }
                        break;
                    case 2:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var3 = x4.f18650c;
                            if (w4Var3.l(j, generatedMessageLite) != w4Var3.l(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 3:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var4 = x4.f18650c;
                            if (w4Var4.l(j, generatedMessageLite) != w4Var4.l(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 4:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var5 = x4.f18650c;
                            if (w4Var5.j(j, generatedMessageLite) != w4Var5.j(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 5:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var6 = x4.f18650c;
                            if (w4Var6.l(j, generatedMessageLite) != w4Var6.l(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 6:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var7 = x4.f18650c;
                            if (w4Var7.j(j, generatedMessageLite) != w4Var7.j(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 7:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var8 = x4.f18650c;
                            if (w4Var8.e(j, generatedMessageLite) != w4Var8.e(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 8:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var9 = x4.f18650c;
                            if (!y3.m(w4Var9.m(j, generatedMessageLite), w4Var9.m(j, generatedMessageLite2))) {
                                zM = false;
                            }
                        }
                        break;
                    case 9:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var10 = x4.f18650c;
                            if (!y3.m(w4Var10.m(j, generatedMessageLite), w4Var10.m(j, generatedMessageLite2))) {
                                zM = false;
                            }
                        }
                        break;
                    case 10:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var11 = x4.f18650c;
                            if (!y3.m(w4Var11.m(j, generatedMessageLite), w4Var11.m(j, generatedMessageLite2))) {
                                zM = false;
                            }
                        }
                        break;
                    case 11:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var12 = x4.f18650c;
                            if (w4Var12.j(j, generatedMessageLite) != w4Var12.j(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 12:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var13 = x4.f18650c;
                            if (w4Var13.j(j, generatedMessageLite) != w4Var13.j(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 13:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var14 = x4.f18650c;
                            if (w4Var14.j(j, generatedMessageLite) != w4Var14.j(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 14:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var15 = x4.f18650c;
                            if (w4Var15.l(j, generatedMessageLite) != w4Var15.l(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 15:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var16 = x4.f18650c;
                            if (w4Var16.j(j, generatedMessageLite) != w4Var16.j(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 16:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var17 = x4.f18650c;
                            if (w4Var17.l(j, generatedMessageLite) != w4Var17.l(j, generatedMessageLite2)) {
                                zM = false;
                            }
                        }
                        break;
                    case 17:
                        if (!k(generatedMessageLite, generatedMessageLite2, i4)) {
                            zM = false;
                        } else {
                            w4 w4Var18 = x4.f18650c;
                            if (!y3.m(w4Var18.m(j, generatedMessageLite), w4Var18.m(j, generatedMessageLite2))) {
                                zM = false;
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
                        w4 w4Var19 = x4.f18650c;
                        zM = y3.m(w4Var19.m(j, generatedMessageLite), w4Var19.m(j, generatedMessageLite2));
                        break;
                    case 50:
                        w4 w4Var20 = x4.f18650c;
                        zM = y3.m(w4Var20.m(j, generatedMessageLite), w4Var20.m(j, generatedMessageLite2));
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
                        w4 w4Var21 = x4.f18650c;
                        if (w4Var21.j(j10, generatedMessageLite) != w4Var21.j(j10, generatedMessageLite2) || !y3.m(w4Var21.m(j, generatedMessageLite), w4Var21.m(j, generatedMessageLite2))) {
                            zM = false;
                        }
                        break;
                }
                if (zM) {
                    i4 += 3;
                }
            } else {
                r4 r4Var = (r4) this.f18449n;
                r4Var.getClass();
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
                r4Var.getClass();
                if (unknownFieldSetLite.equals(generatedMessageLite2.unknownFields)) {
                    if (!this.f18442f) {
                        return true;
                    }
                    k1 k1Var = (k1) this.f18450o;
                    k1Var.getClass();
                    v1 v1Var = ((GeneratedMessageLite.ExtendableMessage) generatedMessageLite).extensions;
                    k1Var.getClass();
                    return v1Var.equals(((GeneratedMessageLite.ExtendableMessage) generatedMessageLite2).extensions);
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:315:0x06a5 A[PHI: r0
      0x06a5: PHI (r0v2 com.google.protobuf.e3) = 
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v29 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
      (r0v1 com.google.protobuf.e3)
     binds: [B:21:0x0055, B:313:0x069a, B:279:0x05f4, B:259:0x0598, B:252:0x0572, B:167:0x0383, B:162:0x0363, B:157:0x0343, B:152:0x0327, B:147:0x030b, B:142:0x02ef, B:137:0x02cf, B:132:0x02af, B:127:0x0291, B:122:0x0276, B:117:0x025b, B:112:0x023c, B:107:0x021d, B:101:0x01fd, B:83:0x017f, B:80:0x0172, B:77:0x0162, B:74:0x0152, B:71:0x0142, B:68:0x0136, B:65:0x012a, B:62:0x011d, B:55:0x00fd, B:49:0x00d9, B:46:0x00c8, B:43:0x00b9, B:40:0x00aa, B:37:0x009f, B:34:0x0094, B:31:0x0085, B:28:0x0076, B:24:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:87:0x01a0  */
    @Override // com.google.protobuf.x3
    public final int j(AbstractMessageLite abstractMessageLite) {
        int i4;
        int iComputeFloatSize;
        int iComputeLazyFieldSize;
        int iComputeTagSize;
        int size;
        int i10;
        int iComputeTagSize2;
        int iComputeTagSize3;
        int size2;
        int iComputeTagSize4;
        int iComputeUInt32SizeNoTag;
        int iComputeGroupSize;
        e3 e3Var = this;
        Unsafe unsafe = f18436r;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int iComputeDoubleSize = 0;
        int i14 = 1048575;
        while (true) {
            int[] iArr = e3Var.f18437a;
            if (i12 >= iArr.length) {
                ((r4) e3Var.f18449n).getClass();
                int serializedSize = ((GeneratedMessageLite) abstractMessageLite).unknownFields.getSerializedSize() + iComputeDoubleSize;
                if (!e3Var.f18442f) {
                    return serializedSize;
                }
                ((k1) e3Var.f18450o).getClass();
                return ((GeneratedMessageLite.ExtendableMessage) abstractMessageLite).extensions.i() + serializedSize;
            }
            int iV = e3Var.V(i12);
            int iU = U(iV);
            int i15 = iArr[i12];
            int i16 = iArr[i12 + 2];
            int i17 = i16 & i11;
            if (iU <= 17) {
                if (i17 != i14) {
                    i13 = i17 == i11 ? 0 : unsafe.getInt(abstractMessageLite, i17);
                    i14 = i17;
                }
                i4 = 1 << (i16 >>> 20);
            } else {
                i4 = 0;
            }
            int i18 = iComputeDoubleSize;
            long j = iV & i11;
            if (iU < FieldType.DOUBLE_LIST_PACKED.id() || iU > FieldType.SINT64_LIST_PACKED.id()) {
                i17 = 0;
            }
            boolean z2 = e3Var.f18444h;
            switch (iU) {
                case 0:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(i15, 0.0d) + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 1:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeFloatSize(i15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 2:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeInt64Size(i15, unsafe.getLong(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 3:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeUInt64Size(i15, unsafe.getLong(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 4:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeInt32Size(i15, unsafe.getInt(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 5:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeFixed64Size(i15, 0L);
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 6:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeFixed32Size(i15, 0);
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 7:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeBoolSize(i15, true);
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 8:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        Object object = unsafe.getObject(abstractMessageLite, j);
                        iComputeDoubleSize = (object instanceof ByteString ? CodedOutputStream.computeBytesSize(i15, (ByteString) object) : CodedOutputStream.computeStringSize(i15, (String) object)) + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 9:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        Object object2 = unsafe.getObject(abstractMessageLite, j);
                        x3 x3VarQ = e3Var.q(i12);
                        Class cls = y3.f18668a;
                        iComputeLazyFieldSize = object2 instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSize(i15, (LazyFieldLite) object2) : CodedOutputStream.computeMessageSize(i15, (MessageLite) object2, x3VarQ);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 10:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeBytesSize(i15, (ByteString) unsafe.getObject(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 11:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeUInt32Size(i15, unsafe.getInt(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 12:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeEnumSize(i15, unsafe.getInt(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 13:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeSFixed32Size(i15, 0);
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 14:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeSFixed64Size(i15, 0L);
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 15:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeSInt32Size(i15, unsafe.getInt(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 16:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeFloatSize = CodedOutputStream.computeSInt64Size(i15, unsafe.getLong(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeFloatSize + i18;
                        e3Var = this;
                    }
                    e3Var = this;
                    iComputeDoubleSize = i18;
                    break;
                case 17:
                    if (e3Var.t(abstractMessageLite, i12, i14, i13, i4)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeGroupSize(i15, (MessageLite) unsafe.getObject(abstractMessageLite, j), e3Var.q(i12));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 18:
                    iComputeLazyFieldSize = y3.c(i15, (List) unsafe.getObject(abstractMessageLite, j));
                    iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    break;
                case 19:
                    iComputeLazyFieldSize = y3.b(i15, (List) unsafe.getObject(abstractMessageLite, j));
                    iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls2 = y3.f18668a;
                    if (list.size() == 0) {
                        iComputeTagSize = 0;
                    } else {
                        iComputeTagSize = (CodedOutputStream.computeTagSize(i15) * list.size()) + y3.e(list);
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls3 = y3.f18668a;
                    size = list2.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i10 = y3.i(list2);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i15);
                        iComputeTagSize = (iComputeTagSize2 * size) + i10;
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls4 = y3.f18668a;
                    size = list3.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i10 = y3.d(list3);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i15);
                        iComputeTagSize = (iComputeTagSize2 * size) + i10;
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case 23:
                    iComputeLazyFieldSize = y3.c(i15, (List) unsafe.getObject(abstractMessageLite, j));
                    iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    break;
                case 24:
                    iComputeLazyFieldSize = y3.b(i15, (List) unsafe.getObject(abstractMessageLite, j));
                    iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls5 = y3.f18668a;
                    int size3 = list4.size();
                    iComputeDoubleSize = i18 + (size3 == 0 ? 0 : CodedOutputStream.computeBoolSize(i15, true) * size3);
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls6 = y3.f18668a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iComputeTagSize = 0;
                    } else {
                        iComputeTagSize = CodedOutputStream.computeTagSize(i15) * size4;
                        if (list5 instanceof LazyStringList) {
                            LazyStringList lazyStringList = (LazyStringList) list5;
                            for (int i19 = 0; i19 < size4; i19++) {
                                Object raw = lazyStringList.getRaw(i19);
                                iComputeTagSize = (raw instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) raw) : CodedOutputStream.computeStringSizeNoTag((String) raw)) + iComputeTagSize;
                            }
                        } else {
                            for (int i20 = 0; i20 < size4; i20++) {
                                Object obj = list5.get(i20);
                                iComputeTagSize = (obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj)) + iComputeTagSize;
                            }
                        }
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(abstractMessageLite, j);
                    x3 x3VarQ2 = e3Var.q(i12);
                    Class cls7 = y3.f18668a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iComputeTagSize3 = 0;
                    } else {
                        iComputeTagSize3 = CodedOutputStream.computeTagSize(i15) * size5;
                        for (int i21 = 0; i21 < size5; i21++) {
                            Object obj2 = list6.get(i21);
                            iComputeTagSize3 = (obj2 instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite) obj2) : CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj2, x3VarQ2)) + iComputeTagSize3;
                        }
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize3;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls8 = y3.f18668a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iComputeTagSize = 0;
                    } else {
                        iComputeTagSize = CodedOutputStream.computeTagSize(i15) * size6;
                        for (int i22 = 0; i22 < list7.size(); i22++) {
                            iComputeTagSize += CodedOutputStream.computeBytesSizeNoTag((ByteString) list7.get(i22));
                        }
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls9 = y3.f18668a;
                    size = list8.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i10 = y3.h(list8);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i15);
                        iComputeTagSize = (iComputeTagSize2 * size) + i10;
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls10 = y3.f18668a;
                    size = list9.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i10 = y3.a(list9);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i15);
                        iComputeTagSize = (iComputeTagSize2 * size) + i10;
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case 31:
                    iComputeLazyFieldSize = y3.b(i15, (List) unsafe.getObject(abstractMessageLite, j));
                    iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    break;
                case 32:
                    iComputeLazyFieldSize = y3.c(i15, (List) unsafe.getObject(abstractMessageLite, j));
                    iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls11 = y3.f18668a;
                    size = list10.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i10 = y3.f(list10);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i15);
                        iComputeTagSize = (iComputeTagSize2 * size) + i10;
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls12 = y3.f18668a;
                    size = list11.size();
                    if (size == 0) {
                        iComputeTagSize = 0;
                    } else {
                        i10 = y3.g(list11);
                        iComputeTagSize2 = CodedOutputStream.computeTagSize(i15);
                        iComputeTagSize = (iComputeTagSize2 * size) + i10;
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    List list12 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls13 = y3.f18668a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls14 = y3.f18668a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 37:
                    size2 = y3.e((List) unsafe.getObject(abstractMessageLite, j));
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    size2 = y3.i((List) unsafe.getObject(abstractMessageLite, j));
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 39:
                    size2 = y3.d((List) unsafe.getObject(abstractMessageLite, j));
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls15 = y3.f18668a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls16 = y3.f18668a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls17 = y3.f18668a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    size2 = y3.h((List) unsafe.getObject(abstractMessageLite, j));
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 44:
                    size2 = y3.a((List) unsafe.getObject(abstractMessageLite, j));
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls18 = y3.f18668a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    List list18 = (List) unsafe.getObject(abstractMessageLite, j);
                    Class cls19 = y3.f18668a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    size2 = y3.f((List) unsafe.getObject(abstractMessageLite, j));
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    size2 = y3.g((List) unsafe.getObject(abstractMessageLite, j));
                    if (size2 > 0) {
                        if (z2) {
                            unsafe.putInt(abstractMessageLite, i17, size2);
                        }
                        iComputeTagSize4 = CodedOutputStream.computeTagSize(i15);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(size2);
                        iComputeDoubleSize = iComputeUInt32SizeNoTag + iComputeTagSize4 + size2 + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    List list19 = (List) unsafe.getObject(abstractMessageLite, j);
                    x3 x3VarQ3 = e3Var.q(i12);
                    Class cls20 = y3.f18668a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iComputeGroupSize = 0;
                    } else {
                        iComputeGroupSize = 0;
                        for (int i23 = 0; i23 < size7; i23++) {
                            iComputeGroupSize += CodedOutputStream.computeGroupSize(i15, (MessageLite) list19.get(i23), x3VarQ3);
                        }
                    }
                    iComputeDoubleSize = i18 + iComputeGroupSize;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(abstractMessageLite, j);
                    Object objP = e3Var.p(i12);
                    e3Var.f18451p.getClass();
                    MapFieldLite mapFieldLite = (MapFieldLite) object3;
                    MapEntryLite mapEntryLite = (MapEntryLite) objP;
                    if (mapFieldLite.isEmpty()) {
                        iComputeTagSize = 0;
                    } else {
                        iComputeTagSize = 0;
                        for (Map.Entry entry : mapFieldLite.entrySet()) {
                            iComputeTagSize += mapEntryLite.computeMessageSize(i15, entry.getKey(), entry.getValue());
                        }
                    }
                    iComputeDoubleSize = i18 + iComputeTagSize;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeDoubleSize(i15, 0.0d);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeFloatSize(i15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeInt64Size(i15, F(j, abstractMessageLite));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeUInt64Size(i15, F(j, abstractMessageLite));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeInt32Size(i15, E(j, abstractMessageLite));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeFixed64Size(i15, 0L);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeFixed32Size(i15, 0);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeBoolSize(i15, true);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        Object object4 = unsafe.getObject(abstractMessageLite, j);
                        iComputeDoubleSize = (object4 instanceof ByteString ? CodedOutputStream.computeBytesSize(i15, (ByteString) object4) : CodedOutputStream.computeStringSize(i15, (String) object4)) + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        Object object5 = unsafe.getObject(abstractMessageLite, j);
                        x3 x3VarQ4 = e3Var.q(i12);
                        Class cls21 = y3.f18668a;
                        iComputeLazyFieldSize = object5 instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSize(i15, (LazyFieldLite) object5) : CodedOutputStream.computeMessageSize(i15, (MessageLite) object5, x3VarQ4);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeBytesSize(i15, (ByteString) unsafe.getObject(abstractMessageLite, j));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeUInt32Size(i15, E(j, abstractMessageLite));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeEnumSize(i15, E(j, abstractMessageLite));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeSFixed32Size(i15, 0);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeSFixed64Size(i15, 0L);
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeSInt32Size(i15, E(j, abstractMessageLite));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeSInt64Size(i15, F(j, abstractMessageLite));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (e3Var.v(i15, abstractMessageLite, i12)) {
                        iComputeLazyFieldSize = CodedOutputStream.computeGroupSize(i15, (MessageLite) unsafe.getObject(abstractMessageLite, j), e3Var.q(i12));
                        iComputeDoubleSize = iComputeLazyFieldSize + i18;
                    } else {
                        iComputeDoubleSize = i18;
                    }
                    break;
                default:
                    iComputeDoubleSize = i18;
                    break;
            }
            i12 += 3;
            i11 = 1048575;
        }
    }

    public final boolean k(GeneratedMessageLite generatedMessageLite, GeneratedMessageLite generatedMessageLite2, int i4) {
        return s(i4, generatedMessageLite) == s(i4, generatedMessageLite2);
    }

    public final Object n(Object obj, int i4, Object obj2, q4 q4Var, Object obj3) {
        Internal.EnumVerifier enumVerifierO;
        int i10 = this.f18437a[i4];
        Object objM = x4.f18650c.m(V(i4) & 1048575, obj);
        if (objM == null || (enumVerifierO = o(i4)) == null) {
            return obj2;
        }
        this.f18451p.getClass();
        x2 metadata = ((MapEntryLite) p(i4)).getMetadata();
        Iterator it = ((MapFieldLite) objM).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!enumVerifierO.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = q4Var.a(obj3);
                }
                r rVarNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(metadata, entry.getKey(), entry.getValue()));
                try {
                    MapEntryLite.writeTo(rVarNewCodedBuilder.f18559a, metadata, entry.getKey(), entry.getValue());
                    rVarNewCodedBuilder.f18559a.checkNoSpaceLeft();
                    t tVar = new t(rVarNewCodedBuilder.f18560b);
                    ((r4) q4Var).getClass();
                    ((UnknownFieldSetLite) obj2).storeField(WireFormat.makeTag(i10, 2), tVar);
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj2;
    }

    public final Internal.EnumVerifier o(int i4) {
        return (Internal.EnumVerifier) this.f18438b[((i4 / 3) * 2) + 1];
    }

    public final Object p(int i4) {
        return this.f18438b[(i4 / 3) * 2];
    }

    public final x3 q(int i4) {
        int i10 = (i4 / 3) * 2;
        Object[] objArr = this.f18438b;
        x3 x3Var = (x3) objArr[i10];
        if (x3Var != null) {
            return x3Var;
        }
        x3 x3VarA = q3.f18556c.a((Class) objArr[i10 + 1]);
        objArr[i10] = x3VarA;
        return x3VarA;
    }

    public final boolean s(int i4, Object obj) {
        int i10 = this.f18437a[i4 + 2];
        long j = i10 & 1048575;
        if (j == 1048575) {
            int iV = V(i4);
            long j10 = iV & 1048575;
            switch (U(iV)) {
                case 0:
                    if (Double.doubleToRawLongBits(x4.f18650c.h(j10, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(x4.f18650c.i(j10, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (x4.f18650c.l(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (x4.f18650c.l(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (x4.f18650c.j(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (x4.f18650c.l(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (x4.f18650c.j(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return x4.f18650c.e(j10, obj);
                case 8:
                    Object objM = x4.f18650c.m(j10, obj);
                    if (objM instanceof String) {
                        return !((String) objM).isEmpty();
                    }
                    if (objM instanceof ByteString) {
                        return !ByteString.EMPTY.equals(objM);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (x4.f18650c.m(j10, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !ByteString.EMPTY.equals(x4.f18650c.m(j10, obj));
                case 11:
                    if (x4.f18650c.j(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (x4.f18650c.j(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (x4.f18650c.j(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (x4.f18650c.l(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (x4.f18650c.j(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (x4.f18650c.l(j10, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (x4.f18650c.m(j10, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & x4.f18650c.j(j, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean t(Object obj, int i4, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return s(i4, obj);
        }
        return (i11 & i12) != 0;
    }

    public final boolean v(int i4, Object obj, int i10) {
        return x4.f18650c.j((long) (this.f18437a[i10 + 2] & 1048575), obj) == i4;
    }

    public final void w(Object obj, int i4, Object obj2, ExtensionRegistryLite extensionRegistryLite, b0 b0Var) throws InvalidProtocolBufferException.InvalidWireTypeException {
        long jV = V(i4) & 1048575;
        Object objM = x4.f18650c.m(jV, obj);
        y2 y2Var = this.f18451p;
        if (objM == null) {
            y2Var.getClass();
            objM = MapFieldLite.emptyMapField().mutableCopy();
            x4.s(obj, jV, objM);
        } else {
            y2Var.getClass();
            if (!((MapFieldLite) objM).isMutable()) {
                MapFieldLite mapFieldLiteMutableCopy = MapFieldLite.emptyMapField().mutableCopy();
                y2.a(mapFieldLiteMutableCopy, objM);
                x4.s(obj, jV, mapFieldLiteMutableCopy);
                objM = mapFieldLiteMutableCopy;
            }
        }
        y2Var.getClass();
        MapFieldLite mapFieldLite = (MapFieldLite) objM;
        x2 metadata = ((MapEntryLite) obj2).getMetadata();
        b0Var.x(2);
        CodedInputStream codedInputStream = b0Var.f18402a;
        int iPushLimit = codedInputStream.pushLimit(codedInputStream.readUInt32());
        Object objI = metadata.f18645b;
        Object obj3 = metadata.f18647d;
        Object objI2 = obj3;
        while (true) {
            try {
                int iA = b0Var.a();
                if (iA == Integer.MAX_VALUE || codedInputStream.isAtEnd()) {
                    break;
                }
                if (iA == 1) {
                    objI = b0Var.i(metadata.f18644a, null, null);
                } else if (iA != 2) {
                    try {
                        if (!b0Var.y()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!b0Var.y()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objI2 = b0Var.i(metadata.f18646c, obj3.getClass(), extensionRegistryLite);
                }
            } catch (Throwable th2) {
                codedInputStream.popLimit(iPushLimit);
                throw th2;
            }
        }
        mapFieldLite.put(objI, objI2);
        codedInputStream.popLimit(iPushLimit);
    }

    public final void x(int i4, Object obj, Object obj2) {
        if (s(i4, obj2)) {
            long jV = V(i4) & 1048575;
            Unsafe unsafe = f18436r;
            Object object = unsafe.getObject(obj2, jV);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f18437a[i4] + " is present but null: " + obj2);
            }
            x3 x3VarQ = q(i4);
            if (!s(i4, obj)) {
                if (u(object)) {
                    Object objD = x3VarQ.d();
                    x3VarQ.a(objD, object);
                    unsafe.putObject(obj, jV, objD);
                } else {
                    unsafe.putObject(obj, jV, object);
                }
                P(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jV);
            if (!u(object2)) {
                Object objD2 = x3VarQ.d();
                x3VarQ.a(objD2, object2);
                unsafe.putObject(obj, jV, objD2);
                object2 = objD2;
            }
            x3VarQ.a(object2, object);
        }
    }

    public final void y(int i4, Object obj, Object obj2) {
        int[] iArr = this.f18437a;
        int i10 = iArr[i4];
        if (v(i10, obj2, i4)) {
            long jV = V(i4) & 1048575;
            Unsafe unsafe = f18436r;
            Object object = unsafe.getObject(obj2, jV);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + obj2);
            }
            x3 x3VarQ = q(i4);
            if (!v(i10, obj, i4)) {
                if (u(object)) {
                    Object objD = x3VarQ.d();
                    x3VarQ.a(objD, object);
                    unsafe.putObject(obj, jV, objD);
                } else {
                    unsafe.putObject(obj, jV, object);
                }
                Q(i10, obj, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, jV);
            if (!u(object2)) {
                Object objD2 = x3VarQ.d();
                x3VarQ.a(objD2, object2);
                unsafe.putObject(obj, jV, objD2);
                object2 = objD2;
            }
            x3VarQ.a(object2, object);
        }
    }

    public final Object z(int i4, Object obj) {
        x3 x3VarQ = q(i4);
        long jV = V(i4) & 1048575;
        if (!s(i4, obj)) {
            return x3VarQ.d();
        }
        Object object = f18436r.getObject(obj, jV);
        if (u(object)) {
            return object;
        }
        Object objD = x3VarQ.d();
        if (object != null) {
            x3VarQ.a(objD, object);
        }
        return objD;
    }
}
