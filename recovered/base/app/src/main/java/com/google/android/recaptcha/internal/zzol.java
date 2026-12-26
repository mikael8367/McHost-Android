package com.google.android.recaptcha.internal;

import com.google.android.gms.internal.ads.hc;
import com.google.protobuf.CodedOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzol<T> implements zzow<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzps.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzoi zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzpl zzm;
    private final zzmp zzn;

    private zzol(int[] iArr, Object[] objArr, int i4, int i10, zzoi zzoiVar, boolean z2, int[] iArr2, int i11, int i12, zzoo zzooVar, zznv zznvVar, zzpl zzplVar, zzmp zzmpVar, zzod zzodVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i4;
        this.zzf = i10;
        this.zzi = zzoiVar instanceof zznd;
        boolean z8 = false;
        if (zzmpVar != null && (zzoiVar instanceof zzna)) {
            z8 = true;
        }
        this.zzh = z8;
        this.zzj = iArr2;
        this.zzk = i11;
        this.zzl = i12;
        this.zzm = zzplVar;
        this.zzn = zzmpVar;
        this.zzg = zzoiVar;
    }

    private final Object zzA(Object obj, int i4) {
        zzow zzowVarZzx = zzx(i4);
        int iZzu = zzu(i4) & 1048575;
        if (!zzN(obj, i4)) {
            return zzowVarZzx.zze();
        }
        Object object = zzb.getObject(obj, iZzu);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzowVarZzx.zze();
        if (object != null) {
            zzowVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzB(Object obj, int i4, int i10) {
        zzow zzowVarZzx = zzx(i10);
        if (!zzR(obj, i4, i10)) {
            return zzowVarZzx.zze();
        }
        Object object = zzb.getObject(obj, zzu(i10) & 1048575);
        if (zzQ(object)) {
            return object;
        }
        Object objZze = zzowVarZzx.zze();
        if (object != null) {
            zzowVarZzx.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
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
            throw new RuntimeException(sbL.toString());
        }
    }

    private static void zzD(Object obj) {
        if (!zzQ(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void zzE(Object obj, Object obj2, int i4) {
        if (zzN(obj2, i4)) {
            int iZzu = zzu(i4) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i4] + " is present but null: " + obj2.toString());
            }
            zzow zzowVarZzx = zzx(i4);
            if (!zzN(obj, i4)) {
                if (zzQ(object)) {
                    Object objZze = zzowVarZzx.zze();
                    zzowVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzH(obj, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzowVarZzx.zze();
                zzowVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzowVarZzx.zzg(object2, object);
        }
    }

    private final void zzF(Object obj, Object obj2, int i4) {
        int i10 = this.zzc[i4];
        if (zzR(obj2, i10, i4)) {
            int iZzu = zzu(i4) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzu;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i4] + " is present but null: " + obj2.toString());
            }
            zzow zzowVarZzx = zzx(i4);
            if (!zzR(obj, i10, i4)) {
                if (zzQ(object)) {
                    Object objZze = zzowVarZzx.zze();
                    zzowVarZzx.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzI(obj, i10, i4);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzQ(object2)) {
                Object objZze2 = zzowVarZzx.zze();
                zzowVarZzx.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzowVarZzx.zzg(object2, object);
        }
    }

    private final void zzG(Object obj, int i4, zzov zzovVar) {
        long j = i4 & 1048575;
        if (zzM(i4)) {
            zzps.zzs(obj, j, zzovVar.zzs());
        } else if (this.zzi) {
            zzps.zzs(obj, j, zzovVar.zzr());
        } else {
            zzps.zzs(obj, j, zzovVar.zzp());
        }
    }

    private final void zzH(Object obj, int i4) {
        int iZzr = zzr(i4);
        long j = 1048575 & iZzr;
        if (j == 1048575) {
            return;
        }
        zzps.zzq(obj, j, (1 << (iZzr >>> 20)) | zzps.zzc(obj, j));
    }

    private final void zzI(Object obj, int i4, int i10) {
        zzps.zzq(obj, zzr(i10) & 1048575, i4);
    }

    private final void zzJ(Object obj, int i4, Object obj2) {
        zzb.putObject(obj, zzu(i4) & 1048575, obj2);
        zzH(obj, i4);
    }

    private final void zzK(Object obj, int i4, int i10, Object obj2) {
        zzb.putObject(obj, zzu(i10) & 1048575, obj2);
        zzI(obj, i4, i10);
    }

    private final boolean zzL(Object obj, Object obj2, int i4) {
        return zzN(obj, i4) == zzN(obj2, i4);
    }

    private static boolean zzM(int i4) {
        return (i4 & 536870912) != 0;
    }

    private final boolean zzN(Object obj, int i4) {
        int iZzr = zzr(i4);
        long j = iZzr & 1048575;
        if (j != 1048575) {
            return (zzps.zzc(obj, j) & (1 << (iZzr >>> 20))) != 0;
        }
        int iZzu = zzu(i4);
        long j10 = iZzu & 1048575;
        switch (zzt(iZzu)) {
            case 0:
                return Double.doubleToRawLongBits(zzps.zza(obj, j10)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzps.zzb(obj, j10)) != 0;
            case 2:
                return zzps.zzd(obj, j10) != 0;
            case 3:
                return zzps.zzd(obj, j10) != 0;
            case 4:
                return zzps.zzc(obj, j10) != 0;
            case 5:
                return zzps.zzd(obj, j10) != 0;
            case 6:
                return zzps.zzc(obj, j10) != 0;
            case 7:
                return zzps.zzw(obj, j10);
            case 8:
                Object objZzf = zzps.zzf(obj, j10);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzle) {
                    return !zzle.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzps.zzf(obj, j10) != null;
            case 10:
                return !zzle.zzb.equals(zzps.zzf(obj, j10));
            case 11:
                return zzps.zzc(obj, j10) != 0;
            case 12:
                return zzps.zzc(obj, j10) != 0;
            case 13:
                return zzps.zzc(obj, j10) != 0;
            case 14:
                return zzps.zzd(obj, j10) != 0;
            case 15:
                return zzps.zzc(obj, j10) != 0;
            case 16:
                return zzps.zzd(obj, j10) != 0;
            case 17:
                return zzps.zzf(obj, j10) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzO(Object obj, int i4, int i10, int i11, int i12) {
        if (i10 == 1048575) {
            return zzN(obj, i4);
        }
        return (i11 & i12) != 0;
    }

    private static boolean zzP(Object obj, int i4, zzow zzowVar) {
        return zzowVar.zzl(zzps.zzf(obj, i4 & 1048575));
    }

    private static boolean zzQ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zznd) {
            return ((zznd) obj).zzL();
        }
        return true;
    }

    private final boolean zzR(Object obj, int i4, int i10) {
        return zzps.zzc(obj, (long) (zzr(i10) & 1048575)) == i4;
    }

    private static boolean zzS(Object obj, long j) {
        return ((Boolean) zzps.zzf(obj, j)).booleanValue();
    }

    private static final void zzT(int i4, Object obj, zzpy zzpyVar) {
        if (obj instanceof String) {
            zzpyVar.zzG(i4, (String) obj);
        } else {
            zzpyVar.zzd(i4, (zzle) obj);
        }
    }

    public static zzpm zzd(Object obj) {
        zznd zzndVar = (zznd) obj;
        zzpm zzpmVar = zzndVar.zzc;
        if (zzpmVar != zzpm.zzc()) {
            return zzpmVar;
        }
        zzpm zzpmVarZzf = zzpm.zzf();
        zzndVar.zzc = zzpmVarZzf;
        return zzpmVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:187:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03e2  */
    public static zzol zzm(Class cls, zzof zzofVar, zzoo zzooVar, zznv zznvVar, zzpl zzplVar, zzmp zzmpVar, zzod zzodVar) {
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
        zzou zzouVar;
        int i25;
        Object[] objArr;
        int i26;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        char c10;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        Field fieldZzC;
        char cCharAt9;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        Field fieldZzC2;
        Field fieldZzC3;
        int i38;
        char cCharAt10;
        int i39;
        int i40;
        char cCharAt11;
        int i41;
        char cCharAt12;
        int i42;
        char cCharAt13;
        if (!(zzofVar instanceof zzou)) {
            throw null;
        }
        zzou zzouVar2 = (zzou) zzofVar;
        String strZzd = zzouVar2.zzd();
        int length = strZzd.length();
        char c11 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i43 = 1;
            while (true) {
                i4 = i43 + 1;
                if (strZzd.charAt(i43) < 55296) {
                    break;
                }
                i43 = i4;
            }
        } else {
            i4 = 1;
        }
        int i44 = i4 + 1;
        int iCharAt2 = strZzd.charAt(i4);
        if (iCharAt2 >= 55296) {
            int i45 = iCharAt2 & 8191;
            int i46 = 13;
            while (true) {
                i42 = i44 + 1;
                cCharAt13 = strZzd.charAt(i44);
                if (cCharAt13 < 55296) {
                    break;
                }
                i45 |= (cCharAt13 & 8191) << i46;
                i46 += 13;
                i44 = i42;
            }
            iCharAt2 = i45 | (cCharAt13 << i46);
            i44 = i42;
        }
        if (iCharAt2 == 0) {
            i11 = 0;
            i14 = 0;
            iCharAt = 0;
            i10 = 0;
            i12 = 0;
            i13 = 0;
            iArr = zza;
            i15 = 0;
        } else {
            int i47 = i44 + 1;
            int iCharAt3 = strZzd.charAt(i44);
            if (iCharAt3 >= 55296) {
                int i48 = iCharAt3 & 8191;
                int i49 = 13;
                while (true) {
                    i23 = i47 + 1;
                    cCharAt8 = strZzd.charAt(i47);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt8 & 8191) << i49;
                    i49 += 13;
                    i47 = i23;
                }
                iCharAt3 = i48 | (cCharAt8 << i49);
                i47 = i23;
            }
            int i50 = i47 + 1;
            int iCharAt4 = strZzd.charAt(i47);
            if (iCharAt4 >= 55296) {
                int i51 = iCharAt4 & 8191;
                int i52 = 13;
                while (true) {
                    i22 = i50 + 1;
                    cCharAt7 = strZzd.charAt(i50);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt7 & 8191) << i52;
                    i52 += 13;
                    i50 = i22;
                }
                iCharAt4 = i51 | (cCharAt7 << i52);
                i50 = i22;
            }
            int i53 = i50 + 1;
            int iCharAt5 = strZzd.charAt(i50);
            if (iCharAt5 >= 55296) {
                int i54 = iCharAt5 & 8191;
                int i55 = 13;
                while (true) {
                    i21 = i53 + 1;
                    cCharAt6 = strZzd.charAt(i53);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt6 & 8191) << i55;
                    i55 += 13;
                    i53 = i21;
                }
                iCharAt5 = i54 | (cCharAt6 << i55);
                i53 = i21;
            }
            int i56 = i53 + 1;
            int iCharAt6 = strZzd.charAt(i53);
            if (iCharAt6 >= 55296) {
                int i57 = iCharAt6 & 8191;
                int i58 = 13;
                while (true) {
                    i20 = i56 + 1;
                    cCharAt5 = strZzd.charAt(i56);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt5 & 8191) << i58;
                    i58 += 13;
                    i56 = i20;
                }
                iCharAt6 = i57 | (cCharAt5 << i58);
                i56 = i20;
            }
            int i59 = i56 + 1;
            iCharAt = strZzd.charAt(i56);
            if (iCharAt >= 55296) {
                int i60 = iCharAt & 8191;
                int i61 = 13;
                while (true) {
                    i19 = i59 + 1;
                    cCharAt4 = strZzd.charAt(i59);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt4 & 8191) << i61;
                    i61 += 13;
                    i59 = i19;
                }
                iCharAt = i60 | (cCharAt4 << i61);
                i59 = i19;
            }
            int i62 = i59 + 1;
            int iCharAt7 = strZzd.charAt(i59);
            if (iCharAt7 >= 55296) {
                int i63 = iCharAt7 & 8191;
                int i64 = 13;
                while (true) {
                    i18 = i62 + 1;
                    cCharAt3 = strZzd.charAt(i62);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i63 |= (cCharAt3 & 8191) << i64;
                    i64 += 13;
                    i62 = i18;
                }
                iCharAt7 = i63 | (cCharAt3 << i64);
                i62 = i18;
            }
            int i65 = i62 + 1;
            int iCharAt8 = strZzd.charAt(i62);
            if (iCharAt8 >= 55296) {
                int i66 = iCharAt8 & 8191;
                int i67 = 13;
                while (true) {
                    i17 = i65 + 1;
                    cCharAt2 = strZzd.charAt(i65);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt2 & 8191) << i67;
                    i67 += 13;
                    i65 = i17;
                }
                iCharAt8 = i66 | (cCharAt2 << i67);
                i65 = i17;
            }
            int i68 = i65 + 1;
            int iCharAt9 = strZzd.charAt(i65);
            if (iCharAt9 >= 55296) {
                int i69 = iCharAt9 & 8191;
                int i70 = 13;
                while (true) {
                    i16 = i68 + 1;
                    cCharAt = strZzd.charAt(i68);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i69 |= (cCharAt & 8191) << i70;
                    i70 += 13;
                    i68 = i16;
                }
                iCharAt9 = i69 | (cCharAt << i70);
                i68 = i16;
            }
            int i71 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i72 = iCharAt7;
            i10 = iCharAt5;
            i11 = i72;
            i12 = iCharAt6;
            i13 = iCharAt9;
            i14 = i71;
            iArr = iArr2;
            i15 = iCharAt3;
            i44 = i68;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzouVar2.zze();
        Class<?> cls2 = zzouVar2.zza().getClass();
        int i73 = i13 + i11;
        int i74 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i74];
        int i75 = i13;
        int i76 = i73;
        int i77 = 0;
        int i78 = 0;
        while (i44 < length) {
            int i79 = i44 + 1;
            int iCharAt10 = strZzd.charAt(i44);
            if (iCharAt10 >= c11) {
                int i80 = iCharAt10 & 8191;
                int i81 = i79;
                int i82 = 13;
                while (true) {
                    i41 = i81 + 1;
                    cCharAt12 = strZzd.charAt(i81);
                    if (cCharAt12 < c11) {
                        break;
                    }
                    i80 |= (cCharAt12 & 8191) << i82;
                    i82 += 13;
                    i81 = i41;
                }
                iCharAt10 = i80 | (cCharAt12 << i82);
                i24 = i41;
            } else {
                i24 = i79;
            }
            int i83 = i24 + 1;
            int iCharAt11 = strZzd.charAt(i24);
            if (iCharAt11 >= c11) {
                int i84 = iCharAt11 & 8191;
                int i85 = i83;
                int i86 = 13;
                while (true) {
                    i40 = i85 + 1;
                    cCharAt11 = strZzd.charAt(i85);
                    zzouVar = zzouVar2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i84 |= (cCharAt11 & 8191) << i86;
                    i86 += 13;
                    i85 = i40;
                    zzouVar2 = zzouVar;
                }
                iCharAt11 = i84 | (cCharAt11 << i86);
                i25 = i40;
            } else {
                zzouVar = zzouVar2;
                i25 = i83;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i78] = i77;
                i78++;
            }
            int i87 = iCharAt11 & 255;
            int i88 = length;
            int i89 = iCharAt11 & 2048;
            if (i87 >= 51) {
                int i90 = i25 + 1;
                int iCharAt12 = strZzd.charAt(i25);
                if (iCharAt12 >= 55296) {
                    int i91 = iCharAt12 & 8191;
                    int i92 = i90;
                    int i93 = 13;
                    while (true) {
                        i38 = i92 + 1;
                        cCharAt10 = strZzd.charAt(i92);
                        i39 = i91;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i91 = i39 | ((cCharAt10 & 8191) << i93);
                        i93 += 13;
                        i92 = i38;
                    }
                    iCharAt12 = i39 | (cCharAt10 << i93);
                    i36 = i38;
                } else {
                    i36 = i90;
                }
                int i94 = iCharAt12;
                int i95 = i87 - 51;
                int i96 = i36;
                if (i95 == 9 || i95 == 17) {
                    objArr2[hc.p(i77, 3, 1)] = objArrZze[i14];
                    i37 = i89;
                    i14++;
                } else if (i95 != 12) {
                    i37 = i89;
                } else if (zzouVar.zzc() == 1 || i89 != 0) {
                    objArr2[hc.p(i77, 3, 1)] = objArrZze[i14];
                    i14++;
                    i37 = i89;
                } else {
                    i37 = 0;
                }
                int i97 = i94 + i94;
                Object obj = objArrZze[i97];
                int i98 = i37;
                if (obj instanceof Field) {
                    fieldZzC2 = (Field) obj;
                } else {
                    fieldZzC2 = zzC(cls2, (String) obj);
                    objArrZze[i97] = fieldZzC2;
                }
                Object[] objArr3 = objArr2;
                int i99 = i14;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzC2);
                int i100 = i97 + 1;
                Object obj2 = objArrZze[i100];
                if (obj2 instanceof Field) {
                    fieldZzC3 = (Field) obj2;
                } else {
                    fieldZzC3 = zzC(cls2, (String) obj2);
                    objArrZze[i100] = fieldZzC3;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzC3);
                i15 = i15;
                i31 = i99;
                i77 = i77;
                c10 = 55296;
                iObjectFieldOffset2 = iObjectFieldOffset4;
                i30 = iObjectFieldOffset3;
                i89 = i98;
                i26 = iCharAt10;
                i44 = i96;
                objArr = objArr3;
                i29 = 0;
            } else {
                Object[] objArr4 = objArr2;
                int i101 = i14 + 1;
                objArr = objArr4;
                Field fieldZzC4 = zzC(cls2, (String) objArrZze[i14]);
                i26 = iCharAt10;
                if (i87 == 9 || i87 == 17) {
                    i15 = i15;
                    objArr[hc.p(i77, 3, 1)] = fieldZzC4.getType();
                } else {
                    if (i87 != 27) {
                        if (i87 == 49) {
                            i35 = i14 + 2;
                            i33 = 3;
                            i34 = 1;
                        } else if (i87 == 12 || i87 == 30 || i87 == 44) {
                            i15 = i15;
                            if (zzouVar.zzc() == 1 || i89 != 0) {
                                i35 = i14 + 2;
                                objArr[hc.p(i77, 3, 1)] = objArrZze[i101];
                                i101 = i35;
                            } else {
                                i77 = i77;
                                i89 = 0;
                            }
                        } else if (i87 == 50) {
                            int i102 = i14 + 2;
                            i75++;
                            iArr[i75] = i77;
                            int i103 = i77 / 3;
                            int i104 = i103 + i103;
                            objArr[i104] = objArrZze[i101];
                            if (i89 != 0) {
                                i101 = i14 + 3;
                                objArr[i104 + 1] = objArrZze[i102];
                            } else {
                                i101 = i102;
                                i89 = 0;
                            }
                            i15 = i15;
                        } else {
                            i15 = i15;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0 || i87 > 17) {
                            c10 = 55296;
                            i27 = i25;
                            i28 = 0;
                        } else {
                            int i105 = i25 + 1;
                            int iCharAt13 = strZzd.charAt(i25);
                            if (iCharAt13 >= 55296) {
                                int i106 = iCharAt13 & 8191;
                                int i107 = 13;
                                while (true) {
                                    i32 = i105 + 1;
                                    cCharAt9 = strZzd.charAt(i105);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i106 |= (cCharAt9 & 8191) << i107;
                                    i107 += 13;
                                    i105 = i32;
                                }
                                iCharAt13 = i106 | (cCharAt9 << i107);
                            } else {
                                i32 = i105;
                            }
                            int i108 = (iCharAt13 / 32) + i15 + i15;
                            Object obj3 = objArrZze[i108];
                            if (obj3 instanceof Field) {
                                fieldZzC = (Field) obj3;
                            } else {
                                fieldZzC = zzC(cls2, (String) obj3);
                                objArrZze[i108] = fieldZzC;
                            }
                            i28 = iCharAt13 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzC);
                            i27 = i32;
                            c10 = 55296;
                        }
                        if (i87 >= 18 || i87 > 49) {
                            i29 = i28;
                            i30 = iObjectFieldOffset;
                            int i109 = i27;
                            i31 = i101;
                            i44 = i109;
                        } else {
                            int i110 = i76 + 1;
                            iArr[i76] = iObjectFieldOffset;
                            i29 = i28;
                            i30 = iObjectFieldOffset;
                            int i111 = i27;
                            i31 = i101;
                            i44 = i111;
                            i76 = i110;
                        }
                    } else {
                        i33 = 3;
                        i34 = 1;
                        i35 = i14 + 2;
                    }
                    objArr[hc.p(i77, i33, i34)] = objArrZze[i101];
                    i101 = i35;
                }
                i77 = i77;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzC4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    c10 = 55296;
                    i27 = i25;
                    i28 = 0;
                } else {
                    c10 = 55296;
                    i27 = i25;
                    i28 = 0;
                }
                if (i87 >= 18) {
                    i29 = i28;
                    i30 = iObjectFieldOffset;
                    int i1010 = i27;
                    i31 = i101;
                    i44 = i1010;
                } else {
                    i29 = i28;
                    i30 = iObjectFieldOffset;
                    int i1011 = i27;
                    i31 = i101;
                    i44 = i1011;
                }
            }
            int i112 = i77 + 1;
            iArr3[i77] = i26;
            int i113 = i77 + 2;
            iArr3[i112] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i89 != 0 ? Integer.MIN_VALUE : 0) | (i87 << 20) | i30;
            iArr3[i113] = (i29 << 20) | iObjectFieldOffset2;
            i77 += 3;
            i14 = i31;
            length = i88;
            c11 = c10;
            zzouVar2 = zzouVar;
            i15 = i15;
            objArr2 = objArr;
        }
        return new zzol(iArr3, objArr2, i10, i12, zzouVar2.zza(), false, iArr, i13, i73, zzooVar, zznvVar, zzplVar, zzmpVar, zzodVar);
    }

    private static double zzn(Object obj, long j) {
        return ((Double) zzps.zzf(obj, j)).doubleValue();
    }

    private static float zzo(Object obj, long j) {
        return ((Float) zzps.zzf(obj, j)).floatValue();
    }

    private static int zzp(Object obj, long j) {
        return ((Integer) zzps.zzf(obj, j)).intValue();
    }

    private final int zzq(int i4) {
        if (i4 < this.zze || i4 > this.zzf) {
            return -1;
        }
        return zzs(i4, 0);
    }

    private final int zzr(int i4) {
        return this.zzc[i4 + 2];
    }

    private final int zzs(int i4, int i10) {
        int length = (this.zzc.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int i13 = this.zzc[i12];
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

    private static int zzt(int i4) {
        return (i4 >>> 20) & 255;
    }

    private final int zzu(int i4) {
        return this.zzc[i4 + 1];
    }

    private static long zzv(Object obj, long j) {
        return ((Long) zzps.zzf(obj, j)).longValue();
    }

    private final zznh zzw(int i4) {
        int i10 = i4 / 3;
        return (zznh) this.zzd[i10 + i10 + 1];
    }

    private final zzow zzx(int i4) {
        Object[] objArr = this.zzd;
        int i10 = i4 / 3;
        int i11 = i10 + i10;
        zzow zzowVar = (zzow) objArr[i11];
        if (zzowVar != null) {
            return zzowVar;
        }
        zzow zzowVarZzb = zzos.zza().zzb((Class) objArr[i11 + 1]);
        this.zzd[i11] = zzowVarZzb;
        return zzowVarZzb;
    }

    private final Object zzy(Object obj, int i4, Object obj2, zzpl zzplVar, Object obj3) {
        int i10 = this.zzc[i4];
        Object objZzf = zzps.zzf(obj, zzu(i4) & 1048575);
        if (objZzf == null || zzw(i4) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzz(int i4) {
        int i10 = i4 / 3;
        return this.zzd[i10 + i10];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:152:0x03df  */
    /* JADX WARN: Code duplicated, block: B:206:0x0522  */
    /* JADX WARN: Code duplicated, block: B:90:0x0211  */
    @Override // com.google.android.recaptcha.internal.zzow
    public final int zza(Object obj) {
        int i4;
        int iZzA;
        int iZzB;
        int iZzA2;
        int iZzd;
        int iZzA3;
        int iZzh;
        int iZzA4;
        int size;
        int iZzl;
        int iZzA5;
        int iZzd2;
        boolean z2;
        int iZzb;
        int iZzz;
        int iZzA6;
        int iZzA7;
        int size2;
        int iZzk;
        int iZzA8;
        int size3;
        int iZzi;
        int iZzA9;
        int i10;
        int iZze;
        int iZzA10;
        int iZzA11;
        int iZzA12;
        int iZzB2;
        zzol<T> zzolVar = this;
        Unsafe unsafe = zzb;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        int iC = 0;
        while (i13 < zzolVar.zzc.length) {
            int iZzu = zzolVar.zzu(i13);
            int iZzt = zzt(iZzu);
            int[] iArr = zzolVar.zzc;
            int i15 = iArr[i13];
            int i16 = iArr[i13 + 2];
            int i17 = i16 & i11;
            if (iZzt <= 17) {
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i4 = 1 << (i16 >>> 20);
            } else {
                i4 = 0;
            }
            int i18 = iZzu & i11;
            if (iZzt >= zzmu.zzJ.zza()) {
                zzmu.zzW.zza();
            }
            long j = i18;
            switch (iZzt) {
                case 0:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC = a.c(i15 << 3, 8, iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 1:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC = a.c(i15 << 3, 4, iC);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 2:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        long j10 = unsafe.getLong(obj, j);
                        iZzA = zzln.zzA(i15 << 3);
                        iZzB = zzln.zzB(j10);
                        iC += iZzB + iZzA;
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 3:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        long j11 = unsafe.getLong(obj, j);
                        iZzA = zzln.zzA(i15 << 3);
                        iZzB = zzln.zzB(j11);
                        iC += iZzB + iZzA;
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 4:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        long j12 = unsafe.getInt(obj, j);
                        iZzA = zzln.zzA(i15 << 3);
                        iZzB = zzln.zzB(j12);
                        iC += iZzB + iZzA;
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 5:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC = a.c(i15 << 3, 8, iC);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 6:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC = a.c(i15 << 3, 4, iC);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 7:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC = a.c(i15 << 3, 1, iC);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 8:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        int i19 = i15 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzle) {
                            iZzA2 = zzln.zzA(i19);
                            iZzd = ((zzle) object).zzd();
                            iZzA3 = zzln.zzA(iZzd);
                            iC += iZzA3 + iZzd + iZzA2;
                        } else {
                            iZzA = zzln.zzA(i19);
                            iZzB = zzln.zzz((String) object);
                            iC += iZzB + iZzA;
                        }
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 9:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iZzh = zzoy.zzh(i15, unsafe.getObject(obj, j), zzolVar.zzx(i13));
                        iC += iZzh;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 10:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        zzle zzleVar = (zzle) unsafe.getObject(obj, j);
                        iZzA2 = zzln.zzA(i15 << 3);
                        iZzd = zzleVar.zzd();
                        iZzA3 = zzln.zzA(iZzd);
                        iC += iZzA3 + iZzd + iZzA2;
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 11:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC = a.c(unsafe.getInt(obj, j), zzln.zzA(i15 << 3), iC);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 12:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        long j13 = unsafe.getInt(obj, j);
                        iZzA = zzln.zzA(i15 << 3);
                        iZzB = zzln.zzB(j13);
                        iC += iZzB + iZzA;
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 13:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC = a.c(i15 << 3, 4, iC);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 14:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC = a.c(i15 << 3, 8, iC);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 15:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        int i20 = unsafe.getInt(obj, j);
                        iC = a.c((i20 >> 31) ^ (i20 + i20), zzln.zzA(i15 << 3), iC);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 16:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        long j14 = unsafe.getLong(obj, j);
                        iZzA = zzln.zzA(i15 << 3);
                        iZzB = zzln.zzB((j14 >> 63) ^ (j14 + j14));
                        iC += iZzB + iZzA;
                    }
                    zzolVar = this;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 17:
                    if (zzolVar.zzO(obj, i13, i12, i14, i4)) {
                        iC += zzln.zzw(i15, (zzoi) unsafe.getObject(obj, j), zzolVar.zzx(i13));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 18:
                    iZzh = zzoy.zzd(i15, (List) unsafe.getObject(obj, j), false);
                    iC += iZzh;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 19:
                    iZzh = zzoy.zzb(i15, (List) unsafe.getObject(obj, j), false);
                    iC += iZzh;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i21 = zzoy.zza;
                    if (list.size() == 0) {
                        iZzA4 = 0;
                    } else {
                        iZzA4 = (zzln.zzA(i15 << 3) * list.size()) + zzoy.zzg(list);
                    }
                    iC += iZzA4;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i22 = zzoy.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZzA4 = 0;
                    } else {
                        iZzl = zzoy.zzl(list2);
                        iZzA5 = zzln.zzA(i15 << 3);
                        iZzA4 = (iZzA5 * size) + iZzl;
                    }
                    iC += iZzA4;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i23 = zzoy.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZzA4 = 0;
                    } else {
                        iZzl = zzoy.zzf(list3);
                        iZzA5 = zzln.zzA(i15 << 3);
                        iZzA4 = (iZzA5 * size) + iZzl;
                    }
                    iC += iZzA4;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 23:
                    iZzd2 = zzoy.zzd(i15, (List) unsafe.getObject(obj, j), false);
                    iC += iZzd2;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 24:
                    z2 = false;
                    iZzb = zzoy.zzb(i15, (List) unsafe.getObject(obj, j), false);
                    iC += iZzb;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i24 = zzoy.zza;
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzd2 = size4 * (zzln.zzA(i15 << 3) + 1);
                    }
                    iC += iZzd2;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i25 = zzoy.zza;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iZzz = 0;
                    } else {
                        int iZzA13 = zzln.zzA(i15 << 3) * size5;
                        if (list5 instanceof zznu) {
                            zznu zznuVar = (zznu) list5;
                            iZzz = iZzA13;
                            for (int i26 = 0; i26 < size5; i26++) {
                                Object objZzc = zznuVar.zzc();
                                if (objZzc instanceof zzle) {
                                    int iZzd3 = ((zzle) objZzc).zzd();
                                    iZzz = a.c(iZzd3, iZzd3, iZzz);
                                } else {
                                    iZzz = zzln.zzz((String) objZzc) + iZzz;
                                }
                            }
                        } else {
                            iZzz = iZzA13;
                            for (int i27 = 0; i27 < size5; i27++) {
                                Object obj2 = list5.get(i27);
                                if (obj2 instanceof zzle) {
                                    int iZzd4 = ((zzle) obj2).zzd();
                                    iZzz = a.c(iZzd4, iZzd4, iZzz);
                                } else {
                                    iZzz = zzln.zzz((String) obj2) + iZzz;
                                }
                            }
                        }
                    }
                    iC += iZzz;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zzow zzowVarZzx = zzolVar.zzx(i13);
                    int i28 = zzoy.zza;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iZzA6 = 0;
                    } else {
                        iZzA6 = zzln.zzA(i15 << 3) * size6;
                        for (int i29 = 0; i29 < size6; i29++) {
                            Object obj3 = list6.get(i29);
                            if (obj3 instanceof zznt) {
                                int iZza = ((zznt) obj3).zza();
                                iZzA6 = a.c(iZza, iZza, iZzA6);
                            } else {
                                iZzA6 = zzln.zzy((zzoi) obj3, zzowVarZzx) + iZzA6;
                            }
                        }
                    }
                    iC += iZzA6;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i30 = zzoy.zza;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iZzA7 = 0;
                    } else {
                        iZzA7 = zzln.zzA(i15 << 3) * size7;
                        for (int i31 = 0; i31 < list7.size(); i31++) {
                            int iZzd5 = ((zzle) list7.get(i31)).zzd();
                            iZzA7 = a.c(iZzd5, iZzd5, iZzA7);
                        }
                    }
                    iC += iZzA7;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i32 = zzoy.zza;
                    size2 = list8.size();
                    if (size2 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzk = zzoy.zzk(list8);
                        iZzA8 = zzln.zzA(i15 << 3);
                        iZzd2 = iZzk + (iZzA8 * size2);
                    }
                    iC += iZzd2;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i33 = zzoy.zza;
                    size2 = list9.size();
                    if (size2 == 0) {
                        iZzd2 = 0;
                    } else {
                        iZzk = zzoy.zza(list9);
                        iZzA8 = zzln.zzA(i15 << 3);
                        iZzd2 = iZzk + (iZzA8 * size2);
                    }
                    iC += iZzd2;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 31:
                    iZzd2 = zzoy.zzb(i15, (List) unsafe.getObject(obj, j), false);
                    iC += iZzd2;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 32:
                    z2 = false;
                    iZzb = zzoy.zzd(i15, (List) unsafe.getObject(obj, j), false);
                    iC += iZzb;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i34 = zzoy.zza;
                    size3 = list10.size();
                    if (size3 == 0) {
                        i10 = 0;
                    } else {
                        iZzi = zzoy.zzi(list10);
                        iZzA9 = zzln.zzA(i15 << 3);
                        i10 = (iZzA9 * size3) + iZzi;
                    }
                    iC += i10;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i35 = zzoy.zza;
                    size3 = list11.size();
                    if (size3 == 0) {
                        i10 = 0;
                    } else {
                        iZzi = zzoy.zzj(list11);
                        iZzA9 = zzln.zzA(i15 << 3);
                        i10 = (iZzA9 * size3) + iZzi;
                    }
                    iC += i10;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    iZze = zzoy.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 36:
                    iZze = zzoy.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 37:
                    iZze = zzoy.zzg((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    iZze = zzoy.zzl((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 39:
                    iZze = zzoy.zzf((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 40:
                    iZze = zzoy.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 41:
                    iZze = zzoy.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i36 = zzoy.zza;
                    iZze = list12.size();
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    iZze = zzoy.zzk((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 44:
                    iZze = zzoy.zza((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 45:
                    iZze = zzoy.zzc((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    iZze = zzoy.zze((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    iZze = zzoy.zzi((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    iZze = zzoy.zzj((List) unsafe.getObject(obj, j));
                    if (iZze > 0) {
                        iZzA10 = zzln.zzA(i15 << 3);
                        iZzA11 = zzln.zzA(iZze);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    List list13 = (List) unsafe.getObject(obj, j);
                    zzow zzowVarZzx2 = zzolVar.zzx(i13);
                    int i37 = zzoy.zza;
                    int size8 = list13.size();
                    if (size8 == 0) {
                        i10 = 0;
                    } else {
                        int iZzw = 0;
                        for (int i38 = 0; i38 < size8; i38++) {
                            iZzw += zzln.zzw(i15, (zzoi) list13.get(i38), zzowVarZzx2);
                        }
                        i10 = iZzw;
                    }
                    iC += i10;
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case 50:
                    zzoc zzocVar = (zzoc) unsafe.getObject(obj, j);
                    if (!zzocVar.isEmpty()) {
                        Iterator it = zzocVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC = a.c(i15 << 3, 8, iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC = a.c(i15 << 3, 4, iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        long jZzv = zzv(obj, j);
                        iZzA12 = zzln.zzA(i15 << 3);
                        iZzB2 = zzln.zzB(jZzv);
                        iC += iZzB2 + iZzA12;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        long jZzv2 = zzv(obj, j);
                        iZzA12 = zzln.zzA(i15 << 3);
                        iZzB2 = zzln.zzB(jZzv2);
                        iC += iZzB2 + iZzA12;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        long jZzp = zzp(obj, j);
                        iZzA12 = zzln.zzA(i15 << 3);
                        iZzB2 = zzln.zzB(jZzp);
                        iC += iZzB2 + iZzA12;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC = a.c(i15 << 3, 8, iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC = a.c(i15 << 3, 4, iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC = a.c(i15 << 3, 1, iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        int i39 = i15 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof zzle) {
                            iZze = zzln.zzA(i39);
                            iZzA10 = ((zzle) object2).zzd();
                            iZzA11 = zzln.zzA(iZzA10);
                            iC += iZzA11 + iZzA10 + iZze;
                        } else {
                            iZzA12 = zzln.zzA(i39);
                            iZzB2 = zzln.zzz((String) object2);
                            iC += iZzB2 + iZzA12;
                        }
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iZzd2 = zzoy.zzh(i15, unsafe.getObject(obj, j), zzolVar.zzx(i13));
                        iC += iZzd2;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        zzle zzleVar2 = (zzle) unsafe.getObject(obj, j);
                        iZze = zzln.zzA(i15 << 3);
                        iZzA10 = zzleVar2.zzd();
                        iZzA11 = zzln.zzA(iZzA10);
                        iC += iZzA11 + iZzA10 + iZze;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC = a.c(zzp(obj, j), zzln.zzA(i15 << 3), iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        long jZzp2 = zzp(obj, j);
                        iZzA12 = zzln.zzA(i15 << 3);
                        iZzB2 = zzln.zzB(jZzp2);
                        iC += iZzB2 + iZzA12;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC = a.c(i15 << 3, 4, iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC = a.c(i15 << 3, 8, iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        int iZzp = zzp(obj, j);
                        iC = a.c((iZzp >> 31) ^ (iZzp + iZzp), zzln.zzA(i15 << 3), iC);
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        long jZzv3 = zzv(obj, j);
                        iZzA12 = zzln.zzA(i15 << 3);
                        iZzB2 = zzln.zzB((jZzv3 >> 63) ^ (jZzv3 + jZzv3));
                        iC += iZzB2 + iZzA12;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (zzolVar.zzR(obj, i15, i13)) {
                        iC += zzln.zzw(i15, (zzoi) unsafe.getObject(obj, j), zzolVar.zzx(i13));
                    }
                    i13 += 3;
                    i11 = 1048575;
                    break;
                default:
                    i13 += 3;
                    i11 = 1048575;
                    break;
            }
        }
        int iZza2 = 0;
        int iZza3 = ((zznd) obj).zzc.zza() + iC;
        if (!zzolVar.zzh) {
            return iZza3;
        }
        zzmt zzmtVar = ((zzna) obj).zzb;
        int iZzc = zzmtVar.zza.zzc();
        for (int i40 = 0; i40 < iZzc; i40++) {
            Map.Entry entryZzg = zzmtVar.zza.zzg(i40);
            iZza2 += zzmt.zza((zzms) ((zzpa) entryZzg).zza(), entryZzg.getValue());
        }
        for (Map.Entry entry2 : zzmtVar.zza.zzd()) {
            iZza2 += zzmt.zza((zzms) entry2.getKey(), entry2.getValue());
        }
        return iZza3 + iZza2;
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final int zzb(Object obj) {
        int i4;
        long jDoubleToLongBits;
        int i10;
        int iFloatToIntBits;
        int iZzc;
        int i11;
        int i12 = 0;
        for (int i13 = 0; i13 < this.zzc.length; i13 += 3) {
            int iZzu = zzu(i13);
            int[] iArr = this.zzc;
            int i14 = 1048575 & iZzu;
            int iZzt = zzt(iZzu);
            int i15 = iArr[i13];
            long j = i14;
            int iHashCode = 37;
            switch (iZzt) {
                case 0:
                    i4 = i12 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzps.zza(obj, j));
                    byte[] bArr = zznl.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i4 + iZzc;
                    break;
                case 1:
                    i10 = i12 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzps.zzb(obj, j));
                    i12 = iFloatToIntBits + i10;
                    break;
                case 2:
                    i4 = i12 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr2 = zznl.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i4 + iZzc;
                    break;
                case 3:
                    i4 = i12 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr3 = zznl.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i4 + iZzc;
                    break;
                case 4:
                    i4 = i12 * 53;
                    iZzc = zzps.zzc(obj, j);
                    i12 = i4 + iZzc;
                    break;
                case 5:
                    i4 = i12 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr4 = zznl.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i4 + iZzc;
                    break;
                case 6:
                    i4 = i12 * 53;
                    iZzc = zzps.zzc(obj, j);
                    i12 = i4 + iZzc;
                    break;
                case 7:
                    i10 = i12 * 53;
                    iFloatToIntBits = zznl.zza(zzps.zzw(obj, j));
                    i12 = iFloatToIntBits + i10;
                    break;
                case 8:
                    i10 = i12 * 53;
                    iFloatToIntBits = ((String) zzps.zzf(obj, j)).hashCode();
                    i12 = iFloatToIntBits + i10;
                    break;
                case 9:
                    i11 = i12 * 53;
                    Object objZzf = zzps.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i12 = i11 + iHashCode;
                    break;
                case 10:
                    i10 = i12 * 53;
                    iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                    i12 = iFloatToIntBits + i10;
                    break;
                case 11:
                    i4 = i12 * 53;
                    iZzc = zzps.zzc(obj, j);
                    i12 = i4 + iZzc;
                    break;
                case 12:
                    i4 = i12 * 53;
                    iZzc = zzps.zzc(obj, j);
                    i12 = i4 + iZzc;
                    break;
                case 13:
                    i4 = i12 * 53;
                    iZzc = zzps.zzc(obj, j);
                    i12 = i4 + iZzc;
                    break;
                case 14:
                    i4 = i12 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr5 = zznl.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i4 + iZzc;
                    break;
                case 15:
                    i4 = i12 * 53;
                    iZzc = zzps.zzc(obj, j);
                    i12 = i4 + iZzc;
                    break;
                case 16:
                    i4 = i12 * 53;
                    jDoubleToLongBits = zzps.zzd(obj, j);
                    byte[] bArr6 = zznl.zzb;
                    iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i12 = i4 + iZzc;
                    break;
                case 17:
                    i11 = i12 * 53;
                    Object objZzf2 = zzps.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i12 = i11 + iHashCode;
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
                    i10 = i12 * 53;
                    iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                    i12 = iFloatToIntBits + i10;
                    break;
                case 50:
                    i10 = i12 * 53;
                    iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                    i12 = iFloatToIntBits + i10;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzn(obj, j));
                        byte[] bArr7 = zznl.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzo(obj, j));
                        i12 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr8 = zznl.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr9 = zznl.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        iZzc = zzp(obj, j);
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr10 = zznl.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        iZzc = zzp(obj, j);
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = zznl.zza(zzS(obj, j));
                        i12 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = ((String) zzps.zzf(obj, j)).hashCode();
                        i12 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                        i12 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                        i12 = iFloatToIntBits + i10;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        iZzc = zzp(obj, j);
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        iZzc = zzp(obj, j);
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        iZzc = zzp(obj, j);
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr11 = zznl.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        iZzc = zzp(obj, j);
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i4 = i12 * 53;
                        jDoubleToLongBits = zzv(obj, j);
                        byte[] bArr12 = zznl.zzb;
                        iZzc = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i12 = i4 + iZzc;
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (zzR(obj, i15, i13)) {
                        i10 = i12 * 53;
                        iFloatToIntBits = zzps.zzf(obj, j).hashCode();
                        i12 = iFloatToIntBits + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = ((zznd) obj).zzc.hashCode() + (i12 * 53);
        return this.zzh ? (iHashCode2 * 53) + ((zzna) obj).zzb.zza.hashCode() : iHashCode2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38521. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int zzc(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, com.google.android.recaptcha.internal.zzkt r36) {
        /*
            Method dump skipped, instruction units count: 3852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzol.zzc(java.lang.Object, byte[], int, int, int, com.google.android.recaptcha.internal.zzkt):int");
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final Object zze() {
        return ((zznd) this.zzg).zzv();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084 A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzf(Object obj) {
        if (zzQ(obj)) {
            if (obj instanceof zznd) {
                zznd zzndVar = (zznd) obj;
                zzndVar.zzJ(Integer.MAX_VALUE);
                zzndVar.zza = 0;
                zzndVar.zzH();
            }
            int[] iArr = this.zzc;
            for (int i4 = 0; i4 < iArr.length; i4 += 3) {
                int iZzu = zzu(i4);
                int i10 = 1048575 & iZzu;
                int iZzt = zzt(iZzu);
                long j = i10;
                if (iZzt != 9) {
                    if (iZzt != 60 && iZzt != 68) {
                        switch (iZzt) {
                            case 17:
                                if (zzN(obj, i4)) {
                                    zzx(i4).zzf(zzb.getObject(obj, j));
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
                                ((zznk) zzps.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzoc) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzR(obj, this.zzc[i4], i4)) {
                        zzx(i4).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzN(obj, i4)) {
                    zzx(i4).zzf(zzb.getObject(obj, j));
                }
            }
            this.zzm.zzi(obj);
            if (this.zzh) {
                this.zzn.zza(obj);
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzg(Object obj, Object obj2) {
        zzD(obj);
        obj2.getClass();
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int iZzu = zzu(i4);
            int i10 = 1048575 & iZzu;
            int[] iArr = this.zzc;
            int iZzt = zzt(iZzu);
            int i11 = iArr[i4];
            long j = i10;
            switch (iZzt) {
                case 0:
                    if (zzN(obj2, i4)) {
                        zzps.zzo(obj, j, zzps.zza(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 1:
                    if (zzN(obj2, i4)) {
                        zzps.zzp(obj, j, zzps.zzb(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 2:
                    if (zzN(obj2, i4)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 3:
                    if (zzN(obj2, i4)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 4:
                    if (zzN(obj2, i4)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 5:
                    if (zzN(obj2, i4)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 6:
                    if (zzN(obj2, i4)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 7:
                    if (zzN(obj2, i4)) {
                        zzps.zzm(obj, j, zzps.zzw(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 8:
                    if (zzN(obj2, i4)) {
                        zzps.zzs(obj, j, zzps.zzf(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 9:
                    zzE(obj, obj2, i4);
                    break;
                case 10:
                    if (zzN(obj2, i4)) {
                        zzps.zzs(obj, j, zzps.zzf(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 11:
                    if (zzN(obj2, i4)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 12:
                    if (zzN(obj2, i4)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 13:
                    if (zzN(obj2, i4)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 14:
                    if (zzN(obj2, i4)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 15:
                    if (zzN(obj2, i4)) {
                        zzps.zzq(obj, j, zzps.zzc(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 16:
                    if (zzN(obj2, i4)) {
                        zzps.zzr(obj, j, zzps.zzd(obj2, j));
                        zzH(obj, i4);
                    }
                    break;
                case 17:
                    zzE(obj, obj2, i4);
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
                    zznk zznkVarZzd = (zznk) zzps.zzf(obj, j);
                    zznk zznkVar = (zznk) zzps.zzf(obj2, j);
                    int size = zznkVarZzd.size();
                    int size2 = zznkVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zznkVarZzd.zzc()) {
                            zznkVarZzd = zznkVarZzd.zzd(size2 + size);
                        }
                        zznkVarZzd.addAll(zznkVar);
                    }
                    if (size > 0) {
                        zznkVar = zznkVarZzd;
                    }
                    zzps.zzs(obj, j, zznkVar);
                    break;
                case 50:
                    int i12 = zzoy.zza;
                    zzps.zzs(obj, j, zzod.zzb(zzps.zzf(obj, j), zzps.zzf(obj2, j)));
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
                    if (zzR(obj2, i11, i4)) {
                        zzps.zzs(obj, j, zzps.zzf(obj2, j));
                        zzI(obj, i11, i4);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    zzF(obj, obj2, i4);
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (zzR(obj2, i11, i4)) {
                        zzps.zzs(obj, j, zzps.zzf(obj2, j));
                        zzI(obj, i11, i4);
                    }
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    zzF(obj, obj2, i4);
                    break;
            }
        }
        zzoy.zzq(this.zzm, obj, obj2);
        if (this.zzh) {
            zzoy.zzp(this.zzn, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:243:0x0731 A[LOOP:2: B:241:0x072d->B:243:0x0731, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:245:0x073f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0750 A[LOOP:3: B:251:0x074c->B:253:0x0750, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:255:0x075f  */
    /* JADX WARN: Code duplicated, block: B:258:0x071d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x072b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x016a  */
    /* JADX WARN: Code duplicated, block: B:65:0x016f A[Catch: all -> 0x0054, TryCatch #11 {all -> 0x0054, blocks: (B:20:0x004b, B:24:0x005c, B:26:0x0064, B:27:0x0068, B:60:0x015e, B:68:0x0189, B:65:0x016f, B:67:0x0177, B:29:0x006e, B:30:0x0078, B:31:0x0082, B:32:0x008c, B:33:0x0096, B:34:0x009d, B:35:0x009e, B:36:0x00a8, B:37:0x00ae, B:39:0x00b8, B:41:0x00cd, B:42:0x00da, B:43:0x00df, B:44:0x00e0, B:46:0x00ea, B:48:0x00ff, B:49:0x010c, B:50:0x0111, B:51:0x0112, B:52:0x0117, B:53:0x0120, B:54:0x0129, B:55:0x0132, B:56:0x013b, B:57:0x0144, B:58:0x014d, B:59:0x0156, B:71:0x0192, B:72:0x0195, B:74:0x0198), top: B:269:0x004b }] */
    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzh(Object obj, zzov zzovVar, zzmo zzmoVar) throws Throwable {
        Object obj2;
        Object obj3;
        zzol<T> zzolVar;
        Throwable th2;
        int i4;
        zzpl zzplVar;
        Object obj4;
        Object obj5;
        Object objValueOf;
        int iOrdinal;
        Object objZze;
        int i10;
        zzmoVar.getClass();
        zzD(obj);
        zzpl zzplVar2 = this.zzm;
        Object objZza = null;
        zzmt zzmtVarZzi = null;
        while (true) {
            try {
                int iZzc = zzovVar.zzc();
                int iZzq = zzq(iZzc);
                if (iZzq >= 0) {
                    obj5 = obj;
                    zzplVar = zzplVar2;
                    zzolVar = this;
                    obj4 = objZza;
                    try {
                        int iZzu = zzu(iZzq);
                        try {
                            switch (zzt(iZzu)) {
                                case 0:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzo(obj2, iZzu & 1048575, zzovVar.zza());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 1:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzp(obj2, iZzu & 1048575, zzovVar.zzb());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 2:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzr(obj2, iZzu & 1048575, zzovVar.zzl());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 3:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzr(obj2, iZzu & 1048575, zzovVar.zzo());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 4:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzq(obj2, iZzu & 1048575, zzovVar.zzg());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 5:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzr(obj2, iZzu & 1048575, zzovVar.zzk());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 6:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzq(obj2, iZzu & 1048575, zzovVar.zzf());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 7:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzm(obj2, iZzu & 1048575, zzovVar.zzN());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 8:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzG(obj2, iZzu, zzovVar);
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 9:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzoi zzoiVar = (zzoi) zzA(obj2, iZzq);
                                    zzovVar.zzu(zzoiVar, zzx(iZzq), zzmoVar);
                                    zzJ(obj2, iZzq, zzoiVar);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 10:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzs(obj2, iZzu & 1048575, zzovVar.zzp());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 11:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzq(obj2, iZzu & 1048575, zzovVar.zzj());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 12:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    int iZze = zzovVar.zze();
                                    zznh zznhVarZzw = zzw(iZzq);
                                    if (zznhVarZzw == null || zznhVarZzw.zza(iZze)) {
                                        zzps.zzq(obj2, iZzu & 1048575, iZze);
                                        zzH(obj2, iZzq);
                                        objZza = obj3;
                                    } else {
                                        objZza = zzoy.zzo(obj2, iZzc, iZze, obj3, zzplVar2);
                                    }
                                    obj = obj2;
                                    break;
                                case 13:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzq(obj2, iZzu & 1048575, zzovVar.zzh());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 14:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzr(obj2, iZzu & 1048575, zzovVar.zzm());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 15:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzq(obj2, iZzu & 1048575, zzovVar.zzi());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 16:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzps.zzr(obj2, iZzu & 1048575, zzovVar.zzn());
                                    zzH(obj2, iZzq);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 17:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzoi zzoiVar2 = (zzoi) zzA(obj2, iZzq);
                                    zzovVar.zzt(zzoiVar2, zzx(iZzq), zzmoVar);
                                    zzJ(obj2, iZzq, zzoiVar2);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 18:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzx(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 19:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzB(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 20:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzE(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 21:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzM(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 22:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzD(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 23:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzA(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 24:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzz(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 25:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzv(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 26:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    if (zzM(iZzu)) {
                                        ((zzlj) zzovVar).zzK(zznv.zza(obj2, iZzu & 1048575), true);
                                    } else {
                                        ((zzlj) zzovVar).zzK(zznv.zza(obj2, iZzu & 1048575), false);
                                    }
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 27:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzF(zznv.zza(obj2, iZzu & 1048575), zzx(iZzq), zzmoVar);
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 28:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzw(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 29:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzL(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 30:
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    try {
                                        List listZza = zznv.zza(obj5, iZzu & 1048575);
                                        zzovVar.zzy(listZza);
                                        objZza = zzoy.zzn(obj5, iZzc, listZza, zzw(iZzq), obj3, zzplVar2);
                                        obj2 = obj5;
                                        zzplVar2 = zzplVar2;
                                    } catch (zznm unused) {
                                        obj2 = obj5;
                                        objZza = obj3;
                                        if (objZza == null) {
                                            try {
                                                objZza = zzplVar2.zza(obj2);
                                            } catch (Throwable th3) {
                                                th2 = th3;
                                            }
                                        }
                                        if (!zzplVar2.zzk(objZza, zzovVar, 0)) {
                                            for (i10 = zzolVar.zzk; i10 < zzolVar.zzl; i10++) {
                                                zzolVar.zzy(obj2, zzolVar.zzj[i10], objZza, zzplVar2, obj2);
                                            }
                                            if (objZza != null) {
                                                zzplVar2.zzj(obj2, objZza);
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj2 = obj5;
                                        th2 = th;
                                        objZza = obj3;
                                        i4 = zzolVar.zzk;
                                        while (i4 < zzolVar.zzl) {
                                            zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                                            i4++;
                                            zzolVar = this;
                                        }
                                        if (objZza == null) {
                                            throw th2;
                                        }
                                        zzplVar2.zzj(obj2, objZza);
                                        throw th2;
                                    }
                                    obj = obj2;
                                    break;
                                case 31:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzG(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 32:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzH(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 33:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzI(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 34:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzJ(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzx(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 36:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzB(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 37:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzE(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzM(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 39:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzD(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 40:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzA(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 41:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzz(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 42:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    zzovVar.zzv(zznv.zza(obj2, iZzu & 1048575));
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    try {
                                        zzovVar.zzL(zznv.zza(obj2, iZzu & 1048575));
                                        objZza = obj3;
                                    } catch (zznm unused2) {
                                        objZza = obj3;
                                        if (objZza == null) {
                                            objZza = zzplVar2.zza(obj2);
                                        }
                                        if (!zzplVar2.zzk(objZza, zzovVar, 0)) {
                                            while (i10 < zzolVar.zzl) {
                                                zzolVar.zzy(obj2, zzolVar.zzj[i10], objZza, zzplVar2, obj2);
                                            }
                                            if (objZza != null) {
                                                zzplVar2.zzj(obj2, objZza);
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        th2 = th;
                                        objZza = obj3;
                                        i4 = zzolVar.zzk;
                                        while (i4 < zzolVar.zzl) {
                                            zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                                            i4++;
                                            zzolVar = this;
                                        }
                                        if (objZza == null) {
                                            throw th2;
                                        }
                                        zzplVar2.zzj(obj2, objZza);
                                        throw th2;
                                    }
                                    obj = obj2;
                                    break;
                                case 44:
                                    List listZza2 = zznv.zza(obj5, iZzu & 1048575);
                                    zzovVar.zzy(listZza2);
                                    try {
                                        objZza = zzoy.zzn(obj5, iZzc, listZza2, zzw(iZzq), obj4, zzplVar);
                                        obj2 = obj5;
                                        zzplVar2 = zzplVar;
                                    } catch (zznm unused3) {
                                        obj2 = obj5;
                                        obj3 = obj4;
                                        zzplVar2 = zzplVar;
                                        objZza = obj3;
                                        if (objZza == null) {
                                            objZza = zzplVar2.zza(obj2);
                                        }
                                        if (!zzplVar2.zzk(objZza, zzovVar, 0)) {
                                            while (i10 < zzolVar.zzl) {
                                                zzolVar.zzy(obj2, zzolVar.zzj[i10], objZza, zzplVar2, obj2);
                                            }
                                            if (objZza != null) {
                                                zzplVar2.zzj(obj2, objZza);
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        obj2 = obj5;
                                        obj3 = obj4;
                                        zzplVar2 = zzplVar;
                                        th2 = th;
                                        objZza = obj3;
                                        i4 = zzolVar.zzk;
                                        while (i4 < zzolVar.zzl) {
                                            zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                                            i4++;
                                            zzolVar = this;
                                        }
                                        if (objZza == null) {
                                            throw th2;
                                        }
                                        zzplVar2.zzj(obj2, objZza);
                                        throw th2;
                                    }
                                    obj = obj2;
                                    break;
                                case 45:
                                    zzovVar.zzG(zznv.zza(obj5, iZzu & 1048575));
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                                    zzovVar.zzH(zznv.zza(obj5, iZzu & 1048575));
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                                    zzovVar.zzI(zznv.zza(obj5, iZzu & 1048575));
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                                    zzovVar.zzJ(zznv.zza(obj5, iZzu & 1048575));
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                                    zzovVar.zzC(zznv.zza(obj5, iZzu & 1048575), zzx(iZzq), zzmoVar);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case 50:
                                    Object objZzz = zzz(iZzq);
                                    long jZzu = zzu(iZzq) & 1048575;
                                    Object objZzf = zzps.zzf(obj5, jZzu);
                                    if (objZzf == null) {
                                        objZzf = zzoc.zza().zzb();
                                        zzps.zzs(obj5, jZzu, objZzf);
                                    } else if (zzod.zza(objZzf)) {
                                        Object objZzb = zzoc.zza().zzb();
                                        zzod.zzb(objZzb, objZzf);
                                        zzps.zzs(obj5, jZzu, objZzb);
                                        objZzf = objZzb;
                                    }
                                    throw null;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Double.valueOf(zzovVar.zza()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Float.valueOf(zzovVar.zzb()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Long.valueOf(zzovVar.zzl()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Long.valueOf(zzovVar.zzo()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Integer.valueOf(zzovVar.zzg()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Long.valueOf(zzovVar.zzk()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Integer.valueOf(zzovVar.zzf()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Boolean.valueOf(zzovVar.zzN()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                                    zzG(obj5, iZzu, zzovVar);
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                                    zzoi zzoiVar3 = (zzoi) zzB(obj5, iZzc, iZzq);
                                    zzovVar.zzu(zzoiVar3, zzx(iZzq), zzmoVar);
                                    zzK(obj5, iZzc, iZzq, zzoiVar3);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, zzovVar.zzp());
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Integer.valueOf(zzovVar.zzj()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                                    int iZze2 = zzovVar.zze();
                                    zznh zznhVarZzw2 = zzw(iZzq);
                                    if (zznhVarZzw2 != null && !zznhVarZzw2.zza(iZze2)) {
                                        objZza = zzoy.zzo(obj5, iZzc, iZze2, obj4, zzplVar);
                                        obj = obj5;
                                        zzplVar2 = zzplVar;
                                    }
                                    zzps.zzs(obj5, iZzu & 1048575, Integer.valueOf(iZze2));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Integer.valueOf(zzovVar.zzh()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Long.valueOf(zzovVar.zzm()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Integer.valueOf(zzovVar.zzi()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                                    zzps.zzs(obj5, iZzu & 1048575, Long.valueOf(zzovVar.zzn()));
                                    zzI(obj5, iZzc, iZzq);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                                    zzoi zzoiVar4 = (zzoi) zzB(obj5, iZzc, iZzq);
                                    zzovVar.zzt(zzoiVar4, zzx(iZzq), zzmoVar);
                                    zzK(obj5, iZzc, iZzq, zzoiVar4);
                                    obj2 = obj5;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    obj = obj2;
                                    break;
                                default:
                                    if (obj4 == null) {
                                        try {
                                            objZza = zzplVar.zza(obj5);
                                        } catch (Throwable th7) {
                                            th = th7;
                                            th2 = th;
                                            obj2 = obj5;
                                            obj3 = obj4;
                                            zzplVar2 = zzplVar;
                                            objZza = obj3;
                                            i4 = zzolVar.zzk;
                                            while (i4 < zzolVar.zzl) {
                                                zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                                                i4++;
                                                zzolVar = this;
                                            }
                                            if (objZza == null) {
                                                throw th2;
                                            }
                                            zzplVar2.zzj(obj2, objZza);
                                            throw th2;
                                        }
                                    } else {
                                        objZza = obj4;
                                    }
                                    try {
                                        if (!zzplVar.zzk(objZza, zzovVar, 0)) {
                                            for (int i11 = zzolVar.zzk; i11 < zzolVar.zzl; i11++) {
                                                zzpl zzplVar3 = zzplVar;
                                                Object obj6 = obj5;
                                                zzolVar.zzy(obj6, zzolVar.zzj[i11], objZza, zzplVar3, obj5);
                                                obj5 = obj6;
                                                zzplVar = zzplVar3;
                                            }
                                            obj2 = obj5;
                                            zzplVar2 = zzplVar;
                                        }
                                        obj = obj5;
                                        zzplVar2 = zzplVar;
                                    } catch (zznm unused4) {
                                        obj2 = obj5;
                                        zzplVar2 = zzplVar;
                                        if (objZza == null) {
                                            objZza = zzplVar2.zza(obj2);
                                        }
                                        if (!zzplVar2.zzk(objZza, zzovVar, 0)) {
                                            while (i10 < zzolVar.zzl) {
                                                zzolVar.zzy(obj2, zzolVar.zzj[i10], objZza, zzplVar2, obj2);
                                            }
                                        }
                                        obj = obj2;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        th2 = th;
                                        obj2 = obj5;
                                        zzplVar2 = zzplVar;
                                        i4 = zzolVar.zzk;
                                        while (i4 < zzolVar.zzl) {
                                            zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                                            i4++;
                                            zzolVar = this;
                                        }
                                        if (objZza == null) {
                                            throw th2;
                                        }
                                        zzplVar2.zzj(obj2, objZza);
                                        throw th2;
                                    }
                                    break;
                            }
                        } catch (zznm unused5) {
                            obj2 = obj5;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        obj2 = obj5;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    int i12 = this.zzk;
                    while (i12 < this.zzl) {
                        zzy(obj, this.zzj[i12], objZza, zzplVar2, obj);
                        i12++;
                        zzplVar2 = zzplVar2;
                    }
                    obj2 = obj;
                    zzplVar2 = zzplVar2;
                } else {
                    zzplVar = zzplVar2;
                    obj4 = objZza;
                    try {
                        zznc zzncVarZza = !this.zzh ? null : zzmoVar.zza(this.zzg, iZzc);
                        if (zzncVarZza != null) {
                            if (zzmtVarZzi == null) {
                                try {
                                    zzmtVarZzi = ((zzna) obj).zzi();
                                } catch (Throwable th10) {
                                    th2 = th10;
                                    obj2 = obj;
                                    zzolVar = this;
                                    obj3 = obj4;
                                    zzplVar2 = zzplVar;
                                    objZza = obj3;
                                    i4 = zzolVar.zzk;
                                    while (i4 < zzolVar.zzl) {
                                        zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                                        i4++;
                                        zzolVar = this;
                                    }
                                    if (objZza == null) {
                                        throw th2;
                                    }
                                    zzplVar2.zzj(obj2, objZza);
                                    throw th2;
                                }
                            }
                            zznb zznbVar = zzncVarZza.zza;
                            zzpw zzpwVar = zzpw.zzn;
                            zzpw zzpwVar2 = zznbVar.zzb;
                            if (zzpwVar2 == zzpwVar) {
                                zzovVar.zzg();
                                throw null;
                            }
                            switch (zzpwVar2.ordinal()) {
                                case 0:
                                    objValueOf = Double.valueOf(zzovVar.zza());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if ((iOrdinal != 9 || iOrdinal == 10) && (objZze = zzmtVarZzi.zze(zzncVarZza.zza)) != null) {
                                        byte[] bArr = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 1:
                                    objValueOf = Float.valueOf(zzovVar.zzb());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr2 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr3 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 2:
                                    objValueOf = Long.valueOf(zzovVar.zzl());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr4 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr5 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 3:
                                    objValueOf = Long.valueOf(zzovVar.zzo());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr6 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr7 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 4:
                                    objValueOf = Integer.valueOf(zzovVar.zzg());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr8 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr9 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 5:
                                    objValueOf = Long.valueOf(zzovVar.zzk());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr10 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr11 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 6:
                                    objValueOf = Integer.valueOf(zzovVar.zzf());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr12 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr13 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 7:
                                    objValueOf = Boolean.valueOf(zzovVar.zzN());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr14 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr15 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 8:
                                    objValueOf = zzovVar.zzr();
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr16 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr17 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 9:
                                    Object objZze2 = zzmtVarZzi.zze(zzncVarZza.zza);
                                    if (!(objZze2 instanceof zznd)) {
                                        throw null;
                                    }
                                    zzow zzowVarZzb = zzos.zza().zzb(objZze2.getClass());
                                    if (!((zznd) objZze2).zzL()) {
                                        Object objZze3 = zzowVarZzb.zze();
                                        zzowVarZzb.zzg(objZze3, objZze2);
                                        zzmtVarZzi.zzi(zzncVarZza.zza, objZze3);
                                        objZze2 = objZze3;
                                    }
                                    zzovVar.zzt(objZze2, zzowVarZzb, zzmoVar);
                                    objZza = obj4;
                                    break;
                                    break;
                                case 10:
                                    Object objZze4 = zzmtVarZzi.zze(zzncVarZza.zza);
                                    if (!(objZze4 instanceof zznd)) {
                                        throw null;
                                    }
                                    zzow zzowVarZzb2 = zzos.zza().zzb(objZze4.getClass());
                                    if (!((zznd) objZze4).zzL()) {
                                        Object objZze5 = zzowVarZzb2.zze();
                                        zzowVarZzb2.zzg(objZze5, objZze4);
                                        zzmtVarZzi.zzi(zzncVarZza.zza, objZze5);
                                        objZze4 = objZze5;
                                    }
                                    zzovVar.zzu(objZze4, zzowVarZzb2, zzmoVar);
                                    objZza = obj4;
                                    break;
                                    break;
                                case 11:
                                    objValueOf = zzovVar.zzp();
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr18 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr19 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 12:
                                    objValueOf = Integer.valueOf(zzovVar.zzj());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr110 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr111 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 13:
                                    throw new IllegalStateException("Shouldn't reach here.");
                                case 14:
                                    objValueOf = Integer.valueOf(zzovVar.zzh());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr112 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr113 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 15:
                                    objValueOf = Long.valueOf(zzovVar.zzm());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr114 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr115 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 16:
                                    objValueOf = Integer.valueOf(zzovVar.zzi());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr116 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr117 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                case 17:
                                    objValueOf = Long.valueOf(zzovVar.zzn());
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr118 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr119 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                                default:
                                    objValueOf = null;
                                    iOrdinal = zzncVarZza.zza.zzb.ordinal();
                                    if (iOrdinal != 9) {
                                        byte[] bArr1110 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    } else {
                                        byte[] bArr1111 = zznl.zzb;
                                        objValueOf = ((zzoi) objZze).zzae().zzc((zzoi) objValueOf).zzl();
                                    }
                                    zzmtVarZzi.zzi(zzncVarZza.zza, objValueOf);
                                    objZza = obj4;
                                    break;
                            }
                        } else {
                            objZza = obj4 == null ? zzplVar.zza(obj) : obj4;
                            try {
                                if (zzplVar.zzk(objZza, zzovVar, 0)) {
                                    obj5 = obj;
                                    obj = obj5;
                                } else {
                                    int i13 = this.zzk;
                                    while (i13 < this.zzl) {
                                        zzpl zzplVar4 = zzplVar;
                                        Object obj7 = obj;
                                        zzy(obj7, this.zzj[i13], objZza, zzplVar4, obj);
                                        zzplVar = zzplVar4;
                                        i13++;
                                        obj = obj7;
                                    }
                                    obj5 = obj;
                                    obj2 = obj5;
                                    zzplVar2 = zzplVar;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                obj5 = obj;
                                zzolVar = this;
                                th2 = th;
                                obj2 = obj5;
                                zzplVar2 = zzplVar;
                                i4 = zzolVar.zzk;
                                while (i4 < zzolVar.zzl) {
                                    zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                                    i4++;
                                    zzolVar = this;
                                }
                                if (objZza == null) {
                                    throw th2;
                                }
                                zzplVar2.zzj(obj2, objZza);
                                throw th2;
                            }
                        }
                        zzplVar2 = zzplVar;
                    } catch (Throwable th12) {
                        th = th12;
                        obj5 = obj;
                        zzolVar = this;
                        th2 = th;
                        obj2 = obj5;
                        obj3 = obj4;
                        zzplVar2 = zzplVar;
                        objZza = obj3;
                        i4 = zzolVar.zzk;
                        while (i4 < zzolVar.zzl) {
                            zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                            i4++;
                            zzolVar = this;
                        }
                        if (objZza == null) {
                            throw th2;
                        }
                        zzplVar2.zzj(obj2, objZza);
                        throw th2;
                    }
                }
            } catch (Throwable th13) {
                th = th13;
                obj2 = obj;
                obj3 = objZza;
                zzolVar = this;
            }
            i4 = zzolVar.zzk;
            while (i4 < zzolVar.zzl) {
                zzolVar.zzy(obj2, zzolVar.zzj[i4], objZza, zzplVar2, obj2);
                i4++;
                zzolVar = this;
            }
            if (objZza == null) {
                throw th2;
            }
            zzplVar2.zzj(obj2, objZza);
            throw th2;
        }
        if (objZza != null) {
            zzplVar2.zzj(obj2, objZza);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzi(Object obj, byte[] bArr, int i4, int i10, zzkt zzktVar) {
        zzc(obj, bArr, i4, i10, 0, zzktVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.recaptcha.internal.zzow
    public final void zzj(Object obj, zzpy zzpyVar) {
        Map.Entry entry;
        Iterator it;
        int i4;
        int i10;
        int i11;
        int i12;
        zzol<T> zzolVar = this;
        if (zzolVar.zzh) {
            zzmt zzmtVar = ((zzna) obj).zzb;
            if (zzmtVar.zza.isEmpty()) {
                entry = null;
                it = null;
            } else {
                Iterator itZzf = zzmtVar.zzf();
                entry = (Map.Entry) itZzf.next();
                it = itZzf;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr = zzolVar.zzc;
        Unsafe unsafe = zzb;
        int i13 = 0;
        int i14 = 1048575;
        int i15 = 0;
        while (i13 < iArr.length) {
            int iZzu = zzolVar.zzu(i13);
            int[] iArr2 = zzolVar.zzc;
            int iZzt = zzt(iZzu);
            int i16 = iArr2[i13];
            if (iZzt <= 17) {
                int i17 = iArr2[i13 + 2];
                int i18 = i17 & 1048575;
                if (i18 != i14) {
                    i4 = 1;
                    i15 = i18 == 1048575 ? 0 : unsafe.getInt(obj, i18);
                    i14 = i18;
                } else {
                    i4 = 1;
                }
                i10 = i14;
                i11 = i15;
                i12 = i4 << (i17 >>> 20);
            } else {
                i4 = 1;
                i10 = i14;
                i11 = i15;
                i12 = 0;
            }
            while (entry != null && ((zznb) entry.getKey()).zza <= i16) {
                zzolVar.zzn.zzb(zzpyVar, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = iZzu & 1048575;
            switch (iZzt) {
                case 0:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzf(i16, zzps.zza(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 1:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzo(i16, zzps.zzb(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 2:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzt(i16, unsafe.getLong(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 3:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzK(i16, unsafe.getLong(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 4:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzr(i16, unsafe.getInt(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 5:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzm(i16, unsafe.getLong(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 6:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzk(i16, unsafe.getInt(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 7:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzb(i16, zzps.zzw(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 8:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzT(i16, unsafe.getObject(obj, j), zzpyVar);
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 9:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzv(i16, unsafe.getObject(obj, j), zzolVar.zzx(i13));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 10:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzd(i16, (zzle) unsafe.getObject(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 11:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzI(i16, unsafe.getInt(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 12:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzi(i16, unsafe.getInt(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 13:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzx(i16, unsafe.getInt(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 14:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzz(i16, unsafe.getLong(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 15:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzB(i16, unsafe.getInt(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 16:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzD(i16, unsafe.getLong(obj, j));
                    }
                    zzolVar = this;
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 17:
                    if (zzolVar.zzO(obj, i13, i10, i11, i12)) {
                        zzpyVar.zzq(i16, unsafe.getObject(obj, j), zzolVar.zzx(i13));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 18:
                    zzoy.zzs(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 19:
                    zzoy.zzw(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 20:
                    zzoy.zzy(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 21:
                    zzoy.zzE(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 22:
                    zzoy.zzx(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 23:
                    zzoy.zzv(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 24:
                    zzoy.zzu(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 25:
                    zzoy.zzr(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 26:
                    int i19 = zzolVar.zzc[i13];
                    List list = (List) unsafe.getObject(obj, j);
                    int i20 = zzoy.zza;
                    if (list != null && !list.isEmpty()) {
                        zzpyVar.zzH(i19, list);
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 27:
                    int i21 = zzolVar.zzc[i13];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzow zzowVarZzx = zzolVar.zzx(i13);
                    int i22 = zzoy.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i23 = 0; i23 < list2.size(); i23++) {
                            ((zzlo) zzpyVar).zzv(i21, list2.get(i23), zzowVarZzx);
                        }
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 28:
                    int i24 = zzolVar.zzc[i13];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i25 = zzoy.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzpyVar.zze(i24, list3);
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 29:
                    zzoy.zzD(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 30:
                    zzoy.zzt(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 31:
                    zzoy.zzz(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 32:
                    zzoy.zzA(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 33:
                    zzoy.zzB(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 34:
                    zzoy.zzC(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, false);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_FAILURE_TIME_VALUE:
                    zzoy.zzs(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 36:
                    zzoy.zzw(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 37:
                    zzoy.zzy(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_SHOW_LEFT_APP_VALUE:
                    zzoy.zzE(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 39:
                    zzoy.zzx(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 40:
                    zzoy.zzv(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 41:
                    zzoy.zzu(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 42:
                    zzoy.zzr(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_OPERATIVE_EVENT_FAILURE_VALUE:
                    zzoy.zzD(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 44:
                    zzoy.zzt(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 45:
                    zzoy.zzz(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_NETWORK_VALUE:
                    zzoy.zzA(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_EXTRAS_EXCEEDED_SIZE_VALUE:
                    zzoy.zzB(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_STARTED_VALUE:
                    zzoy.zzC(zzolVar.zzc[i13], (List) unsafe.getObject(obj, j), zzpyVar, i4);
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_QUALITY_INIT_SUCCESS_TIME_VALUE:
                    int i26 = zzolVar.zzc[i13];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzow zzowVarZzx2 = zzolVar.zzx(i13);
                    int i27 = zzoy.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i28 = 0; i28 < list4.size(); i28++) {
                            ((zzlo) zzpyVar).zzq(i26, list4.get(i28), zzowVarZzx2);
                        }
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_STARTED_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzf(i16, zzn(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_SUCCESS_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzo(i16, zzo(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SUBSCRIPTION_FAILURE_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzt(i16, zzv(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SDK_NOT_FOUND_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzK(i16, zzv(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_UNSUBSCRIBED_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzr(i16, zzp(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_RECEIVED_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzm(i16, zzv(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_PARSE_FAILURE_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzk(i16, zzp(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_EVENT_BUILD_FAILURE_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzb(i16, zzS(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_STARTED_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzT(i16, unsafe.getObject(obj, j), zzpyVar);
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_SUCCESS_TIME_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzv(i16, unsafe.getObject(obj, j), zzolVar.zzx(i13));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_AD_REVENUE_SEND_FAILURE_TIME_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzd(i16, (zzle) unsafe.getObject(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_SHOW_CALL_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzI(i16, zzp(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_START_ON_DISPLAY_READY_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzi(i16, zzp(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_STARTED_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzx(i16, zzp(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_SUCCESS_TIME_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzz(i16, zzv(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_WEBVIEW_CACHE_WARM_FAILURE_TIME_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzB(i16, zzp(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzD(i16, zzv(obj, j));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                case DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS_VALUE:
                    if (zzolVar.zzR(obj, i16, i13)) {
                        zzpyVar.zzq(i16, unsafe.getObject(obj, j), zzolVar.zzx(i13));
                    }
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
                default:
                    i13 += 3;
                    i15 = i11;
                    i14 = i10;
                    entry = entry;
                    break;
            }
        }
        while (entry != null) {
            zzolVar.zzn.zzb(zzpyVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        ((zznd) obj).zzc.zzl(zzpyVar);
    }

    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzF;
        for (int i4 = 0; i4 < this.zzc.length; i4 += 3) {
            int iZzu = zzu(i4);
            long j = iZzu & 1048575;
            switch (zzt(iZzu)) {
                case 0:
                    if (!zzL(obj, obj2, i4) || Double.doubleToLongBits(zzps.zza(obj, j)) != Double.doubleToLongBits(zzps.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzL(obj, obj2, i4) || Float.floatToIntBits(zzps.zzb(obj, j)) != Float.floatToIntBits(zzps.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzL(obj, obj2, i4) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzL(obj, obj2, i4) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzL(obj, obj2, i4) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzL(obj, obj2, i4) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzL(obj, obj2, i4) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzL(obj, obj2, i4) || zzps.zzw(obj, j) != zzps.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzL(obj, obj2, i4) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzL(obj, obj2, i4) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzL(obj, obj2, i4) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzL(obj, obj2, i4) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzL(obj, obj2, i4) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzL(obj, obj2, i4) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzL(obj, obj2, i4) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzL(obj, obj2, i4) || zzps.zzc(obj, j) != zzps.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzL(obj, obj2, i4) || zzps.zzd(obj, j) != zzps.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzL(obj, obj2, i4) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zZzF = zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j));
                    break;
                case 50:
                    zZzF = zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j));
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
                    long jZzr = zzr(i4) & 1048575;
                    if (zzps.zzc(obj, jZzr) != zzps.zzc(obj2, jZzr) || !zzoy.zzF(zzps.zzf(obj, j), zzps.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zZzF) {
                return false;
            }
        }
        if (!((zznd) obj).zzc.equals(((zznd) obj2).zzc)) {
            return false;
        }
        if (this.zzh) {
            return ((zzna) obj).zzb.equals(((zzna) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b2 A[LOOP:1: B:45:0x00a1->B:50:0x00b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6 A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.zzow
    public final boolean zzl(Object obj) {
        int i4;
        int i10;
        List list;
        zzow zzowVarZzx;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i12 < this.zzk) {
            int[] iArr = this.zzj;
            int[] iArr2 = this.zzc;
            int i15 = iArr[i12];
            int i16 = iArr2[i15];
            int iZzu = zzu(i15);
            int i17 = this.zzc[i15 + 2];
            int i18 = i17 & 1048575;
            int i19 = 1 << (i17 >>> 20);
            if (i18 != i14) {
                if (i18 != 1048575) {
                    i13 = zzb.getInt(obj, i18);
                }
                i10 = i13;
                i4 = i18;
            } else {
                i4 = i14;
                i10 = i13;
            }
            Object obj2 = obj;
            if ((268435456 & iZzu) != 0 && !zzO(obj2, i15, i4, i10, i19)) {
                return false;
            }
            int iZzt = zzt(iZzu);
            if (iZzt == 9 || iZzt == 17) {
                if (zzO(obj2, i15, i4, i10, i19) && !zzP(obj2, iZzu, zzx(i15))) {
                    return false;
                }
            } else if (iZzt == 27) {
                list = (List) zzps.zzf(obj2, iZzu & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzowVarZzx = zzx(i15);
                    for (i11 = 0; i11 < list.size(); i11++) {
                        if (!zzowVarZzx.zzl(list.get(i11))) {
                            return false;
                        }
                    }
                }
            } else if (iZzt == 60 || iZzt == 68) {
                if (zzR(obj2, i16, i15) && !zzP(obj2, iZzu, zzx(i15))) {
                    return false;
                }
            } else if (iZzt == 49) {
                list = (List) zzps.zzf(obj2, iZzu & 1048575);
                if (list.isEmpty()) {
                    zzowVarZzx = zzx(i15);
                    while (i11 < list.size()) {
                        if (!zzowVarZzx.zzl(list.get(i11))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iZzt == 50 && !((zzoc) zzps.zzf(obj2, iZzu & 1048575)).isEmpty()) {
                throw null;
            }
            i12++;
            obj = obj2;
            i14 = i4;
            i13 = i10;
        }
        return !this.zzh || ((zzna) obj).zzb.zzk();
    }
}
