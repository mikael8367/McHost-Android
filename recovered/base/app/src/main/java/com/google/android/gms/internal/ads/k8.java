package com.google.android.gms.internal.ads;

import android.text.Layout;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k8 implements q7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlPullParserFactory f9749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f9744b = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f9745c = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f9746d = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f9747e = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f9748f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern C = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    public static final Pattern D = Pattern.compile("^(\\d+) (\\d+)$");
    public static final j8 E = new j8(30.0f, 1, 1);

    public k8() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f9749a = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e10) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e10);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:125:0x0229 A[Catch: o7 -> 0x0291, TryCatch #2 {o7 -> 0x0291, blocks: (B:94:0x01b8, B:97:0x01d3, B:100:0x01e5, B:102:0x01eb, B:104:0x01f2, B:113:0x020a, B:123:0x0223, B:125:0x0229, B:126:0x0231, B:127:0x0232, B:128:0x024f, B:117:0x0215, B:122:0x0221, B:129:0x0250, B:130:0x0251, B:131:0x026e, B:99:0x01da, B:132:0x026f, B:133:0x0290), top: B:235:0x01b8 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x036a  */
    /* JADX WARN: Code duplicated, block: B:188:0x039c  */
    /* JADX WARN: Code duplicated, block: B:246:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0111  */
    /* JADX WARN: Code duplicated, block: B:63:0x013e  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static m8 b(XmlPullParser xmlPullParser, m8 m8Var) {
        Matcher matcher;
        String strGroup;
        h8 h8Var;
        int i4;
        int i10;
        int attributeCount = xmlPullParser.getAttributeCount();
        boolean z2 = false;
        m8 m8VarC = m8Var;
        for (int i11 = 0; i11 < attributeCount; i11++) {
            String attributeValue = xmlPullParser.getAttributeValue(i11);
            String attributeName = xmlPullParser.getAttributeName(i11);
            int i12 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    if (attributeName.equals("fontStyle")) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10494i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                        continue;
                    }
                    break;
                case -1289044182:
                    if (attributeName.equals("extent")) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10505u = attributeValue;
                    } else {
                        continue;
                    }
                    break;
                case -1224696685:
                    if (attributeName.equals("fontFamily")) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10486a = attributeValue;
                    } else {
                        continue;
                    }
                    break;
                case -1065511464:
                    if (attributeName.equals("textAlign")) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10499o = d(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                case -1008619738:
                    if (attributeName.equals("origin")) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10504t = attributeValue;
                    } else {
                        continue;
                    }
                    break;
                case -879295043:
                    if (attributeName.equals("textDecoration")) {
                        String strI = r41.i(attributeValue);
                        switch (strI.hashCode()) {
                            case -1461280213:
                                if (strI.equals("nounderline")) {
                                    m8VarC = c(m8VarC);
                                    z2 = false;
                                    m8VarC.f10492g = 0;
                                }
                                break;
                            case -1026963764:
                                if (strI.equals("underline")) {
                                    m8VarC = c(m8VarC);
                                    m8VarC.f10492g = 1;
                                }
                                break;
                            case 913457136:
                                if (strI.equals("nolinethrough")) {
                                    m8VarC = c(m8VarC);
                                    z2 = false;
                                    m8VarC.f10491f = 0;
                                }
                                break;
                            case 1679736913:
                                if (strI.equals("linethrough")) {
                                    m8VarC = c(m8VarC);
                                    m8VarC.f10491f = 1;
                                }
                                break;
                        }
                    }
                    break;
                case -734428249:
                    if (attributeName.equals("fontWeight")) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10493h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    }
                    break;
                case 3355:
                    if (attributeName.equals("id") && "style".equals(xmlPullParser.getName())) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10496l = attributeValue;
                    }
                    break;
                case 3511770:
                    if (attributeName.equals("ruby")) {
                        String strI2 = r41.i(attributeValue);
                        switch (strI2.hashCode()) {
                            case -618561360:
                                if (strI2.equals("baseContainer")) {
                                    m8VarC = c(m8VarC);
                                    m8VarC.f10497m = 2;
                                }
                                break;
                            case -410956671:
                                if (strI2.equals("container")) {
                                    m8VarC = c(m8VarC);
                                    m8VarC.f10497m = 1;
                                }
                                break;
                            case -250518009:
                                if (strI2.equals("delimiter")) {
                                    m8VarC = c(m8VarC);
                                    m8VarC.f10497m = 4;
                                }
                                break;
                            case -136074796:
                                if (strI2.equals("textContainer")) {
                                    m8VarC = c(m8VarC);
                                    m8VarC.f10497m = 3;
                                }
                                break;
                            case 3016401:
                                if (strI2.equals("base")) {
                                    m8VarC = c(m8VarC);
                                    m8VarC.f10497m = 2;
                                }
                                break;
                            case 3556653:
                                if (strI2.equals("text")) {
                                    m8VarC = c(m8VarC);
                                    m8VarC.f10497m = 3;
                                }
                                break;
                        }
                    }
                    break;
                case 94842723:
                    if (attributeName.equals("color")) {
                        m8VarC = c(m8VarC);
                        try {
                            m8VarC.f10487b = qb0.a(attributeValue, false);
                            m8VarC.f10488c = true;
                        } catch (IllegalArgumentException unused) {
                            a4.a.r(attributeValue, "Failed parsing color value: ", "TtmlParser");
                        }
                    }
                    break;
                case 109403361:
                    if (attributeName.equals("shear")) {
                        m8 m8VarC2 = c(m8VarC);
                        Matcher matcher2 = f9747e.matcher(attributeValue);
                        float fMin = Float.MAX_VALUE;
                        if (matcher2.matches()) {
                            try {
                                String strGroup2 = matcher2.group(1);
                                if (strGroup2 == null) {
                                    throw null;
                                }
                                fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup2)));
                            } catch (NumberFormatException e10) {
                                yv0.E("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e10);
                            }
                        } else {
                            a4.a.r(attributeValue, "Invalid value for shear: ", "TtmlParser");
                        }
                        m8VarC2.f10503s = fMin;
                        m8VarC = m8VarC2;
                    }
                    break;
                case 110138194:
                    if (attributeName.equals("textCombine")) {
                        String strI3 = r41.i(attributeValue);
                        int iHashCode = strI3.hashCode();
                        if (iHashCode == 96673) {
                            if (strI3.equals("all")) {
                                m8VarC = c(m8VarC);
                                m8VarC.f10501q = 1;
                            }
                        } else if (iHashCode == 3387192 && strI3.equals("none")) {
                            m8VarC = c(m8VarC);
                            z2 = false;
                            m8VarC.f10501q = 0;
                        }
                        break;
                    }
                    break;
                case 365601008:
                    if (attributeName.equals("fontSize")) {
                        try {
                            m8VarC = c(m8VarC);
                            String str = zr0.f15760a;
                            String[] strArrSplit = attributeValue.split("\\s+", -1);
                            int length = strArrSplit.length;
                            Pattern pattern = f9746d;
                            if (length == 1) {
                                matcher = pattern.matcher(attributeValue);
                            } else {
                                if (length != 2) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 41);
                                    sb2.append("Invalid number of entries for fontSize: ");
                                    sb2.append(length);
                                    sb2.append(".");
                                    throw new o7(sb2.toString());
                                }
                                matcher = pattern.matcher(strArrSplit[1]);
                                yv0.A("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                            }
                            if (!matcher.matches()) {
                                StringBuilder sb3 = new StringBuilder(attributeValue.length() + 36);
                                sb3.append("Invalid expression for fontSize: '");
                                sb3.append(attributeValue);
                                sb3.append("'.");
                                throw new o7(sb3.toString());
                            }
                            String strGroup3 = matcher.group(3);
                            if (strGroup3 == null) {
                                throw null;
                            }
                            int iHashCode2 = strGroup3.hashCode();
                            if (iHashCode2 == 37) {
                                if (!strGroup3.equals("%")) {
                                    StringBuilder sb4 = new StringBuilder(strGroup3.length() + 30);
                                    sb4.append("Invalid unit for fontSize: '");
                                    sb4.append(strGroup3);
                                    sb4.append("'.");
                                    throw new o7(sb4.toString());
                                }
                                m8VarC.j = 3;
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                m8VarC.f10495k = Float.parseFloat(strGroup);
                            } else if (iHashCode2 == 3240) {
                                if (!strGroup3.equals("em")) {
                                    StringBuilder sb5 = new StringBuilder(strGroup3.length() + 30);
                                    sb5.append("Invalid unit for fontSize: '");
                                    sb5.append(strGroup3);
                                    sb5.append("'.");
                                    throw new o7(sb5.toString());
                                }
                                m8VarC.j = 2;
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                m8VarC.f10495k = Float.parseFloat(strGroup);
                            } else {
                                if (iHashCode2 != 3592 || !strGroup3.equals("px")) {
                                    StringBuilder sb6 = new StringBuilder(strGroup3.length() + 30);
                                    sb6.append("Invalid unit for fontSize: '");
                                    sb6.append(strGroup3);
                                    sb6.append("'.");
                                    throw new o7(sb6.toString());
                                }
                                m8VarC.j = 1;
                                strGroup = matcher.group(1);
                                if (strGroup == null) {
                                    throw null;
                                }
                                m8VarC.f10495k = Float.parseFloat(strGroup);
                            }
                        } catch (o7 unused2) {
                            a4.a.r(attributeValue, "Failed parsing fontSize value: ", "TtmlParser");
                        }
                    }
                    break;
                case 921125321:
                    if (attributeName.equals("textEmphasis")) {
                        m8VarC = c(m8VarC);
                        Pattern pattern2 = h8.f8589d;
                        if (attributeValue == null) {
                            h8Var = null;
                        } else {
                            String strI4 = r41.i(attributeValue.trim());
                            if (strI4.isEmpty()) {
                                h8Var = null;
                            } else {
                                String[] strArrSplit2 = TextUtils.split(strI4, h8.f8589d);
                                int length2 = strArrSplit2.length;
                                b71 b71VarN = length2 != 0 ? length2 != 1 ? b71.n((Object[]) strArrSplit2.clone(), length2) : new c71(strArrSplit2[z2 ? 1 : 0]) : x71.F;
                                String str2 = (String) iz.r(bp1.j(h8.f8593h, b71VarN), "outside");
                                int iHashCode3 = str2.hashCode();
                                if (iHashCode3 != -1106037339) {
                                    if (iHashCode3 == 92734940 && str2.equals("after")) {
                                        i4 = 2;
                                    } else {
                                        i4 = 1;
                                    }
                                } else if (str2.equals("outside")) {
                                    i4 = -2;
                                } else {
                                    i4 = 1;
                                }
                                z71 z71VarJ = bp1.j(h8.f8590e, b71VarN);
                                if (z71VarJ.isEmpty()) {
                                    z71 z71VarJ2 = bp1.j(h8.f8592g, b71VarN);
                                    z71 z71VarJ3 = bp1.j(h8.f8591f, b71VarN);
                                    if (z71VarJ2.isEmpty() && z71VarJ3.isEmpty()) {
                                        i10 = 0;
                                    } else {
                                        String str3 = (String) iz.r(z71VarJ2, "filled");
                                        i10 = (str3.hashCode() == 3417674 && str3.equals("open")) ? 2 : 1;
                                        String str4 = (String) iz.r(z71VarJ3, "circle");
                                        int iHashCode4 = str4.hashCode();
                                        if (iHashCode4 != -905816648) {
                                            if (iHashCode4 == 99657 && str4.equals("dot")) {
                                                i12 = 2;
                                            } else {
                                                i12 = 1;
                                            }
                                        } else if (str4.equals("sesame")) {
                                            i12 = 3;
                                        } else {
                                            i12 = 1;
                                        }
                                    }
                                } else {
                                    String str5 = (String) new e71(z71VarJ, z71VarJ.f15589a, z71VarJ.f15590b).next();
                                    if (str5.hashCode() == 3387192 && str5.equals("none")) {
                                        i10 = 0;
                                        i12 = 0;
                                    } else {
                                        i10 = 0;
                                    }
                                }
                                h8Var = new h8(i12, i10, i4);
                            }
                        }
                        m8VarC.f10502r = h8Var;
                        break;
                    }
                    break;
                case 1115953443:
                    if (attributeName.equals("rubyPosition")) {
                        String strI5 = r41.i(attributeValue);
                        int iHashCode5 = strI5.hashCode();
                        if (iHashCode5 != -1392885889) {
                            if (iHashCode5 == 92734940 && strI5.equals("after")) {
                                m8VarC = c(m8VarC);
                                m8VarC.f10498n = 2;
                            }
                        } else if (strI5.equals("before")) {
                            m8VarC = c(m8VarC);
                            m8VarC.f10498n = 1;
                        }
                    } else {
                        continue;
                    }
                    break;
                case 1287124693:
                    if (attributeName.equals("backgroundColor")) {
                        m8VarC = c(m8VarC);
                        try {
                            m8VarC.f10489d = qb0.a(attributeValue, z2);
                            m8VarC.f10490e = true;
                        } catch (IllegalArgumentException unused3) {
                            a4.a.r(attributeValue, "Failed parsing background value: ", "TtmlParser");
                        }
                    } else {
                        continue;
                    }
                    break;
                case 1587328867:
                    if (attributeName.equals("displayAlign")) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10506v = attributeValue;
                    } else {
                        continue;
                    }
                    break;
                case 1754920356:
                    if (attributeName.equals("multiRowAlign")) {
                        m8VarC = c(m8VarC);
                        m8VarC.f10500p = d(attributeValue);
                    } else {
                        continue;
                    }
                    break;
                default:
                    continue;
                    break;
            }
            z2 = false;
        }
        return m8VarC;
    }

    public static m8 c(m8 m8Var) {
        return m8Var == null ? new m8() : m8Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Layout.Alignment d(String str) {
        String strI = r41.i(str);
        switch (strI.hashCode()) {
            case -1364013995:
                if (strI.equals("center")) {
                    return Layout.Alignment.ALIGN_CENTER;
                }
                return null;
            case 100571:
                if (!strI.equals("end")) {
                    return null;
                }
                break;
            case 3317767:
                if (!strI.equals("left")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            case 108511772:
                if (!strI.equals("right")) {
                    return null;
                }
                break;
            case 109757538:
                if (!strI.equals("start")) {
                    return null;
                }
                return Layout.Alignment.ALIGN_NORMAL;
            default:
                return null;
        }
        return Layout.Alignment.ALIGN_OPPOSITE;
    }

    public static long f(String str, j8 j8Var) throws o7 {
        double d10;
        double d11;
        Matcher matcher = f9744b.matcher(str);
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j10 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d12 = j + j10;
            double d13 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d14 = 0.0d;
            double d15 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d16 = d12 + d13;
            String strGroup5 = matcher.group(5);
            double d17 = strGroup5 != null ? Long.parseLong(strGroup5) / j8Var.f9314a : 0.0d;
            double d18 = d16 + d15;
            String strGroup6 = matcher.group(6);
            if (strGroup6 != null) {
                d14 = (Long.parseLong(strGroup6) / ((double) j8Var.f9315b)) / ((double) j8Var.f9314a);
            }
            return (long) ((d18 + d17 + d14) * 1000000.0d);
        }
        Matcher matcher2 = f9745c.matcher(str);
        if (!matcher2.matches()) {
            throw new o7("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup7 = matcher2.group(1);
        strGroup7.getClass();
        double d19 = Double.parseDouble(strGroup7);
        String strGroup8 = matcher2.group(2);
        strGroup8.getClass();
        int iHashCode = strGroup8.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode == 115) {
                            strGroup8.equals("s");
                        } else if (iHashCode == 116 && strGroup8.equals("t")) {
                            d10 = j8Var.f9316c;
                            d19 /= d10;
                        }
                    } else if (strGroup8.equals("ms")) {
                        d10 = 1000.0d;
                        d19 /= d10;
                    }
                } else if (strGroup8.equals("m")) {
                    d11 = 60.0d;
                    d19 *= d11;
                }
            } else if (strGroup8.equals("h")) {
                d11 = 3600.0d;
                d19 *= d11;
            }
        } else if (strGroup8.equals("f")) {
            d10 = j8Var.f9314a;
            d19 /= d10;
        }
        return (long) (d19 * 1000000.0d);
    }

    /* JADX WARN: Code duplicated, block: B:160:0x0354  */
    /* JADX WARN: Code duplicated, block: B:163:0x0366  */
    /* JADX WARN: Code duplicated, block: B:166:0x036f A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, NumberFormatException -> 0x0387, TryCatch #2 {NumberFormatException -> 0x0387, blocks: (B:164:0x0369, B:166:0x036f, B:168:0x037c, B:170:0x0385, B:171:0x0386), top: B:435:0x0369, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x037c A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, NumberFormatException -> 0x0387, TryCatch #2 {NumberFormatException -> 0x0387, blocks: (B:164:0x0369, B:166:0x036f, B:168:0x037c, B:170:0x0385, B:171:0x0386), top: B:435:0x0369, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0394 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x039c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x039e A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TRY_LEAVE, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:179:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ad A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, NumberFormatException -> 0x03ca, TryCatch #15 {NumberFormatException -> 0x03ca, blocks: (B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9), top: B:454:0x03a7, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x03b8 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, NumberFormatException -> 0x03ca, TryCatch #15 {NumberFormatException -> 0x03ca, blocks: (B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9), top: B:454:0x03a7, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x03d2 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x03da  */
    /* JADX WARN: Code duplicated, block: B:198:0x03fe A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TRY_LEAVE, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x040c  */
    /* JADX WARN: Code duplicated, block: B:203:0x0413 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, NumberFormatException -> 0x042d, TryCatch #14 {NumberFormatException -> 0x042d, blocks: (B:201:0x040d, B:203:0x0413, B:205:0x0420, B:206:0x042b, B:207:0x042c), top: B:453:0x040d, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0420 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, NumberFormatException -> 0x042d, TryCatch #14 {NumberFormatException -> 0x042d, blocks: (B:201:0x040d, B:203:0x0413, B:205:0x0420, B:206:0x042b, B:207:0x042c), top: B:453:0x040d, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x043a A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:211:0x0440 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x0442 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TRY_LEAVE, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x044f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0456 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, NumberFormatException -> 0x0477, TryCatch #10 {NumberFormatException -> 0x0477, blocks: (B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476), top: B:446:0x0450, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0461 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, NumberFormatException -> 0x0477, TryCatch #10 {NumberFormatException -> 0x0477, blocks: (B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476), top: B:446:0x0450, outer: #17 }] */
    /* JADX WARN: Code duplicated, block: B:223:0x0484 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x0493  */
    /* JADX WARN: Code duplicated, block: B:233:0x04b3 A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TRY_LEAVE, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:242:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:244:0x04df  */
    /* JADX WARN: Code duplicated, block: B:245:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:249:0x04fe A[Catch: IOException -> 0x0096, XmlPullParserException -> 0x0099, TRY_LEAVE, TryCatch #17 {IOException -> 0x0096, XmlPullParserException -> 0x0099, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0087, B:16:0x008f, B:23:0x009f, B:25:0x00a7, B:29:0x00bd, B:31:0x00d8, B:33:0x00e2, B:34:0x00e6, B:36:0x00f2, B:37:0x00f6, B:71:0x018d, B:90:0x01e7, B:93:0x01fb, B:95:0x0201, B:97:0x0209, B:99:0x0211, B:101:0x0219, B:103:0x0221, B:105:0x0229, B:107:0x022f, B:109:0x0237, B:111:0x023f, B:113:0x0245, B:115:0x024b, B:117:0x0251, B:119:0x0259, B:122:0x0262, B:420:0x07ce, B:123:0x0292, B:126:0x029a, B:128:0x02a3, B:130:0x02b4, B:132:0x02be, B:134:0x02ce, B:136:0x02d4, B:138:0x02ea, B:140:0x02f0, B:285:0x0593, B:133:0x02c5, B:142:0x02ff, B:145:0x030d, B:269:0x0543, B:148:0x032a, B:150:0x0332, B:152:0x033a, B:154:0x0342, B:161:0x0356, B:164:0x0369, B:166:0x036f, B:168:0x037c, B:190:0x03e4, B:192:0x03ea, B:194:0x03f0, B:196:0x03f8, B:198:0x03fe, B:201:0x040d, B:203:0x0413, B:205:0x0420, B:225:0x0497, B:227:0x049f, B:229:0x04a5, B:231:0x04ad, B:233:0x04b3, B:247:0x04f4, B:249:0x04fe, B:267:0x0536, B:206:0x042b, B:207:0x042c, B:208:0x042d, B:209:0x043a, B:212:0x0442, B:215:0x0450, B:217:0x0456, B:219:0x0461, B:220:0x0475, B:221:0x0476, B:222:0x0477, B:223:0x0484, B:170:0x0385, B:171:0x0386, B:172:0x0387, B:174:0x0394, B:177:0x039e, B:180:0x03a7, B:182:0x03ad, B:184:0x03b8, B:185:0x03c8, B:186:0x03c9, B:187:0x03ca, B:188:0x03d2, B:272:0x0556, B:274:0x0563, B:276:0x056e, B:278:0x0574, B:280:0x0580, B:290:0x05b9, B:293:0x05db, B:347:0x06c6, B:298:0x05fa, B:301:0x0603, B:392:0x0753, B:313:0x0629, B:316:0x0634, B:318:0x064d, B:317:0x063f, B:330:0x0677, B:336:0x0690, B:340:0x06a7, B:344:0x06be, B:352:0x06e0, B:356:0x06ec, B:360:0x06f5, B:368:0x0708, B:377:0x071e, B:379:0x072a, B:381:0x072f, B:383:0x0733, B:384:0x073a, B:372:0x0711, B:74:0x019a, B:76:0x01a4, B:79:0x01ad, B:81:0x01b3, B:83:0x01be, B:84:0x01c9, B:85:0x01ca, B:86:0x01cb, B:41:0x0112, B:43:0x011e, B:46:0x012a, B:48:0x0130, B:50:0x013d, B:60:0x015e, B:62:0x0162, B:63:0x0175, B:70:0x0185, B:67:0x017f, B:69:0x0184, B:397:0x0775, B:399:0x0781, B:400:0x0788, B:402:0x078f, B:405:0x0793, B:407:0x079d, B:409:0x07a7, B:413:0x07af, B:411:0x07ac, B:416:0x07c5, B:419:0x07cb, B:425:0x07eb), top: B:456:0x0008, inners: #2, #10, #14, #15, #16 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x050a  */
    /* JADX WARN: Code duplicated, block: B:254:0x050f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0520  */
    /* JADX WARN: Code duplicated, block: B:263:0x0529  */
    /* JADX WARN: Code duplicated, block: B:265:0x0531  */
    /* JADX WARN: Code duplicated, block: B:266:0x0534  */
    /* JADX WARN: Code duplicated, block: B:310:0x0620  */
    /* JADX WARN: Code duplicated, block: B:463:0x0386 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x0385 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:465:0x03c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:467:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:468:0x042b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:469:0x0476 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:470:0x0475 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:294:0x05e7. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v70, types: [com.google.android.gms.internal.ads.l8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.google.android.gms.internal.ads.q3] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v24 */
    /* JADX WARN: Type inference failed for: r16v25 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v34 */
    /* JADX WARN: Type inference failed for: r17v37 */
    /* JADX WARN: Type inference failed for: r17v38 */
    /* JADX WARN: Type inference failed for: r17v39 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v40 */
    /* JADX WARN: Type inference failed for: r17v41 */
    /* JADX WARN: Type inference failed for: r17v42 */
    /* JADX WARN: Type inference failed for: r17v43 */
    /* JADX WARN: Type inference failed for: r17v44 */
    /* JADX WARN: Type inference failed for: r17v45 */
    /* JADX WARN: Type inference failed for: r17v46 */
    /* JADX WARN: Type inference failed for: r17v47 */
    /* JADX WARN: Type inference failed for: r17v48 */
    /* JADX WARN: Type inference failed for: r17v49 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v72 */
    /* JADX WARN: Type inference failed for: r50v1, types: [com.google.android.gms.internal.ads.m8, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [com.google.android.gms.internal.ads.j8] */
    /* JADX WARN: Type inference failed for: r9v15, types: [com.google.android.gms.internal.ads.j8] */
    /* JADX WARN: Type inference failed for: r9v17, types: [com.google.android.gms.internal.ads.j8] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v49, types: [com.google.android.gms.internal.ads.j8] */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v64 */
    /* JADX WARN: Type inference failed for: r9v65 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Type inference failed for: r9v69 */
    /* JADX WARN: Type inference failed for: r9v70 */
    /* JADX WARN: Type inference failed for: r9v71 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final n8 a(byte[] bArr, int i4, int i10) {
        String str;
        String str2;
        String str3;
        HashMap map;
        HashMap map2;
        ArrayDeque arrayDeque;
        j8 j8Var;
        n8 n8Var;
        ?? r17;
        ?? r16;
        ?? r18;
        ?? r19;
        ?? r7;
        ?? r11;
        int i11;
        ?? r10;
        i8 i8Var;
        i8 i8Var2;
        long j;
        long j10;
        ?? r12;
        String str4;
        String[] strArrSplit;
        ?? r13;
        String str5;
        String str6;
        String strD;
        String str7;
        String strA;
        String str8;
        Pattern pattern;
        HashMap map3;
        float f10;
        float f11;
        ?? l8Var;
        String strD2;
        float f12;
        float f13;
        String strD3;
        float f14;
        int i12;
        String strD4;
        int i13;
        String strI;
        int iHashCode;
        String strI2;
        int iHashCode2;
        String strD5;
        m8 m8Var;
        Matcher matcher;
        Matcher matcher2;
        String strGroup;
        int i14;
        String strGroup2;
        String strGroup3;
        float f15;
        String strGroup4;
        String strD6;
        m8 m8Var2;
        Matcher matcher3;
        Matcher matcher4;
        String strGroup5;
        int i15;
        String strGroup6;
        float f16;
        String strGroup7;
        String strGroup8;
        m8 m8Var3;
        String[] strArrSplit2;
        float f17;
        boolean z2;
        int i16;
        ?? r110;
        ?? q3Var;
        ?? r111;
        String str9 = "";
        String str10 = "http://www.w3.org/ns/ttml#parameter";
        String str11 = "Ignoring unsupported tag: ";
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f9749a.newPullParser();
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            HashMap map6 = new HashMap();
            map5.put("", new l8("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            Object obj = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i4, i10), null);
            ArrayDeque arrayDeque2 = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            j8 j8Var2 = E;
            n8 n8Var2 = null;
            ?? j8Var3 = 0;
            ?? r112 = j8Var2;
            int i17 = 0;
            int i18 = 15;
            while (eventType != 1) {
                ?? r50 = obj;
                i8 i8Var3 = (i8) arrayDeque2.peek();
                int i19 = 0;
                if (i17 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    str = str9;
                    if (eventType == 2) {
                        boolean zEquals = "tt".equals(name);
                        Pattern pattern2 = C;
                        n8Var = n8Var2;
                        if (zEquals) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(str10, "frameRate");
                            int i20 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str10, "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                String str12 = zr0.f15760a;
                                String[] strArrSplit3 = attributeValue2.split(" ", -1);
                                iz.u("frameRateMultiplier doesn't have 2 parts", strArrSplit3.length == 2);
                                f17 = Integer.parseInt(strArrSplit3[0]) / Integer.parseInt(strArrSplit3[1]);
                            } else {
                                f17 = 1.0f;
                            }
                            int i21 = j8Var2.f9315b;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str10, "subFrameRate");
                            if (attributeValue3 != null) {
                                i21 = Integer.parseInt(attributeValue3);
                            }
                            int i22 = j8Var2.f9316c;
                            float f18 = f17;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str10, "tickRate");
                            if (attributeValue4 != null) {
                                i22 = Integer.parseInt(attributeValue4);
                            }
                            j8Var3 = new j8(i20 * f18, i21, i22);
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str10, "cellResolution");
                            if (attributeValue5 == null) {
                                str2 = str10;
                                r111 = j8Var3;
                                j8Var = j8Var2;
                                i18 = 15;
                                r110 = r111;
                            } else {
                                Matcher matcher5 = D.matcher(attributeValue5);
                                if (matcher5.matches()) {
                                    str2 = str10;
                                    try {
                                        String strGroup9 = matcher5.group(1);
                                        try {
                                            if (strGroup9 == null) {
                                                throw r50;
                                            }
                                            int i23 = Integer.parseInt(strGroup9);
                                            String strGroup10 = matcher5.group(2);
                                            if (strGroup10 == null) {
                                                throw r50;
                                            }
                                            int i24 = Integer.parseInt(strGroup10);
                                            if (i23 == 0) {
                                                z2 = false;
                                                i16 = i24;
                                            } else if (i24 != 0) {
                                                i16 = i24;
                                                z2 = true;
                                            } else {
                                                i16 = 0;
                                                z2 = false;
                                            }
                                            if (z2) {
                                                r110 = j8Var3;
                                                j8Var = j8Var2;
                                                i18 = i16;
                                            } else {
                                                try {
                                                    throw new IllegalArgumentException(s80.L("Invalid cell resolution %s %s", Integer.valueOf(i23), Integer.valueOf(i16)));
                                                } catch (NumberFormatException unused) {
                                                }
                                            }
                                        } catch (NumberFormatException unused2) {
                                            yv0.A("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                            r111 = j8Var3;
                                            i18 = 15;
                                            r110 = r111;
                                        }
                                    } catch (NumberFormatException unused3) {
                                    }
                                    j8Var = j8Var2;
                                    yv0.A("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    r111 = j8Var3;
                                    i18 = 15;
                                    r110 = r111;
                                } else {
                                    yv0.A("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    str2 = str10;
                                    r111 = j8Var3;
                                    j8Var = j8Var2;
                                    i18 = 15;
                                    r110 = r111;
                                }
                            }
                            String strD7 = s80.D(xmlPullParserNewPullParser, "extent");
                            if (strD7 == null) {
                                q3Var = r50;
                                r7 = r110;
                                r11 = q3Var;
                            } else {
                                Matcher matcher6 = pattern2.matcher(strD7);
                                if (matcher6.matches()) {
                                    try {
                                        String strGroup11 = matcher6.group(1);
                                        if (strGroup11 == null) {
                                            throw r50;
                                        }
                                        int i25 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher6.group(2);
                                        if (strGroup12 == null) {
                                            throw r50;
                                        }
                                        q3Var = new q3(i25, Integer.parseInt(strGroup12), 1);
                                        r7 = r110;
                                        r11 = q3Var;
                                    } catch (NumberFormatException unused4) {
                                        yv0.A("TtmlParser", "Ignoring malformed tts extent: ".concat(strD7));
                                        q3Var = r50;
                                    }
                                } else {
                                    yv0.A("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strD7));
                                }
                                q3Var = r50;
                                r7 = r110;
                                r11 = q3Var;
                            }
                        } else {
                            str2 = str10;
                            i8Var3 = i8Var3;
                            arrayDeque2 = arrayDeque2;
                            j8Var = j8Var2;
                            r7 = r112;
                            r11 = j8Var3;
                        }
                        int i26 = i18;
                        String str13 = "image";
                        String str14 = "metadata";
                        String str15 = "region";
                        r16 = r7;
                        String str16 = "head";
                        HashMap map7 = map6;
                        if (name.equals("tt") || name.equals("head") || name.equals("body") || name.equals("div") || name.equals("p") || name.equals("span") || name.equals("br") || name.equals("style") || name.equals("styling") || name.equals("layout") || name.equals("region") || name.equals("metadata") || name.equals("image") || name.equals("data") || name.equals("information")) {
                            boolean zEquals2 = "head".equals(name);
                            String str17 = "\\s+";
                            if (zEquals2) {
                                while (true) {
                                    xmlPullParserNewPullParser.next();
                                    if (s80.A(xmlPullParserNewPullParser, "style")) {
                                        String strD8 = s80.D(xmlPullParserNewPullParser, "style");
                                        str3 = str11;
                                        m8 m8VarB = b(xmlPullParserNewPullParser, new m8());
                                        if (strD8 != null) {
                                            String strTrim = strD8.trim();
                                            if (strTrim.isEmpty()) {
                                                strArrSplit2 = new String[i19];
                                            } else {
                                                String str18 = zr0.f15760a;
                                                strArrSplit2 = strTrim.split(str17, -1);
                                            }
                                            int i27 = 0;
                                            for (int length = strArrSplit2.length; i27 < length; length = length) {
                                                m8VarB.d((m8) map4.get(strArrSplit2[i27]));
                                                i27++;
                                            }
                                        } else {
                                            str16 = str16;
                                        }
                                        String strE = m8VarB.e();
                                        if (strE != null) {
                                            map4.put(strE, m8VarB);
                                        }
                                        map = map5;
                                        str5 = str14;
                                        str16 = str16;
                                        map2 = map7;
                                        str6 = str13;
                                        i11 = i26;
                                    } else {
                                        String str19 = str16;
                                        str3 = str11;
                                        str17 = str17;
                                        if (s80.A(xmlPullParserNewPullParser, str15)) {
                                            String str20 = str13;
                                            String str21 = "Ignoring region with unsupported extent: ";
                                            String strD9 = s80.D(xmlPullParserNewPullParser, "id");
                                            if (strD9 == null) {
                                                l8Var = r50;
                                                map3 = map5;
                                                i11 = i26;
                                                str8 = str14;
                                            } else {
                                                String strD10 = s80.D(xmlPullParserNewPullParser, "origin");
                                                if (strD10 == null) {
                                                    str7 = strD10;
                                                    String strD11 = s80.D(xmlPullParserNewPullParser, "style");
                                                    if (strD11 != null && (m8Var3 = (m8) map4.get(strD11)) != null) {
                                                        strA = m8Var3.a();
                                                    }
                                                    str8 = str14;
                                                    pattern = f9748f;
                                                    if (strA != null) {
                                                        map3 = map5;
                                                        matcher3 = pattern.matcher(strA);
                                                        i11 = i26;
                                                        matcher4 = pattern2.matcher(strA);
                                                        if (matcher3.matches()) {
                                                            try {
                                                                strGroup7 = matcher3.group(1);
                                                                if (strGroup7 != null) {
                                                                    throw r50;
                                                                }
                                                                f16 = Float.parseFloat(strGroup7) / 100.0f;
                                                                strGroup8 = matcher3.group(2);
                                                                if (strGroup8 != null) {
                                                                    throw r50;
                                                                }
                                                                f10 = Float.parseFloat(strGroup8) / 100.0f;
                                                                f11 = f16;
                                                            } catch (NumberFormatException unused5) {
                                                                yv0.A("TtmlParser", "Ignoring region with malformed origin: ".concat(strA));
                                                            }
                                                        } else {
                                                            if (matcher4.matches()) {
                                                                yv0.A("TtmlParser", "Ignoring region with unsupported origin: ".concat(strA));
                                                            } else if (r11 == 0) {
                                                                yv0.A("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strA));
                                                            } else {
                                                                try {
                                                                    strGroup5 = matcher4.group(1);
                                                                    if (strGroup5 != null) {
                                                                        throw r50;
                                                                    }
                                                                    i15 = Integer.parseInt(strGroup5);
                                                                    strGroup6 = matcher4.group(2);
                                                                    if (strGroup6 != null) {
                                                                        throw r50;
                                                                    }
                                                                    int i28 = Integer.parseInt(strGroup6);
                                                                    f16 = i15 / r11.f11887b;
                                                                    f10 = i28 / r11.f11888c;
                                                                    f11 = f16;
                                                                } catch (NumberFormatException unused6) {
                                                                    yv0.A("TtmlParser", "Ignoring region with malformed origin: ".concat(strA));
                                                                }
                                                            }
                                                            l8Var = r50;
                                                            i11 = i11;
                                                        }
                                                    } else {
                                                        str21 = "Ignoring region with unsupported extent: ";
                                                        map3 = map5;
                                                        i11 = i26;
                                                        f10 = 0.0f;
                                                        f11 = 0.0f;
                                                    }
                                                    strD2 = s80.D(xmlPullParserNewPullParser, "extent");
                                                    if (strD2 == null && (strD6 = s80.D(xmlPullParserNewPullParser, "style")) != null && (m8Var2 = (m8) map4.get(strD6)) != null) {
                                                        strD2 = m8Var2.b();
                                                    }
                                                    if (strD2 != null) {
                                                        matcher = pattern.matcher(strD2);
                                                        matcher2 = pattern2.matcher(strD2);
                                                        if (matcher.matches()) {
                                                            try {
                                                                strGroup3 = matcher.group(1);
                                                                if (strGroup3 != null) {
                                                                    throw r50;
                                                                }
                                                                f15 = Float.parseFloat(strGroup3) / 100.0f;
                                                                strGroup4 = matcher.group(2);
                                                                if (strGroup4 != null) {
                                                                    throw r50;
                                                                }
                                                                f12 = f15;
                                                                f13 = Float.parseFloat(strGroup4) / 100.0f;
                                                            } catch (NumberFormatException unused7) {
                                                                yv0.A("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strA)));
                                                                l8Var = r50;
                                                                i11 = i11;
                                                            }
                                                        } else {
                                                            if (matcher2.matches()) {
                                                                yv0.A("TtmlParser", str21.concat(String.valueOf(strA)));
                                                            } else if (r11 == 0) {
                                                                yv0.A("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strA)));
                                                            } else {
                                                                try {
                                                                    strGroup = matcher2.group(1);
                                                                    if (strGroup != null) {
                                                                        throw r50;
                                                                    }
                                                                    i14 = Integer.parseInt(strGroup);
                                                                    strGroup2 = matcher2.group(2);
                                                                    if (strGroup2 != null) {
                                                                        throw r50;
                                                                    }
                                                                    int i29 = Integer.parseInt(strGroup2);
                                                                    float f19 = i14 / r11.f11887b;
                                                                    f13 = i29 / r11.f11888c;
                                                                    f12 = f19;
                                                                } catch (NumberFormatException unused8) {
                                                                    yv0.A("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strA)));
                                                                    l8Var = r50;
                                                                    i11 = i11;
                                                                }
                                                            }
                                                            l8Var = r50;
                                                            i11 = i11;
                                                        }
                                                    } else {
                                                        f12 = 1.0f;
                                                        f13 = 1.0f;
                                                    }
                                                    strD3 = s80.D(xmlPullParserNewPullParser, "displayAlign");
                                                    if (strD3 == null && (strD5 = s80.D(xmlPullParserNewPullParser, "style")) != null && (m8Var = (m8) map4.get(strD5)) != null) {
                                                        strD3 = m8Var.c();
                                                    }
                                                    if (strD3 != null) {
                                                        strI2 = r41.i(strD3);
                                                        iHashCode2 = strI2.hashCode();
                                                        if (iHashCode2 != -1364013995) {
                                                            if (iHashCode2 != 92734940 && strI2.equals("after")) {
                                                                f14 = f10 + f13;
                                                                i12 = 2;
                                                            } else {
                                                                f14 = f10;
                                                                i12 = 0;
                                                            }
                                                        } else if (strI2.equals("center")) {
                                                            f14 = f10 + (f13 / 2.0f);
                                                            i12 = 1;
                                                        } else {
                                                            f14 = f10;
                                                            i12 = 0;
                                                        }
                                                    } else {
                                                        f14 = f10;
                                                        i12 = 0;
                                                    }
                                                    float f20 = 1.0f / i11;
                                                    strD4 = s80.D(xmlPullParserNewPullParser, "writingMode");
                                                    if (strD4 != null) {
                                                        strI = r41.i(strD4);
                                                        iHashCode = strI.hashCode();
                                                        if (iHashCode != 3694) {
                                                            if (iHashCode != 3553396) {
                                                                if (iHashCode == 3553576 && strI.equals("tbrl")) {
                                                                    i13 = 1;
                                                                }
                                                            } else if (strI.equals("tblr")) {
                                                                i13 = 2;
                                                            }
                                                            i13 = Integer.MIN_VALUE;
                                                        } else if (strI.equals("tb")) {
                                                            i13 = 2;
                                                        } else {
                                                            i13 = Integer.MIN_VALUE;
                                                        }
                                                    } else {
                                                        i13 = Integer.MIN_VALUE;
                                                    }
                                                    l8Var = new l8(strD9, f11, f14, 0, i12, f12, f13, 1, f20, i13);
                                                } else {
                                                    str7 = strD10;
                                                }
                                                strA = str7;
                                                str8 = str14;
                                                pattern = f9748f;
                                                if (strA != null) {
                                                    map3 = map5;
                                                    matcher3 = pattern.matcher(strA);
                                                    i11 = i26;
                                                    matcher4 = pattern2.matcher(strA);
                                                    if (matcher3.matches()) {
                                                        strGroup7 = matcher3.group(1);
                                                        if (strGroup7 != null) {
                                                            throw r50;
                                                        }
                                                        f16 = Float.parseFloat(strGroup7) / 100.0f;
                                                        strGroup8 = matcher3.group(2);
                                                        if (strGroup8 != null) {
                                                            throw r50;
                                                        }
                                                        f10 = Float.parseFloat(strGroup8) / 100.0f;
                                                        f11 = f16;
                                                    } else {
                                                        if (matcher4.matches()) {
                                                            yv0.A("TtmlParser", "Ignoring region with unsupported origin: ".concat(strA));
                                                        } else if (r11 == 0) {
                                                            yv0.A("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strA));
                                                        } else {
                                                            strGroup5 = matcher4.group(1);
                                                            if (strGroup5 != null) {
                                                                throw r50;
                                                            }
                                                            i15 = Integer.parseInt(strGroup5);
                                                            strGroup6 = matcher4.group(2);
                                                            if (strGroup6 != null) {
                                                                throw r50;
                                                            }
                                                            int i210 = Integer.parseInt(strGroup6);
                                                            f16 = i15 / r11.f11887b;
                                                            f10 = i210 / r11.f11888c;
                                                            f11 = f16;
                                                        }
                                                        l8Var = r50;
                                                        i11 = i11;
                                                    }
                                                } else {
                                                    str21 = "Ignoring region with unsupported extent: ";
                                                    map3 = map5;
                                                    i11 = i26;
                                                    f10 = 0.0f;
                                                    f11 = 0.0f;
                                                }
                                                strD2 = s80.D(xmlPullParserNewPullParser, "extent");
                                                if (strD2 == null) {
                                                    strD2 = m8Var2.b();
                                                }
                                                if (strD2 != null) {
                                                    matcher = pattern.matcher(strD2);
                                                    matcher2 = pattern2.matcher(strD2);
                                                    if (matcher.matches()) {
                                                        strGroup3 = matcher.group(1);
                                                        if (strGroup3 != null) {
                                                            throw r50;
                                                        }
                                                        f15 = Float.parseFloat(strGroup3) / 100.0f;
                                                        strGroup4 = matcher.group(2);
                                                        if (strGroup4 != null) {
                                                            throw r50;
                                                        }
                                                        f12 = f15;
                                                        f13 = Float.parseFloat(strGroup4) / 100.0f;
                                                    } else {
                                                        if (matcher2.matches()) {
                                                            yv0.A("TtmlParser", str21.concat(String.valueOf(strA)));
                                                        } else if (r11 == 0) {
                                                            yv0.A("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strA)));
                                                        } else {
                                                            strGroup = matcher2.group(1);
                                                            if (strGroup != null) {
                                                                throw r50;
                                                            }
                                                            i14 = Integer.parseInt(strGroup);
                                                            strGroup2 = matcher2.group(2);
                                                            if (strGroup2 != null) {
                                                                throw r50;
                                                            }
                                                            int i211 = Integer.parseInt(strGroup2);
                                                            float f110 = i14 / r11.f11887b;
                                                            f13 = i211 / r11.f11888c;
                                                            f12 = f110;
                                                        }
                                                        l8Var = r50;
                                                        i11 = i11;
                                                    }
                                                } else {
                                                    f12 = 1.0f;
                                                    f13 = 1.0f;
                                                }
                                                strD3 = s80.D(xmlPullParserNewPullParser, "displayAlign");
                                                if (strD3 == null) {
                                                    strD3 = m8Var.c();
                                                }
                                                if (strD3 != null) {
                                                    strI2 = r41.i(strD3);
                                                    iHashCode2 = strI2.hashCode();
                                                    if (iHashCode2 != -1364013995) {
                                                        if (iHashCode2 != 92734940) {
                                                            f14 = f10;
                                                            i12 = 0;
                                                        } else {
                                                            f14 = f10 + f13;
                                                            i12 = 2;
                                                        }
                                                    } else if (strI2.equals("center")) {
                                                        f14 = f10 + (f13 / 2.0f);
                                                        i12 = 1;
                                                    } else {
                                                        f14 = f10;
                                                        i12 = 0;
                                                    }
                                                } else {
                                                    f14 = f10;
                                                    i12 = 0;
                                                }
                                                float f21 = 1.0f / i11;
                                                strD4 = s80.D(xmlPullParserNewPullParser, "writingMode");
                                                if (strD4 != null) {
                                                    strI = r41.i(strD4);
                                                    iHashCode = strI.hashCode();
                                                    if (iHashCode != 3694) {
                                                        if (iHashCode != 3553396) {
                                                            if (iHashCode == 3553576) {
                                                                i13 = 1;
                                                            }
                                                        } else if (strI.equals("tblr")) {
                                                            i13 = 2;
                                                        }
                                                        i13 = Integer.MIN_VALUE;
                                                    } else if (strI.equals("tb")) {
                                                        i13 = 2;
                                                    } else {
                                                        i13 = Integer.MIN_VALUE;
                                                    }
                                                } else {
                                                    i13 = Integer.MIN_VALUE;
                                                }
                                                l8Var = new l8(strD9, f11, f14, 0, i12, f12, f13, 1, f21, i13);
                                            }
                                            if (l8Var != 0) {
                                                map = map3;
                                                map.put(l8Var.f10056a, l8Var);
                                            } else {
                                                map = map3;
                                            }
                                            str16 = str19;
                                            map2 = map7;
                                            str6 = str20;
                                            str5 = str8;
                                        } else {
                                            String str22 = str13;
                                            map = map5;
                                            i11 = i26;
                                            str5 = str14;
                                            if (s80.A(xmlPullParserNewPullParser, str5)) {
                                                while (true) {
                                                    xmlPullParserNewPullParser.next();
                                                    str6 = str22;
                                                    if (!s80.A(xmlPullParserNewPullParser, str6) || (strD = s80.D(xmlPullParserNewPullParser, "id")) == null) {
                                                        map2 = map7;
                                                    } else {
                                                        map2 = map7;
                                                        map2.put(strD, xmlPullParserNewPullParser.nextText());
                                                    }
                                                    if (!s80.r(xmlPullParserNewPullParser, str5)) {
                                                        str22 = str6;
                                                        map7 = map2;
                                                    }
                                                }
                                            } else {
                                                map2 = map7;
                                                str6 = str22;
                                            }
                                            str16 = str19;
                                        }
                                    }
                                    if (s80.r(xmlPullParserNewPullParser, str16)) {
                                        r13 = r16;
                                        arrayDeque = arrayDeque2;
                                    } else {
                                        str14 = str5;
                                        i26 = i11;
                                        str13 = str6;
                                        map7 = map2;
                                        str17 = str17;
                                        str15 = str15;
                                        i19 = 0;
                                        map5 = map;
                                        str11 = str3;
                                    }
                                }
                            } else {
                                str3 = str11;
                                map = map5;
                                i11 = i26;
                                String str23 = "\\s+";
                                Object obj2 = "region";
                                map2 = map7;
                                try {
                                    int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                    m8 m8VarB2 = b(xmlPullParserNewPullParser, r50);
                                    String str24 = str;
                                    int i30 = 0;
                                    long jF = -9223372036854775807L;
                                    long jF2 = -9223372036854775807L;
                                    long jF3 = -9223372036854775807L;
                                    String[] strArr = null;
                                    String strSubstring = null;
                                    while (i30 < attributeCount) {
                                        try {
                                            String attributeName = xmlPullParserNewPullParser.getAttributeName(i30);
                                            String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i30);
                                            switch (attributeName.hashCode()) {
                                                case -934795532:
                                                    ?? r14 = r16;
                                                    str23 = str23;
                                                    obj2 = obj2;
                                                    i17 = 1;
                                                    r10 = r14;
                                                    if (attributeName.equals(obj2)) {
                                                        r10 = r14;
                                                        if (map.containsKey(attributeValue6)) {
                                                            str24 = attributeValue6;
                                                            r10 = r14;
                                                        }
                                                    }
                                                    try {
                                                        i30++;
                                                        r16 = r10;
                                                        str23 = str23;
                                                        obj2 = obj2;
                                                    } catch (o7 e10) {
                                                        e = e10;
                                                        arrayDeque = arrayDeque2;
                                                        yv0.E("TtmlParser", "Suppressing parser error", e);
                                                        i18 = i11;
                                                        r16 = r10;
                                                        r17 = r11;
                                                        n8Var2 = n8Var;
                                                        xmlPullParserNewPullParser.next();
                                                        eventType = xmlPullParserNewPullParser.getEventType();
                                                        map5 = map;
                                                        arrayDeque2 = arrayDeque;
                                                        map6 = map2;
                                                        str9 = str;
                                                        str10 = str2;
                                                        j8Var2 = j8Var;
                                                        str11 = str3;
                                                        obj = null;
                                                        r112 = r16;
                                                        j8Var3 = r17;
                                                    }
                                                    break;
                                                case 99841:
                                                    ?? r15 = r16;
                                                    str23 = str23;
                                                    i17 = 1;
                                                    r12 = r15;
                                                    if (attributeName.equals("dur")) {
                                                        jF3 = f(attributeValue6, r15);
                                                        r12 = r15;
                                                    }
                                                    obj2 = obj2;
                                                    r10 = r12;
                                                    i30++;
                                                    r16 = r10;
                                                    str23 = str23;
                                                    obj2 = obj2;
                                                    break;
                                                case 100571:
                                                    ?? r20 = r16;
                                                    str23 = str23;
                                                    i17 = 1;
                                                    r12 = r20;
                                                    if (attributeName.equals("end")) {
                                                        jF = f(attributeValue6, r20);
                                                        r12 = r20;
                                                    }
                                                    obj2 = obj2;
                                                    r10 = r12;
                                                    i30++;
                                                    r16 = r10;
                                                    str23 = str23;
                                                    obj2 = obj2;
                                                    break;
                                                case 93616297:
                                                    str23 = str23;
                                                    i17 = 1;
                                                    if (attributeName.equals("begin")) {
                                                        ?? r21 = r16;
                                                        jF2 = f(attributeValue6, r21);
                                                        r12 = r21;
                                                    } else {
                                                        r12 = r16;
                                                    }
                                                    obj2 = obj2;
                                                    r10 = r12;
                                                    i30++;
                                                    r16 = r10;
                                                    str23 = str23;
                                                    obj2 = obj2;
                                                    break;
                                                case 109780401:
                                                    i17 = 1;
                                                    if (attributeName.equals("style")) {
                                                        try {
                                                            String strTrim2 = attributeValue6.trim();
                                                            if (strTrim2.isEmpty()) {
                                                                strArrSplit = new String[0];
                                                                str4 = str23;
                                                            } else {
                                                                String str25 = zr0.f15760a;
                                                                str4 = str23;
                                                                strArrSplit = strTrim2.split(str4, -1);
                                                            }
                                                            if (strArrSplit.length > 0) {
                                                                strArr = strArrSplit;
                                                            }
                                                        } catch (o7 e11) {
                                                            e = e11;
                                                            r10 = r16;
                                                            arrayDeque = arrayDeque2;
                                                            yv0.E("TtmlParser", "Suppressing parser error", e);
                                                            i18 = i11;
                                                            r16 = r10;
                                                            r17 = r11;
                                                            n8Var2 = n8Var;
                                                            xmlPullParserNewPullParser.next();
                                                            eventType = xmlPullParserNewPullParser.getEventType();
                                                            map5 = map;
                                                            arrayDeque2 = arrayDeque;
                                                            map6 = map2;
                                                            str9 = str;
                                                            str10 = str2;
                                                            j8Var2 = j8Var;
                                                            str11 = str3;
                                                            obj = null;
                                                            r112 = r16;
                                                            j8Var3 = r17;
                                                        }
                                                    } else {
                                                        str4 = str23;
                                                    }
                                                    str23 = str4;
                                                    r12 = r16;
                                                    obj2 = obj2;
                                                    r10 = r12;
                                                    i30++;
                                                    r16 = r10;
                                                    str23 = str23;
                                                    obj2 = obj2;
                                                    break;
                                                case 1292595405:
                                                    if (attributeName.equals("backgroundImage")) {
                                                        try {
                                                            if (attributeValue6.startsWith("#")) {
                                                                i17 = 1;
                                                                try {
                                                                    strSubstring = attributeValue6.substring(1);
                                                                } catch (o7 e12) {
                                                                    e = e12;
                                                                    r10 = r16;
                                                                    arrayDeque = arrayDeque2;
                                                                    yv0.E("TtmlParser", "Suppressing parser error", e);
                                                                    i18 = i11;
                                                                    r16 = r10;
                                                                    r17 = r11;
                                                                    n8Var2 = n8Var;
                                                                    xmlPullParserNewPullParser.next();
                                                                    eventType = xmlPullParserNewPullParser.getEventType();
                                                                    map5 = map;
                                                                    arrayDeque2 = arrayDeque;
                                                                    map6 = map2;
                                                                    str9 = str;
                                                                    str10 = str2;
                                                                    j8Var2 = j8Var;
                                                                    str11 = str3;
                                                                    obj = null;
                                                                    r112 = r16;
                                                                    j8Var3 = r17;
                                                                }
                                                            } else {
                                                                i17 = 1;
                                                            }
                                                        } catch (o7 e13) {
                                                            e = e13;
                                                            i17 = 1;
                                                        }
                                                    } else {
                                                        i17 = 1;
                                                    }
                                                    r10 = r16;
                                                    i30++;
                                                    r16 = r10;
                                                    str23 = str23;
                                                    obj2 = obj2;
                                                    break;
                                                default:
                                                    i17 = 1;
                                                    r10 = r16;
                                                    i30++;
                                                    r16 = r10;
                                                    str23 = str23;
                                                    obj2 = obj2;
                                                    break;
                                            }
                                        } catch (o7 e14) {
                                            e = e14;
                                            r10 = r16;
                                            i17 = 1;
                                        }
                                    }
                                    r10 = r16;
                                    i17 = 1;
                                    if (i8Var3 != null) {
                                        i8Var = i8Var3;
                                        long j11 = i8Var.f8942d;
                                        if (j11 == -9223372036854775807L) {
                                            i8Var2 = i8Var;
                                        } else {
                                            jF2 = jF2 != -9223372036854775807L ? jF2 + j11 : j11;
                                            if (jF != -9223372036854775807L) {
                                                jF += j11;
                                                i8Var2 = i8Var;
                                            } else {
                                                i8Var2 = i8Var;
                                                jF = -9223372036854775807L;
                                            }
                                        }
                                    } else {
                                        i8Var = i8Var3;
                                        i8Var2 = null;
                                    }
                                    if (jF == -9223372036854775807L) {
                                        if (jF3 != -9223372036854775807L) {
                                            j10 = jF2 + jF3;
                                        } else {
                                            if (i8Var2 != null) {
                                                j10 = i8Var2.f8943e;
                                                if (j10 != -9223372036854775807L) {
                                                }
                                            }
                                            j = -9223372036854775807L;
                                        }
                                        j = j10;
                                    } else {
                                        j = jF;
                                    }
                                    i8 i8VarB = i8.b(xmlPullParserNewPullParser.getName(), jF2, j, m8VarB2, strArr, str24, strSubstring, i8Var2);
                                    arrayDeque = arrayDeque2;
                                    try {
                                        arrayDeque.push(i8VarB);
                                        r13 = r10;
                                        if (i8Var != null) {
                                            if (i8Var.f8950m == null) {
                                                i8Var.f8950m = new ArrayList();
                                            }
                                            i8Var.f8950m.add(i8VarB);
                                            r13 = r10;
                                        }
                                    } catch (o7 e15) {
                                        e = e15;
                                        yv0.E("TtmlParser", "Suppressing parser error", e);
                                        i18 = i11;
                                        r16 = r10;
                                        r17 = r11;
                                        n8Var2 = n8Var;
                                    }
                                } catch (o7 e16) {
                                    e = e16;
                                    r10 = r16;
                                    arrayDeque = arrayDeque2;
                                    i17 = 1;
                                }
                            }
                            i18 = i11;
                            r19 = r13;
                            r18 = r11;
                        } else {
                            String name2 = xmlPullParserNewPullParser.getName();
                            StringBuilder sb2 = new StringBuilder(String.valueOf(name2).length() + 26);
                            sb2.append(str11);
                            sb2.append(name2);
                            yv0.y("TtmlParser", sb2.toString());
                            str3 = str11;
                            map = map5;
                            i18 = i26;
                            r17 = r11;
                            n8Var2 = n8Var;
                            arrayDeque = arrayDeque2;
                            map2 = map7;
                            i17 = 1;
                        }
                    } else {
                        str2 = str10;
                        str3 = str11;
                        map = map5;
                        map2 = map6;
                        arrayDeque = arrayDeque2;
                        j8Var = j8Var2;
                        n8Var = n8Var2;
                        i17 = i17;
                        if (eventType != 4) {
                            r19 = r112;
                            r18 = j8Var3;
                            if (eventType == 3) {
                                if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                    i8 i8Var4 = (i8) arrayDeque.peek();
                                    if (i8Var4 == null) {
                                        throw null;
                                    }
                                    n8Var2 = new n8(i8Var4, map4, map, map2);
                                } else {
                                    n8Var2 = n8Var;
                                }
                                arrayDeque.pop();
                                r16 = r112;
                                r17 = j8Var3;
                            }
                            i17 = i17;
                        } else {
                            if (i8Var3 == null) {
                                throw null;
                            }
                            i8 i8VarA = i8.a(xmlPullParserNewPullParser.getText());
                            if (i8Var3.f8950m == null) {
                                i8Var3.f8950m = new ArrayList();
                            }
                            i8Var3.f8950m.add(i8VarA);
                            r19 = r112;
                            r18 = j8Var3;
                        }
                    }
                    n8Var2 = n8Var;
                    r16 = r19;
                    r17 = r18;
                    i17 = i17;
                } else {
                    str = str9;
                    str2 = str10;
                    str3 = str11;
                    map = map5;
                    map2 = map6;
                    arrayDeque = arrayDeque2;
                    j8Var = j8Var2;
                    n8Var = n8Var2;
                    i17 = i17;
                    if (eventType == 2) {
                        i17++;
                        r16 = r112;
                        r17 = j8Var3;
                    } else {
                        r19 = r112;
                        r18 = j8Var3;
                        if (eventType == 3) {
                            i17--;
                            r16 = r112;
                            r17 = j8Var3;
                        }
                        n8Var2 = n8Var;
                        r16 = r19;
                        r17 = r18;
                        i17 = i17;
                    }
                    n8Var2 = n8Var;
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                map5 = map;
                arrayDeque2 = arrayDeque;
                map6 = map2;
                str9 = str;
                str10 = str2;
                j8Var2 = j8Var;
                str11 = str3;
                obj = null;
                r112 = r16;
                j8Var3 = r17;
            }
            n8 n8Var3 = n8Var2;
            if (n8Var3 != null) {
                return n8Var3;
            }
            throw null;
        } catch (IOException e17) {
            throw new IllegalStateException("Unexpected error when reading input.", e17);
        } catch (XmlPullParserException e18) {
            throw new IllegalStateException("Unable to decode source", e18);
        }
    }

    @Override // com.google.android.gms.internal.ads.q7
    public final void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        bp1.p(a(bArr, i4, i10), cVar);
    }
}
