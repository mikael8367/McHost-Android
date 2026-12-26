package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.ads.hc;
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
public final class e6 implements k6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f15928g = new int[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Unsafe f15929h = v6.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f15930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f15931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f5 f15932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f15933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q6 f15935f;

    public e6(int[] iArr, Object[] objArr, f5 f5Var, int[] iArr2, int i4, q6 q6Var, m4 m4Var) {
        this.f15930a = iArr;
        this.f15931b = objArr;
        this.f15933d = iArr2;
        this.f15934e = i4;
        this.f15935f = q6Var;
        this.f15932c = f5Var;
    }

    public static boolean h(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof q5) {
            return ((q5) obj).e();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x032a  */
    /* JADX WARN: Code duplicated, block: B:182:0x0376  */
    /* JADX WARN: Code duplicated, block: B:185:0x037d  */
    /* JADX WARN: Code duplicated, block: B:188:0x038a  */
    public static e6 j(j6 j6Var, q6 q6Var, m4 m4Var) {
        int i4;
        int iCharAt;
        int iCharAt2;
        int i10;
        int i11;
        int[] iArr;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        char cCharAt2;
        int i15;
        char cCharAt3;
        int i16;
        char cCharAt4;
        int i17;
        int i18;
        int i19;
        char cCharAt5;
        int i20;
        char cCharAt6;
        int i21;
        int i22;
        Object[] objArr;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i23;
        int i24;
        int i25;
        int i26;
        Field fieldP;
        char cCharAt7;
        int i27;
        int i28;
        int i29;
        int i30;
        Field fieldP2;
        Field fieldP3;
        int i31;
        char cCharAt8;
        int i32;
        int i33;
        char cCharAt9;
        int i34;
        char cCharAt10;
        int i35;
        char cCharAt11;
        if (!(j6Var instanceof j6)) {
            j6Var.getClass();
            throw new ClassCastException();
        }
        String str = j6Var.f15985b;
        int length = str.length();
        int i36 = 55296;
        if (str.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i4 = i37 + 1;
                if (str.charAt(i37) < 55296) {
                    break;
                }
                i37 = i4;
            }
        } else {
            i4 = 1;
        }
        int i38 = i4 + 1;
        int iCharAt3 = str.charAt(i4);
        if (iCharAt3 >= 55296) {
            int i39 = iCharAt3 & 8191;
            int i40 = 13;
            while (true) {
                i35 = i38 + 1;
                cCharAt11 = str.charAt(i38);
                if (cCharAt11 < 55296) {
                    break;
                }
                i39 |= (cCharAt11 & 8191) << i40;
                i40 += 13;
                i38 = i35;
            }
            iCharAt3 = i39 | (cCharAt11 << i40);
            i38 = i35;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i10 = 0;
            i12 = 0;
            iArr = f15928g;
            i11 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt4 = str.charAt(i38);
            if (iCharAt4 >= 55296) {
                int i42 = iCharAt4 & 8191;
                int i43 = 13;
                while (true) {
                    i20 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i20;
                }
                iCharAt4 = i42 | (cCharAt6 << i43);
                i41 = i20;
            }
            int i44 = i41 + 1;
            int iCharAt5 = str.charAt(i41);
            if (iCharAt5 >= 55296) {
                int i45 = iCharAt5 & 8191;
                int i46 = 13;
                while (true) {
                    i19 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i19;
                }
                iCharAt5 = i45 | (cCharAt5 << i46);
                i44 = i19;
            }
            int i47 = i44 + 1;
            if (str.charAt(i44) >= 55296) {
                while (true) {
                    i18 = i47 + 1;
                    if (str.charAt(i47) < 55296) {
                        break;
                    }
                    i47 = i18;
                }
                i47 = i18;
            }
            int i48 = i47 + 1;
            if (str.charAt(i47) >= 55296) {
                while (true) {
                    i17 = i48 + 1;
                    if (str.charAt(i48) < 55296) {
                        break;
                    }
                    i48 = i17;
                }
                i48 = i17;
            }
            int i49 = i48 + 1;
            iCharAt = str.charAt(i48);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i16 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i16;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i16;
            }
            int i52 = i49 + 1;
            iCharAt2 = str.charAt(i49);
            if (iCharAt2 >= 55296) {
                int i53 = iCharAt2 & 8191;
                int i54 = 13;
                while (true) {
                    i15 = i52 + 1;
                    cCharAt3 = str.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i15;
                }
                iCharAt2 = i53 | (cCharAt3 << i54);
                i52 = i15;
            }
            int i55 = i52 + 1;
            int iCharAt6 = str.charAt(i52);
            if (iCharAt6 >= 55296) {
                int i56 = iCharAt6 & 8191;
                int i57 = 13;
                while (true) {
                    i14 = i55 + 1;
                    cCharAt2 = str.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i14;
                }
                iCharAt6 = i56 | (cCharAt2 << i57);
                i55 = i14;
            }
            int i58 = i55 + 1;
            int iCharAt7 = str.charAt(i55);
            if (iCharAt7 >= 55296) {
                int i59 = iCharAt7 & 8191;
                int i60 = 13;
                while (true) {
                    i13 = i58 + 1;
                    cCharAt = str.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i13;
                }
                iCharAt7 = i59 | (cCharAt << i60);
                i58 = i13;
            }
            int i61 = iCharAt7 + iCharAt2 + iCharAt6;
            i10 = iCharAt4 + iCharAt4 + iCharAt5;
            i11 = iCharAt4;
            i38 = i58;
            iArr = new int[i61];
            i12 = iCharAt7;
        }
        Unsafe unsafe = f15929h;
        Object[] objArr2 = j6Var.f15986c;
        Class<?> cls = j6Var.f15984a.getClass();
        int i62 = iCharAt2 + i12;
        int i63 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i63];
        int i64 = i12;
        int i65 = 0;
        int i66 = 0;
        while (i38 < length) {
            int i67 = i38 + 1;
            int iCharAt8 = str.charAt(i38);
            if (iCharAt8 >= i36) {
                int i68 = iCharAt8 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i34 = i69 + 1;
                    cCharAt10 = str.charAt(i69);
                    i21 = length;
                    if (cCharAt10 < 55296) {
                        break;
                    }
                    i68 |= (cCharAt10 & 8191) << i70;
                    i70 += 13;
                    i69 = i34;
                    length = i21;
                }
                iCharAt8 = i68 | (cCharAt10 << i70);
                i22 = i34;
            } else {
                i21 = length;
                i22 = i67;
            }
            int i71 = i22 + 1;
            int iCharAt9 = str.charAt(i22);
            int i72 = iCharAt8;
            char c10 = 55296;
            if (iCharAt9 >= 55296) {
                int i73 = iCharAt9 & 8191;
                int i74 = 13;
                while (true) {
                    i33 = i71 + 1;
                    cCharAt9 = str.charAt(i71);
                    if (cCharAt9 < c10) {
                        break;
                    }
                    i73 |= (cCharAt9 & 8191) << i74;
                    i74 += 13;
                    i71 = i33;
                    c10 = 55296;
                }
                iCharAt9 = i73 | (cCharAt9 << i74);
                i71 = i33;
            }
            if ((iCharAt9 & 1024) != 0) {
                iArr[i66] = i65;
                i66++;
            }
            int i75 = iCharAt9 & 255;
            int i76 = i11;
            int i77 = iCharAt9 & 2048;
            if (i75 >= 51) {
                int i78 = i71 + 1;
                int iCharAt10 = str.charAt(i71);
                if (iCharAt10 >= 55296) {
                    int i79 = iCharAt10 & 8191;
                    int i80 = i78;
                    int i81 = 13;
                    while (true) {
                        i31 = i80 + 1;
                        cCharAt8 = str.charAt(i80);
                        i32 = i79;
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i79 = i32 | ((cCharAt8 & 8191) << i81);
                        i81 += 13;
                        i80 = i31;
                    }
                    iCharAt10 = i32 | (cCharAt8 << i81);
                    i29 = i31;
                } else {
                    i29 = i78;
                }
                int i82 = iCharAt10;
                int i83 = i75 - 51;
                int i84 = i29;
                if (i83 == 9 || i83 == 17) {
                    objArr3[hc.p(i65, 3, 1)] = objArr2[i10];
                    i30 = i77;
                    i10++;
                } else if (i83 != 12) {
                    i30 = i77;
                } else if (j6Var.a() == 1 || i77 != 0) {
                    objArr3[hc.p(i65, 3, 1)] = objArr2[i10];
                    i10++;
                    i30 = i77;
                } else {
                    i30 = 0;
                }
                int i85 = i82 + i82;
                Object obj = objArr2[i85];
                int i86 = i30;
                if (obj instanceof Field) {
                    fieldP2 = (Field) obj;
                } else {
                    fieldP2 = p(cls, (String) obj);
                    objArr2[i85] = fieldP2;
                }
                objArr = objArr3;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP2);
                int i87 = i85 + 1;
                Object obj2 = objArr2[i87];
                if (obj2 instanceof Field) {
                    fieldP3 = (Field) obj2;
                } else {
                    fieldP3 = p(cls, (String) obj2);
                    objArr2[i87] = fieldP3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                iArr2 = iArr2;
                i26 = iObjectFieldOffset3;
                i77 = i86;
                i23 = i84;
                i25 = 0;
            } else {
                objArr = objArr3;
                int i88 = i10 + 1;
                Field fieldP4 = p(cls, (String) objArr2[i10]);
                if (i75 == 9 || i75 == 17) {
                    objArr[hc.p(i65, 3, 1)] = fieldP4.getType();
                } else {
                    if (i75 != 27) {
                        if (i75 == 49) {
                            i10 += 2;
                            i27 = 3;
                            i28 = 1;
                        } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                            iArr2 = iArr2;
                            if (j6Var.a() == 1 || i77 != 0) {
                                i10 += 2;
                                objArr[hc.p(i65, 3, 1)] = objArr2[i88];
                            } else {
                                i10 = i88;
                                i77 = 0;
                            }
                        } else if (i75 == 50) {
                            int i89 = i10 + 2;
                            i64++;
                            iArr[i64] = i65;
                            int i90 = i65 / 3;
                            int i91 = i90 + i90;
                            objArr[i91] = objArr2[i88];
                            if (i77 != 0) {
                                i10 += 3;
                                objArr[i91 + 1] = objArr2[i89];
                            } else {
                                i10 = i89;
                                i77 = 0;
                            }
                            iArr2 = iArr2;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt9 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 || i75 > 17) {
                            i23 = i71;
                            i24 = 0;
                        } else {
                            int i92 = i71 + 1;
                            int iCharAt11 = str.charAt(i71);
                            if (iCharAt11 >= 55296) {
                                int i93 = iCharAt11 & 8191;
                                int i94 = 13;
                                while (true) {
                                    i23 = i92 + 1;
                                    cCharAt7 = str.charAt(i92);
                                    if (cCharAt7 < 55296) {
                                        break;
                                    }
                                    i93 |= (cCharAt7 & 8191) << i94;
                                    i94 += 13;
                                    i92 = i23;
                                }
                                iCharAt11 = i93 | (cCharAt7 << i94);
                            } else {
                                i23 = i92;
                            }
                            int i95 = (iCharAt11 / 32) + i76 + i76;
                            Object obj3 = objArr2[i95];
                            if (obj3 instanceof Field) {
                                fieldP = (Field) obj3;
                            } else {
                                fieldP = p(cls, (String) obj3);
                                objArr2[i95] = fieldP;
                            }
                            i24 = iCharAt11 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP);
                        }
                        if (i75 >= 18 || i75 > 49) {
                            i25 = i24;
                            i26 = iObjectFieldOffset;
                        } else {
                            iArr[i62] = iObjectFieldOffset;
                            i25 = i24;
                            i26 = iObjectFieldOffset;
                            i62++;
                        }
                    } else {
                        i27 = 3;
                        i28 = 1;
                        i10 += 2;
                    }
                    objArr[hc.p(i65, i27, i28)] = objArr2[i88];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt9 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                        i23 = i71;
                        i24 = 0;
                    } else {
                        i23 = i71;
                        i24 = 0;
                    }
                    if (i75 >= 18) {
                        i25 = i24;
                        i26 = iObjectFieldOffset;
                    } else {
                        i25 = i24;
                        i26 = iObjectFieldOffset;
                    }
                }
                i10 = i88;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt9 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    i23 = i71;
                    i24 = 0;
                } else {
                    i23 = i71;
                    i24 = 0;
                }
                if (i75 >= 18) {
                    i25 = i24;
                    i26 = iObjectFieldOffset;
                } else {
                    i25 = i24;
                    i26 = iObjectFieldOffset;
                }
            }
            int i96 = i65 + 1;
            iArr2[i65] = i72;
            int i97 = i65 + 2;
            String str2 = str;
            iArr2[i96] = ((iCharAt9 & 512) != 0 ? 536870912 : 0) | ((iCharAt9 & 256) != 0 ? 268435456 : 0) | (i77 != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | i26;
            i65 += 3;
            iArr2[i97] = (i25 << 20) | iObjectFieldOffset2;
            str = str2;
            i38 = i23;
            i11 = i76;
            length = i21;
            iArr2 = iArr2;
            objArr3 = objArr;
            i36 = 55296;
        }
        return new e6(iArr2, objArr3, j6Var.f15984a, iArr, i12, q6Var, m4Var);
    }

    public static int k(long j, Object obj) {
        return ((Integer) v6.h(obj, j)).intValue();
    }

    public static int l(int i4) {
        return (i4 >>> 20) & 255;
    }

    public static long n(long j, Object obj) {
        return ((Long) v6.h(obj, j)).longValue();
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
            StringBuilder sbL = a4.a.l("Field ", str, " for ", name, " not found. Known fields are ");
            sbL.append(string);
            throw new RuntimeException(sbL.toString(), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final void a(Object obj) {
        if (!h(obj)) {
            return;
        }
        if (obj instanceof q5) {
            q5 q5Var = (q5) obj;
            q5Var.d();
            q5Var.zza = 0;
            q5Var.k();
        }
        int i4 = 0;
        while (true) {
            int[] iArr = this.f15930a;
            if (i4 >= iArr.length) {
                this.f15935f.getClass();
                p6 p6Var = ((q5) obj).zzc;
                if (p6Var.f16064d) {
                    p6Var.f16064d = false;
                    return;
                }
                return;
            }
            int iM = m(i4);
            int i10 = 1048575 & iM;
            int iL = l(iM);
            long j = i10;
            if (iL != 9) {
                if (iL != 60 && iL != 68) {
                    switch (iL) {
                        case 17:
                            if (u(i4, obj)) {
                                o(i4).a(f15929h.getObject(obj, j));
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
                            g5 g5Var = (g5) ((t5) v6.h(obj, j));
                            if (g5Var.f15951a) {
                                g5Var.f15951a = false;
                            }
                            break;
                        case 50:
                            Unsafe unsafe = f15929h;
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((a6) object).f15894a = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (i(iArr[i4], obj, i4)) {
                    o(i4).a(f15929h.getObject(obj, j));
                }
            } else if (u(i4, obj)) {
                o(i4).a(f15929h.getObject(obj, j));
            }
            i4 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
      0x00db: PHI (r1v35 int) = (r1v11 int), (r1v36 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final int b(q5 q5Var) {
        int i4;
        long jDoubleToLongBits;
        int i10;
        int iFloatToIntBits;
        int i11;
        int i12;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int[] iArr = this.f15930a;
            if (i13 >= iArr.length) {
                q5Var.zzc.getClass();
                return (i14 * 53) + 506991;
            }
            int iM = m(i13);
            int i15 = 1048575 & iM;
            int iL = l(iM);
            int i16 = iArr[i13];
            long j = i15;
            int i17 = 1237;
            int iHashCode = 37;
            switch (iL) {
                case 0:
                    i4 = i14 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(v6.f16128c.a(q5Var, j));
                    Charset charset = u5.f16116a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i10 = i14 * 53;
                    iFloatToIntBits = Float.floatToIntBits(v6.f16128c.b(q5Var, j));
                    i14 = iFloatToIntBits + i10;
                    break;
                case 2:
                    i4 = i14 * 53;
                    jDoubleToLongBits = v6.f(q5Var, j);
                    Charset charset2 = u5.f16116a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i4 = i14 * 53;
                    jDoubleToLongBits = v6.f(q5Var, j);
                    Charset charset3 = u5.f16116a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i10 = i14 * 53;
                    iFloatToIntBits = v6.e(q5Var, j);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 5:
                    i4 = i14 * 53;
                    jDoubleToLongBits = v6.f(q5Var, j);
                    Charset charset4 = u5.f16116a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i10 = i14 * 53;
                    iFloatToIntBits = v6.e(q5Var, j);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 7:
                    i11 = i14 * 53;
                    boolean zG = v6.f16128c.g(q5Var, j);
                    Charset charset5 = u5.f16116a;
                    if (zG) {
                        i17 = 1231;
                    }
                    i14 = i17 + i11;
                    break;
                case 8:
                    i10 = i14 * 53;
                    iFloatToIntBits = ((String) v6.h(q5Var, j)).hashCode();
                    i14 = iFloatToIntBits + i10;
                    break;
                case 9:
                    i12 = i14 * 53;
                    Object objH = v6.h(q5Var, j);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i14 = i12 + iHashCode;
                    break;
                case 10:
                    i10 = i14 * 53;
                    iFloatToIntBits = v6.h(q5Var, j).hashCode();
                    i14 = iFloatToIntBits + i10;
                    break;
                case 11:
                    i10 = i14 * 53;
                    iFloatToIntBits = v6.e(q5Var, j);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 12:
                    i10 = i14 * 53;
                    iFloatToIntBits = v6.e(q5Var, j);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 13:
                    i10 = i14 * 53;
                    iFloatToIntBits = v6.e(q5Var, j);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 14:
                    i4 = i14 * 53;
                    jDoubleToLongBits = v6.f(q5Var, j);
                    Charset charset6 = u5.f16116a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i10 = i14 * 53;
                    iFloatToIntBits = v6.e(q5Var, j);
                    i14 = iFloatToIntBits + i10;
                    break;
                case 16:
                    i4 = i14 * 53;
                    jDoubleToLongBits = v6.f(q5Var, j);
                    Charset charset7 = u5.f16116a;
                    i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i12 = i14 * 53;
                    Object objH2 = v6.h(q5Var, j);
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
                    iFloatToIntBits = v6.h(q5Var, j).hashCode();
                    i14 = iFloatToIntBits + i10;
                    break;
                case 50:
                    i10 = i14 * 53;
                    iFloatToIntBits = v6.h(q5Var, j).hashCode();
                    i14 = iFloatToIntBits + i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) v6.h(q5Var, j)).doubleValue());
                        Charset charset8 = u5.f16116a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) v6.h(q5Var, j)).floatValue());
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = n(j, q5Var);
                        Charset charset9 = u5.f16116a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = n(j, q5Var);
                        Charset charset10 = u5.f16116a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = k(j, q5Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = n(j, q5Var);
                        Charset charset11 = u5.f16116a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = k(j, q5Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i11 = i14 * 53;
                        boolean zBooleanValue = ((Boolean) v6.h(q5Var, j)).booleanValue();
                        Charset charset12 = u5.f16116a;
                        if (zBooleanValue) {
                            i17 = 1231;
                        }
                        i14 = i17 + i11;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = ((String) v6.h(q5Var, j)).hashCode();
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = v6.h(q5Var, j).hashCode();
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = v6.h(q5Var, j).hashCode();
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = k(j, q5Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = k(j, q5Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = k(j, q5Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = n(j, q5Var);
                        Charset charset13 = u5.f16116a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = k(j, q5Var);
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i4 = i14 * 53;
                        jDoubleToLongBits = n(j, q5Var);
                        Charset charset14 = u5.f16116a;
                        i14 = i4 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (i(i16, q5Var, i13)) {
                        i10 = i14 * 53;
                        iFloatToIntBits = v6.h(q5Var, j).hashCode();
                        i14 = iFloatToIntBits + i10;
                    }
                    break;
            }
            i13 += 3;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final boolean c(q5 q5Var, q5 q5Var2) {
        boolean zE;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f15930a;
            if (i4 < iArr.length) {
                int iM = m(i4);
                long j = iM & 1048575;
                switch (l(iM)) {
                    case 0:
                        if (t(q5Var, q5Var2, i4)) {
                            u6 u6Var = v6.f16128c;
                            if (Double.doubleToLongBits(u6Var.a(q5Var, j)) == Double.doubleToLongBits(u6Var.a(q5Var2, j))) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case 1:
                        if (t(q5Var, q5Var2, i4)) {
                            u6 u6Var2 = v6.f16128c;
                            if (Float.floatToIntBits(u6Var2.b(q5Var, j)) == Float.floatToIntBits(u6Var2.b(q5Var2, j))) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case 2:
                        if (t(q5Var, q5Var2, i4) && v6.f(q5Var, j) == v6.f(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 3:
                        if (t(q5Var, q5Var2, i4) && v6.f(q5Var, j) == v6.f(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 4:
                        if (t(q5Var, q5Var2, i4) && v6.e(q5Var, j) == v6.e(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 5:
                        if (t(q5Var, q5Var2, i4) && v6.f(q5Var, j) == v6.f(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 6:
                        if (t(q5Var, q5Var2, i4) && v6.e(q5Var, j) == v6.e(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 7:
                        if (t(q5Var, q5Var2, i4)) {
                            u6 u6Var3 = v6.f16128c;
                            if (u6Var3.g(q5Var, j) == u6Var3.g(q5Var2, j)) {
                                continue;
                                i4 += 3;
                            }
                        }
                        break;
                    case 8:
                        if (t(q5Var, q5Var2, i4) && l6.e(v6.h(q5Var, j), v6.h(q5Var2, j))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 9:
                        if (t(q5Var, q5Var2, i4) && l6.e(v6.h(q5Var, j), v6.h(q5Var2, j))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 10:
                        if (t(q5Var, q5Var2, i4) && l6.e(v6.h(q5Var, j), v6.h(q5Var2, j))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 11:
                        if (t(q5Var, q5Var2, i4) && v6.e(q5Var, j) == v6.e(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 12:
                        if (t(q5Var, q5Var2, i4) && v6.e(q5Var, j) == v6.e(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 13:
                        if (t(q5Var, q5Var2, i4) && v6.e(q5Var, j) == v6.e(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 14:
                        if (t(q5Var, q5Var2, i4) && v6.f(q5Var, j) == v6.f(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 15:
                        if (t(q5Var, q5Var2, i4) && v6.e(q5Var, j) == v6.e(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 16:
                        if (t(q5Var, q5Var2, i4) && v6.f(q5Var, j) == v6.f(q5Var2, j)) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    case 17:
                        if (t(q5Var, q5Var2, i4) && l6.e(v6.h(q5Var, j), v6.h(q5Var2, j))) {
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
                        zE = l6.e(v6.h(q5Var, j), v6.h(q5Var2, j));
                        break;
                    case 50:
                        zE = l6.e(v6.h(q5Var, j), v6.h(q5Var2, j));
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
                        if (v6.e(q5Var, j10) == v6.e(q5Var2, j10) && l6.e(v6.h(q5Var, j), v6.h(q5Var2, j))) {
                            continue;
                            i4 += 3;
                        }
                        break;
                    default:
                        continue;
                        i4 += 3;
                        break;
                }
                if (zE) {
                    i4 += 3;
                }
            } else if (q5Var.zzc.equals(q5Var2.zzc)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:117:0x0342  */
    /* JADX WARN: Code duplicated, block: B:122:0x0350  */
    /* JADX WARN: Code duplicated, block: B:123:0x0362  */
    /* JADX WARN: Code duplicated, block: B:124:0x0373  */
    /* JADX WARN: Code duplicated, block: B:126:0x037c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0384  */
    /* JADX WARN: Code duplicated, block: B:129:0x0391  */
    /* JADX WARN: Code duplicated, block: B:130:0x039d  */
    /* JADX WARN: Code duplicated, block: B:132:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:134:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:135:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:137:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:139:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:140:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:141:0x03de  */
    /* JADX WARN: Code duplicated, block: B:142:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:144:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:145:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:146:0x0409  */
    /* JADX WARN: Code duplicated, block: B:147:0x0414  */
    /* JADX WARN: Code duplicated, block: B:148:0x041b  */
    /* JADX WARN: Code duplicated, block: B:275:0x034a A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final void d(Object obj, y5 y5Var) throws IOException {
        int i4;
        int i10;
        int i11;
        boolean z2;
        int i12;
        int iD;
        int iH;
        int iH2;
        int i13;
        int iH3;
        int i14;
        int iD2;
        int iH4;
        k5 k5Var = (k5) y5Var.f16148b;
        Unsafe unsafe = f15929h;
        int i15 = 1048575;
        int i16 = 1048575;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = this.f15930a;
            if (i17 >= iArr.length) {
                p6 p6Var = ((q5) obj).zzc;
                return;
            }
            int iM = m(i17);
            int iL = l(iM);
            int i19 = iArr[i17];
            if (iL <= 17) {
                int i20 = iArr[i17 + 2];
                int i21 = i20 & i15;
                if (i21 != i16) {
                    i18 = i21 == i15 ? 0 : unsafe.getInt(obj, i21);
                    i16 = i21;
                }
                i4 = 1 << (i20 >>> 20);
            } else {
                i4 = 0;
            }
            long j = iM & i15;
            int i22 = 1;
            int i23 = 2;
            switch (iL) {
                case 0:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.s(i19, Double.doubleToRawLongBits(v6.f16128c.a(obj, j)));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 1:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.q(i19, Float.floatToRawIntBits(v6.f16128c.b(obj, j)));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 2:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.A(i19, unsafe.getLong(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 3:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.A(i19, unsafe.getLong(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 4:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.u(i19, unsafe.getInt(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 5:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.s(i19, unsafe.getLong(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 6:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.q(i19, unsafe.getInt(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 7:
                    if (v(obj, i17, i16, i18, i4)) {
                        byte bG = v6.f16128c.g(obj, j);
                        k5Var.k(11);
                        k5Var.n(i19 << 3);
                        byte[] bArr = k5Var.f15996c;
                        int i24 = k5Var.f15998e;
                        bArr[i24] = bG;
                        k5Var.f15998e = i24 + 1;
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 8:
                    if (v(obj, i17, i16, i18, i4)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            k5Var.z((i19 << 3) | 2);
                            k5Var.w((String) object);
                        } else {
                            k5Var.z((i19 << 3) | 2);
                            k5Var.p((j5) object);
                        }
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 9:
                    if (v(obj, i17, i16, i18, i4)) {
                        y5Var.c(i19, unsafe.getObject(obj, j), o(i17));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 10:
                    if (v(obj, i17, i16, i18, i4)) {
                        j5 j5Var = (j5) unsafe.getObject(obj, j);
                        k5Var.z((i19 << 3) | 2);
                        k5Var.p(j5Var);
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 11:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.y(i19, unsafe.getInt(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 12:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.u(i19, unsafe.getInt(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 13:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.q(i19, unsafe.getInt(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 14:
                    if (v(obj, i17, i16, i18, i4)) {
                        k5Var.s(i19, unsafe.getLong(obj, j));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 15:
                    if (v(obj, i17, i16, i18, i4)) {
                        int i25 = unsafe.getInt(obj, j);
                        k5Var.y(i19, (i25 >> 31) ^ (i25 + i25));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 16:
                    if (v(obj, i17, i16, i18, i4)) {
                        long j10 = unsafe.getLong(obj, j);
                        k5Var.A(i19, (j10 >> 63) ^ (j10 + j10));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 17:
                    if (v(obj, i17, i16, i18, i4)) {
                        Object object2 = unsafe.getObject(obj, j);
                        k5Var.x(i19, 3);
                        o(i17).d((f5) object2, y5Var);
                        k5Var.x(i19, 4);
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 18:
                    i16 = i16;
                    i18 = i18;
                    l6.q(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 19:
                    i16 = i16;
                    i18 = i18;
                    l6.u(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 20:
                    i16 = i16;
                    i18 = i18;
                    l6.w(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 21:
                    i16 = i16;
                    i18 = i18;
                    l6.d(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 22:
                    i16 = i16;
                    i18 = i18;
                    l6.v(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 23:
                    i16 = i16;
                    i18 = i18;
                    l6.t(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 24:
                    i16 = i16;
                    i18 = i18;
                    l6.s(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 25:
                    i16 = i16;
                    i18 = i18;
                    l6.p(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 26:
                    i10 = i16;
                    i11 = i18;
                    int i26 = iArr[i17];
                    List list = (List) unsafe.getObject(obj, j);
                    q6 q6Var = l6.f16005a;
                    if (list != null && !list.isEmpty()) {
                        for (int i27 = 0; i27 < list.size(); i27++) {
                            String str = (String) list.get(i27);
                            k5Var.z((i26 << 3) | 2);
                            k5Var.w(str);
                        }
                    }
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 27:
                    i10 = i16;
                    i11 = i18;
                    int i28 = iArr[i17];
                    List list2 = (List) unsafe.getObject(obj, j);
                    k6 k6VarO = o(i17);
                    q6 q6Var2 = l6.f16005a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i29 = 0; i29 < list2.size(); i29++) {
                            y5Var.c(i28, list2.get(i29), k6VarO);
                        }
                    }
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 28:
                    i10 = i16;
                    i11 = i18;
                    int i30 = iArr[i17];
                    List list3 = (List) unsafe.getObject(obj, j);
                    q6 q6Var3 = l6.f16005a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i31 = 0; i31 < list3.size(); i31++) {
                            j5 j5Var2 = (j5) list3.get(i31);
                            k5Var.z((i30 << 3) | 2);
                            k5Var.p(j5Var2);
                        }
                    }
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 29:
                    z2 = false;
                    l6.c(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 30:
                    z2 = false;
                    l6.r(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 31:
                    z2 = false;
                    l6.x(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 32:
                    z2 = false;
                    l6.y(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 33:
                    z2 = false;
                    l6.a(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 34:
                    z2 = false;
                    l6.b(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, false);
                    i18 = i18;
                    i16 = i16;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    i10 = i16;
                    i11 = i18;
                    l6.q(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 36:
                    i10 = i16;
                    i11 = i18;
                    l6.u(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 37:
                    i10 = i16;
                    i11 = i18;
                    l6.w(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    i10 = i16;
                    i11 = i18;
                    l6.d(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 39:
                    i10 = i16;
                    i11 = i18;
                    l6.v(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 40:
                    i10 = i16;
                    i11 = i18;
                    l6.t(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 41:
                    i10 = i16;
                    i11 = i18;
                    l6.s(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 42:
                    i10 = i16;
                    i11 = i18;
                    l6.p(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    i10 = i16;
                    i11 = i18;
                    l6.c(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 44:
                    i10 = i16;
                    i11 = i18;
                    l6.r(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 45:
                    i10 = i16;
                    i11 = i18;
                    l6.x(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    i10 = i16;
                    i11 = i18;
                    l6.y(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    i10 = i16;
                    i11 = i18;
                    l6.a(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    i10 = i16;
                    i11 = i18;
                    l6.b(iArr[i17], (List) unsafe.getObject(obj, j), y5Var, true);
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    i10 = i16;
                    i11 = i18;
                    int i32 = iArr[i17];
                    List list4 = (List) unsafe.getObject(obj, j);
                    k6 k6VarO2 = o(i17);
                    q6 q6Var4 = l6.f16005a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i33 = 0; i33 < list4.size(); i33++) {
                            f5 f5Var = (f5) list4.get(i33);
                            k5Var.x(i32, 3);
                            k6VarO2.d(f5Var, y5Var);
                            k5Var.x(i32, 4);
                        }
                    }
                    i18 = i11;
                    i16 = i10;
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j);
                    if (object3 != null) {
                        int i34 = i17 / 3;
                        p pVar = ((z5) this.f15931b[i34 + i34]).f16169a;
                        y6 y6Var = (y6) pVar.f16054b;
                        y6 y6Var2 = (y6) pVar.f16053a;
                        Iterator it = ((a6) object3).entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            k5Var.x(i19, i23);
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i35 = n5.f16038c;
                            int iH5 = k5.h(8);
                            y6 y6Var3 = y6.f16151e;
                            if (y6Var2 == y6Var3) {
                                iH5 += iH5;
                            }
                            z6 z6Var = z6.f16170a;
                            int i36 = i16;
                            switch (y6Var2.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    i12 = 8;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key2 = entry.getKey();
                                            Object value2 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key2);
                                            n5.b(k5Var, y6Var, 2, value2);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key3 = entry.getKey();
                                            Object value3 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key3);
                                            n5.b(k5Var, y6Var, 2, value3);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key4 = entry.getKey();
                                            Object value4 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key4);
                                            n5.b(k5Var, y6Var, 2, value4);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key5 = entry.getKey();
                                            Object value5 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key5);
                                            n5.b(k5Var, y6Var, 2, value5);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key6 = entry.getKey();
                                            Object value6 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key6);
                                            n5.b(k5Var, y6Var, 2, value6);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key7 = entry.getKey();
                                            Object value7 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key7);
                                            n5.b(k5Var, y6Var, 2, value7);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key8 = entry.getKey();
                                            Object value8 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key8);
                                            n5.b(k5Var, y6Var, 2, value8);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key9 = entry.getKey();
                                            Object value9 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key9);
                                            n5.b(k5Var, y6Var, 2, value9);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key10 = entry.getKey();
                                            Object value10 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key10);
                                            n5.b(k5Var, y6Var, 2, value10);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11 = entry.getKey();
                                            Object value11 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11);
                                            n5.b(k5Var, y6Var, 2, value11);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key12 = entry.getKey();
                                            Object value12 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key12);
                                            n5.b(k5Var, y6Var, 2, value12);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key13 = entry.getKey();
                                            Object value13 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key13);
                                            n5.b(k5Var, y6Var, 2, value13);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key14 = entry.getKey();
                                            Object value14 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key14);
                                            n5.b(k5Var, y6Var, 2, value14);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key15 = entry.getKey();
                                            Object value15 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key15);
                                            n5.b(k5Var, y6Var, 2, value15);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key16 = entry.getKey();
                                            Object value16 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key16);
                                            n5.b(k5Var, y6Var, 2, value16);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key17 = entry.getKey();
                                            Object value17 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key17);
                                            n5.b(k5Var, y6Var, 2, value17);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue >> 31) ^ (iIntValue + iIntValue));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key18 = entry.getKey();
                                            Object value18 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key18);
                                            n5.b(k5Var, y6Var, 2, value18);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue + jLongValue) ^ (jLongValue >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key19 = entry.getKey();
                                            Object value19 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key19);
                                            n5.b(k5Var, y6Var, 2, value19);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 1:
                                    ((Float) key).getClass();
                                    i12 = 4;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key110 = entry.getKey();
                                            Object value110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key110);
                                            n5.b(k5Var, y6Var, 2, value110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111 = entry.getKey();
                                            Object value111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111);
                                            n5.b(k5Var, y6Var, 2, value111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key112 = entry.getKey();
                                            Object value112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key112);
                                            n5.b(k5Var, y6Var, 2, value112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key113 = entry.getKey();
                                            Object value113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key113);
                                            n5.b(k5Var, y6Var, 2, value113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key114 = entry.getKey();
                                            Object value114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key114);
                                            n5.b(k5Var, y6Var, 2, value114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key115 = entry.getKey();
                                            Object value115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key115);
                                            n5.b(k5Var, y6Var, 2, value115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key116 = entry.getKey();
                                            Object value116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key116);
                                            n5.b(k5Var, y6Var, 2, value116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key117 = entry.getKey();
                                            Object value117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key117);
                                            n5.b(k5Var, y6Var, 2, value117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key118 = entry.getKey();
                                            Object value118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key118);
                                            n5.b(k5Var, y6Var, 2, value118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key119 = entry.getKey();
                                            Object value119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key119);
                                            n5.b(k5Var, y6Var, 2, value119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1110 = entry.getKey();
                                            Object value1110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1110);
                                            n5.b(k5Var, y6Var, 2, value1110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111 = entry.getKey();
                                            Object value1111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111);
                                            n5.b(k5Var, y6Var, 2, value1111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1112 = entry.getKey();
                                            Object value1112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1112);
                                            n5.b(k5Var, y6Var, 2, value1112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1113 = entry.getKey();
                                            Object value1113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1113);
                                            n5.b(k5Var, y6Var, 2, value1113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1114 = entry.getKey();
                                            Object value1114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1114);
                                            n5.b(k5Var, y6Var, 2, value1114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1115 = entry.getKey();
                                            Object value1115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1115);
                                            n5.b(k5Var, y6Var, 2, value1115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1116 = entry.getKey();
                                            Object value1116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1116);
                                            n5.b(k5Var, y6Var, 2, value1116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue2 + jLongValue2) ^ (jLongValue2 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1117 = entry.getKey();
                                            Object value1117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1117);
                                            n5.b(k5Var, y6Var, 2, value1117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 2:
                                    i18 = i18;
                                    it = it;
                                    i12 = k5.i(((Long) key).longValue());
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1118 = entry.getKey();
                                            Object value1118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1118);
                                            n5.b(k5Var, y6Var, 2, value1118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1119 = entry.getKey();
                                            Object value1119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1119);
                                            n5.b(k5Var, y6Var, 2, value1119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11110 = entry.getKey();
                                            Object value11110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11110);
                                            n5.b(k5Var, y6Var, 2, value11110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111 = entry.getKey();
                                            Object value11111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111);
                                            n5.b(k5Var, y6Var, 2, value11111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11112 = entry.getKey();
                                            Object value11112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11112);
                                            n5.b(k5Var, y6Var, 2, value11112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11113 = entry.getKey();
                                            Object value11113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11113);
                                            n5.b(k5Var, y6Var, 2, value11113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11114 = entry.getKey();
                                            Object value11114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11114);
                                            n5.b(k5Var, y6Var, 2, value11114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11115 = entry.getKey();
                                            Object value11115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11115);
                                            n5.b(k5Var, y6Var, 2, value11115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11116 = entry.getKey();
                                            Object value11116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11116);
                                            n5.b(k5Var, y6Var, 2, value11116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11117 = entry.getKey();
                                            Object value11117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11117);
                                            n5.b(k5Var, y6Var, 2, value11117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11118 = entry.getKey();
                                            Object value11118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11118);
                                            n5.b(k5Var, y6Var, 2, value11118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11119 = entry.getKey();
                                            Object value11119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11119);
                                            n5.b(k5Var, y6Var, 2, value11119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111110 = entry.getKey();
                                            Object value111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111110);
                                            n5.b(k5Var, y6Var, 2, value111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111 = entry.getKey();
                                            Object value111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111);
                                            n5.b(k5Var, y6Var, 2, value111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111112 = entry.getKey();
                                            Object value111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111112);
                                            n5.b(k5Var, y6Var, 2, value111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111113 = entry.getKey();
                                            Object value111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111113);
                                            n5.b(k5Var, y6Var, 2, value111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111114 = entry.getKey();
                                            Object value111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111114);
                                            n5.b(k5Var, y6Var, 2, value111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue3 + jLongValue3) ^ (jLongValue3 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111115 = entry.getKey();
                                            Object value111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111115);
                                            n5.b(k5Var, y6Var, 2, value111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 3:
                                    i18 = i18;
                                    it = it;
                                    i12 = k5.i(((Long) key).longValue());
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111116 = entry.getKey();
                                            Object value111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111116);
                                            n5.b(k5Var, y6Var, 2, value111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111117 = entry.getKey();
                                            Object value111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111117);
                                            n5.b(k5Var, y6Var, 2, value111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111118 = entry.getKey();
                                            Object value111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111118);
                                            n5.b(k5Var, y6Var, 2, value111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111119 = entry.getKey();
                                            Object value111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111119);
                                            n5.b(k5Var, y6Var, 2, value111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111110 = entry.getKey();
                                            Object value1111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111110);
                                            n5.b(k5Var, y6Var, 2, value1111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111 = entry.getKey();
                                            Object value1111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111);
                                            n5.b(k5Var, y6Var, 2, value1111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111112 = entry.getKey();
                                            Object value1111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111112);
                                            n5.b(k5Var, y6Var, 2, value1111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111113 = entry.getKey();
                                            Object value1111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111113);
                                            n5.b(k5Var, y6Var, 2, value1111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111114 = entry.getKey();
                                            Object value1111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111114);
                                            n5.b(k5Var, y6Var, 2, value1111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111115 = entry.getKey();
                                            Object value1111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111115);
                                            n5.b(k5Var, y6Var, 2, value1111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111116 = entry.getKey();
                                            Object value1111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111116);
                                            n5.b(k5Var, y6Var, 2, value1111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111117 = entry.getKey();
                                            Object value1111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111117);
                                            n5.b(k5Var, y6Var, 2, value1111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111118 = entry.getKey();
                                            Object value1111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111118);
                                            n5.b(k5Var, y6Var, 2, value1111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111119 = entry.getKey();
                                            Object value1111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111119);
                                            n5.b(k5Var, y6Var, 2, value1111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111110 = entry.getKey();
                                            Object value11111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111110);
                                            n5.b(k5Var, y6Var, 2, value11111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111 = entry.getKey();
                                            Object value11111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111);
                                            n5.b(k5Var, y6Var, 2, value11111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue4 >> 31) ^ (iIntValue4 + iIntValue4));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111112 = entry.getKey();
                                            Object value11111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111112);
                                            n5.b(k5Var, y6Var, 2, value11111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue4 + jLongValue4) ^ (jLongValue4 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111113 = entry.getKey();
                                            Object value11111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111113);
                                            n5.b(k5Var, y6Var, 2, value11111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 4:
                                    i18 = i18;
                                    it = it;
                                    i12 = k5.i(((Integer) key).intValue());
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111114 = entry.getKey();
                                            Object value11111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111114);
                                            n5.b(k5Var, y6Var, 2, value11111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111115 = entry.getKey();
                                            Object value11111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111115);
                                            n5.b(k5Var, y6Var, 2, value11111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111116 = entry.getKey();
                                            Object value11111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111116);
                                            n5.b(k5Var, y6Var, 2, value11111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111117 = entry.getKey();
                                            Object value11111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111117);
                                            n5.b(k5Var, y6Var, 2, value11111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111118 = entry.getKey();
                                            Object value11111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111118);
                                            n5.b(k5Var, y6Var, 2, value11111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111119 = entry.getKey();
                                            Object value11111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111119);
                                            n5.b(k5Var, y6Var, 2, value11111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111110 = entry.getKey();
                                            Object value111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111110);
                                            n5.b(k5Var, y6Var, 2, value111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111 = entry.getKey();
                                            Object value111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111112 = entry.getKey();
                                            Object value111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111112);
                                            n5.b(k5Var, y6Var, 2, value111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111113 = entry.getKey();
                                            Object value111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111113);
                                            n5.b(k5Var, y6Var, 2, value111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111114 = entry.getKey();
                                            Object value111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111114);
                                            n5.b(k5Var, y6Var, 2, value111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111115 = entry.getKey();
                                            Object value111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111115);
                                            n5.b(k5Var, y6Var, 2, value111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111116 = entry.getKey();
                                            Object value111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111116);
                                            n5.b(k5Var, y6Var, 2, value111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111117 = entry.getKey();
                                            Object value111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111117);
                                            n5.b(k5Var, y6Var, 2, value111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111118 = entry.getKey();
                                            Object value111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111118);
                                            n5.b(k5Var, y6Var, 2, value111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111119 = entry.getKey();
                                            Object value111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111119);
                                            n5.b(k5Var, y6Var, 2, value111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue5 >> 31) ^ (iIntValue5 + iIntValue5));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111110 = entry.getKey();
                                            Object value1111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111110);
                                            n5.b(k5Var, y6Var, 2, value1111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue5 + jLongValue5) ^ (jLongValue5 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111 = entry.getKey();
                                            Object value1111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111);
                                            n5.b(k5Var, y6Var, 2, value1111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    i12 = 8;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111112 = entry.getKey();
                                            Object value1111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111112);
                                            n5.b(k5Var, y6Var, 2, value1111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111113 = entry.getKey();
                                            Object value1111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111113);
                                            n5.b(k5Var, y6Var, 2, value1111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111114 = entry.getKey();
                                            Object value1111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111114);
                                            n5.b(k5Var, y6Var, 2, value1111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111115 = entry.getKey();
                                            Object value1111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111115);
                                            n5.b(k5Var, y6Var, 2, value1111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111116 = entry.getKey();
                                            Object value1111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111116);
                                            n5.b(k5Var, y6Var, 2, value1111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111117 = entry.getKey();
                                            Object value1111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111117);
                                            n5.b(k5Var, y6Var, 2, value1111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111118 = entry.getKey();
                                            Object value1111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111118);
                                            n5.b(k5Var, y6Var, 2, value1111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111119 = entry.getKey();
                                            Object value1111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111119);
                                            n5.b(k5Var, y6Var, 2, value1111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111110 = entry.getKey();
                                            Object value11111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111110);
                                            n5.b(k5Var, y6Var, 2, value11111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111 = entry.getKey();
                                            Object value11111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111);
                                            n5.b(k5Var, y6Var, 2, value11111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111112 = entry.getKey();
                                            Object value11111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111112);
                                            n5.b(k5Var, y6Var, 2, value11111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111113 = entry.getKey();
                                            Object value11111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111113);
                                            n5.b(k5Var, y6Var, 2, value11111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111114 = entry.getKey();
                                            Object value11111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111114);
                                            n5.b(k5Var, y6Var, 2, value11111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111115 = entry.getKey();
                                            Object value11111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111115);
                                            n5.b(k5Var, y6Var, 2, value11111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111116 = entry.getKey();
                                            Object value11111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111116);
                                            n5.b(k5Var, y6Var, 2, value11111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111117 = entry.getKey();
                                            Object value11111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111117);
                                            n5.b(k5Var, y6Var, 2, value11111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue6 >> 31) ^ (iIntValue6 + iIntValue6));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111118 = entry.getKey();
                                            Object value11111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111118);
                                            n5.b(k5Var, y6Var, 2, value11111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue6 + jLongValue6) ^ (jLongValue6 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111119 = entry.getKey();
                                            Object value11111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111119);
                                            n5.b(k5Var, y6Var, 2, value11111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    i12 = 4;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111110 = entry.getKey();
                                            Object value111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111110);
                                            n5.b(k5Var, y6Var, 2, value111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111 = entry.getKey();
                                            Object value111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111112 = entry.getKey();
                                            Object value111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111112);
                                            n5.b(k5Var, y6Var, 2, value111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111113 = entry.getKey();
                                            Object value111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111113);
                                            n5.b(k5Var, y6Var, 2, value111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111114 = entry.getKey();
                                            Object value111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111114);
                                            n5.b(k5Var, y6Var, 2, value111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111115 = entry.getKey();
                                            Object value111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111115);
                                            n5.b(k5Var, y6Var, 2, value111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111116 = entry.getKey();
                                            Object value111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111116);
                                            n5.b(k5Var, y6Var, 2, value111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111117 = entry.getKey();
                                            Object value111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111117);
                                            n5.b(k5Var, y6Var, 2, value111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111118 = entry.getKey();
                                            Object value111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111118);
                                            n5.b(k5Var, y6Var, 2, value111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111119 = entry.getKey();
                                            Object value111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111119);
                                            n5.b(k5Var, y6Var, 2, value111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111110 = entry.getKey();
                                            Object value1111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111110);
                                            n5.b(k5Var, y6Var, 2, value1111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111 = entry.getKey();
                                            Object value1111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111);
                                            n5.b(k5Var, y6Var, 2, value1111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111112 = entry.getKey();
                                            Object value1111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111112);
                                            n5.b(k5Var, y6Var, 2, value1111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111113 = entry.getKey();
                                            Object value1111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111113);
                                            n5.b(k5Var, y6Var, 2, value1111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111114 = entry.getKey();
                                            Object value1111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111114);
                                            n5.b(k5Var, y6Var, 2, value1111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111115 = entry.getKey();
                                            Object value1111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111115);
                                            n5.b(k5Var, y6Var, 2, value1111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue7 >> 31) ^ (iIntValue7 + iIntValue7));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111116 = entry.getKey();
                                            Object value1111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111116);
                                            n5.b(k5Var, y6Var, 2, value1111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue7 + jLongValue7) ^ (jLongValue7 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111117 = entry.getKey();
                                            Object value1111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111117);
                                            n5.b(k5Var, y6Var, 2, value1111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 7:
                                    i18 = i18;
                                    it = it;
                                    ((Boolean) key).getClass();
                                    i12 = i22;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111118 = entry.getKey();
                                            Object value1111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111118);
                                            n5.b(k5Var, y6Var, 2, value1111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111119 = entry.getKey();
                                            Object value1111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111119);
                                            n5.b(k5Var, y6Var, 2, value1111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111110 = entry.getKey();
                                            Object value11111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111110);
                                            n5.b(k5Var, y6Var, 2, value11111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111 = entry.getKey();
                                            Object value11111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111);
                                            n5.b(k5Var, y6Var, 2, value11111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111112 = entry.getKey();
                                            Object value11111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111112);
                                            n5.b(k5Var, y6Var, 2, value11111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111113 = entry.getKey();
                                            Object value11111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111113);
                                            n5.b(k5Var, y6Var, 2, value11111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111114 = entry.getKey();
                                            Object value11111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111114);
                                            n5.b(k5Var, y6Var, 2, value11111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111115 = entry.getKey();
                                            Object value11111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111115);
                                            n5.b(k5Var, y6Var, 2, value11111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111116 = entry.getKey();
                                            Object value11111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111116);
                                            n5.b(k5Var, y6Var, 2, value11111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111117 = entry.getKey();
                                            Object value11111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111117);
                                            n5.b(k5Var, y6Var, 2, value11111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111118 = entry.getKey();
                                            Object value11111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111118);
                                            n5.b(k5Var, y6Var, 2, value11111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111119 = entry.getKey();
                                            Object value11111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111119);
                                            n5.b(k5Var, y6Var, 2, value11111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111110 = entry.getKey();
                                            Object value111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111110);
                                            n5.b(k5Var, y6Var, 2, value111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111 = entry.getKey();
                                            Object value111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111112 = entry.getKey();
                                            Object value111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111112);
                                            n5.b(k5Var, y6Var, 2, value111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111113 = entry.getKey();
                                            Object value111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111113);
                                            n5.b(k5Var, y6Var, 2, value111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue8 >> 31) ^ (iIntValue8 + iIntValue8));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111114 = entry.getKey();
                                            Object value111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111114);
                                            n5.b(k5Var, y6Var, 2, value111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue8 + jLongValue8) ^ (jLongValue8 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111115 = entry.getKey();
                                            Object value111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111115);
                                            n5.b(k5Var, y6Var, 2, value111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 8:
                                    i18 = i18;
                                    it = it;
                                    if (key instanceof j5) {
                                        iD = ((j5) key).d();
                                        iH = k5.h(iD);
                                        i12 = iD + iH;
                                    } else {
                                        i12 = k5.g((String) key);
                                    }
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111116 = entry.getKey();
                                            Object value111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111116);
                                            n5.b(k5Var, y6Var, 2, value111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111117 = entry.getKey();
                                            Object value111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111117);
                                            n5.b(k5Var, y6Var, 2, value111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111118 = entry.getKey();
                                            Object value111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111118);
                                            n5.b(k5Var, y6Var, 2, value111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111119 = entry.getKey();
                                            Object value111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111119);
                                            n5.b(k5Var, y6Var, 2, value111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111110 = entry.getKey();
                                            Object value1111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111110);
                                            n5.b(k5Var, y6Var, 2, value1111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111 = entry.getKey();
                                            Object value1111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111112 = entry.getKey();
                                            Object value1111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111112);
                                            n5.b(k5Var, y6Var, 2, value1111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111113 = entry.getKey();
                                            Object value1111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111113);
                                            n5.b(k5Var, y6Var, 2, value1111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111114 = entry.getKey();
                                            Object value1111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111114);
                                            n5.b(k5Var, y6Var, 2, value1111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111115 = entry.getKey();
                                            Object value1111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111115);
                                            n5.b(k5Var, y6Var, 2, value1111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111116 = entry.getKey();
                                            Object value1111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111116);
                                            n5.b(k5Var, y6Var, 2, value1111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111117 = entry.getKey();
                                            Object value1111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111117);
                                            n5.b(k5Var, y6Var, 2, value1111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111118 = entry.getKey();
                                            Object value1111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111118);
                                            n5.b(k5Var, y6Var, 2, value1111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111119 = entry.getKey();
                                            Object value1111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111119);
                                            n5.b(k5Var, y6Var, 2, value1111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111110 = entry.getKey();
                                            Object value11111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111110);
                                            n5.b(k5Var, y6Var, 2, value11111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111 = entry.getKey();
                                            Object value11111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue9 >> 31) ^ (iIntValue9 + iIntValue9));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111112 = entry.getKey();
                                            Object value11111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111112);
                                            n5.b(k5Var, y6Var, 2, value11111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue9 + jLongValue9) ^ (jLongValue9 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111113 = entry.getKey();
                                            Object value11111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111113);
                                            n5.b(k5Var, y6Var, 2, value11111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 9:
                                    i18 = i18;
                                    it = it;
                                    i12 = ((f5) key).c();
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111114 = entry.getKey();
                                            Object value11111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111114);
                                            n5.b(k5Var, y6Var, 2, value11111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111115 = entry.getKey();
                                            Object value11111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111115);
                                            n5.b(k5Var, y6Var, 2, value11111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111116 = entry.getKey();
                                            Object value11111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111116);
                                            n5.b(k5Var, y6Var, 2, value11111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111117 = entry.getKey();
                                            Object value11111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111117);
                                            n5.b(k5Var, y6Var, 2, value11111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111118 = entry.getKey();
                                            Object value11111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111118);
                                            n5.b(k5Var, y6Var, 2, value11111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111119 = entry.getKey();
                                            Object value11111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111119);
                                            n5.b(k5Var, y6Var, 2, value11111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111110 = entry.getKey();
                                            Object value111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111 = entry.getKey();
                                            Object value111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111112 = entry.getKey();
                                            Object value111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111113 = entry.getKey();
                                            Object value111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111114 = entry.getKey();
                                            Object value111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111115 = entry.getKey();
                                            Object value111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111116 = entry.getKey();
                                            Object value111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111117 = entry.getKey();
                                            Object value111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111118 = entry.getKey();
                                            Object value111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111119 = entry.getKey();
                                            Object value111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue10 >> 31) ^ (iIntValue10 + iIntValue10));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111110 = entry.getKey();
                                            Object value1111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue10 + jLongValue10) ^ (jLongValue10 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111 = entry.getKey();
                                            Object value1111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 10:
                                    i18 = i18;
                                    it = it;
                                    iD = ((f5) key).c();
                                    iH = k5.h(iD);
                                    i12 = iD + iH;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111112 = entry.getKey();
                                            Object value1111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111113 = entry.getKey();
                                            Object value1111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111114 = entry.getKey();
                                            Object value1111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111115 = entry.getKey();
                                            Object value1111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111116 = entry.getKey();
                                            Object value1111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111117 = entry.getKey();
                                            Object value1111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111118 = entry.getKey();
                                            Object value1111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111119 = entry.getKey();
                                            Object value1111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111110 = entry.getKey();
                                            Object value11111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111 = entry.getKey();
                                            Object value11111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111112 = entry.getKey();
                                            Object value11111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111113 = entry.getKey();
                                            Object value11111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111114 = entry.getKey();
                                            Object value11111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111115 = entry.getKey();
                                            Object value11111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111116 = entry.getKey();
                                            Object value11111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111117 = entry.getKey();
                                            Object value11111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue11 >> 31) ^ (iIntValue11 + iIntValue11));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111118 = entry.getKey();
                                            Object value11111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue11 + jLongValue11) ^ (jLongValue11 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111119 = entry.getKey();
                                            Object value11111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 11:
                                    i18 = i18;
                                    it = it;
                                    if (key instanceof j5) {
                                        iD = ((j5) key).d();
                                        iH = k5.h(iD);
                                    } else {
                                        iD = ((byte[]) key).length;
                                        iH = k5.h(iD);
                                    }
                                    i12 = iD + iH;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111110 = entry.getKey();
                                            Object value111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111112 = entry.getKey();
                                            Object value111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111113 = entry.getKey();
                                            Object value111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111114 = entry.getKey();
                                            Object value111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111115 = entry.getKey();
                                            Object value111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111116 = entry.getKey();
                                            Object value111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111117 = entry.getKey();
                                            Object value111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111118 = entry.getKey();
                                            Object value111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111119 = entry.getKey();
                                            Object value111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue12 >> 31) ^ (iIntValue12 + iIntValue12));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue12 + jLongValue12) ^ (jLongValue12 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 12:
                                    i18 = i18;
                                    it = it;
                                    i12 = k5.h(((Integer) key).intValue());
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue13 >> 31) ^ (iIntValue13 + iIntValue13));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue13 + jLongValue13) ^ (jLongValue13 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 13:
                                    i18 = i18;
                                    it = it;
                                    i12 = k5.i(((Integer) key).intValue());
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue14 >> 31) ^ (iIntValue14 + iIntValue14));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue14 + jLongValue14) ^ (jLongValue14 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    i12 = 4;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue15 >> 31) ^ (iIntValue15 + iIntValue15));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue15 + jLongValue15) ^ (jLongValue15 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    i12 = 8;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue16 >> 31) ^ (iIntValue16 + iIntValue16));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue16 + jLongValue16) ^ (jLongValue16 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    iH2 = k5.h((iIntValue17 + iIntValue17) ^ (iIntValue17 >> 31));
                                    i18 = i18;
                                    it = it;
                                    i12 = iH2;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111116 = entry.getKey();
                                            Object value111111111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111117 = entry.getKey();
                                            Object value111111111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111118 = entry.getKey();
                                            Object value111111111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111119 = entry.getKey();
                                            Object value111111111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111110 = entry.getKey();
                                            Object value1111111111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111111 = entry.getKey();
                                            Object value1111111111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111112 = entry.getKey();
                                            Object value1111111111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111113 = entry.getKey();
                                            Object value1111111111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111114 = entry.getKey();
                                            Object value1111111111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111115 = entry.getKey();
                                            Object value1111111111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue18 >> 31) ^ (iIntValue18 + iIntValue18));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111116 = entry.getKey();
                                            Object value1111111111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue17 + jLongValue17) ^ (jLongValue17 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111117 = entry.getKey();
                                            Object value1111111111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    iH2 = k5.i((jLongValue18 + jLongValue18) ^ (jLongValue18 >> 63));
                                    i18 = i18;
                                    it = it;
                                    i12 = iH2;
                                    i13 = i12 + iH5;
                                    iH3 = k5.h(16);
                                    if (y6Var == y6Var3) {
                                        iH3 += iH3;
                                    }
                                    switch (y6Var.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111118 = entry.getKey();
                                            Object value1111111111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key1111111111111111111111111111119 = entry.getKey();
                                            Object value1111111111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key1111111111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value1111111111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 2:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111110 = entry.getKey();
                                            Object value11111111111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 3:
                                            i14 = k5.i(((Long) value).longValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111111 = entry.getKey();
                                            Object value11111111111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 4:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111112 = entry.getKey();
                                            Object value11111111111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111113 = entry.getKey();
                                            Object value11111111111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111114 = entry.getKey();
                                            Object value11111111111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i14 = i22;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111115 = entry.getKey();
                                            Object value11111111111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                                i14 = iD2 + iH4;
                                            } else {
                                                i14 = k5.g((String) value);
                                            }
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111116 = entry.getKey();
                                            Object value11111111111111111111111111111116 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111116);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111116);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 9:
                                            i14 = ((f5) value).c();
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111117 = entry.getKey();
                                            Object value11111111111111111111111111111117 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111117);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111117);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH4 = k5.h(iD2);
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111118 = entry.getKey();
                                            Object value11111111111111111111111111111118 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111118);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111118);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH4 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH4 = k5.h(iD2);
                                            }
                                            i14 = iD2 + iH4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key11111111111111111111111111111119 = entry.getKey();
                                            Object value11111111111111111111111111111119 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key11111111111111111111111111111119);
                                            n5.b(k5Var, y6Var, 2, value11111111111111111111111111111119);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 12:
                                            i14 = k5.h(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111111110 = entry.getKey();
                                            Object value111111111111111111111111111111110 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111111110);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111111110);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 13:
                                            i14 = k5.i(((Integer) value).intValue());
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111111111 = entry.getKey();
                                            Object value111111111111111111111111111111111 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111111111);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111111111);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i14 = 4;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111111112 = entry.getKey();
                                            Object value111111111111111111111111111111112 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111111112);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111111112);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i14 = 8;
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111111113 = entry.getKey();
                                            Object value111111111111111111111111111111113 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111111113);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111111113);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            i14 = k5.h((iIntValue19 >> 31) ^ (iIntValue19 + iIntValue19));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111111114 = entry.getKey();
                                            Object value111111111111111111111111111111114 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111111114);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111111114);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            i14 = k5.i((jLongValue19 + jLongValue19) ^ (jLongValue19 >> 63));
                                            k5Var.z(i14 + iH3 + i13);
                                            Object key111111111111111111111111111111115 = entry.getKey();
                                            Object value111111111111111111111111111111115 = entry.getValue();
                                            n5.b(k5Var, y6Var2, i22, key111111111111111111111111111111115);
                                            n5.b(k5Var, y6Var, 2, value111111111111111111111111111111115);
                                            i23 = 2;
                                            i18 = i18;
                                            i16 = i36;
                                            it = it;
                                            i22 = 1;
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
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.s(i19, Double.doubleToRawLongBits(((Double) v6.h(obj, j)).doubleValue()));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.q(i19, Float.floatToRawIntBits(((Float) v6.h(obj, j)).floatValue()));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.A(i19, n(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.A(i19, n(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.u(i19, k(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.s(i19, n(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.q(i19, k(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (i(i19, obj, i17)) {
                        byte bBooleanValue = ((Boolean) v6.h(obj, j)).booleanValue();
                        k5Var.k(11);
                        k5Var.n(i19 << 3);
                        byte[] bArr2 = k5Var.f15996c;
                        int i37 = k5Var.f15998e;
                        bArr2[i37] = bBooleanValue;
                        k5Var.f15998e = i37 + 1;
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (i(i19, obj, i17)) {
                        Object object4 = unsafe.getObject(obj, j);
                        if (object4 instanceof String) {
                            k5Var.z((i19 << 3) | 2);
                            k5Var.w((String) object4);
                        } else {
                            k5Var.z((i19 << 3) | 2);
                            k5Var.p((j5) object4);
                        }
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (i(i19, obj, i17)) {
                        y5Var.c(i19, unsafe.getObject(obj, j), o(i17));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (i(i19, obj, i17)) {
                        j5 j5Var3 = (j5) unsafe.getObject(obj, j);
                        k5Var.z((i19 << 3) | 2);
                        k5Var.p(j5Var3);
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.y(i19, k(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.u(i19, k(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.q(i19, k(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (i(i19, obj, i17)) {
                        k5Var.s(i19, n(j, obj));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (i(i19, obj, i17)) {
                        int iK = k(j, obj);
                        k5Var.y(i19, (iK >> 31) ^ (iK + iK));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (i(i19, obj, i17)) {
                        long jN = n(j, obj);
                        k5Var.A(i19, (jN >> 63) ^ (jN + jN));
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (i(i19, obj, i17)) {
                        Object object5 = unsafe.getObject(obj, j);
                        k5Var.x(i19, 3);
                        o(i17).d((f5) object5, y5Var);
                        k5Var.x(i19, 4);
                    }
                    i17 += 3;
                    i15 = 1048575;
                    break;
                default:
                    i17 += 3;
                    i15 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final void e(Object obj, Object obj2) {
        Object obj3;
        if (!h(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i4 = 0;
        while (true) {
            int[] iArr = this.f15930a;
            if (i4 >= iArr.length) {
                l6.o(obj, obj2);
                return;
            }
            int iM = m(i4);
            int i10 = iM & 1048575;
            int iL = l(iM);
            int i11 = iArr[i4];
            long j = i10;
            switch (iL) {
                case 0:
                    if (!u(i4, obj2)) {
                        obj3 = obj;
                    } else {
                        u6 u6Var = v6.f16128c;
                        obj3 = obj;
                        u6Var.e(obj3, j, u6Var.a(obj2, j));
                        s(i4, obj3);
                    }
                    break;
                case 1:
                    if (u(i4, obj2)) {
                        u6 u6Var2 = v6.f16128c;
                        u6Var2.f(obj, j, u6Var2.b(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (u(i4, obj2)) {
                        v6.k(obj, j, v6.f(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (u(i4, obj2)) {
                        v6.k(obj, j, v6.f(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (u(i4, obj2)) {
                        v6.j(obj, j, v6.e(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (u(i4, obj2)) {
                        v6.k(obj, j, v6.f(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (u(i4, obj2)) {
                        v6.j(obj, j, v6.e(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (u(i4, obj2)) {
                        u6 u6Var3 = v6.f16128c;
                        u6Var3.c(obj, j, u6Var3.g(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (u(i4, obj2)) {
                        v6.l(obj, j, v6.h(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    q(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (u(i4, obj2)) {
                        v6.l(obj, j, v6.h(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (u(i4, obj2)) {
                        v6.j(obj, j, v6.e(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (u(i4, obj2)) {
                        v6.j(obj, j, v6.e(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (u(i4, obj2)) {
                        v6.j(obj, j, v6.e(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (u(i4, obj2)) {
                        v6.k(obj, j, v6.f(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (u(i4, obj2)) {
                        v6.j(obj, j, v6.e(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (u(i4, obj2)) {
                        v6.k(obj, j, v6.f(obj2, j));
                        s(i4, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    q(i4, obj, obj2);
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
                    t5 t5VarZzd = (t5) v6.h(obj, j);
                    t5 t5Var = (t5) v6.h(obj2, j);
                    int size = t5VarZzd.size();
                    int size2 = t5Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((g5) t5VarZzd).f15951a) {
                            t5VarZzd = t5VarZzd.zzd(size2 + size);
                        }
                        t5VarZzd.addAll(t5Var);
                    }
                    if (size > 0) {
                        t5Var = t5VarZzd;
                    }
                    v6.l(obj, j, t5Var);
                    obj3 = obj;
                    break;
                case 50:
                    q6 q6Var = l6.f16005a;
                    a6 a6Var = (a6) v6.h(obj, j);
                    a6 a6Var2 = (a6) v6.h(obj2, j);
                    if (!a6Var2.isEmpty()) {
                        if (!a6Var.f15894a) {
                            if (a6Var.isEmpty()) {
                                a6Var = new a6();
                            } else {
                                a6 a6Var3 = new a6(a6Var);
                                a6Var3.f15894a = true;
                                a6Var = a6Var3;
                            }
                        }
                        a6Var.c();
                        if (!a6Var2.isEmpty()) {
                            a6Var.putAll(a6Var2);
                        }
                    }
                    v6.l(obj, j, a6Var);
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
                    if (i(i11, obj2, i4)) {
                        v6.l(obj, j, v6.h(obj2, j));
                        v6.j(obj, iArr[i4 + 2] & 1048575, i11);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    r(i4, obj, obj2);
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (i(i11, obj2, i4)) {
                        v6.l(obj, j, v6.h(obj2, j));
                        v6.j(obj, iArr[i4 + 2] & 1048575, i11);
                    }
                    obj3 = obj;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    r(i4, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:123:0x0355  */
    /* JADX WARN: Code duplicated, block: B:128:0x0363  */
    /* JADX WARN: Code duplicated, block: B:129:0x0374  */
    /* JADX WARN: Code duplicated, block: B:130:0x0385  */
    /* JADX WARN: Code duplicated, block: B:132:0x038e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0397  */
    /* JADX WARN: Code duplicated, block: B:135:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:136:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:138:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:140:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:141:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:142:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:143:0x03db  */
    /* JADX WARN: Code duplicated, block: B:145:0x03df  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:147:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:148:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:150:0x0405  */
    /* JADX WARN: Code duplicated, block: B:151:0x0411  */
    /* JADX WARN: Code duplicated, block: B:152:0x041c  */
    /* JADX WARN: Code duplicated, block: B:153:0x0427  */
    /* JADX WARN: Code duplicated, block: B:154:0x042e  */
    /* JADX WARN: Code duplicated, block: B:209:0x0642 A[PHI: r21 r22
      0x0642: PHI (r21v21 int) = (r21v3 int), (r21v4 int), (r21v10 int), (r21v12 int), (r21v13 int), (r21v14 int), (r21v18 int), (r21v22 int) binds: [B:264:0x07e8, B:260:0x07c8, B:243:0x074a, B:229:0x06e1, B:225:0x06c1, B:221:0x06a3, B:214:0x0663, B:208:0x0640] A[DONT_GENERATE, DONT_INLINE]
      0x0642: PHI (r22v20 int) = (r22v3 int), (r22v4 int), (r22v10 int), (r22v12 int), (r22v13 int), (r22v14 int), (r22v17 int), (r22v21 int) binds: [B:264:0x07e8, B:260:0x07c8, B:243:0x074a, B:229:0x06e1, B:225:0x06c1, B:221:0x06a3, B:214:0x0663, B:208:0x0640] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:254:0x078a A[PHI: r21 r22
      0x078a: PHI (r21v8 int) = (r21v2 int), (r21v9 int) binds: [B:268:0x0808, B:253:0x0788] A[DONT_GENERATE, DONT_INLINE]
      0x078a: PHI (r22v8 int) = (r22v2 int), (r22v9 int) binds: [B:268:0x0808, B:253:0x0788] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:340:0x035d A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final int f(f5 f5Var) {
        int i4;
        int i10;
        int iH;
        int i11;
        int iB;
        int iH2;
        int i12;
        int i13;
        int iH3;
        int size;
        int iN;
        int iH4;
        int iH5;
        int iH6;
        int iB2;
        int iW;
        int i14;
        int iD;
        int iH7;
        int i15;
        int iH8;
        int i16;
        int iD2;
        int iH9;
        int iH10;
        int i17;
        Unsafe unsafe = f15929h;
        int i18 = 1048575;
        int i19 = 1048575;
        int i20 = 0;
        int i21 = 0;
        int iV = 0;
        while (true) {
            int[] iArr = this.f15930a;
            if (i20 >= iArr.length) {
                p6 p6Var = ((q5) f5Var).zzc;
                int i22 = p6Var.f16063c;
                if (i22 == -1) {
                    p6Var.f16063c = 0;
                    i4 = 0;
                } else {
                    i4 = i22;
                }
                return i4 + iV;
            }
            int iM = m(i20);
            int iL = l(iM);
            int i23 = iArr[i20];
            int i24 = iArr[i20 + 2];
            int i25 = i24 & i18;
            int i26 = 1;
            if (iL <= 17) {
                if (i25 != i19) {
                    i21 = i25 == i18 ? 0 : unsafe.getInt(f5Var, i25);
                    i19 = i25;
                }
                i10 = 1 << (i24 >>> 20);
            } else {
                i10 = 0;
            }
            int i27 = iM & i18;
            if (iL >= o5.f16048b.f16052a) {
                o5.f16049c.getClass();
            }
            long j = i27;
            int i28 = 4;
            int i29 = 8;
            switch (iL) {
                case 0:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        iV = hc.v(i23 << 3, 8, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 1:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        iV = hc.v(i23 << 3, 4, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 2:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        long j10 = unsafe.getLong(f5Var, j);
                        iH = k5.h(i23 << 3);
                        i11 = k5.i(j10);
                        iB = i11 + iH;
                        iV += iB;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 3:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        long j11 = unsafe.getLong(f5Var, j);
                        iH = k5.h(i23 << 3);
                        i11 = k5.i(j11);
                        iB = i11 + iH;
                        iV += iB;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 4:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        long j12 = unsafe.getInt(f5Var, j);
                        iH = k5.h(i23 << 3);
                        i11 = k5.i(j12);
                        iB = i11 + iH;
                        iV += iB;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 5:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        iV = hc.v(i23 << 3, 8, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 6:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        iV = hc.v(i23 << 3, 4, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 7:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        iV = hc.v(i23 << 3, 1, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 8:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        int i30 = i23 << 3;
                        Object object = unsafe.getObject(f5Var, j);
                        if (object instanceof j5) {
                            int iH11 = k5.h(i30);
                            int iD3 = ((j5) object).d();
                            iV = hc.w(iD3, iD3, iH11, iV);
                        } else {
                            iH = k5.h(i30);
                            i11 = k5.g((String) object);
                            iB = i11 + iH;
                            iV += iB;
                        }
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 9:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        Object object2 = unsafe.getObject(f5Var, j);
                        k6 k6VarO = o(i20);
                        q6 q6Var = l6.f16005a;
                        int iH12 = k5.h(i23 << 3);
                        int iB3 = ((f5) object2).b(k6VarO);
                        iV = hc.w(iB3, iB3, iH12, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 10:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        j5 j5Var = (j5) unsafe.getObject(f5Var, j);
                        int iH13 = k5.h(i23 << 3);
                        int iD4 = j5Var.d();
                        iV = hc.w(iD4, iD4, iH13, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 11:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        iV = hc.v(unsafe.getInt(f5Var, j), k5.h(i23 << 3), iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 12:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        long j13 = unsafe.getInt(f5Var, j);
                        iH = k5.h(i23 << 3);
                        i11 = k5.i(j13);
                        iB = i11 + iH;
                        iV += iB;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 13:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        iV = hc.v(i23 << 3, 4, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 14:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        iV = hc.v(i23 << 3, 8, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 15:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        int i31 = unsafe.getInt(f5Var, j);
                        iV = hc.v((i31 >> 31) ^ (i31 + i31), k5.h(i23 << 3), iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 16:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        long j14 = unsafe.getLong(f5Var, j);
                        iH = k5.h(i23 << 3);
                        i11 = k5.i((j14 >> 63) ^ (j14 + j14));
                        iB = i11 + iH;
                        iV += iB;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 17:
                    if (v(f5Var, i20, i19, i21, i10)) {
                        f5 f5Var2 = (f5) unsafe.getObject(f5Var, j);
                        k6 k6VarO2 = o(i20);
                        q6 q6Var2 = l6.f16005a;
                        int iH14 = k5.h(i23 << 3);
                        iB = f5Var2.b(k6VarO2) + iH14 + iH14;
                        iV += iB;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 18:
                    iH2 = l6.h(i23, (List) unsafe.getObject(f5Var, j));
                    iV += iH2;
                    i19 = i19;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 19:
                    iH2 = l6.g(i23, (List) unsafe.getObject(f5Var, j));
                    iV += iH2;
                    i19 = i19;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 20:
                    i12 = i19;
                    i13 = i21;
                    List list = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var3 = l6.f16005a;
                    if (list.size() == 0) {
                        iH3 = 0;
                    } else {
                        iH3 = (k5.h(i23 << 3) * list.size()) + l6.j(list);
                    }
                    iV += iH3;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 21:
                    i12 = i19;
                    i13 = i21;
                    List list2 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var4 = l6.f16005a;
                    size = list2.size();
                    if (size == 0) {
                        iH5 = 0;
                    } else {
                        iN = l6.n(list2);
                        iH4 = k5.h(i23 << 3);
                        iH5 = (iH4 * size) + iN;
                    }
                    iV += iH5;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 22:
                    i12 = i19;
                    i13 = i21;
                    List list3 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var5 = l6.f16005a;
                    size = list3.size();
                    if (size == 0) {
                        iH5 = 0;
                    } else {
                        iN = l6.i(list3);
                        iH4 = k5.h(i23 << 3);
                        iH5 = (iH4 * size) + iN;
                    }
                    iV += iH5;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 23:
                    iH2 = l6.h(i23, (List) unsafe.getObject(f5Var, j));
                    iV += iH2;
                    i19 = i19;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 24:
                    iH2 = l6.g(i23, (List) unsafe.getObject(f5Var, j));
                    iV += iH2;
                    i19 = i19;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 25:
                    i12 = i19;
                    i13 = i21;
                    List list4 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var6 = l6.f16005a;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iH3 = 0;
                    } else {
                        iH3 = (k5.h(i23 << 3) + 1) * size2;
                    }
                    iV += iH3;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 26:
                    i12 = i19;
                    i13 = i21;
                    List list5 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var7 = l6.f16005a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iH5 = 0;
                    } else {
                        iH5 = k5.h(i23 << 3) * size3;
                        for (int i32 = 0; i32 < size3; i32++) {
                            Object obj = list5.get(i32);
                            if (obj instanceof j5) {
                                int iD5 = ((j5) obj).d();
                                iH5 = hc.v(iD5, iD5, iH5);
                            } else {
                                iH5 = k5.g((String) obj) + iH5;
                            }
                        }
                    }
                    iV += iH5;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 27:
                    i12 = i19;
                    i13 = i21;
                    List list6 = (List) unsafe.getObject(f5Var, j);
                    k6 k6VarO3 = o(i20);
                    q6 q6Var8 = l6.f16005a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iH6 = 0;
                    } else {
                        iH6 = k5.h(i23 << 3) * size4;
                        for (int i33 = 0; i33 < size4; i33++) {
                            int iB4 = ((f5) list6.get(i33)).b(k6VarO3);
                            iH6 = hc.v(iB4, iB4, iH6);
                        }
                    }
                    iV += iH6;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 28:
                    i12 = i19;
                    i13 = i21;
                    List list7 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var9 = l6.f16005a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iH5 = 0;
                    } else {
                        iH5 = k5.h(i23 << 3) * size5;
                        for (int i34 = 0; i34 < list7.size(); i34++) {
                            int iD6 = ((j5) list7.get(i34)).d();
                            iH5 = hc.v(iD6, iD6, iH5);
                        }
                    }
                    iV += iH5;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 29:
                    i12 = i19;
                    i13 = i21;
                    List list8 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var10 = l6.f16005a;
                    size = list8.size();
                    if (size == 0) {
                        iH5 = 0;
                    } else {
                        iN = l6.m(list8);
                        iH4 = k5.h(i23 << 3);
                        iH5 = (iH4 * size) + iN;
                    }
                    iV += iH5;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 30:
                    i12 = i19;
                    i13 = i21;
                    List list9 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var11 = l6.f16005a;
                    size = list9.size();
                    if (size == 0) {
                        iH5 = 0;
                    } else {
                        iN = l6.f(list9);
                        iH4 = k5.h(i23 << 3);
                        iH5 = (iH4 * size) + iN;
                    }
                    iV += iH5;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 31:
                    iH2 = l6.g(i23, (List) unsafe.getObject(f5Var, j));
                    iV += iH2;
                    i19 = i19;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 32:
                    iH2 = l6.h(i23, (List) unsafe.getObject(f5Var, j));
                    iV += iH2;
                    i19 = i19;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 33:
                    i12 = i19;
                    i13 = i21;
                    List list10 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var12 = l6.f16005a;
                    size = list10.size();
                    if (size == 0) {
                        iH5 = 0;
                    } else {
                        iN = l6.k(list10);
                        iH4 = k5.h(i23 << 3);
                        iH5 = (iH4 * size) + iN;
                    }
                    iV += iH5;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 34:
                    i12 = i19;
                    i13 = i21;
                    List list11 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var13 = l6.f16005a;
                    size = list11.size();
                    if (size == 0) {
                        iH5 = 0;
                    } else {
                        iN = l6.l(list11);
                        iH4 = k5.h(i23 << 3);
                        iH5 = (iH4 * size) + iN;
                    }
                    iV += iH5;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    i12 = i19;
                    i13 = i21;
                    List list12 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var14 = l6.f16005a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        iV = hc.w(size6, k5.h(i23 << 3), size6, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 36:
                    i12 = i19;
                    i13 = i21;
                    List list13 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var15 = l6.f16005a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        iV = hc.w(size7, k5.h(i23 << 3), size7, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 37:
                    i12 = i19;
                    i13 = i21;
                    int iJ = l6.j((List) unsafe.getObject(f5Var, j));
                    if (iJ > 0) {
                        iV = hc.w(iJ, k5.h(i23 << 3), iJ, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    i12 = i19;
                    i13 = i21;
                    int iN2 = l6.n((List) unsafe.getObject(f5Var, j));
                    if (iN2 > 0) {
                        iV = hc.w(iN2, k5.h(i23 << 3), iN2, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 39:
                    i12 = i19;
                    i13 = i21;
                    int i35 = l6.i((List) unsafe.getObject(f5Var, j));
                    if (i35 > 0) {
                        iV = hc.w(i35, k5.h(i23 << 3), i35, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 40:
                    i12 = i19;
                    i13 = i21;
                    List list14 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var16 = l6.f16005a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        iV = hc.w(size8, k5.h(i23 << 3), size8, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 41:
                    i12 = i19;
                    i13 = i21;
                    List list15 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var17 = l6.f16005a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        iV = hc.w(size9, k5.h(i23 << 3), size9, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 42:
                    i12 = i19;
                    i13 = i21;
                    List list16 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var18 = l6.f16005a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        iV = hc.w(size10, k5.h(i23 << 3), size10, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    i12 = i19;
                    i13 = i21;
                    int iM2 = l6.m((List) unsafe.getObject(f5Var, j));
                    if (iM2 > 0) {
                        iV = hc.w(iM2, k5.h(i23 << 3), iM2, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 44:
                    i12 = i19;
                    i13 = i21;
                    int iF = l6.f((List) unsafe.getObject(f5Var, j));
                    if (iF > 0) {
                        iV = hc.w(iF, k5.h(i23 << 3), iF, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 45:
                    i12 = i19;
                    i13 = i21;
                    List list17 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var19 = l6.f16005a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        iV = hc.w(size11, k5.h(i23 << 3), size11, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    i12 = i19;
                    i13 = i21;
                    List list18 = (List) unsafe.getObject(f5Var, j);
                    q6 q6Var20 = l6.f16005a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        iV = hc.w(size12, k5.h(i23 << 3), size12, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    i12 = i19;
                    i13 = i21;
                    int iK = l6.k((List) unsafe.getObject(f5Var, j));
                    if (iK > 0) {
                        iV = hc.w(iK, k5.h(i23 << 3), iK, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    i12 = i19;
                    i13 = i21;
                    int iL2 = l6.l((List) unsafe.getObject(f5Var, j));
                    if (iL2 > 0) {
                        iV = hc.w(iL2, k5.h(i23 << 3), iL2, iV);
                    }
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    i12 = i19;
                    i13 = i21;
                    List list19 = (List) unsafe.getObject(f5Var, j);
                    k6 k6VarO4 = o(i20);
                    q6 q6Var21 = l6.f16005a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        iB2 = 0;
                    } else {
                        iB2 = 0;
                        for (int i36 = 0; i36 < size13; i36++) {
                            f5 f5Var3 = (f5) list19.get(i36);
                            int iH15 = k5.h(i23 << 3);
                            iB2 += f5Var3.b(k6VarO4) + iH15 + iH15;
                        }
                    }
                    iV += iB2;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case 50:
                    int i37 = i20 / 3;
                    a6 a6Var = (a6) unsafe.getObject(f5Var, j);
                    z5 z5Var = (z5) this.f15931b[i37 + i37];
                    if (a6Var.isEmpty()) {
                        iW = 0;
                    } else {
                        iW = 0;
                        for (Map.Entry entry : a6Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            int i38 = i26;
                            p pVar = z5Var.f16169a;
                            int i39 = i28;
                            int iH16 = k5.h(i23 << 3);
                            int i40 = i29;
                            y6 y6Var = (y6) pVar.f16053a;
                            y6 y6Var2 = (y6) pVar.f16054b;
                            int i41 = n5.f16038c;
                            int iH17 = k5.h(i40);
                            int i42 = i19;
                            y6 y6Var3 = y6.f16151e;
                            if (y6Var == y6Var3) {
                                iH17 += iH17;
                            }
                            z6 z6Var = z6.f16170a;
                            int i43 = i21;
                            switch (y6Var.ordinal()) {
                                case 0:
                                    ((Double) key).getClass();
                                    i14 = i40;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i44 = i16 + iH8 + i15;
                                            iW = hc.w(i44, i44, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i45 = i16 + iH8 + i15;
                                            iW = hc.w(i45, i45, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i46 = i16 + iH8 + i15;
                                            iW = hc.w(i46, i46, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i47 = i16 + iH8 + i15;
                                            iW = hc.w(i47, i47, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i48 = i16 + iH8 + i15;
                                            iW = hc.w(i48, i48, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i49 = i16 + iH8 + i15;
                                            iW = hc.w(i49, i49, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i410 = i16 + iH8 + i15;
                                            iW = hc.w(i410, i410, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i411 = i16 + iH8 + i15;
                                            iW = hc.w(i411, i411, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i412 = i16 + iH8 + i15;
                                            iW = hc.w(i412, i412, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i413 = i16 + iH8 + i15;
                                            iW = hc.w(i413, i413, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i414 = i16 + iH8 + i15;
                                            iW = hc.w(i414, i414, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i415 = i16 + iH8 + i15;
                                            iW = hc.w(i415, i415, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i416 = i16 + iH8 + i15;
                                            iW = hc.w(i416, i416, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i417 = i16 + iH8 + i15;
                                            iW = hc.w(i417, i417, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i418 = i16 + iH8 + i15;
                                            iW = hc.w(i418, i418, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i419 = i16 + iH8 + i15;
                                            iW = hc.w(i419, i419, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue >> 31) ^ (iIntValue + iIntValue));
                                            int i4110 = i16 + iH8 + i15;
                                            iW = hc.w(i4110, i4110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue >> 63) ^ (jLongValue + jLongValue));
                                            int i4111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111, i4111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 1:
                                    ((Float) key).getClass();
                                    i14 = i39;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i4112 = i16 + iH8 + i15;
                                            iW = hc.w(i4112, i4112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i4113 = i16 + iH8 + i15;
                                            iW = hc.w(i4113, i4113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i4114 = i16 + iH8 + i15;
                                            iW = hc.w(i4114, i4114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i4115 = i16 + iH8 + i15;
                                            iW = hc.w(i4115, i4115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4116 = i16 + iH8 + i15;
                                            iW = hc.w(i4116, i4116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4117 = i16 + iH8 + i15;
                                            iW = hc.w(i4117, i4117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4118 = i16 + iH8 + i15;
                                            iW = hc.w(i4118, i4118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i4119 = i16 + iH8 + i15;
                                            iW = hc.w(i4119, i4119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i41110 = i16 + iH8 + i15;
                                            iW = hc.w(i41110, i41110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i41111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111, i41111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i41112 = i16 + iH8 + i15;
                                            iW = hc.w(i41112, i41112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i41113 = i16 + iH8 + i15;
                                            iW = hc.w(i41113, i41113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i41114 = i16 + iH8 + i15;
                                            iW = hc.w(i41114, i41114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41115 = i16 + iH8 + i15;
                                            iW = hc.w(i41115, i41115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41116 = i16 + iH8 + i15;
                                            iW = hc.w(i41116, i41116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41117 = i16 + iH8 + i15;
                                            iW = hc.w(i41117, i41117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue2 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
                                            int i41118 = i16 + iH8 + i15;
                                            iW = hc.w(i41118, i41118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue2 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
                                            int i41119 = i16 + iH8 + i15;
                                            iW = hc.w(i41119, i41119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 2:
                                    z5Var = z5Var;
                                    i14 = k5.i(((Long) key).longValue());
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i411110 = i16 + iH8 + i15;
                                            iW = hc.w(i411110, i411110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i411111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111, i411111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411112 = i16 + iH8 + i15;
                                            iW = hc.w(i411112, i411112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411113 = i16 + iH8 + i15;
                                            iW = hc.w(i411113, i411113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411114 = i16 + iH8 + i15;
                                            iW = hc.w(i411114, i411114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411115 = i16 + iH8 + i15;
                                            iW = hc.w(i411115, i411115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411116 = i16 + iH8 + i15;
                                            iW = hc.w(i411116, i411116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i411117 = i16 + iH8 + i15;
                                            iW = hc.w(i411117, i411117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i411118 = i16 + iH8 + i15;
                                            iW = hc.w(i411118, i411118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i411119 = i16 + iH8 + i15;
                                            iW = hc.w(i411119, i411119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i4111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111110, i4111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i4111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111, i4111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i4111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111112, i4111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111113, i4111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111114, i4111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111115, i4111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue3 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                                            int i4111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111116, i4111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue3 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                                            int i4111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111117, i4111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 3:
                                    z5Var = z5Var;
                                    i14 = k5.i(((Long) key).longValue());
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i4111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111118, i4111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i4111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111119, i4111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111110, i41111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111, i41111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111112, i41111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111113, i41111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111114, i41111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i41111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111115, i41111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i41111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111116, i41111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i41111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111117, i41111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i41111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111118, i41111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i41111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111119, i41111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i411111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111110, i411111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111, i411111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111112, i411111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111113, i411111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue4 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue4 >> 31) ^ (iIntValue4 + iIntValue4));
                                            int i411111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111114, i411111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue4 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue4 >> 63) ^ (jLongValue4 + jLongValue4));
                                            int i411111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111115, i411111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 4:
                                    z5Var = z5Var;
                                    i14 = k5.i(((Integer) key).intValue());
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i411111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111116, i411111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i411111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111117, i411111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111118, i411111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111119, i411111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111110, i4111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111, i4111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111112, i4111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i4111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111113, i4111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i4111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111114, i4111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i4111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111115, i4111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i4111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111116, i4111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i4111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111117, i4111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i4111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111118, i4111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111119, i4111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111110, i41111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111, i41111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue5 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue5 >> 31) ^ (iIntValue5 + iIntValue5));
                                            int i41111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111112, i41111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue5 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue5 >> 63) ^ (jLongValue5 + jLongValue5));
                                            int i41111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111113, i41111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 5:
                                    ((Long) key).getClass();
                                    i14 = i40;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i41111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111114, i41111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i41111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111115, i41111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111116, i41111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111117, i41111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111118, i41111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111119, i41111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111110, i411111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i411111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111, i411111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i411111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111112, i411111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i411111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111113, i411111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i411111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111114, i411111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i411111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111115, i411111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i411111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111116, i411111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111117, i411111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111118, i411111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111119, i411111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue6 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue6 >> 31) ^ (iIntValue6 + iIntValue6));
                                            int i4111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111110, i4111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue6 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue6 >> 63) ^ (jLongValue6 + jLongValue6));
                                            int i4111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111, i4111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 6:
                                    ((Integer) key).getClass();
                                    i14 = i39;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i4111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111112, i4111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i4111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111113, i4111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i4111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111114, i4111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i4111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111115, i4111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111116, i4111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111117, i4111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111118, i4111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i4111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111119, i4111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i41111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111110, i41111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i41111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111, i41111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i41111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111112, i41111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i41111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111113, i41111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i41111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111114, i41111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111115, i41111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111116, i41111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111117, i41111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue7 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue7 >> 31) ^ (iIntValue7 + iIntValue7));
                                            int i41111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111118, i41111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue7 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue7 >> 63) ^ (jLongValue7 + jLongValue7));
                                            int i41111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111119, i41111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 7:
                                    z5Var = z5Var;
                                    ((Boolean) key).getClass();
                                    i14 = i38;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i411111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111110, i411111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i411111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111, i411111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111112, i411111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111113, i411111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111114, i411111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111115, i411111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111116, i411111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i411111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111117, i411111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i411111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111118, i411111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i411111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111119, i411111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i4111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111110, i4111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i4111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111, i4111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i4111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111112, i4111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111113, i4111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111114, i4111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111115, i4111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue8 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue8 >> 31) ^ (iIntValue8 + iIntValue8));
                                            int i4111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111116, i4111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue8 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue8 >> 63) ^ (jLongValue8 + jLongValue8));
                                            int i4111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111117, i4111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 8:
                                    z5Var = z5Var;
                                    if (key instanceof j5) {
                                        iD = ((j5) key).d();
                                        iH7 = k5.h(iD);
                                        i14 = iD + iH7;
                                    } else {
                                        i14 = k5.g((String) key);
                                    }
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i4111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111118, i4111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i4111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111119, i4111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111110, i41111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111, i41111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111112, i41111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111113, i41111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111114, i41111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i41111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111115, i41111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i41111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111116, i41111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i41111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111117, i41111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i41111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111118, i41111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i41111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111119, i41111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i411111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111110, i411111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111, i411111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111112, i411111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111113, i411111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue9 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue9 >> 31) ^ (iIntValue9 + iIntValue9));
                                            int i411111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111114, i411111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue9 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue9 >> 63) ^ (jLongValue9 + jLongValue9));
                                            int i411111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111115, i411111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 9:
                                    z5Var = z5Var;
                                    i14 = ((f5) key).c();
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i411111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111116, i411111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i411111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111117, i411111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111118, i411111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111119, i411111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111110, i4111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111, i4111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111112, i4111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i4111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111113, i4111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i4111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111114, i4111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i4111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111115, i4111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i4111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111116, i4111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i4111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111117, i4111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i4111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111118, i4111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111119, i4111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111110, i41111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111, i41111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue10 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue10 >> 31) ^ (iIntValue10 + iIntValue10));
                                            int i41111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111112, i41111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue10 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue10 >> 63) ^ (jLongValue10 + jLongValue10));
                                            int i41111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111113, i41111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 10:
                                    z5Var = z5Var;
                                    iD = ((f5) key).c();
                                    iH7 = k5.h(iD);
                                    i14 = iD + iH7;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111114, i41111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i41111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111115, i41111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111116, i41111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111117, i41111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111118, i41111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111119, i41111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111110, i411111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i411111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111, i411111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i411111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111112, i411111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i411111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111113, i411111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i411111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111114, i411111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i411111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111115, i411111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i411111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111116, i411111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111117, i411111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111118, i411111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111119, i411111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue11 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue11 >> 31) ^ (iIntValue11 + iIntValue11));
                                            int i4111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111110, i4111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue11 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue11 >> 63) ^ (jLongValue11 + jLongValue11));
                                            int i4111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111, i4111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 11:
                                    z5Var = z5Var;
                                    if (key instanceof j5) {
                                        iD = ((j5) key).d();
                                        iH7 = k5.h(iD);
                                    } else {
                                        iD = ((byte[]) key).length;
                                        iH7 = k5.h(iD);
                                    }
                                    i14 = iD + iH7;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111112, i4111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111113, i4111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i4111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111114, i4111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i4111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111115, i4111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111116, i4111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111117, i4111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111118, i4111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i4111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111119, i4111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i41111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111110, i41111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i41111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111, i41111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i41111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111112, i41111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i41111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111113, i41111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i41111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111114, i41111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111115, i41111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111116, i41111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111117, i41111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue12 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue12 >> 31) ^ (iIntValue12 + iIntValue12));
                                            int i41111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111118, i41111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue12 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue12 >> 63) ^ (jLongValue12 + jLongValue12));
                                            int i41111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111119, i41111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 12:
                                    z5Var = z5Var;
                                    i14 = k5.h(((Integer) key).intValue());
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i411111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111110, i411111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111, i411111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111112, i411111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111113, i411111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111114, i411111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111115, i411111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111116, i411111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i411111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111117, i411111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i411111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111118, i411111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i411111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111119, i411111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i4111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111110, i4111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i4111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111, i4111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i4111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111112, i4111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111113, i4111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111114, i4111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111115, i4111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue13 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue13 >> 31) ^ (iIntValue13 + iIntValue13));
                                            int i4111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111116, i4111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue13 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue13 >> 63) ^ (jLongValue13 + jLongValue13));
                                            int i4111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111117, i4111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 13:
                                    z5Var = z5Var;
                                    i14 = k5.i(((Integer) key).intValue());
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111118, i4111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111119, i4111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111110, i41111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111, i41111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111112, i41111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111113, i41111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111114, i41111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i41111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111115, i41111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i41111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111116, i41111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i41111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111117, i41111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i41111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111118, i41111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i41111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111119, i41111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i411111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111110, i411111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111, i411111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111112, i411111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111113, i411111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue14 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue14 >> 31) ^ (iIntValue14 + iIntValue14));
                                            int i411111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111114, i411111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue14 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue14 >> 63) ^ (jLongValue14 + jLongValue14));
                                            int i411111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111115, i411111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 14:
                                    ((Integer) key).getClass();
                                    i14 = i39;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i411111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111116, i411111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111117, i411111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111118, i411111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111119, i411111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111110, i4111111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111, i4111111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111112, i4111111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i4111111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111113, i4111111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i4111111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111114, i4111111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i4111111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111115, i4111111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i4111111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111116, i4111111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i4111111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111117, i4111111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i4111111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111118, i4111111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111119, i4111111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111110, i41111111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111, i41111111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue15 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue15 >> 31) ^ (iIntValue15 + iIntValue15));
                                            int i41111111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111112, i41111111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue15 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue15 >> 63) ^ (jLongValue15 + jLongValue15));
                                            int i41111111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111113, i41111111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 15:
                                    ((Long) key).getClass();
                                    i14 = i40;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111114, i41111111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i41111111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111115, i41111111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111116, i41111111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i41111111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111117, i41111111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111118, i41111111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111119, i41111111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111110, i411111111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i411111111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111, i411111111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i411111111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111112, i411111111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i411111111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111113, i411111111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i411111111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111114, i411111111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i411111111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111115, i411111111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i411111111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111116, i411111111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111117, i411111111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111118, i411111111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111119, i411111111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue16 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue16 >> 31) ^ (iIntValue16 + iIntValue16));
                                            int i4111111111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111110, i4111111111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue16 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue16 >> 63) ^ (jLongValue16 + jLongValue16));
                                            int i4111111111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111, i4111111111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 16:
                                    int iIntValue17 = ((Integer) key).intValue();
                                    i14 = k5.h((iIntValue17 >> 31) ^ (iIntValue17 + iIntValue17));
                                    z5Var = z5Var;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111112, i4111111111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111113, i4111111111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i4111111111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111114, i4111111111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i4111111111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111115, i4111111111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111116, i4111111111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111117, i4111111111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111118, i4111111111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i4111111111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111119, i4111111111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i41111111111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111110, i41111111111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i41111111111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111111, i41111111111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i41111111111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111112, i41111111111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i41111111111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111113, i41111111111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i41111111111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111114, i41111111111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i41111111111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111115, i41111111111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i41111111111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111116, i41111111111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i41111111111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111117, i41111111111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue18 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue18 >> 31) ^ (iIntValue18 + iIntValue18));
                                            int i41111111111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111118, i41111111111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue17 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue17 >> 63) ^ (jLongValue17 + jLongValue17));
                                            int i41111111111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i41111111111111111111111111111119, i41111111111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        default:
                                            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                                    }
                                    break;
                                case 17:
                                    long jLongValue18 = ((Long) key).longValue();
                                    i14 = k5.i((jLongValue18 + jLongValue18) ^ (jLongValue18 >> 63));
                                    z5Var = z5Var;
                                    i15 = i14 + iH17;
                                    iH8 = k5.h(16);
                                    if (y6Var2 == y6Var3) {
                                        iH8 += iH8;
                                    }
                                    switch (y6Var2.ordinal()) {
                                        case 0:
                                            ((Double) value).getClass();
                                            i16 = i40;
                                            int i411111111111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111110, i411111111111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 1:
                                            ((Float) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111111, i411111111111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 2:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111112, i411111111111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 3:
                                            i16 = k5.i(((Long) value).longValue());
                                            int i411111111111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111113, i411111111111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 4:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i411111111111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111114, i411111111111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 5:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i411111111111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111115, i411111111111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 6:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i411111111111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111116, i411111111111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 7:
                                            ((Boolean) value).getClass();
                                            i16 = i38;
                                            int i411111111111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111117, i411111111111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 8:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                                i16 = iD2 + iH9;
                                            } else {
                                                i16 = k5.g((String) value);
                                            }
                                            int i411111111111111111111111111111118 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111118, i411111111111111111111111111111118, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 9:
                                            i16 = ((f5) value).c();
                                            int i411111111111111111111111111111119 = i16 + iH8 + i15;
                                            iW = hc.w(i411111111111111111111111111111119, i411111111111111111111111111111119, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 10:
                                            iD2 = ((f5) value).c();
                                            iH9 = k5.h(iD2);
                                            i16 = iD2 + iH9;
                                            int i4111111111111111111111111111111110 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111110, i4111111111111111111111111111111110, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 11:
                                            if (value instanceof j5) {
                                                iD2 = ((j5) value).d();
                                                iH9 = k5.h(iD2);
                                            } else {
                                                iD2 = ((byte[]) value).length;
                                                iH9 = k5.h(iD2);
                                            }
                                            i16 = iD2 + iH9;
                                            int i4111111111111111111111111111111111 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111111, i4111111111111111111111111111111111, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 12:
                                            i16 = k5.h(((Integer) value).intValue());
                                            int i4111111111111111111111111111111112 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111112, i4111111111111111111111111111111112, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 13:
                                            i16 = k5.i(((Integer) value).intValue());
                                            int i4111111111111111111111111111111113 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111113, i4111111111111111111111111111111113, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 14:
                                            ((Integer) value).getClass();
                                            i16 = i39;
                                            int i4111111111111111111111111111111114 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111114, i4111111111111111111111111111111114, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 15:
                                            ((Long) value).getClass();
                                            i16 = i40;
                                            int i4111111111111111111111111111111115 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111115, i4111111111111111111111111111111115, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 16:
                                            int iIntValue19 = ((Integer) value).intValue();
                                            i16 = k5.h((iIntValue19 >> 31) ^ (iIntValue19 + iIntValue19));
                                            int i4111111111111111111111111111111116 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111116, i4111111111111111111111111111111116, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
                                            break;
                                        case 17:
                                            long jLongValue19 = ((Long) value).longValue();
                                            i16 = k5.i((jLongValue19 >> 63) ^ (jLongValue19 + jLongValue19));
                                            int i4111111111111111111111111111111117 = i16 + iH8 + i15;
                                            iW = hc.w(i4111111111111111111111111111111117, i4111111111111111111111111111111117, iH16, iW);
                                            i26 = i38;
                                            i29 = i40;
                                            i28 = i39;
                                            i19 = i42;
                                            i21 = i43;
                                            z5Var = z5Var;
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
                    i12 = i19;
                    i13 = i21;
                    iV += iW;
                    i19 = i12;
                    i21 = i13;
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (i(i23, f5Var, i20)) {
                        iV = hc.v(i23 << 3, 8, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (i(i23, f5Var, i20)) {
                        iV = hc.v(i23 << 3, 4, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (i(i23, f5Var, i20)) {
                        long jN = n(j, f5Var);
                        iH10 = k5.h(i23 << 3);
                        i17 = k5.i(jN);
                        iV += i17 + iH10;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (i(i23, f5Var, i20)) {
                        long jN2 = n(j, f5Var);
                        iH10 = k5.h(i23 << 3);
                        i17 = k5.i(jN2);
                        iV += i17 + iH10;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (i(i23, f5Var, i20)) {
                        long jK = k(j, f5Var);
                        iH10 = k5.h(i23 << 3);
                        i17 = k5.i(jK);
                        iV += i17 + iH10;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (i(i23, f5Var, i20)) {
                        iV = hc.v(i23 << 3, 8, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (i(i23, f5Var, i20)) {
                        iV = hc.v(i23 << 3, 4, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (i(i23, f5Var, i20)) {
                        iV = hc.v(i23 << 3, 1, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (i(i23, f5Var, i20)) {
                        int i50 = i23 << 3;
                        Object object3 = unsafe.getObject(f5Var, j);
                        if (object3 instanceof j5) {
                            int iH18 = k5.h(i50);
                            int iD7 = ((j5) object3).d();
                            iV = hc.w(iD7, iD7, iH18, iV);
                        } else {
                            iH10 = k5.h(i50);
                            i17 = k5.g((String) object3);
                            iV += i17 + iH10;
                        }
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (i(i23, f5Var, i20)) {
                        Object object4 = unsafe.getObject(f5Var, j);
                        k6 k6VarO5 = o(i20);
                        q6 q6Var22 = l6.f16005a;
                        int iH19 = k5.h(i23 << 3);
                        int iB5 = ((f5) object4).b(k6VarO5);
                        iV = hc.w(iB5, iB5, iH19, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (i(i23, f5Var, i20)) {
                        j5 j5Var2 = (j5) unsafe.getObject(f5Var, j);
                        int iH20 = k5.h(i23 << 3);
                        int iD8 = j5Var2.d();
                        iV = hc.w(iD8, iD8, iH20, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (i(i23, f5Var, i20)) {
                        iV = hc.v(k(j, f5Var), k5.h(i23 << 3), iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (i(i23, f5Var, i20)) {
                        long jK2 = k(j, f5Var);
                        iH10 = k5.h(i23 << 3);
                        i17 = k5.i(jK2);
                        iV += i17 + iH10;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (i(i23, f5Var, i20)) {
                        iV = hc.v(i23 << 3, 4, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (i(i23, f5Var, i20)) {
                        iV = hc.v(i23 << 3, 8, iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (i(i23, f5Var, i20)) {
                        int iK2 = k(j, f5Var);
                        iV = hc.v((iK2 >> 31) ^ (iK2 + iK2), k5.h(i23 << 3), iV);
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (i(i23, f5Var, i20)) {
                        long jN3 = n(j, f5Var);
                        iH10 = k5.h(i23 << 3);
                        i17 = k5.i((jN3 >> 63) ^ (jN3 + jN3));
                        iV += i17 + iH10;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (i(i23, f5Var, i20)) {
                        f5 f5Var4 = (f5) unsafe.getObject(f5Var, j);
                        k6 k6VarO6 = o(i20);
                        q6 q6Var23 = l6.f16005a;
                        int iH21 = k5.h(i23 << 3);
                        iB = f5Var4.b(k6VarO6) + iH21 + iH21;
                        iV += iB;
                    }
                    i20 += 3;
                    i18 = 1048575;
                    break;
                default:
                    i20 += 3;
                    i18 = 1048575;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final boolean g(Object obj) {
        int i4;
        int i10;
        int i11 = 0;
        int i12 = 0;
        int i13 = 1048575;
        while (i12 < this.f15934e) {
            int i14 = this.f15933d[i12];
            int[] iArr = this.f15930a;
            int i15 = iArr[i14];
            int iM = m(i14);
            int i16 = iArr[i14 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i13) {
                if (i17 != 1048575) {
                    i11 = f15929h.getInt(obj, i17);
                }
                i10 = i11;
                i4 = i17;
            } else {
                int i19 = i11;
                i4 = i13;
                i10 = i19;
            }
            if ((268435456 & iM) == 0 || v(obj, i14, i4, i10, i18)) {
                int iL = l(iM);
                if (iL != 9 && iL != 17) {
                    if (iL != 27) {
                        if (iL == 60 || iL == 68) {
                            if (!i(i15, obj, i14) || o(i14).g(v6.h(obj, iM & 1048575))) {
                                i12++;
                                i13 = i4;
                                i11 = i10;
                            }
                        } else if (iL != 49) {
                            if (iL != 50) {
                                continue;
                            } else {
                                a6 a6Var = (a6) v6.h(obj, iM & 1048575);
                                if (a6Var.isEmpty()) {
                                    continue;
                                } else {
                                    int i20 = i14 / 3;
                                    if (((y6) ((z5) this.f15931b[i20 + i20]).f16169a.f16054b).f16153a == z6.E) {
                                        k6 k6VarA = null;
                                        for (Object obj2 : a6Var.values()) {
                                            if (k6VarA == null) {
                                                k6VarA = h6.f15962c.a(obj2.getClass());
                                            }
                                            if (!k6VarA.g(obj2)) {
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
                    List list = (List) v6.h(obj, iM & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        k6 k6VarO = o(i14);
                        for (int i21 = 0; i21 < list.size(); i21++) {
                            if (k6VarO.g(list.get(i21))) {
                            }
                        }
                    }
                    i12++;
                    i13 = i4;
                    i11 = i10;
                } else if (!v(obj, i14, i4, i10, i18) || o(i14).g(v6.h(obj, iM & 1048575))) {
                    i12++;
                    i13 = i4;
                    i11 = i10;
                }
            }
            return false;
        }
        return true;
    }

    public final boolean i(int i4, Object obj, int i10) {
        return v6.e(obj, (long) (this.f15930a[i10 + 2] & 1048575)) == i4;
    }

    public final int m(int i4) {
        return this.f15930a[i4 + 1];
    }

    public final k6 o(int i4) {
        int i10 = i4 / 3;
        int i11 = i10 + i10;
        Object[] objArr = this.f15931b;
        k6 k6Var = (k6) objArr[i11];
        if (k6Var != null) {
            return k6Var;
        }
        k6 k6VarA = h6.f15962c.a((Class) objArr[i11 + 1]);
        objArr[i11] = k6VarA;
        return k6VarA;
    }

    public final void q(int i4, Object obj, Object obj2) {
        if (u(i4, obj2)) {
            int iM = m(i4) & 1048575;
            Unsafe unsafe = f15929h;
            long j = iM;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f15930a[i4] + " is present but null: " + obj2.toString());
            }
            k6 k6VarO = o(i4);
            if (!u(i4, obj)) {
                if (h(object)) {
                    q5 q5VarZzc = k6VarO.zzc();
                    k6VarO.e(q5VarZzc, object);
                    unsafe.putObject(obj, j, q5VarZzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                s(i4, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!h(object2)) {
                q5 q5VarZzc2 = k6VarO.zzc();
                k6VarO.e(q5VarZzc2, object2);
                unsafe.putObject(obj, j, q5VarZzc2);
                object2 = q5VarZzc2;
            }
            k6VarO.e(object2, object);
        }
    }

    public final void r(int i4, Object obj, Object obj2) {
        int[] iArr = this.f15930a;
        int i10 = iArr[i4];
        if (i(i10, obj2, i4)) {
            int iM = m(i4) & 1048575;
            Unsafe unsafe = f15929h;
            long j = iM;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i4] + " is present but null: " + obj2.toString());
            }
            k6 k6VarO = o(i4);
            if (!i(i10, obj, i4)) {
                if (h(object)) {
                    q5 q5VarZzc = k6VarO.zzc();
                    k6VarO.e(q5VarZzc, object);
                    unsafe.putObject(obj, j, q5VarZzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                v6.j(obj, iArr[i4 + 2] & 1048575, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!h(object2)) {
                q5 q5VarZzc2 = k6VarO.zzc();
                k6VarO.e(q5VarZzc2, object2);
                unsafe.putObject(obj, j, q5VarZzc2);
                object2 = q5VarZzc2;
            }
            k6VarO.e(object2, object);
        }
    }

    public final void s(int i4, Object obj) {
        int i10 = this.f15930a[i4 + 2];
        long j = 1048575 & i10;
        if (j == 1048575) {
            return;
        }
        v6.j(obj, j, (1 << (i10 >>> 20)) | v6.e(obj, j));
    }

    public final boolean t(q5 q5Var, q5 q5Var2, int i4) {
        return u(i4, q5Var) == u(i4, q5Var2);
    }

    public final boolean u(int i4, Object obj) {
        int i10 = this.f15930a[i4 + 2];
        long j = i10 & 1048575;
        if (j == 1048575) {
            int iM = m(i4);
            long j10 = iM & 1048575;
            switch (l(iM)) {
                case 0:
                    if (Double.doubleToRawLongBits(v6.f16128c.a(obj, j10)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(v6.f16128c.b(obj, j10)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (v6.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (v6.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (v6.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (v6.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (v6.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return v6.f16128c.g(obj, j10);
                case 8:
                    Object objH = v6.h(obj, j10);
                    if (objH instanceof String) {
                        if (((String) objH).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(objH instanceof j5)) {
                            throw new IllegalArgumentException();
                        }
                        if (j5.f15981c.equals(objH)) {
                            return false;
                        }
                    }
                case 9:
                    if (v6.h(obj, j10) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (j5.f15981c.equals(v6.h(obj, j10))) {
                        return false;
                    }
                    break;
                case 11:
                    if (v6.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (v6.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (v6.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (v6.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (v6.e(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (v6.f(obj, j10) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (v6.h(obj, j10) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i10 >>> 20)) & v6.e(obj, j)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean v(Object obj, int i4, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return u(i4, obj);
        }
        return (i11 & i12) != 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.k6
    public final q5 zzc() {
        return (q5) ((q5) this.f15932c).f(4);
    }
}
