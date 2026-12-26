package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class y8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f14790a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f14791b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f14792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f14793d;

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f14792c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f14793d = Collections.unmodifiableMap(map2);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    public static SpannedString a(String str, String str2, List list) {
        int i4;
        int i10;
        int i11;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            String strTrim = "";
            if (i13 >= str2.length()) {
                break;
            }
            int i14 = i13 + 1;
            char cCharAt = str2.charAt(i13);
            if (cCharAt == '&') {
                int iIndexOf = str2.indexOf(59, i14);
                int iIndexOf2 = str2.indexOf(32, i14);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i14, iIndexOf);
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode != 3309) {
                        if (iHashCode != 3464) {
                            if (iHashCode != 96708) {
                                if (iHashCode == 3374865 && strSubstring.equals("nbsp")) {
                                    spannableStringBuilder.append(' ');
                                } else {
                                    StringBuilder sb2 = new StringBuilder(strSubstring.length() + 33);
                                    sb2.append("ignoring unsupported entity: '&");
                                    sb2.append(strSubstring);
                                    sb2.append(";'");
                                    yv0.A("WebvttCueParser", sb2.toString());
                                }
                            } else if (strSubstring.equals("amp")) {
                                spannableStringBuilder.append('&');
                            } else {
                                StringBuilder sb3 = new StringBuilder(strSubstring.length() + 33);
                                sb3.append("ignoring unsupported entity: '&");
                                sb3.append(strSubstring);
                                sb3.append(";'");
                                yv0.A("WebvttCueParser", sb3.toString());
                            }
                        } else if (strSubstring.equals("lt")) {
                            spannableStringBuilder.append('<');
                        } else {
                            StringBuilder sb4 = new StringBuilder(strSubstring.length() + 33);
                            sb4.append("ignoring unsupported entity: '&");
                            sb4.append(strSubstring);
                            sb4.append(";'");
                            yv0.A("WebvttCueParser", sb4.toString());
                        }
                    } else if (strSubstring.equals("gt")) {
                        spannableStringBuilder.append('>');
                    } else {
                        StringBuilder sb5 = new StringBuilder(strSubstring.length() + 33);
                        sb5.append("ignoring unsupported entity: '&");
                        sb5.append(strSubstring);
                        sb5.append(";'");
                        yv0.A("WebvttCueParser", sb5.toString());
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i13 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
                i12 = 0;
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
            } else if (i14 < str2.length()) {
                char cCharAt2 = str2.charAt(i14);
                int iIndexOf3 = str2.indexOf(62, i14);
                int length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                int i15 = length - 2;
                if (str2.charAt(i15) == '/') {
                    i10 = i12;
                    i4 = 1;
                } else {
                    i4 = i12;
                    i10 = i4;
                }
                int i16 = i13 + (cCharAt2 == '/' ? 2 : 1);
                if (i4 == 0) {
                    i15 = length - 1;
                }
                String strSubstring2 = str2.substring(i16, i15);
                if (strSubstring2.trim().isEmpty()) {
                    i11 = i10;
                } else {
                    String strTrim2 = strSubstring2.trim();
                    iz.l(!strTrim2.isEmpty());
                    String str3 = zr0.f15760a;
                    String str4 = strTrim2.split("[ \\.]", 2)[i10];
                    int iHashCode2 = str4.hashCode();
                    if (iHashCode2 == 98 ? !str4.equals("b") : iHashCode2 == 99 ? !str4.equals("c") : iHashCode2 == 105 ? !str4.equals("i") : iHashCode2 == 3650 ? !str4.equals("rt") : iHashCode2 == 3314158 ? !str4.equals("lang") : iHashCode2 == 3511770 ? !str4.equals("ruby") : iHashCode2 == 117 ? !str4.equals("u") : !(iHashCode2 == 118 && str4.equals("v"))) {
                        i11 = i10;
                    } else {
                        if (cCharAt2 == '/') {
                            while (!arrayDeque.isEmpty()) {
                                v8 v8Var = (v8) arrayDeque.pop();
                                d(str, v8Var, arrayList, spannableStringBuilder, list);
                                if (arrayDeque.isEmpty()) {
                                    arrayList.clear();
                                } else {
                                    arrayList.add(new u8(v8Var, spannableStringBuilder.length()));
                                }
                                if (v8Var.f13823a.equals(str4)) {
                                    break;
                                }
                            }
                        } else if (i4 == 0) {
                            int length2 = spannableStringBuilder.length();
                            String strTrim3 = strSubstring2.trim();
                            iz.l(!strTrim3.isEmpty());
                            int iIndexOf4 = strTrim3.indexOf(" ");
                            if (iIndexOf4 == -1) {
                                i11 = i10;
                            } else {
                                strTrim = strTrim3.substring(iIndexOf4).trim();
                                i11 = i10;
                                strTrim3 = strTrim3.substring(i11, iIndexOf4);
                            }
                            String[] strArrSplit = strTrim3.split("\\.", -1);
                            String str5 = strArrSplit[i11];
                            HashSet hashSet = new HashSet();
                            for (int i17 = 1; i17 < strArrSplit.length; i17++) {
                                hashSet.add(strArrSplit[i17]);
                            }
                            arrayDeque.push(new v8(str5, length2, strTrim, hashSet));
                        }
                        i11 = i10;
                    }
                }
                i13 = length;
                i12 = i11;
            }
            i13 = i14;
            i12 = 0;
        }
        while (!arrayDeque.isEmpty()) {
            d(str, (v8) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        d(str, new v8("", i12, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public static t8 b(String str, Matcher matcher, bn0 bn0Var, ArrayList arrayList) {
        x8 x8Var = new x8();
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw null;
            }
            x8Var.f14481a = iz.e(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                throw null;
            }
            x8Var.f14482b = iz.e(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            c(strGroup3, x8Var);
            StringBuilder sb2 = new StringBuilder();
            String strN = bn0Var.n(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strN)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strN.trim());
                strN = bn0Var.n(StandardCharsets.UTF_8);
            }
            x8Var.f14483c = a(str, sb2.toString(), arrayList);
            return new t8(x8Var.a().a(), x8Var.f14481a, x8Var.f14482b);
        } catch (IllegalArgumentException unused) {
            yv0.A("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0190 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    public static void c(String str, x8 x8Var) {
        int i4;
        int i10;
        int i11;
        int i12;
        Matcher matcher = f14791b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        String strSubstring = strGroup2.substring(iIndexOf + 1);
                        switch (strSubstring) {
                            case "center":
                            case "middle":
                                i12 = 1;
                                break;
                            case "end":
                                i12 = 2;
                                break;
                            case "start":
                                i12 = 0;
                                break;
                            default:
                                yv0.A("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                i12 = Integer.MIN_VALUE;
                                break;
                        }
                        x8Var.f14487g = i12;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    if (strGroup2.endsWith("%")) {
                        x8Var.f14485e = iz.p(strGroup2);
                        x8Var.f14486f = 0;
                    } else {
                        x8Var.f14485e = Integer.parseInt(strGroup2);
                        x8Var.f14486f = 1;
                    }
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2) {
                        case "center":
                        case "middle":
                            if (!strGroup2.equals("center")) {
                                yv0.A("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                            }
                            i4 = 2;
                            break;
                        case "end":
                            i4 = 3;
                            break;
                        case "left":
                            i4 = 4;
                            break;
                        case "right":
                            i4 = 5;
                            break;
                        case "start":
                            i4 = 1;
                            break;
                        default:
                            yv0.A("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                    }
                    x8Var.f14484d = i4;
                } else if ("position".equals(strGroup)) {
                    int iIndexOf2 = strGroup2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        String strSubstring2 = strGroup2.substring(iIndexOf2 + 1);
                        switch (strSubstring2) {
                            case "line-left":
                                i11 = 0;
                                break;
                            case "center":
                                i11 = 1;
                                break;
                            case "line-right":
                                i11 = 2;
                                break;
                            case "middle":
                                i11 = 1;
                                break;
                            case "end":
                                i11 = 2;
                                break;
                            case "start":
                                i11 = 0;
                                break;
                            default:
                                yv0.A("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring2));
                                i11 = Integer.MIN_VALUE;
                                break;
                        }
                        x8Var.f14489i = i11;
                        strGroup2 = strGroup2.substring(0, iIndexOf2);
                    }
                    x8Var.f14488h = iz.p(strGroup2);
                } else if ("size".equals(strGroup)) {
                    x8Var.j = iz.p(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    int iHashCode = strGroup2.hashCode();
                    if (iHashCode != 3462) {
                        if (iHashCode == 3642 && strGroup2.equals("rl")) {
                            i10 = 1;
                        } else {
                            yv0.A("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i10 = Integer.MIN_VALUE;
                        }
                    } else if (strGroup2.equals("lr")) {
                        i10 = 2;
                    } else {
                        yv0.A("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                        i10 = Integer.MIN_VALUE;
                    }
                    x8Var.f14490k = i10;
                } else {
                    StringBuilder sb2 = new StringBuilder(strGroup.length() + 21 + strGroup2.length());
                    sb2.append("Unknown cue setting ");
                    sb2.append(strGroup);
                    sb2.append(":");
                    sb2.append(strGroup2);
                    yv0.A("WebvttCueParser", sb2.toString());
                }
            } catch (NumberFormatException unused) {
                yv0.A("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }

    public static void d(String str, v8 v8Var, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i4;
        int i10;
        int i11;
        int i12 = v8Var.f13824b;
        int length = spannableStringBuilder.length();
        String str2 = v8Var.f13823a;
        int iHashCode = str2.hashCode();
        int i13 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode == 3511770) {
                        if (!str2.equals("ruby")) {
                            return;
                        }
                        int iE = e(list2, str, v8Var);
                        ArrayList arrayList = new ArrayList(list.size());
                        arrayList.addAll(list);
                        Collections.sort(arrayList, d.K);
                        int i14 = i12;
                        int i15 = 0;
                        int length2 = 0;
                        while (i15 < arrayList.size()) {
                            if ("rt".equals(((u8) arrayList.get(i15)).f13505a.f13823a)) {
                                u8 u8Var = (u8) arrayList.get(i15);
                                int iE2 = e(list2, str, u8Var.f13505a);
                                if (iE2 == i13) {
                                    iE2 = iE != i13 ? iE : 1;
                                }
                                int i16 = u8Var.f13505a.f13824b - length2;
                                int i17 = u8Var.f13506b - length2;
                                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i16, i17);
                                spannableStringBuilder.delete(i16, i17);
                                spannableStringBuilder.setSpan(new w60(charSequenceSubSequence.toString(), iE2), i14, i16, 33);
                                length2 += charSequenceSubSequence.length();
                                i14 = i16;
                            }
                            i15++;
                            i13 = -1;
                        }
                    } else if (iHashCode != 98) {
                        if (iHashCode == 99) {
                            if (!str2.equals("c")) {
                                return;
                            }
                            for (String str3 : v8Var.f13826d) {
                                Map map = f14792c;
                                if (map.containsKey(str3)) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i12, length, 33);
                                } else {
                                    Map map2 = f14793d;
                                    if (map2.containsKey(str3)) {
                                        spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i12, length, 33);
                                    }
                                }
                            }
                        } else if (iHashCode != 117) {
                            if (iHashCode != 118 || !str2.equals("v")) {
                                return;
                            } else {
                                spannableStringBuilder.setSpan(new g80(v8Var.f13825c), i12, length, 33);
                            }
                        } else if (!str2.equals("u")) {
                            return;
                        } else {
                            spannableStringBuilder.setSpan(new UnderlineSpan(), i12, length, 33);
                        }
                    } else if (!str2.equals("b")) {
                        return;
                    } else {
                        spannableStringBuilder.setSpan(new StyleSpan(1), i12, length, 33);
                    }
                } else if (!str2.equals("lang")) {
                    return;
                }
            } else if (!str2.equals("i")) {
                return;
            } else {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, length, 33);
            }
        } else if (!str2.equals("")) {
            return;
        }
        ArrayList arrayListF = f(list2, str, v8Var);
        for (int i18 = 0; i18 < arrayListF.size(); i18++) {
            s8 s8Var = ((w8) arrayListF.get(i18)).f14134b;
            int i19 = s8Var.f12713k;
            if (i19 == -1 && s8Var.f12714l == -1) {
                i4 = -1;
            } else {
                i4 = (s8Var.f12714l == 1 ? (char) 2 : (char) 0) | (i19 == 1 ? (char) 1 : (char) 0);
            }
            if (i4 != -1) {
                int i20 = s8Var.f12713k;
                if (i20 == -1 && s8Var.f12714l == -1) {
                    i11 = -1;
                    i10 = 1;
                } else {
                    i10 = 1;
                    i11 = (i20 == 1 ? 1 : 0) | (s8Var.f12714l == 1 ? 2 : 0);
                }
                r41.k(spannableStringBuilder, new StyleSpan(i11), i12, length);
            } else {
                i10 = 1;
            }
            if (s8Var.j == i10) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, length, 33);
            }
            if (s8Var.f12710g) {
                if (!s8Var.f12710g) {
                    throw new IllegalStateException("Font color not defined");
                }
                r41.k(spannableStringBuilder, new ForegroundColorSpan(s8Var.f12709f), i12, length);
            }
            if (s8Var.f12712i) {
                if (!s8Var.f12712i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                r41.k(spannableStringBuilder, new BackgroundColorSpan(s8Var.f12711h), i12, length);
            }
            if (s8Var.f12708e != null) {
                r41.k(spannableStringBuilder, new TypefaceSpan(s8Var.f12708e), i12, length);
            }
            int i21 = s8Var.f12715m;
            if (i21 == 1) {
                r41.k(spannableStringBuilder, new AbsoluteSizeSpan((int) s8Var.f12716n, true), i12, length);
            } else if (i21 == 2) {
                r41.k(spannableStringBuilder, new RelativeSizeSpan(s8Var.f12716n), i12, length);
            } else if (i21 == 3) {
                r41.k(spannableStringBuilder, new RelativeSizeSpan(s8Var.f12716n / 100.0f), i12, length);
            }
            if (s8Var.f12718p) {
                spannableStringBuilder.setSpan(new n60(), i12, length, 33);
            }
        }
    }

    public static int e(List list, String str, v8 v8Var) {
        ArrayList arrayListF = f(list, str, v8Var);
        for (int i4 = 0; i4 < arrayListF.size(); i4++) {
            int i10 = ((w8) arrayListF.get(i4)).f14134b.f12717o;
            if (i10 != -1) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    public static ArrayList f(List list, String str, v8 v8Var) {
        int size;
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            s8 s8Var = (s8) list.get(i4);
            String str2 = v8Var.f13823a;
            Set set = v8Var.f13826d;
            String str3 = v8Var.f13825c;
            if (!s8Var.f12704a.isEmpty() || !s8Var.f12705b.isEmpty() || !s8Var.f12706c.isEmpty() || !s8Var.f12707d.isEmpty()) {
                int iA = s8.a(s8Var.f12707d, s8.a(s8Var.f12705b, s8.a(s8Var.f12704a, 0, 1073741824, str), 2, str2), 4, str3);
                if (iA == -1 || !set.containsAll(s8Var.f12706c)) {
                    size = 0;
                } else {
                    size = iA + (s8Var.f12706c.size() * 4);
                }
            } else if (TextUtils.isEmpty(str2)) {
                size = 1;
            } else {
                size = 0;
            }
            if (size > 0) {
                arrayList.add(new w8(size, s8Var));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
