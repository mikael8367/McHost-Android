package com.google.android.gms.internal.ads;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.math.RoundingMode;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class zr0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f15760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f15761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f15762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashMap f15763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f15764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f15765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f15766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f15767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f15768i;

    static {
        String str = Build.DEVICE;
        String str2 = Build.MODEL;
        String str3 = Build.MANUFACTURER;
        int i4 = Build.VERSION.SDK_INT;
        int length = String.valueOf(str).length();
        StringBuilder sb2 = new StringBuilder(length + 2 + String.valueOf(str2).length() + 2 + String.valueOf(str3).length() + 2 + String.valueOf(i4).length());
        a4.a.u(sb2, str, ", ", str2, ", ");
        sb2.append(str3);
        sb2.append(", ");
        sb2.append(i4);
        f15760a = sb2.toString();
        f15761b = new byte[0];
        f15762c = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        f15764e = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        f15765f = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        f15766g = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        f15767h = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        f15768i = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, 238, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, 255, 248, 241, 246, 227, 228, 237, 234, 183, 176, ModuleDescriptor.MODULE_VERSION, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static String a(int i4) {
        return new String(new byte[]{(byte) (i4 >> 24), (byte) (i4 >> 16), (byte) (i4 >> 8), (byte) i4}, StandardCharsets.US_ASCII);
    }

    public static int b(int i4, ByteOrder byteOrder) {
        if (i4 == 8) {
            return 3;
        }
        if (i4 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i4 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i4 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    public static int c(int i4, ByteOrder byteOrder) {
        if (i4 == 32) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 4 : 1895825408;
        }
        if (i4 != 64) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 1879048192 : 1912602624;
    }

    public static boolean d(int i4) {
        return i4 == 3 || i4 == 2 || i4 == 268435456 || i4 == 21 || i4 == 1342177280 || i4 == 22 || i4 == 1610612736 || i4 == 4 || i4 == 1895825408 || i4 == 1879048192 || i4 == 1912602624;
    }

    public static int e(int i4) {
        int i10;
        int i11 = 6396;
        if (i4 != 10) {
            if (i4 == 16) {
                i10 = 205215996;
            } else if (i4 != 24) {
                switch (i4) {
                    case 1:
                        return 4;
                    case 2:
                        return 12;
                    case 3:
                        return 28;
                    case 4:
                        return 204;
                    case 5:
                        return 220;
                    case 6:
                        return 252;
                    case 7:
                        return 1276;
                    case 8:
                        return 6396;
                    default:
                        switch (i4) {
                            case 12:
                                return 743676;
                            case 13:
                                i10 = 30136348;
                                break;
                            case 14:
                                i10 = 202070268;
                                break;
                            default:
                                return 0;
                        }
                        break;
                }
            } else {
                i10 = 67108860;
            }
            i11 = 0;
        } else {
            i10 = 737532;
        }
        return Build.VERSION.SDK_INT >= 32 ? i10 : i11;
    }

    public static int f(int i4) {
        if (i4 != 2) {
            if (i4 == 3) {
                return 1;
            }
            if (i4 != 4) {
                if (i4 != 21) {
                    if (i4 != 22) {
                        if (i4 != 268435456) {
                            if (i4 != 1342177280) {
                                if (i4 != 1610612736) {
                                    if (i4 == 1879048192) {
                                        return 8;
                                    }
                                    if (i4 != 1895825408) {
                                        if (i4 == 1912602624) {
                                            return 8;
                                        }
                                        throw new IllegalArgumentException();
                                    }
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    public static int g(int i4) {
        if (i4 == 2 || i4 == 4) {
            return 6005;
        }
        if (i4 == 10) {
            return 6004;
        }
        if (i4 == 7) {
            return 6005;
        }
        if (i4 == 8) {
            return 6003;
        }
        switch (i4) {
            case 15:
                return 6003;
            case 16:
            case 18:
                return 6005;
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                return 6004;
            default:
                switch (i4) {
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                        return 6002;
                    default:
                        return 6006;
                }
        }
    }

    public static int h(int i4, byte[] bArr, int i10, int i11) {
        while (i4 < i10) {
            i11 = f15766g[(i11 >>> 24) ^ (bArr[i4] & 255)] ^ (i11 << 8);
            i4++;
        }
        return i11;
    }

    public static boolean i(bn0 bn0Var, bn0 bn0Var2, Inflater inflater) {
        boolean z2;
        if (bn0Var.B() > 0 && bn0Var.I() == 120) {
            if (bn0Var.B() == 0) {
                z2 = false;
            } else {
                if (bn0Var2.f6617a.length < bn0Var.B()) {
                    int iB = bn0Var.B();
                    bn0Var2.A(iB + iB);
                }
                if (inflater == null) {
                    inflater = new Inflater();
                }
                inflater.setInput(bn0Var.f6617a, bn0Var.f6618b, bn0Var.B());
                int iInflate = 0;
                while (true) {
                    try {
                        byte[] bArr = bn0Var2.f6617a;
                        iInflate += inflater.inflate(bArr, iInflate, bArr.length - iInflate);
                        if (inflater.finished()) {
                            bn0Var2.C(iInflate);
                            z2 = true;
                            break;
                        }
                        if (inflater.needsDictionary() || inflater.needsInput()) {
                            z2 = false;
                            break;
                        }
                        byte[] bArr2 = bn0Var2.f6617a;
                        if (iInflate == bArr2.length) {
                            int length = bArr2.length;
                            bn0Var2.A(length + length);
                        }
                    } catch (DataFormatException unused) {
                    } catch (Throwable th2) {
                        inflater.reset();
                        throw th2;
                    }
                }
                inflater.reset();
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static int k(String str) {
        String[] strArrSplit;
        int length;
        if (str == null || (length = (strArrSplit = str.split("_", -1)).length) < 2) {
            return 0;
        }
        String str2 = strArrSplit[length - 1];
        boolean z2 = length >= 3 && "neg".equals(strArrSplit[length + (-2)]);
        try {
            if (str2 == null) {
                throw null;
            }
            int i4 = Integer.parseInt(str2);
            return z2 ? -i4 : i4;
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static boolean l(Context context) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        if (i4 == 30) {
            String str = Build.MODEL;
            if (r41.J("moto g(20)", str) || r41.J("moto e20", str) || r41.J("rmx3231", str)) {
                return true;
            }
        }
        String str2 = Build.MODEL;
        if (r41.J("sm-a032f", str2)) {
            return true;
        }
        return i4 == 34 && r41.J("sm-x200", str2);
    }

    public static String m(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e10) {
            yv0.I("Util", "Failed to read system property ".concat(str), e10);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:70:0x0100  */
    public static long n(long j, long j10, long j11, RoundingMode roundingMode) {
        double dRint;
        long j12;
        long j13;
        boolean z2;
        long jY = r41.y(j, j10);
        if (jY != Long.MAX_VALUE && jY != Long.MIN_VALUE) {
            return r41.b(jY, j11, roundingMode);
        }
        long jT = r41.t(Math.abs(j10), Math.abs(j11));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jB = r41.b(j10, jT, roundingMode2);
        long jB2 = r41.b(j11, jT, roundingMode2);
        long jT2 = r41.t(Math.abs(j), Math.abs(jB2));
        long jB3 = r41.b(j, jT2, roundingMode2);
        long jB4 = r41.b(jB2, jT2, roundingMode2);
        long jY2 = r41.y(jB3, jB);
        if (jY2 != Long.MAX_VALUE && jY2 != Long.MIN_VALUE) {
            return r41.b(jY2, jB4, roundingMode);
        }
        double d10 = (jB / jB4) * jB3;
        if (d10 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d10 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        int i4 = p81.f11561a;
        if (!s80.z(d10)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (o81.f11228a[roundingMode.ordinal()]) {
            case 1:
                hf1.p(p81.c(d10));
                dRint = d10;
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf = String.valueOf(roundingMode);
                StringBuilder sb2 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf.length());
                sb2.append("rounded value is out of range for input ");
                sb2.append(d10);
                sb2.append(" and rounding mode ");
                sb2.append(strValueOf);
                throw new ArithmeticException(sb2.toString());
            case 2:
                if (d10 >= 0.0d || p81.c(d10)) {
                    dRint = d10;
                } else {
                    j12 = (long) d10;
                    j13 = -1;
                    dRint = j12 + j13;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf2 = String.valueOf(roundingMode);
                StringBuilder sb3 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf2.length());
                sb3.append("rounded value is out of range for input ");
                sb3.append(d10);
                sb3.append(" and rounding mode ");
                sb3.append(strValueOf2);
                throw new ArithmeticException(sb3.toString());
            case 3:
                if (d10 <= 0.0d || p81.c(d10)) {
                    dRint = d10;
                } else {
                    j12 = (long) d10;
                    j13 = 1;
                    dRint = j12 + j13;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf3 = String.valueOf(roundingMode);
                StringBuilder sb4 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf3.length());
                sb4.append("rounded value is out of range for input ");
                sb4.append(d10);
                sb4.append(" and rounding mode ");
                sb4.append(strValueOf3);
                throw new ArithmeticException(sb4.toString());
            case 4:
                dRint = d10;
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf4 = String.valueOf(roundingMode);
                StringBuilder sb5 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf4.length());
                sb5.append("rounded value is out of range for input ");
                sb5.append(d10);
                sb5.append(" and rounding mode ");
                sb5.append(strValueOf4);
                throw new ArithmeticException(sb5.toString());
            case 5:
                if (p81.c(d10)) {
                    dRint = d10;
                } else {
                    dRint = ((long) d10) + ((long) (d10 > 0.0d ? 1 : -1));
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf5 = String.valueOf(roundingMode);
                StringBuilder sb6 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf5.length());
                sb6.append("rounded value is out of range for input ");
                sb6.append(d10);
                sb6.append(" and rounding mode ");
                sb6.append(strValueOf5);
                throw new ArithmeticException(sb6.toString());
            case 6:
                dRint = Math.rint(d10);
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf6 = String.valueOf(roundingMode);
                StringBuilder sb7 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf6.length());
                sb7.append("rounded value is out of range for input ");
                sb7.append(d10);
                sb7.append(" and rounding mode ");
                sb7.append(strValueOf6);
                throw new ArithmeticException(sb7.toString());
            case 7:
                dRint = Math.rint(d10);
                if (Math.abs(d10 - dRint) == 0.5d) {
                    dRint = Math.copySign(0.5d, d10) + d10;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf7 = String.valueOf(roundingMode);
                StringBuilder sb8 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf7.length());
                sb8.append("rounded value is out of range for input ");
                sb8.append(d10);
                sb8.append(" and rounding mode ");
                sb8.append(strValueOf7);
                throw new ArithmeticException(sb8.toString());
            case 8:
                dRint = Math.rint(d10);
                if (Math.abs(d10 - dRint) == 0.5d) {
                    dRint = d10;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf8 = String.valueOf(roundingMode);
                StringBuilder sb9 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf8.length());
                sb9.append("rounded value is out of range for input ");
                sb9.append(d10);
                sb9.append(" and rounding mode ");
                sb9.append(strValueOf8);
                throw new ArithmeticException(sb9.toString());
            default:
                throw new AssertionError();
        }
    }

    public static Object[] o(Object[] objArr, int i4) {
        iz.l(i4 <= objArr.length);
        return Arrays.copyOf(objArr, i4);
    }

    public static Handler p() {
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        return new Handler(looperMyLooper, null);
    }

    public static String q(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strI = r41.i(str);
        int i4 = 0;
        String str2 = strI.split("-", 2)[0];
        if (f15763d == null) {
            String[] iSOLanguages = Locale.getISOLanguages();
            int length = iSOLanguages.length;
            String[] strArr = f15764e;
            int length2 = strArr.length;
            HashMap map = new HashMap(length + 88);
            for (String str3 : iSOLanguages) {
                try {
                    String iSO3Language = new Locale(str3).getISO3Language();
                    if (!TextUtils.isEmpty(iSO3Language)) {
                        map.put(iSO3Language, str3);
                    }
                } catch (MissingResourceException unused) {
                }
            }
            for (int i10 = 0; i10 < 88; i10 += 2) {
                map.put(strArr[i10], strArr[i10 + 1]);
            }
            f15763d = map;
        }
        String str4 = (String) f15763d.get(str2);
        if (str4 != null) {
            strI = str4.concat(String.valueOf(strI.substring(str2.length())));
            str2 = str4;
        }
        if (!"no".equals(str2) && !"i".equals(str2) && !"zh".equals(str2)) {
            return strI;
        }
        while (true) {
            String[] strArr2 = f15765f;
            int length3 = strArr2.length;
            if (i4 >= 18) {
                return strI;
            }
            if (strI.startsWith(strArr2[i4])) {
                return String.valueOf(strArr2[i4 + 1]).concat(String.valueOf(strI.substring(strArr2[i4].length())));
            }
            i4 += 2;
        }
    }

    public static int r(int[] iArr, int i4, boolean z2, boolean z8) {
        int i10;
        int i11;
        int iBinarySearch = Arrays.binarySearch(iArr, i4);
        if (iBinarySearch < 0) {
            i11 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i10 = iBinarySearch - 1;
                if (i10 < 0 || iArr[i10] != i4) {
                    break;
                }
                iBinarySearch = i10;
            }
            i11 = z2 ? iBinarySearch : i10;
        }
        return z8 ? Math.max(0, i11) : i11;
    }

    public static int s(long[] jArr, long j, boolean z2) {
        int i4;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i4 = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i10 = iBinarySearch - 1;
                if (i10 < 0 || jArr[i10] != j) {
                    break;
                }
                iBinarySearch = i10;
            }
            i4 = iBinarySearch;
        }
        return z2 ? Math.max(0, i4) : i4;
    }

    public static long t(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j / 1000;
    }

    public static long u(long j) {
        return (j == -9223372036854775807L || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    public static long v(int i4, long j) {
        return w(j, 1000000L, i4, RoundingMode.DOWN);
    }

    public static long w(long j, long j10, long j11, RoundingMode roundingMode) {
        if (j == 0 || j10 == 0) {
            return 0L;
        }
        if (j11 >= j10 && j11 % j10 == 0) {
            return r41.b(j, r41.b(j11, j10, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j11 < j10 && j10 % j11 == 0) {
            return r41.y(j, r41.b(j10, j11, RoundingMode.UNNECESSARY));
        }
        if (j11 < j || j11 % j != 0) {
            return (j11 >= j || j % j11 != 0) ? n(j, j10, j11, roundingMode) : r41.y(j10, r41.b(j, j11, RoundingMode.UNNECESSARY));
        }
        return r41.b(j10, r41.b(j11, j, RoundingMode.UNNECESSARY), roundingMode);
    }

    public static void x(long[] jArr, long j) {
        long j10;
        RoundingMode roundingMode = RoundingMode.DOWN;
        int i4 = 0;
        if (j >= 1000000 && j % 1000000 == 0) {
            long jB = r41.b(j, 1000000L, RoundingMode.UNNECESSARY);
            while (i4 < jArr.length) {
                jArr[i4] = r41.b(jArr[i4], jB, roundingMode);
                i4++;
            }
            return;
        }
        if (j < 1000000 && 1000000 % j == 0) {
            long jB2 = r41.b(1000000L, j, RoundingMode.UNNECESSARY);
            while (i4 < jArr.length) {
                jArr[i4] = r41.y(jArr[i4], jB2);
                i4++;
            }
            return;
        }
        int i10 = 0;
        while (i10 < jArr.length) {
            long j11 = jArr[i10];
            if (j11 != 0) {
                if (j >= j11 && j % j11 == 0) {
                    jArr[i10] = r41.b(1000000L, r41.b(j, j11, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j >= j11 || j11 % j != 0) {
                    j10 = j;
                    jArr[i10] = n(j11, 1000000L, j10, roundingMode);
                } else {
                    jArr[i10] = r41.y(1000000L, r41.b(j11, j, RoundingMode.UNNECESSARY));
                }
                j10 = j;
            } else {
                j10 = j;
            }
            i10++;
            j = j10;
        }
    }

    public static long y(float f10, long j) {
        return f10 == 1.0f ? j : Math.round(j * ((double) f10));
    }
}
