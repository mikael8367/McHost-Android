package com.google.android.gms.internal.ads;

import android.media.MediaFormat;
import android.text.TextUtils;
import com.google.android.gms.ads.MobileAds;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import io.github.ladysnake.pal.AbilitySource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s80 implements s2 {
    public static final /* synthetic */ int J = 0;
    public static final /* synthetic */ int K = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ExecutorService f12719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f12720b = {2002, AbilitySource.FREE, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, CommonGatewayClient.CODE_400, CommonGatewayClient.CODE_400, 2048};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ob f12721c = new ob("gads:sdk_csi_server", 4, "https://csi.gstatic.com/csi");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final hi f12722d = new hi(11);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final hi f12723e = new hi(18);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ha0 f12724f = new ha0(4);
    public static final ha0 C = new ha0(15);
    public static final ha0 D = new ha0(22);
    public static final sn0 E = new sn0(3);
    public static final sn0 F = new sn0(10);
    public static final sn0 G = new sn0(16);
    public static final cc1 H = new cc1();
    public static final ap0 I = new ap0(17, 0);

    public static boolean A(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static byte[] B(String str, boolean z2) {
        h81 h81Var;
        if (z2) {
            h81Var = j81.f9321e;
            if (h81Var.f9324b != null) {
                h81Var = new h81(h81Var.f9323a, (Character) null);
            }
        } else {
            h81Var = j81.f9320d;
        }
        byte[] bArrH = h81Var.h(str);
        if (bArrH.length != 0 || str.length() <= 0) {
            return bArrH;
        }
        throw new IllegalArgumentException("Unable to decode ".concat(str));
    }

    public static zu C(bn0 bn0Var) {
        bn0Var.G(1);
        int iO = bn0Var.O();
        long j = bn0Var.f6618b;
        long j10 = iO;
        int i4 = iO / 18;
        long[] jArrCopyOf = new long[i4];
        long[] jArrCopyOf2 = new long[i4];
        for (int i10 = 0; i10 < i4; i10++) {
            long jD = bn0Var.d();
            if (jD == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
                break;
            }
            jArrCopyOf[i10] = jD;
            jArrCopyOf2[i10] = bn0Var.d();
            bn0Var.G(2);
        }
        bn0Var.G((int) ((j + j10) - ((long) bn0Var.f6618b)));
        return new zu(jArrCopyOf, jArrCopyOf2);
    }

    public static String D(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i4 = 0; i4 < attributeCount; i4++) {
            if (xmlPullParser.getAttributeName(i4).equals(str)) {
                return xmlPullParser.getAttributeValue(i4);
            }
        }
        return null;
    }

    public static AbstractList E(List list, y41 y41Var) {
        return list != null ? new j71(list, y41Var) : new l71(list, y41Var);
    }

    public static v7.z1 F(int i4, v7.z1 z1Var) {
        if (i4 == 0) {
            throw null;
        }
        if (i4 == 8) {
            if (((Integer) v7.r.f34166e.f34169c.a(yl.N9)).intValue() > 0) {
                return z1Var;
            }
            i4 = 8;
        }
        return M(i4, null, z1Var);
    }

    public static void G(int i4, bn0 bn0Var) {
        bn0Var.y(7);
        byte[] bArr = bn0Var.f6617a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i4 >> 16) & 255);
        bArr[5] = (byte) ((i4 >> 8) & 255);
        bArr[6] = (byte) (i4 & 255);
    }

    public static void H(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof vp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.a1(i4, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i11)).longValue()) * 9)) >>> 6;
            }
            xo1Var.s1(iNumberOfLeadingZeros);
            while (i10 < list.size()) {
                xo1Var.w1(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        vp1 vp1Var = (vp1) list;
        if (!z2) {
            while (i10 < vp1Var.f13969c) {
                xo1Var.a1(i4, vp1Var.b(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i12 = 0; i12 < vp1Var.f13969c; i12++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(vp1Var.b(i12)) * 9)) >>> 6;
        }
        xo1Var.s1(iNumberOfLeadingZeros2);
        while (i10 < vp1Var.f13969c) {
            xo1Var.w1(vp1Var.b(i10));
            i10++;
        }
    }

    public static void I(ArrayList arrayList, ob obVar) {
        String str = (String) obVar.o();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }

    public static f5 K(int i4, String str, bn0 bn0Var) {
        int iB = bn0Var.b();
        if (bn0Var.b() == 1684108385) {
            bn0Var.G(8);
            return new f5(str, null, v61.j(bn0Var.l(iB - 16)));
        }
        yv0.A("MetadataUtil", "Failed to parse text attribute: ".concat(sy0.h(i4)));
        return null;
    }

    public static String L(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb2 = new StringBuilder(str.length() + (objArr.length * 16));
        int i4 = 0;
        int i10 = 0;
        while (true) {
            length = objArr.length;
            if (i4 >= length || (iIndexOf = str.indexOf("%s", i10)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i10, iIndexOf);
            sb2.append(S(objArr[i4]));
            i10 = iIndexOf + 2;
            i4++;
        }
        sb2.append((CharSequence) str, i10, str.length());
        if (i4 < length) {
            String str2 = " [";
            while (i4 < objArr.length) {
                sb2.append(str2);
                sb2.append(S(objArr[i4]));
                i4++;
                str2 = ", ";
            }
            sb2.append(']');
        }
        return sb2.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x00a5  */
    public static v7.z1 M(int i4, String str, v7.z1 z1Var) {
        String str2;
        int i10 = i4 - 1;
        if (str == null) {
            if (i4 == 0) {
                throw null;
            }
            str = "No fill.";
            switch (i10) {
                case 1:
                    str = "Invalid request.";
                    break;
                case 2:
                    break;
                case 3:
                    str = "App ID missing.";
                    break;
                case 4:
                    str = "Network error.";
                    break;
                case 5:
                    str = "Invalid request: Invalid ad unit ID.";
                    break;
                case 6:
                    str = "Invalid request: Invalid ad size.";
                    break;
                case 7:
                    str = "A mediation adapter failed to show the ad.";
                    break;
                case 8:
                    str = "The ad is not ready.";
                    break;
                case 9:
                    str = "The ad has already been shown.";
                    break;
                case 10:
                    str = "The ad can not be shown when app is not in foreground.";
                    break;
                case 11:
                default:
                    str = "Internal error.";
                    break;
                case 12:
                    if (((Integer) v7.r.f34166e.f34169c.a(yl.Q9)).intValue() <= 0) {
                        str = "The mediation adapter did not return an ad.";
                    }
                    break;
                case 13:
                    str = "Mismatch request IDs.";
                    break;
                case 14:
                    str = "Invalid ad string.";
                    break;
                case 15:
                    str = "Ad inspector had an internal error.";
                    break;
                case 16:
                    str = "Ad inspector failed to load.";
                    break;
                case 17:
                    str = "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.";
                    break;
                case 18:
                    str = "Ad inspector cannot be opened because it is already open.";
                    break;
            }
        }
        String str3 = str;
        if (i4 == 0) {
            throw null;
        }
        int i11 = 0;
        int i12 = 2;
        switch (i10) {
            case 0:
            case 11:
            case 15:
                i12 = i11;
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            case 1:
            case 5:
            case 6:
            case 9:
            case 16:
                i12 = 1;
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            case 2:
            case 10:
            case 18:
                i12 = 3;
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            case 3:
                i11 = 8;
                i12 = i11;
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            case 4:
            case 8:
            case 17:
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            case 7:
                i11 = 4;
                i12 = i11;
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            case 12:
                if (((Integer) v7.r.f34166e.f34169c.a(yl.Q9)).intValue() <= 0) {
                    i11 = 9;
                    i12 = i11;
                } else {
                    i12 = 3;
                }
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            case 13:
                i11 = 10;
                i12 = i11;
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            case 14:
                i11 = 11;
                i12 = i11;
                return new v7.z1(i12, str3, MobileAds.ERROR_DOMAIN, z1Var, null);
            default:
                switch (i4) {
                    case 1:
                        str2 = "INTERNAL_ERROR";
                        break;
                    case 2:
                        str2 = "INVALID_REQUEST";
                        break;
                    case 3:
                        str2 = "NO_FILL";
                        break;
                    case 4:
                        str2 = "APP_ID_MISSING";
                        break;
                    case 5:
                        str2 = "NETWORK_ERROR";
                        break;
                    case 6:
                        str2 = "INVALID_AD_UNIT_ID";
                        break;
                    case 7:
                        str2 = "INVALID_AD_SIZE";
                        break;
                    case 8:
                        str2 = "MEDIATION_SHOW_ERROR";
                        break;
                    case 9:
                        str2 = "NOT_READY";
                        break;
                    case 10:
                        str2 = "AD_REUSED";
                        break;
                    case 11:
                        str2 = "APP_NOT_FOREGROUND";
                        break;
                    case 12:
                        str2 = "INTERNAL_SHOW_ERROR";
                        break;
                    case 13:
                        str2 = "MEDIATION_NO_FILL";
                        break;
                    case 14:
                        str2 = "REQUEST_ID_MISMATCH";
                        break;
                    case 15:
                        str2 = "INVALID_AD_STRING";
                        break;
                    case 16:
                        str2 = "AD_INSPECTOR_INTERNAL_ERROR";
                        break;
                    case 17:
                        str2 = "AD_INSPECTOR_FAILED_TO_LOAD";
                        break;
                    case 18:
                        str2 = "AD_INSPECTOR_NOT_IN_TEST_MODE";
                        break;
                    default:
                        str2 = "AD_INSPECTOR_ALREADY_OPEN";
                        break;
                }
                throw new AssertionError("Unknown SdkError: ".concat(str2));
        }
    }

    public static void N(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof vp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.a1(i4, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i11)).longValue()) * 9)) >>> 6;
            }
            xo1Var.s1(iNumberOfLeadingZeros);
            while (i10 < list.size()) {
                xo1Var.w1(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        vp1 vp1Var = (vp1) list;
        if (!z2) {
            while (i10 < vp1Var.f13969c) {
                xo1Var.a1(i4, vp1Var.b(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i12 = 0; i12 < vp1Var.f13969c; i12++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(vp1Var.b(i12)) * 9)) >>> 6;
        }
        xo1Var.s1(iNumberOfLeadingZeros2);
        while (i10 < vp1Var.f13969c) {
            xo1Var.w1(vp1Var.b(i10));
            i10++;
        }
    }

    public static void O(gl0 gl0Var, a2 a2Var) throws ra {
        int iH = gl0Var.h(5);
        gl0Var.f(2);
        if (gl0Var.g()) {
            gl0Var.f(5);
        }
        if (iH >= 7 && iH <= 10) {
            gl0Var.e();
        }
        if (gl0Var.g()) {
            int iH2 = gl0Var.h(3);
            if (a2Var.f6093b == -1 && iH >= 0 && iH <= 15 && (iH2 == 0 || iH2 == 1)) {
                a2Var.f6093b = iH;
            }
            if (gl0Var.g()) {
                Y(gl0Var);
            }
        }
    }

    public static a5 Q(int i4, String str, bn0 bn0Var, boolean z2, boolean z8) {
        int iV = V(bn0Var);
        if (z8) {
            iV = Math.min(1, iV);
        }
        if (iV >= 0) {
            return z2 ? new f5(str, null, v61.j(Integer.toString(iV))) : new y4("und", str, Integer.toString(iV));
        }
        yv0.A("MetadataUtil", "Failed to parse uint8 attribute: ".concat(sy0.h(i4)));
        return null;
    }

    public static String S(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e10) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            String strJ = a4.a.j(new StringBuilder(name.length() + 1 + String.valueOf(hexString).length()), name, "@", hexString);
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strJ), (Throwable) e10);
            String name2 = e10.getClass().getName();
            StringBuilder sb2 = new StringBuilder(strJ.length() + 8 + name2.length() + 1);
            a4.a.u(sb2, "<", strJ, " threw ", name2);
            sb2.append(">");
            return sb2.toString();
        }
    }

    public static void T(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof vp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    long jLongValue = ((Long) list.get(i10)).longValue();
                    xo1Var.a1(i4, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int iD = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                long jLongValue2 = ((Long) list.get(i11)).longValue();
                iD += a4.a.d(9, (jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2), 640) >>> 6;
            }
            xo1Var.s1(iD);
            while (i10 < list.size()) {
                long jLongValue3 = ((Long) list.get(i10)).longValue();
                xo1Var.w1((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i10++;
            }
            return;
        }
        vp1 vp1Var = (vp1) list;
        if (!z2) {
            while (i10 < vp1Var.f13969c) {
                long jB = vp1Var.b(i10);
                xo1Var.a1(i4, (jB >> 63) ^ (jB + jB));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int iD2 = 0;
        for (int i12 = 0; i12 < vp1Var.f13969c; i12++) {
            long jB2 = vp1Var.b(i12);
            iD2 += a4.a.d(9, (jB2 >> 63) ^ (jB2 + jB2), 640) >>> 6;
        }
        xo1Var.s1(iD2);
        while (i10 < vp1Var.f13969c) {
            long jB3 = vp1Var.b(i10);
            xo1Var.w1((jB3 >> 63) ^ (jB3 + jB3));
            i10++;
        }
    }

    public static void U(gl0 gl0Var, a2 a2Var) throws ra {
        gl0Var.f(2);
        boolean zG = gl0Var.g();
        int iH = gl0Var.h(8);
        for (int i4 = 0; i4 < iH; i4++) {
            gl0Var.f(2);
            if (gl0Var.g()) {
                gl0Var.f(5);
            }
            if (zG) {
                gl0Var.f(24);
            } else {
                if (gl0Var.g()) {
                    if (!gl0Var.g()) {
                        gl0Var.f(4);
                    }
                    a2Var.f6094c = gl0Var.h(6) + 1;
                }
                gl0Var.f(4);
            }
        }
        if (gl0Var.g()) {
            gl0Var.f(3);
            if (gl0Var.g()) {
                Y(gl0Var);
            }
        }
    }

    public static int V(bn0 bn0Var) {
        int iB = bn0Var.b();
        if (bn0Var.b() == 1684108385) {
            bn0Var.G(8);
            int i4 = iB - 16;
            if (i4 == 1) {
                return bn0Var.K();
            }
            if (i4 == 2) {
                return bn0Var.L();
            }
            if (i4 == 3) {
                return bn0Var.O();
            }
            if (i4 == 4 && (bn0Var.I() & 128) == 0) {
                return bn0Var.h();
            }
        }
        yv0.A("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    public static void X(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof vp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.c1(i4, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Long) list.get(i12)).getClass();
                i11 += 8;
            }
            xo1Var.s1(i11);
            while (i10 < list.size()) {
                xo1Var.x1(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        vp1 vp1Var = (vp1) list;
        if (!z2) {
            while (i10 < vp1Var.f13969c) {
                xo1Var.c1(i4, vp1Var.b(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < vp1Var.f13969c; i14++) {
            vp1Var.b(i14);
            i13 += 8;
        }
        xo1Var.s1(i13);
        while (i10 < vp1Var.f13969c) {
            xo1Var.x1(vp1Var.b(i10));
            i10++;
        }
    }

    public static void Y(gl0 gl0Var) throws ra {
        int iH = gl0Var.h(6);
        if (iH < 2 || iH > 42) {
            throw ra.b(String.format("Invalid language tag bytes number: %d. Must be between 2 and 42.", Integer.valueOf(iH)));
        }
        gl0Var.f(iH * 8);
    }

    public static f5 Z(int i4, String str, bn0 bn0Var) {
        int iB = bn0Var.b();
        if (bn0Var.b() == 1684108385 && iB >= 22) {
            bn0Var.G(10);
            int iL = bn0Var.L();
            if (iL > 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(iL).length());
                sb2.append(iL);
                String string = sb2.toString();
                int iL2 = bn0Var.L();
                if (iL2 > 0) {
                    StringBuilder sb3 = new StringBuilder(string.length() + 1 + String.valueOf(iL2).length());
                    sb3.append(string);
                    sb3.append("/");
                    sb3.append(iL2);
                    string = sb3.toString();
                }
                return new f5(str, null, v61.j(string));
            }
        }
        yv0.A("MetadataUtil", "Failed to parse index/count attribute: ".concat(sy0.h(i4)));
        return null;
    }

    public static int a(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((a4.a.a(i4 << 3, 9, 352) >>> 6) + 8) * size;
    }

    public static void a0(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof vp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.c1(i4, ((Long) list.get(i10)).longValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Long) list.get(i12)).getClass();
                i11 += 8;
            }
            xo1Var.s1(i11);
            while (i10 < list.size()) {
                xo1Var.x1(((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        vp1 vp1Var = (vp1) list;
        if (!z2) {
            while (i10 < vp1Var.f13969c) {
                xo1Var.c1(i4, vp1Var.b(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < vp1Var.f13969c; i14++) {
            vp1Var.b(i14);
            i13 += 8;
        }
        xo1Var.s1(i13);
        while (i10 < vp1Var.f13969c) {
            xo1Var.x1(vp1Var.b(i10));
            i10++;
        }
    }

    public static int b(int i4, ho1 ho1Var, jq1 jq1Var) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i4 << 3) * 9)) >>> 6;
        return iNumberOfLeadingZeros + iNumberOfLeadingZeros + ho1Var.d(jq1Var);
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void c0(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof gp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.I(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int iD = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iD += a4.a.d(9, ((Integer) list.get(i11)).intValue(), 640) >>> 6;
            }
            xo1Var.s1(iD);
            while (i10 < list.size()) {
                xo1Var.q1(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        gp1 gp1Var = (gp1) list;
        if (!z2) {
            while (i10 < gp1Var.f8342c) {
                xo1Var.I(i4, gp1Var.d(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int iD2 = 0;
        for (int i12 = 0; i12 < gp1Var.f8342c; i12++) {
            iD2 += a4.a.d(9, gp1Var.d(i12), 640) >>> 6;
        }
        xo1Var.s1(iD2);
        while (i10 < gp1Var.f8342c) {
            xo1Var.q1(gp1Var.d(i10));
            i10++;
        }
    }

    public static void d0(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof gp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.K(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i11)).intValue()) * 9)) >>> 6;
            }
            xo1Var.s1(iNumberOfLeadingZeros);
            while (i10 < list.size()) {
                xo1Var.s1(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        gp1 gp1Var = (gp1) list;
        if (!z2) {
            while (i10 < gp1Var.f8342c) {
                xo1Var.K(i4, gp1Var.d(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i12 = 0; i12 < gp1Var.f8342c; i12++) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(gp1Var.d(i12)) * 9)) >>> 6;
        }
        xo1Var.s1(iNumberOfLeadingZeros2);
        while (i10 < gp1Var.f8342c) {
            xo1Var.s1(gp1Var.d(i10));
            i10++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void e(Object obj, Object obj2) {
        fp1 fp1Var = (fp1) obj;
        qq1 qq1Var = fp1Var.zzt;
        qq1 qq1Var2 = ((fp1) obj2).zzt;
        qq1 qq1Var3 = qq1.f12148f;
        if (!qq1Var3.equals(qq1Var2)) {
            if (qq1Var3.equals(qq1Var)) {
                int i4 = qq1Var.f12149a + qq1Var2.f12149a;
                int[] iArrCopyOf = Arrays.copyOf(qq1Var.f12150b, i4);
                System.arraycopy(qq1Var2.f12150b, 0, iArrCopyOf, qq1Var.f12149a, qq1Var2.f12149a);
                Object[] objArrCopyOf = Arrays.copyOf(qq1Var.f12151c, i4);
                System.arraycopy(qq1Var2.f12151c, 0, objArrCopyOf, qq1Var.f12149a, qq1Var2.f12149a);
                qq1Var = new qq1(i4, iArrCopyOf, objArrCopyOf, true);
            } else {
                qq1Var.getClass();
                if (!qq1Var2.equals(qq1Var3)) {
                    if (!qq1Var.f12153e) {
                        throw new UnsupportedOperationException();
                    }
                    int i10 = qq1Var.f12149a + qq1Var2.f12149a;
                    qq1Var.e(i10);
                    System.arraycopy(qq1Var2.f12150b, 0, qq1Var.f12150b, qq1Var.f12149a, qq1Var2.f12149a);
                    System.arraycopy(qq1Var2.f12151c, 0, qq1Var.f12151c, qq1Var.f12149a, qq1Var2.f12149a);
                    qq1Var.f12149a = i10;
                }
            }
        }
        fp1Var.zzt = qq1Var;
    }

    public static void e0(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof gp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    int iIntValue = ((Integer) list.get(i10)).intValue();
                    xo1Var.K(i4, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int iA = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                int iIntValue2 = ((Integer) list.get(i11)).intValue();
                iA += a4.a.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2), 9, 352) >>> 6;
            }
            xo1Var.s1(iA);
            while (i10 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i10)).intValue();
                xo1Var.s1((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i10++;
            }
            return;
        }
        gp1 gp1Var = (gp1) list;
        if (!z2) {
            while (i10 < gp1Var.f8342c) {
                int iD = gp1Var.d(i10);
                xo1Var.K(i4, (iD >> 31) ^ (iD + iD));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int iA2 = 0;
        for (int i12 = 0; i12 < gp1Var.f8342c; i12++) {
            int iD2 = gp1Var.d(i12);
            iA2 += a4.a.a((iD2 >> 31) ^ (iD2 + iD2), 9, 352) >>> 6;
        }
        xo1Var.s1(iA2);
        while (i10 < gp1Var.f8342c) {
            int iD3 = gp1Var.d(i10);
            xo1Var.s1((iD3 >> 31) ^ (iD3 + iD3));
            i10++;
        }
    }

    public static Object f(Object obj, int i4, mp1 mp1Var, ip1 ip1Var, Object obj2) {
        if (ip1Var == null) {
            return obj2;
        }
        if (mp1Var == null) {
            Iterator it = mp1Var.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!ip1Var.zza(iIntValue)) {
                    obj2 = g(obj, i4, iIntValue, obj2);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = mp1Var.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Integer num = (Integer) mp1Var.get(i11);
            int iIntValue2 = num.intValue();
            if (ip1Var.zza(iIntValue2)) {
                if (i11 != i10) {
                    mp1Var.set(i10, num);
                }
                i10++;
            } else {
                obj2 = g(obj, i4, iIntValue2, obj2);
            }
        }
        if (i10 != size) {
            mp1Var.subList(i10, size).clear();
        }
        return obj2;
    }

    public static void f0(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof gp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.Z0(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            xo1Var.s1(i11);
            while (i10 < list.size()) {
                xo1Var.u1(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        gp1 gp1Var = (gp1) list;
        if (!z2) {
            while (i10 < gp1Var.f8342c) {
                xo1Var.Z0(i4, gp1Var.d(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < gp1Var.f8342c; i14++) {
            gp1Var.d(i14);
            i13 += 4;
        }
        xo1Var.s1(i13);
        while (i10 < gp1Var.f8342c) {
            xo1Var.u1(gp1Var.d(i10));
            i10++;
        }
    }

    public static Object g(Object obj, int i4, int i10, Object obj2) {
        if (obj2 == null) {
            obj2 = bc1.t(obj);
        }
        ((qq1) obj2).d(i4 << 3, Long.valueOf(i10));
        return obj2;
    }

    public static void g0(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof gp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.Z0(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int i11 = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                ((Integer) list.get(i12)).getClass();
                i11 += 4;
            }
            xo1Var.s1(i11);
            while (i10 < list.size()) {
                xo1Var.u1(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        gp1 gp1Var = (gp1) list;
        if (!z2) {
            while (i10 < gp1Var.f8342c) {
                xo1Var.Z0(i4, gp1Var.d(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int i13 = 0;
        for (int i14 = 0; i14 < gp1Var.f8342c; i14++) {
            gp1Var.d(i14);
            i13 += 4;
        }
        xo1Var.s1(i13);
        while (i10 < gp1Var.f8342c) {
            xo1Var.u1(gp1Var.d(i10));
            i10++;
        }
    }

    public static long h(double d10) {
        iz.u("not a normal value", z(d10));
        int exponent = Math.getExponent(d10);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits + jDoubleToRawLongBits : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static void h0(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!(list instanceof gp1)) {
            if (!z2) {
                while (i10 < list.size()) {
                    xo1Var.I(i4, ((Integer) list.get(i10)).intValue());
                    i10++;
                }
                return;
            }
            xo1Var.F(i4, 2);
            int iD = 0;
            for (int i11 = 0; i11 < list.size(); i11++) {
                iD += a4.a.d(9, ((Integer) list.get(i11)).intValue(), 640) >>> 6;
            }
            xo1Var.s1(iD);
            while (i10 < list.size()) {
                xo1Var.q1(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        gp1 gp1Var = (gp1) list;
        if (!z2) {
            while (i10 < gp1Var.f8342c) {
                xo1Var.I(i4, gp1Var.d(i10));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int iD2 = 0;
        for (int i12 = 0; i12 < gp1Var.f8342c; i12++) {
            iD2 += a4.a.d(9, gp1Var.d(i12), 640) >>> 6;
        }
        xo1Var.s1(iD2);
        while (i10 < gp1Var.f8342c) {
            xo1Var.q1(gp1Var.d(i10));
            i10++;
        }
    }

    public static ArrayList i(e81 e81Var) {
        ArrayList arrayList = new ArrayList();
        e81Var.getClass();
        while (e81Var.hasNext()) {
            arrayList.add(e81Var.next());
        }
        return arrayList;
    }

    public static void i0(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                xo1Var.e1(i4, ((Boolean) list.get(i10)).booleanValue());
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            i11++;
        }
        xo1Var.s1(i11);
        while (i10 < list.size()) {
            xo1Var.o1(((Boolean) list.get(i10)).booleanValue() ? (byte) 1 : (byte) 0);
            i10++;
        }
    }

    public static synchronized Executor j() {
        try {
            if (f12719a == null) {
                String str = zr0.f15760a;
                f12719a = Executors.newSingleThreadExecutor(new tr0("ExoPlayer:BackgroundExecutor"));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f12719a;
    }

    public static int j0(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vp1)) {
            int iNumberOfLeadingZeros = 0;
            while (i4 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i4)).longValue()) * 9)) >>> 6;
                i4++;
            }
            return iNumberOfLeadingZeros;
        }
        vp1 vp1Var = (vp1) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i4 < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(vp1Var.b(i4)) * 9)) >>> 6;
            i4++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static v7.z1 k(Throwable th2) {
        if (th2 instanceof zi0) {
            zi0 zi0Var = (zi0) th2;
            return F(zi0Var.f13585a, zi0Var.f15679b);
        }
        if (th2 instanceof ug0) {
            return th2.getMessage() == null ? M(((ug0) th2).f13585a, null, null) : M(((ug0) th2).f13585a, th2.getMessage(), null);
        }
        if (!(th2 instanceof z7.l)) {
            return M(1, null, null);
        }
        z7.l lVar = (z7.l) th2;
        int i4 = lVar.f37024a;
        String message = lVar.getMessage();
        if (message == null) {
            message = "";
        }
        return new v7.z1(i4, message, MobileAds.ERROR_DOMAIN, null, null);
    }

    public static int k0(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vp1)) {
            int iNumberOfLeadingZeros = 0;
            while (i4 < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i4)).longValue()) * 9)) >>> 6;
                i4++;
            }
            return iNumberOfLeadingZeros;
        }
        vp1 vp1Var = (vp1) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i4 < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(vp1Var.b(i4)) * 9)) >>> 6;
            i4++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static void l(int i4, d8 d8Var, nx1 nx1Var, d8 d8Var2, d8... d8VarArr) {
        if (d8Var2 == null) {
            d8Var2 = new d8(new m7[0]);
        }
        if (d8Var != null) {
            s61 s61Var = v61.f13811b;
            r41.w(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i10 = 0;
            for (m7 m7Var : d8Var.f7181a) {
                if (zw0.class.isAssignableFrom(m7Var.getClass())) {
                    m7 m7Var2 = (m7) zw0.class.cast(m7Var);
                    m7Var2.getClass();
                    int length = objArrCopyOf.length;
                    int i11 = i10 + 1;
                    int iD = p61.d(length, i11);
                    if (iD > length) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                    }
                    objArrCopyOf[i10] = m7Var2;
                    i10 = i11;
                }
            }
            r71 r71VarP = v61.p(objArrCopyOf, i10);
            int i12 = r71VarP.f12348d;
            for (int i13 = 0; i13 < i12; i13++) {
                zw0 zw0Var = (zw0) r71VarP.get(i13);
                if (!zw0Var.f15806a.equals("com.android.capture.fps") || i4 == 2) {
                    d8Var2 = d8Var2.c(zw0Var);
                }
            }
        }
        for (d8 d8Var3 : d8VarArr) {
            d8Var2 = d8Var2.b(d8Var3);
        }
        if (d8Var2.f7181a.length > 0) {
            nx1Var.f11034k = d8Var2;
        }
    }

    public static int l0(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof vp1)) {
            int iD = 0;
            while (i4 < size) {
                long jLongValue = ((Long) list.get(i4)).longValue();
                iD += a4.a.d(9, (jLongValue >> 63) ^ (jLongValue + jLongValue), 640) >>> 6;
                i4++;
            }
            return iD;
        }
        vp1 vp1Var = (vp1) list;
        int iD2 = 0;
        while (i4 < size) {
            long jB = vp1Var.b(i4);
            iD2 += a4.a.d(9, (jB >> 63) ^ (jB + jB), 640) >>> 6;
            i4++;
        }
        return iD2;
    }

    public static void m(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                xo1Var.c1(i4, Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            i11 += 8;
        }
        xo1Var.s1(i11);
        while (i10 < list.size()) {
            xo1Var.x1(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static int m0(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gp1)) {
            int iD = 0;
            while (i4 < size) {
                iD += a4.a.d(9, ((Integer) list.get(i4)).intValue(), 640) >>> 6;
                i4++;
            }
            return iD;
        }
        gp1 gp1Var = (gp1) list;
        int iD2 = 0;
        while (i4 < size) {
            iD2 += a4.a.d(9, gp1Var.d(i4), 640) >>> 6;
            i4++;
        }
        return iD2;
    }

    public static void n(MediaFormat mediaFormat, List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            mediaFormat.setByteBuffer(s.f0.m(i4, "csd-", new StringBuilder(String.valueOf(i4).length() + 4)), ByteBuffer.wrap((byte[]) list.get(i4)));
        }
    }

    public static int n0(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gp1)) {
            int iD = 0;
            while (i4 < size) {
                iD += a4.a.d(9, ((Integer) list.get(i4)).intValue(), 640) >>> 6;
                i4++;
            }
            return iD;
        }
        gp1 gp1Var = (gp1) list;
        int iD2 = 0;
        while (i4 < size) {
            iD2 += a4.a.d(9, gp1Var.d(i4), 640) >>> 6;
            i4++;
        }
        return iD2;
    }

    public static int o0(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gp1)) {
            int iNumberOfLeadingZeros = 0;
            while (i4 < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i4)).intValue()) * 9)) >>> 6;
                i4++;
            }
            return iNumberOfLeadingZeros;
        }
        gp1 gp1Var = (gp1) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i4 < size) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(gp1Var.d(i4)) * 9)) >>> 6;
            i4++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static void p(ListenableFuture listenableFuture, String str, Executor executor) {
        listenableFuture.a(new ka1(0, listenableFuture, new wb1(str, 5)), executor);
    }

    public static int p0(List list) {
        int size = list.size();
        int i4 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof gp1)) {
            int iA = 0;
            while (i4 < size) {
                int iIntValue = ((Integer) list.get(i4)).intValue();
                iA += a4.a.a((iIntValue >> 31) ^ (iIntValue + iIntValue), 9, 352) >>> 6;
                i4++;
            }
            return iA;
        }
        gp1 gp1Var = (gp1) list;
        int iA2 = 0;
        while (i4 < size) {
            int iD = gp1Var.d(i4);
            iA2 += a4.a.a((iD >> 31) ^ (iD + iD), 9, 352) >>> 6;
            i4++;
        }
        return iA2;
    }

    public static void q(long[] jArr, long[] jArr2, int i4) {
        for (int i10 = 0; i10 < 10; i10++) {
            int i11 = (int) jArr[i10];
            jArr[i10] = ((-i4) & (((int) jArr2[i10]) ^ i11)) ^ i11;
        }
    }

    public static int q0(int i4, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return ((a4.a.a(i4 << 3, 9, 352) >>> 6) + 4) * size;
    }

    public static boolean r(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static byte[] s() {
        int i4 = (((((~1070575321) & 53864535) | 741512112) + ((1070575321 & 1665624655) | 1758594712)) - 1358657052) ^ (1555319301 % 382697713);
        int i10 = (((((~1529195746) & 118097808) | 3345166) + ((1529195746 & 656934035) | 821390159)) - 940522761) ^ (1037127828 % 1034949299);
        int[] iArr = {350322227, 1077471394, 1759186290, 18931840, 769005128, 1847857001, 24413078, 1982275856, 1275373743};
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((iArr[7] % 1275373743) ^ hc.q((i12 & (~i11)) | i13, (i11 & i14) | i15, i16, i17));
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort((short) i10);
        byteBufferAllocate.putInt(i4);
        return byteBufferAllocate.array();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    public static y0 t(gl0 gl0Var) {
        int i4;
        int i10;
        int iH = gl0Var.h(16);
        int iH2 = gl0Var.h(16);
        if (iH2 == 65535) {
            iH2 = gl0Var.h(24);
            i4 = 7;
        } else {
            i4 = 4;
        }
        int i11 = iH2 + i4;
        if (iH == 44097) {
            i11 += 2;
        }
        if (gl0Var.h(2) == 3) {
            do {
                gl0Var.h(2);
            } while (gl0Var.g());
        }
        int iH3 = gl0Var.h(10);
        if (gl0Var.g() && gl0Var.h(3) > 0) {
            gl0Var.f(2);
        }
        int i12 = true != gl0Var.g() ? 44100 : 48000;
        int iH4 = gl0Var.h(4);
        int[] iArr = f12720b;
        if (i12 == 44100 && iH4 == 13) {
            i10 = iArr[13];
        } else if (i12 != 48000 || iH4 >= 14) {
            i10 = 0;
        } else {
            int i13 = iArr[iH4];
            int i14 = iH3 % 5;
            if (i14 == 1) {
                if (iH4 != 3 || iH4 == 8) {
                    i10 = i13 + 1;
                } else {
                    i10 = i13;
                }
            } else if (i14 != 2) {
                if (i14 == 3) {
                    if (iH4 != 3) {
                    }
                    i10 = i13 + 1;
                } else if (i14 == 4 && (iH4 == 3 || iH4 == 8 || iH4 == 11)) {
                    i10 = i13 + 1;
                } else {
                    i10 = i13;
                }
            } else if (iH4 == 8 || iH4 == 11) {
                i10 = i13 + 1;
            } else {
                i10 = i13;
            }
        }
        return new y0(i12, i11, i10, false);
    }

    public static ub1 u(byte[] bArr) {
        Object objCast;
        if (xb1.class.equals(xb1.class)) {
            objCast = xb1.class.cast(H);
        } else {
            objCast = (!xb1.class.equals(bc1.class) || ((AtomicBoolean) me1.f10585a.f12909b).get()) ? null : xb1.class.cast(new bc1(0));
        }
        xb1 xb1Var = (xb1) objCast;
        if (xb1Var == null) {
            throw new GeneralSecurityException("Provided configuration cannot be used to parse ProtoParametersFormat.");
        }
        try {
            yo1 yo1Var = yo1.f15347a;
            int i4 = jo1.f9456a;
            ij1 ij1VarB = ij1.B(bArr, yo1.f15348b);
            return xb1Var.e(ju0.c(r41.G(ij1VarB.G()), ij1VarB.A(), ij1VarB.z()));
        } catch (IOException e10) {
            throw new GeneralSecurityException("Failed to parse proto", e10);
        }
    }

    public static v7.z1 v(Throwable th2, aj0 aj0Var) {
        v7.z1 z1Var;
        v7.z1 z1VarK = k(th2);
        int i4 = z1VarK.f34185a;
        if ((i4 == 3 || i4 == 0) && (z1Var = z1VarK.f34188d) != null && !z1Var.f34187c.equals(MobileAds.ERROR_DOMAIN)) {
            z1VarK.f34188d = null;
        }
        if (aj0Var != null) {
            z1VarK.f34189e = new h70(aj0Var.f6246e, "", aj0Var, aj0Var.f6245d, aj0Var.f6244c);
        }
        return z1VarK;
    }

    public static void w(int i4, List list, fl0 fl0Var, boolean z2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        xo1 xo1Var = (xo1) fl0Var.f8039b;
        int i10 = 0;
        if (!z2) {
            while (i10 < list.size()) {
                xo1Var.Z0(i4, Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
                i10++;
            }
            return;
        }
        xo1Var.F(i4, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            i11 += 4;
        }
        xo1Var.s1(i11);
        while (i10 < list.size()) {
            xo1Var.u1(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void x(MediaFormat mediaFormat, String str, int i4) {
        if (i4 != -1) {
            mediaFormat.setInteger(str, i4);
        }
    }

    public static boolean z(double d10) {
        return Math.getExponent(d10) <= 1023;
    }

    public abstract boolean J(o91 o91Var, n91 n91Var, n91 n91Var2);

    public abstract boolean P(g91 g91Var, d91 d91Var, d91 d91Var2);

    public abstract n91 R(g91 g91Var);

    public abstract d91 W(g91 g91Var);

    public abstract boolean b0(o91 o91Var, Object obj, Object obj2);

    public abstract void o(n91 n91Var, Thread thread);

    public abstract void y(n91 n91Var, n91 n91Var2);
}
