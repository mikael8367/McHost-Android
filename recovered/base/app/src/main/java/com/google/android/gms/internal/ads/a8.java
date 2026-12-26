package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a8 implements q7 {
    public static final Pattern C = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f6166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t7 f6167b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LinkedHashMap f6169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6170e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6171f = -3.4028235E38f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f6168c = new bn0();

    public a8(List list) {
        if (list == null || list.isEmpty()) {
            this.f6166a = false;
            this.f6167b = null;
            return;
        }
        this.f6166a = true;
        byte[] bArr = (byte[]) list.get(0);
        Charset charset = StandardCharsets.UTF_8;
        String str = new String(bArr, charset);
        iz.l(str.startsWith("Format:"));
        t7 t7VarA = t7.a(str);
        t7VarA.getClass();
        this.f6167b = t7VarA;
        a(new bn0((byte[]) list.get(1)), charset);
    }

    public static long b(String str) {
        Matcher matcher = C.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = zr0.f15760a;
        long j = Long.parseLong(strGroup) * 3600000000L;
        long j10 = Long.parseLong(matcher.group(2)) * 60000000;
        return j + j10 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    public static int c(long j, ArrayList arrayList, ArrayList arrayList2) {
        int i4;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                i4 = 0;
                break;
            }
            if (((Long) arrayList.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) arrayList.get(size)).longValue() < j) {
                i4 = size + 1;
                break;
            }
        }
        arrayList.add(i4, Long.valueOf(j));
        arrayList2.add(i4, i4 == 0 ? new ArrayList() : new ArrayList((Collection) arrayList2.get(i4 - 1)));
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x02e4  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(bn0 bn0Var, Charset charset) {
        int i4;
        int i10;
        e8 e8Var;
        int i11;
        while (true) {
            String strN = bn0Var.n(charset);
            if (strN == null) {
                return;
            }
            int i12 = 91;
            int i13 = 0;
            if ("[Script Info]".equalsIgnoreCase(strN)) {
                while (true) {
                    String strN2 = bn0Var.n(charset);
                    if (strN2 == null) {
                        break;
                    }
                    if (bn0Var.B() != 0) {
                        int iT = bn0Var.t(charset);
                        if ((iT != 0 ? bp1.g(iT >>> 8) : 1114112) == 91) {
                            break;
                        }
                    }
                    String[] strArrSplit = strN2.split(":");
                    if (strArrSplit.length == 2) {
                        String strI = r41.i(strArrSplit[0].trim());
                        switch (strI.hashCode()) {
                            case 1879649548:
                                if (strI.equals("playresx")) {
                                    this.f6170e = Float.parseFloat(strArrSplit[1].trim());
                                }
                                break;
                            case 1879649549:
                                if (strI.equals("playresy")) {
                                    try {
                                        this.f6171f = Float.parseFloat(strArrSplit[1].trim());
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                                break;
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strN)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (true) {
                    b8 b8Var = null;
                    while (true) {
                        String strN3 = bn0Var.n(charset);
                        if (strN3 != null) {
                            if (bn0Var.B() != 0) {
                                int iT2 = bn0Var.t(charset);
                                if ((iT2 != 0 ? bp1.g(iT2 >>> 8) : 1114112) == i12) {
                                }
                            }
                            if (strN3.startsWith("Format:")) {
                                String[] strArrSplit2 = TextUtils.split(strN3.substring(7), ",");
                                int i14 = i13;
                                int i15 = -1;
                                int i16 = -1;
                                int i17 = -1;
                                int i18 = -1;
                                int i19 = -1;
                                int i20 = -1;
                                int i21 = -1;
                                int i22 = -1;
                                int i23 = -1;
                                int i24 = -1;
                                while (true) {
                                    int length = strArrSplit2.length;
                                    if (i14 < length) {
                                        String strI2 = r41.i(strArrSplit2[i14].trim());
                                        switch (strI2.hashCode()) {
                                            case -1178781136:
                                                if (strI2.equals("italic")) {
                                                    i21 = i14;
                                                }
                                                break;
                                            case -1026963764:
                                                if (strI2.equals("underline")) {
                                                    i22 = i14;
                                                }
                                                break;
                                            case -192095652:
                                                if (strI2.equals("strikeout")) {
                                                    i23 = i14;
                                                }
                                                break;
                                            case -70925746:
                                                if (strI2.equals("primarycolour")) {
                                                    i17 = i14;
                                                }
                                                break;
                                            case 3029637:
                                                if (strI2.equals("bold")) {
                                                    i20 = i14;
                                                }
                                                break;
                                            case 3373707:
                                                if (strI2.equals(MediationMetaData.KEY_NAME)) {
                                                    i15 = i14;
                                                }
                                                break;
                                            case 366554320:
                                                if (strI2.equals("fontsize")) {
                                                    i19 = i14;
                                                }
                                                break;
                                            case 767321349:
                                                if (strI2.equals("borderstyle")) {
                                                    i24 = i14;
                                                }
                                                break;
                                            case 1767875043:
                                                if (strI2.equals("alignment")) {
                                                    i16 = i14;
                                                }
                                                break;
                                            case 1988365454:
                                                if (strI2.equals("outlinecolour")) {
                                                    i18 = i14;
                                                }
                                                break;
                                        }
                                        i14++;
                                    } else if (i15 != -1) {
                                        b8Var = new b8(i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, length);
                                    }
                                }
                            } else {
                                if (strN3.startsWith("Style:")) {
                                    if (b8Var == null) {
                                        yv0.A("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strN3));
                                    } else {
                                        iz.l(strN3.startsWith("Style:"));
                                        String[] strArrSplit3 = TextUtils.split(strN3.substring(6), ",");
                                        int length2 = strArrSplit3.length;
                                        int i25 = b8Var.f6509k;
                                        if (length2 != i25) {
                                            String str = zr0.f15760a;
                                            Locale locale = Locale.US;
                                            yv0.A("SsaStyle", "Skipping malformed 'Style:' line (expected " + i25 + " values, found " + length2 + "): '" + strN3 + "'");
                                        } else {
                                            try {
                                                String strTrim = strArrSplit3[b8Var.f6500a].trim();
                                                int i26 = b8Var.f6501b;
                                                if (i26 != -1) {
                                                    String strTrim2 = strArrSplit3[i26].trim();
                                                    try {
                                                        i11 = Integer.parseInt(strTrim2.trim());
                                                        switch (i11) {
                                                            case 1:
                                                            case 2:
                                                            case 3:
                                                            case 4:
                                                            case 5:
                                                            case 6:
                                                            case 7:
                                                            case 8:
                                                            case 9:
                                                                break;
                                                            default:
                                                                yv0.A("SsaStyle", "Ignoring unknown alignment: ".concat(String.valueOf(strTrim2)));
                                                                i11 = -1;
                                                                break;
                                                        }
                                                    } catch (NumberFormatException unused2) {
                                                    }
                                                    i4 = i11;
                                                } else {
                                                    i4 = -1;
                                                }
                                                int i27 = b8Var.f6502c;
                                                Integer numA = i27 != -1 ? e8.a(strArrSplit3[i27].trim()) : null;
                                                int i28 = b8Var.f6503d;
                                                Integer numA2 = i28 != -1 ? e8.a(strArrSplit3[i28].trim()) : null;
                                                int i29 = b8Var.f6504e;
                                                float f10 = -3.4028235E38f;
                                                if (i29 != -1) {
                                                    String strTrim3 = strArrSplit3[i29].trim();
                                                    try {
                                                        f10 = Float.parseFloat(strTrim3);
                                                    } catch (NumberFormatException e10) {
                                                        StringBuilder sb2 = new StringBuilder(String.valueOf(strTrim3).length() + 29);
                                                        sb2.append("Failed to parse font size: '");
                                                        sb2.append(strTrim3);
                                                        sb2.append("'");
                                                        yv0.E("SsaStyle", sb2.toString(), e10);
                                                    }
                                                }
                                                float f11 = f10;
                                                int i30 = b8Var.f6505f;
                                                boolean z2 = i30 != -1 && e8.b(strArrSplit3[i30].trim());
                                                int i31 = b8Var.f6506g;
                                                boolean z8 = i31 != -1 && e8.b(strArrSplit3[i31].trim());
                                                int i32 = b8Var.f6507h;
                                                boolean z10 = i32 != -1 && e8.b(strArrSplit3[i32].trim());
                                                int i33 = b8Var.f6508i;
                                                boolean z11 = i33 != -1 && e8.b(strArrSplit3[i33].trim());
                                                int i34 = b8Var.j;
                                                if (i34 != -1) {
                                                    String strTrim4 = strArrSplit3[i34].trim();
                                                    try {
                                                        int i35 = Integer.parseInt(strTrim4.trim());
                                                        if (i35 == 1 || i35 == 3) {
                                                            i10 = i35;
                                                        } else {
                                                            yv0.A("SsaStyle", "Ignoring unknown BorderStyle: ".concat(String.valueOf(strTrim4)));
                                                            i10 = -1;
                                                        }
                                                    } catch (NumberFormatException unused3) {
                                                    }
                                                } else {
                                                    i10 = -1;
                                                }
                                                e8Var = new e8(strTrim, i4, numA, numA2, f11, z2, z8, z10, z11, i10);
                                            } catch (RuntimeException e11) {
                                                yv0.E("SsaStyle", a4.a.j(new StringBuilder(strN3.length() + 36), "Skipping malformed 'Style:' line: '", strN3, "'"), e11);
                                                e8Var = null;
                                            }
                                            if (e8Var != null) {
                                                linkedHashMap.put(e8Var.f7581a, e8Var);
                                            }
                                        }
                                        e8Var = null;
                                        if (e8Var != null) {
                                            linkedHashMap.put(e8Var.f7581a, e8Var);
                                        }
                                    }
                                }
                                i12 = 91;
                                i13 = 0;
                            }
                        }
                    }
                }
                this.f6169d = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strN)) {
                yv0.y("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strN)) {
                return;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:186:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:196:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x03e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x019a  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[Catch: RuntimeException -> 0x01e1, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x01e1, blocks: (B:75:0x01a3, B:77:0x01af, B:79:0x01b6, B:83:0x01cf, B:81:0x01c1), top: B:198:0x01a3 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01c1 A[Catch: RuntimeException -> 0x01e1, TRY_ENTER, TryCatch #1 {RuntimeException -> 0x01e1, blocks: (B:75:0x01a3, B:77:0x01af, B:79:0x01b6, B:83:0x01cf, B:81:0x01c1), top: B:198:0x01a3 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01cf A[Catch: RuntimeException -> 0x01e1, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x01e1, blocks: (B:75:0x01a3, B:77:0x01af, B:79:0x01b6, B:83:0x01cf, B:81:0x01c1), top: B:198:0x01a3 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e1  */
    /* JADX WARN: Failed to find 'out' block for switch in B:80:0x01be. Please report as an issue. */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.android.gms.internal.ads.q7
    public final void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        t7 t7VarA;
        Charset charset;
        t7 t7Var;
        bn0 bn0Var;
        int i11;
        int i12;
        float f10;
        float f11;
        int i13;
        Layout.Alignment alignment;
        int i14;
        float f12;
        float f13;
        float f14;
        float f15;
        Integer num;
        Matcher matcher;
        int i15;
        String strGroup;
        PointF pointF;
        String strGroup2;
        String strGroup3;
        int i16;
        a8 a8Var = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        bn0 bn0Var2 = a8Var.f6168c;
        bn0Var2.z(i4 + i10, bArr);
        bn0Var2.E(i4);
        Charset charsetQ = bn0Var2.q();
        if (charsetQ == null) {
            charsetQ = StandardCharsets.UTF_8;
        }
        if (a8Var.f6166a) {
            t7VarA = a8Var.f6167b;
        } else {
            a8Var.a(bn0Var2, charsetQ);
            t7VarA = null;
        }
        while (true) {
            String strN = bn0Var2.n(charsetQ);
            int i17 = 1;
            if (strN == null) {
                int i18 = 0;
                while (i18 < arrayList.size()) {
                    List list = (List) arrayList.get(i18);
                    if (!list.isEmpty()) {
                        if (i18 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i18)).longValue();
                        cVar.mo33zza(new l7(list, jLongValue, ((Long) arrayList2.get(i18 + 1)).longValue() - jLongValue));
                    } else if (i18 == 0) {
                        i18 = 0;
                        if (i18 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue2 = ((Long) arrayList2.get(i18)).longValue();
                        cVar.mo33zza(new l7(list, jLongValue2, ((Long) arrayList2.get(i18 + 1)).longValue() - jLongValue2));
                    }
                    i18++;
                }
                return;
            }
            if (strN.startsWith("Format:")) {
                t7VarA = t7.a(strN);
            } else {
                if (strN.startsWith("Dialogue:")) {
                    if (t7VarA == null) {
                        yv0.A("SsaParser", "Skipping dialogue line before complete format: ".concat(strN));
                    } else {
                        int i19 = t7VarA.f13146a;
                        iz.l(strN.startsWith("Dialogue:"));
                        String strSubstring = strN.substring(9);
                        int i20 = t7VarA.f13151f;
                        String[] strArrSplit = strSubstring.split(",", i20);
                        if (strArrSplit.length != i20) {
                            yv0.A("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strN));
                        } else {
                            if (i19 != -1) {
                                try {
                                    i11 = Integer.parseInt(strArrSplit[i19].trim());
                                } catch (RuntimeException unused) {
                                    a4.a.r(strArrSplit[i19], "Fail to parse layer: ", "SsaParser");
                                    i11 = 0;
                                }
                            } else {
                                i11 = 0;
                            }
                            long jB = b(strArrSplit[t7VarA.f13147b]);
                            if (jB == -9223372036854775807L) {
                                yv0.A("SsaParser", "Skipping invalid timing: ".concat(strN));
                                charset = charsetQ;
                                t7Var = t7VarA;
                                bn0Var = bn0Var2;
                            } else {
                                long jB2 = b(strArrSplit[t7VarA.f13148c]);
                                if (jB2 == -9223372036854775807L || jB2 <= jB) {
                                    charset = charsetQ;
                                    t7Var = t7VarA;
                                    bn0Var = bn0Var2;
                                    yv0.A("SsaParser", "Skipping invalid timing: ".concat(strN));
                                } else {
                                    LinkedHashMap linkedHashMap = a8Var.f6169d;
                                    e8 e8Var = (linkedHashMap == null || (i16 = t7VarA.f13149d) == -1) ? null : (e8) linkedHashMap.get(strArrSplit[i16].trim());
                                    String str = strArrSplit[t7VarA.f13150e];
                                    Matcher matcher2 = c8.f6823a.matcher(str);
                                    PointF pointF2 = null;
                                    int i21 = -1;
                                    while (matcher2.find()) {
                                        String strGroup4 = matcher2.group(i17);
                                        strGroup4.getClass();
                                        charsetQ = charsetQ;
                                        try {
                                            Matcher matcher3 = c8.f6824b.matcher(strGroup4);
                                            t7VarA = t7VarA;
                                            try {
                                                Matcher matcher4 = c8.f6825c.matcher(strGroup4);
                                                boolean zFind = matcher3.find();
                                                boolean zFind2 = matcher4.find();
                                                if (zFind) {
                                                    if (zFind2) {
                                                        bn0Var2 = bn0Var2;
                                                        matcher2 = matcher2;
                                                        try {
                                                            StringBuilder sb2 = new StringBuilder(strGroup4.length() + 82);
                                                            sb2.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
                                                            sb2.append(strGroup4);
                                                            sb2.append("'");
                                                            yv0.y("SsaStyle.Overrides", sb2.toString());
                                                        } catch (RuntimeException unused2) {
                                                        }
                                                    } else {
                                                        bn0Var2 = bn0Var2;
                                                        matcher2 = matcher2;
                                                    }
                                                    strGroup2 = matcher3.group(1);
                                                    strGroup3 = matcher3.group(2);
                                                } else {
                                                    bn0Var2 = bn0Var2;
                                                    matcher2 = matcher2;
                                                    if (zFind2) {
                                                        String strGroup5 = matcher4.group(1);
                                                        String strGroup6 = matcher4.group(2);
                                                        strGroup2 = strGroup5;
                                                        strGroup3 = strGroup6;
                                                    } else {
                                                        pointF = null;
                                                    }
                                                    if (pointF != null) {
                                                        pointF2 = pointF;
                                                    }
                                                    try {
                                                        matcher = c8.f6826d.matcher(strGroup4);
                                                        if (!matcher.find()) {
                                                            strGroup = matcher.group(1);
                                                            if (strGroup != null) {
                                                                throw null;
                                                            }
                                                            try {
                                                                i15 = Integer.parseInt(strGroup.trim());
                                                                switch (i15) {
                                                                    case 1:
                                                                    case 2:
                                                                    case 3:
                                                                    case 4:
                                                                    case 5:
                                                                    case 6:
                                                                    case 7:
                                                                    case 8:
                                                                    case 9:
                                                                        break;
                                                                    default:
                                                                        yv0.A("SsaStyle", "Ignoring unknown alignment: ".concat(strGroup));
                                                                        i15 = -1;
                                                                        break;
                                                                }
                                                            } catch (NumberFormatException unused3) {
                                                            }
                                                        } else {
                                                            i15 = -1;
                                                        }
                                                        if (i15 != -1) {
                                                            i21 = i15;
                                                        }
                                                    } catch (RuntimeException unused4) {
                                                    }
                                                    i17 = 1;
                                                }
                                                if (strGroup2 == null) {
                                                    throw null;
                                                }
                                                float f16 = Float.parseFloat(strGroup2.trim());
                                                if (strGroup3 == null) {
                                                    throw null;
                                                }
                                                pointF = new PointF(f16, Float.parseFloat(strGroup3.trim()));
                                                if (pointF != null) {
                                                    pointF2 = pointF;
                                                }
                                                matcher = c8.f6826d.matcher(strGroup4);
                                                if (!matcher.find()) {
                                                    strGroup = matcher.group(1);
                                                    if (strGroup != null) {
                                                        throw null;
                                                    }
                                                    i15 = Integer.parseInt(strGroup.trim());
                                                    switch (i15) {
                                                        case 1:
                                                        case 2:
                                                        case 3:
                                                        case 4:
                                                        case 5:
                                                        case 6:
                                                        case 7:
                                                        case 8:
                                                        case 9:
                                                            break;
                                                        default:
                                                            yv0.A("SsaStyle", "Ignoring unknown alignment: ".concat(strGroup));
                                                            i15 = -1;
                                                            break;
                                                    }
                                                } else {
                                                    i15 = -1;
                                                }
                                                if (i15 != -1) {
                                                    i21 = i15;
                                                }
                                                i17 = 1;
                                            } catch (RuntimeException unused5) {
                                                bn0Var2 = bn0Var2;
                                                matcher2 = matcher2;
                                            }
                                        } catch (RuntimeException unused6) {
                                            t7VarA = t7VarA;
                                        }
                                    }
                                    charset = charsetQ;
                                    t7Var = t7VarA;
                                    bn0Var = bn0Var2;
                                    String strReplace = c8.f6823a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f17 = a8Var.f6170e;
                                    float f18 = a8Var.f6171f;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    if (e8Var != null) {
                                        boolean z2 = e8Var.f7587g;
                                        Integer num2 = e8Var.f7583c;
                                        if (num2 != null) {
                                            f10 = -3.4028235E38f;
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        } else {
                                            f10 = -3.4028235E38f;
                                        }
                                        if (e8Var.j == 3 && (num = e8Var.f7584d) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f19 = e8Var.f7585e;
                                        if (f19 == f10 || f18 == f10) {
                                            f15 = -3.4028235E38f;
                                            i13 = Integer.MIN_VALUE;
                                        } else {
                                            f15 = f19 / f18;
                                            i13 = 1;
                                        }
                                        boolean z8 = e8Var.f7586f;
                                        if (z8 && z2) {
                                            i12 = 0;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i12 = 0;
                                            if (z8) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (z2) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (e8Var.f7588h) {
                                            spannableString.setSpan(new UnderlineSpan(), i12, spannableString.length(), 33);
                                        }
                                        if (e8Var.f7589i) {
                                            spannableString.setSpan(new StrikethroughSpan(), i12, spannableString.length(), 33);
                                        }
                                        f11 = f15;
                                    } else {
                                        i12 = 0;
                                        f10 = -3.4028235E38f;
                                        f11 = -3.4028235E38f;
                                        i13 = Integer.MIN_VALUE;
                                    }
                                    if (i21 == -1) {
                                        i21 = e8Var != null ? e8Var.f7582b : -1;
                                    }
                                    switch (i21) {
                                        case 0:
                                        default:
                                            a4.a.q("Unknown alignment: ", s.f0.e(i21, 19), i21, "SsaParser");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    int i22 = Integer.MIN_VALUE;
                                    switch (i21) {
                                        case 0:
                                        default:
                                            a4.a.q("Unknown alignment: ", s.f0.e(i21, 19), i21, "SsaParser");
                                        case -1:
                                            i14 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i14 = i12;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i14 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i14 = 2;
                                            break;
                                    }
                                    switch (i21) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            a4.a.q("Unknown alignment: ", s.f0.e(i21, 19), i21, "SsaParser");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i22 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i22 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i22 = i12;
                                            break;
                                    }
                                    if (pointF2 == 0 || f18 == f10 || f17 == f10) {
                                        float f20 = 0.05f;
                                        if (i14 == 0) {
                                            f12 = 0.05f;
                                        } else if (i14 != 1) {
                                            f12 = i14 != 2 ? f10 : 0.95f;
                                        } else {
                                            f12 = 0.5f;
                                        }
                                        if (i22 != 0) {
                                            f20 = i22 != 1 ? i22 != 2 ? f10 : 0.95f : 0.5f;
                                        }
                                        f13 = f12;
                                        f14 = f20;
                                    } else {
                                        f13 = pointF2.x / f17;
                                        f14 = pointF2.y / f18;
                                    }
                                    f50 f50Var = new f50(spannableString, alignment, null, null, f14, i12, i22, f13, i14, i13, f11, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i11);
                                    int iC = c(jB2, arrayList2, arrayList);
                                    for (int iC2 = c(jB, arrayList2, arrayList); iC2 < iC; iC2++) {
                                        ((List) arrayList.get(iC2)).add(f50Var);
                                    }
                                }
                            }
                        }
                    }
                    charset = charsetQ;
                    t7Var = t7VarA;
                    bn0Var = bn0Var2;
                } else {
                    charset = charsetQ;
                    t7Var = t7VarA;
                    bn0Var = bn0Var2;
                }
                a8Var = this;
                charsetQ = charset;
                t7VarA = t7Var;
                bn0Var2 = bn0Var;
            }
        }
    }
}
