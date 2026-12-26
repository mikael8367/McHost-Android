package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.core.device.MimeTypes;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uy1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final j51 f13710m = yv0.b(qx1.f12189d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f13714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13719i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13720k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f13721l;

    public uy1(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z8, boolean z10, boolean z11) {
        str.getClass();
        this.f13711a = str;
        this.f13712b = str2;
        this.f13713c = str3;
        this.f13714d = codecCapabilities;
        this.f13717g = z2;
        this.f13715e = z8;
        this.f13716f = z10;
        this.f13718h = z11;
        this.f13719i = ea.b(str2);
        this.f13721l = -3.4028235E38f;
        this.j = -1;
        this.f13720k = -1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    public static uy1 a(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2) {
        boolean z8;
        boolean zIsFeatureSupported = codecCapabilities.isFeatureSupported("adaptive-playback");
        codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean zIsFeatureSupported2 = codecCapabilities.isFeatureSupported("secure-playback");
        if (Build.VERSION.SDK_INT < 35 || !codecCapabilities.isFeatureSupported("detached-surface")) {
            z8 = false;
        } else {
            Integer num = (Integer) f13710m.mo48zza();
            if (num != null && num.intValue() <= 202604) {
                String str4 = Build.MANUFACTURER;
                if (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals("realme") || str4.equals("motorola") || str4.equals("LENOVO") || str4.equals("Fairphone")) {
                    z8 = false;
                }
            }
            z8 = true;
        }
        return new uy1(str, str2, str3, codecCapabilities, z2, zIsFeatureSupported, zIsFeatureSupported2, z8);
    }

    public static Point h(MediaCodecInfo.VideoCapabilities videoCapabilities, int i4, int i10) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        String str = zr0.f15760a;
        return new Point((((i4 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i10 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    public static boolean j(MediaCodecInfo.VideoCapabilities videoCapabilities, int i4, int i10, double d10) {
        Point pointH = h(videoCapabilities, i4, i10);
        int i11 = pointH.x;
        int i12 = pointH.y;
        if (d10 == -1.0d || d10 < 1.0d) {
            return videoCapabilities.isSizeSupported(i11, i12);
        }
        double dFloor = Math.floor(d10);
        if (!videoCapabilities.areSizeAndRateSupported(i11, i12, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i11, i12);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    public final boolean b(Context context, jy1 jy1Var) {
        int i4;
        int i10;
        String str = jy1Var.f9560o;
        String str2 = this.f13712b;
        if ((!str2.equals(str) && !str2.equals(dz1.d(jy1Var))) || !f(context, jy1Var, true) || !g(jy1Var)) {
            return false;
        }
        if (this.f13719i) {
            int i11 = jy1Var.f9567v;
            if (i11 > 0 && (i10 = jy1Var.f9568w) > 0) {
                return e(i11, i10, jy1Var.f9571z);
            }
        } else {
            int i12 = jy1Var.J;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f13714d;
            if (i12 != -1) {
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    i("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i12)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 20);
                    sb2.append("sampleRate.support, ");
                    sb2.append(i12);
                    i(sb2.toString());
                    return false;
                }
            }
            int i13 = jy1Var.H;
            if (i13 != -1) {
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    i("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                    if ("audio/ac3".equals(str2)) {
                        i4 = 6;
                    } else {
                        i4 = "audio/eac3".equals(str2) ? 16 : 30;
                    }
                    String str3 = this.f13711a;
                    StringBuilder sb3 = new StringBuilder(a4.a.c(String.valueOf(maxInputChannelCount).length() + str3.length() + 32 + 4, 1, String.valueOf(i4)));
                    sb3.append("AssumedMaxChannelAdjustment: ");
                    sb3.append(str3);
                    sb3.append(", [");
                    sb3.append(maxInputChannelCount);
                    sb3.append(" to ");
                    sb3.append(i4);
                    sb3.append("]");
                    yv0.A("MediaCodecInfo", sb3.toString());
                    maxInputChannelCount = i4;
                }
                if (maxInputChannelCount < i13) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i13).length() + 22);
                    sb4.append("channelCount.support, ");
                    sb4.append(i13);
                    i(sb4.toString());
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean c(jy1 jy1Var) {
        boolean z2;
        if (this.f13719i) {
            return this.f13715e;
        }
        va0 va0VarD = eb0.d(jy1Var);
        if (va0VarD == null || !(z2 = va0VarD.f13835b)) {
            return false;
        }
        iz.N(z2);
        return va0VarD.f13834a == 42;
    }

    public final fu1 d(jy1 jy1Var, jy1 jy1Var2) {
        jy1 jy1Var3;
        jy1 jy1Var4;
        int i4;
        String str = jy1Var.f9560o;
        String str2 = jy1Var2.f9560o;
        bm1 bm1Var = jy1Var2.F;
        int i10 = true != Objects.equals(str, str2) ? 8 : 0;
        if (this.f13719i) {
            if (jy1Var.A != jy1Var2.A) {
                i10 |= 1024;
            }
            boolean z2 = (jy1Var.f9567v == jy1Var2.f9567v && jy1Var.f9568w == jy1Var2.f9568w) ? false : true;
            if (!this.f13715e && z2) {
                i10 |= 512;
            }
            bm1 bm1Var2 = jy1Var.F;
            if ((!bm1.a(bm1Var2) || !bm1.a(bm1Var)) && !Objects.equals(bm1Var2, bm1Var)) {
                i10 |= 2048;
            }
            HashSet hashSet = r5.f12318a;
            boolean zStartsWith = Build.MODEL.startsWith("SM-T230");
            String str3 = this.f13711a;
            if (zStartsWith && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str3) && !jy1Var.b(jy1Var2)) {
                i10 |= 2;
            }
            int i11 = jy1Var.f9569x;
            if (i11 != -1 && (i4 = jy1Var.f9570y) != -1 && i11 == jy1Var2.f9569x && i4 == jy1Var2.f9570y && z2) {
                i10 |= 2;
            }
            if (i10 == 0 && Objects.equals(str2, "video/dolby-vision")) {
                Pair pairC = eb0.c(jy1Var);
                Pair pairC2 = eb0.c(jy1Var2);
                if (pairC == null || pairC2 == null || !((Integer) pairC.first).equals(pairC2.first)) {
                    i10 = 2;
                }
            }
            if (i10 == 0) {
                return new fu1(str3, jy1Var, jy1Var2, true == jy1Var.b(jy1Var2) ? 3 : 2, 0);
            }
            jy1Var3 = jy1Var;
            jy1Var4 = jy1Var2;
        } else {
            jy1Var3 = jy1Var;
            jy1Var4 = jy1Var2;
            if (jy1Var3.H != jy1Var4.H) {
                i10 |= CodedOutputStream.DEFAULT_BUFFER_SIZE;
            }
            if (jy1Var3.J != jy1Var4.J) {
                i10 |= 8192;
            }
            if (jy1Var3.K != jy1Var4.K) {
                i10 |= 16384;
            }
            String str4 = this.f13712b;
            if (i10 == 0 && (str4.equals("audio/mp4a-latm") || str4.equals("audio/ac4"))) {
                Pair pairC3 = eb0.c(jy1Var3);
                Pair pairC4 = eb0.c(jy1Var4);
                if (pairC3 != null && pairC4 != null) {
                    int iIntValue = ((Integer) pairC3.first).intValue();
                    int iIntValue2 = ((Integer) pairC4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new fu1(this.f13711a, jy1Var3, jy1Var4, 3, 0);
                    }
                    if (str4.equals("audio/ac4") && pairC3.equals(pairC4)) {
                        return new fu1(this.f13711a, jy1Var3, jy1Var4, 3, 0);
                    }
                }
            }
            if (i10 == 0 && (str4.equals("audio/eac3-joc") || str4.equals("audio/eac3"))) {
                return new fu1(this.f13711a, jy1Var3, jy1Var4, 3, 0);
            }
            if (!jy1Var3.b(jy1Var4)) {
                i10 |= 32;
            }
            if ("audio/opus".equals(str4)) {
                i10 |= 2;
            }
            if (i10 == 0) {
                return new fu1(this.f13711a, jy1Var3, jy1Var4, 1, 0);
            }
        }
        return new fu1(this.f13711a, jy1Var3, jy1Var4, 0, i10);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:43:0x007e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    public final boolean e(int i4, int i10, double d10) {
        String str;
        char c10;
        Boolean bool;
        List supportedPerformancePoints;
        boolean z2;
        MediaCodecInfo.VideoCapabilities videoCapabilities = this.f13714d.getVideoCapabilities();
        if (videoCapabilities == null) {
            i("sizeAndRate.vCaps");
            return false;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            if (i11 < 29 || (((bool = ft1.f8083c) != null && bool.booleanValue()) || (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) == null || supportedPerformancePoints.isEmpty())) {
                c10 = 0;
            } else {
                MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointD = a9.a.d(i4, i10, (int) d10);
                int i12 = 0;
                while (true) {
                    if (i12 >= supportedPerformancePoints.size()) {
                        c10 = 1;
                        break;
                    }
                    if (a9.a.e(supportedPerformancePoints.get(i12)).covers(performancePointD)) {
                        c10 = 2;
                        break;
                    }
                    i12++;
                }
                if (c10 == 1 && ft1.f8083c == null) {
                    if (i11 >= 37) {
                        z2 = false;
                    } else {
                        int iC = an1.c(true);
                        if (i11 < 35 ? an1.c(false) != 2 || iC == 1 : iC == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    ft1.f8083c = Boolean.valueOf(z2);
                    if (z2) {
                        c10 = 0;
                    }
                }
            }
            if (c10 != 2) {
                if (c10 == 1) {
                    StringBuilder sb2 = new StringBuilder(a4.a.c(String.valueOf(i4).length() + 20, 1, String.valueOf(i10)) + String.valueOf(d10).length());
                    a4.a.t(sb2, "sizeAndRate.cover, ", i4, "x", i10);
                    sb2.append("@");
                    sb2.append(d10);
                    i(sb2.toString());
                    return false;
                }
                if (!j(videoCapabilities, i4, i10, d10)) {
                    if (i4 < i10) {
                        HashSet hashSet = r5.f12318a;
                        str = this.f13711a;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + s.f0.e(i4, 22) + 1 + String.valueOf(d10).length());
                            a4.a.t(sb3, "sizeAndRate.rotated, ", i4, "x", i10);
                            sb3.append("@");
                            sb3.append(d10);
                            String string = sb3.toString();
                            int length = str.length();
                            String str2 = zr0.f15760a;
                            String str3 = this.f13712b;
                            StringBuilder sb4 = new StringBuilder(string.length() + 19 + length + 2 + String.valueOf(str3).length() + 3 + String.valueOf(str2).length() + 1);
                            sb4.append("AssumedSupport [");
                            sb4.append(string);
                            sb4.append("] [");
                            sb4.append(str);
                            a4.a.u(sb4, ", ", str3, "] [", str2);
                            sb4.append("]");
                            yv0.i("MediaCodecInfo", sb4.toString());
                            return true;
                        }
                        StringBuilder sb5 = new StringBuilder(String.valueOf(i10).length() + s.f0.e(i4, 22) + 1 + String.valueOf(d10).length());
                        a4.a.t(sb5, "sizeAndRate.rotated, ", i4, "x", i10);
                        sb5.append("@");
                        sb5.append(d10);
                        String string2 = sb5.toString();
                        int length2 = str.length();
                        String str4 = zr0.f15760a;
                        String str5 = this.f13712b;
                        StringBuilder sb6 = new StringBuilder(string2.length() + 19 + length2 + 2 + String.valueOf(str5).length() + 3 + String.valueOf(str4).length() + 1);
                        sb6.append("AssumedSupport [");
                        sb6.append(string2);
                        sb6.append("] [");
                        sb6.append(str);
                        a4.a.u(sb6, ", ", str5, "] [", str4);
                        sb6.append("]");
                        yv0.i("MediaCodecInfo", sb6.toString());
                        return true;
                    }
                    StringBuilder sb7 = new StringBuilder(String.valueOf(i10).length() + s.f0.e(i4, 22) + 1 + String.valueOf(d10).length());
                    a4.a.t(sb7, "sizeAndRate.support, ", i4, "x", i10);
                    sb7.append("@");
                    sb7.append(d10);
                    i(sb7.toString());
                    return false;
                }
            }
        } else if (!j(videoCapabilities, i4, i10, d10)) {
            if (i4 < i10) {
                HashSet hashSet2 = r5.f12318a;
                str = this.f13711a;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && j(videoCapabilities, i10, i4, d10)) {
                    StringBuilder sb8 = new StringBuilder(String.valueOf(i10).length() + s.f0.e(i4, 22) + 1 + String.valueOf(d10).length());
                    a4.a.t(sb8, "sizeAndRate.rotated, ", i4, "x", i10);
                    sb8.append("@");
                    sb8.append(d10);
                    String string3 = sb8.toString();
                    int length3 = str.length();
                    String str6 = zr0.f15760a;
                    String str7 = this.f13712b;
                    StringBuilder sb9 = new StringBuilder(string3.length() + 19 + length3 + 2 + String.valueOf(str7).length() + 3 + String.valueOf(str6).length() + 1);
                    sb9.append("AssumedSupport [");
                    sb9.append(string3);
                    sb9.append("] [");
                    sb9.append(str);
                    a4.a.u(sb9, ", ", str7, "] [", str6);
                    sb9.append("]");
                    yv0.i("MediaCodecInfo", sb9.toString());
                    return true;
                }
            }
            StringBuilder sb10 = new StringBuilder(String.valueOf(i10).length() + s.f0.e(i4, 22) + 1 + String.valueOf(d10).length());
            a4.a.t(sb10, "sizeAndRate.support, ", i4, "x", i10);
            sb10.append("@");
            sb10.append(d10);
            i(sb10.toString());
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:62:0x010f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0115  */
    /* JADX WARN: Code duplicated, block: B:83:0x0139 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    public final boolean f(Context context, jy1 jy1Var, boolean z2) {
        boolean z8;
        int i4;
        int i10;
        boolean zEquals;
        String str;
        int i11;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int length;
        int i12;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        int iHashCode;
        va0 va0VarD = eb0.d(jy1Var);
        String str2 = jy1Var.f9560o;
        String str3 = this.f13713c;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String strH = ea.h(str3);
            if (!strH.equals("video/mv-hevc")) {
                if (strH.equals(MimeTypes.VIDEO_H265)) {
                    HashMap map = dz1.f7480a;
                    String strS = iz.S(jy1Var.f9563r);
                    if (strS == null) {
                        va0VarD = null;
                    } else {
                        String strTrim = strS.trim();
                        String str4 = zr0.f15760a;
                        va0VarD = eb0.e(strS, strTrim.split("\\.", -1), jy1Var.F);
                    }
                }
                if (va0VarD != null) {
                    z8 = va0VarD.f13835b;
                    if (!z8) {
                        return false;
                    }
                    iz.N(z8);
                    i4 = va0VarD.f13834a;
                    iz.N(z8);
                    i10 = va0VarD.f13836c;
                    zEquals = "video/dolby-vision".equals(str2);
                    str = this.f13712b;
                    i11 = 8;
                    if (zEquals) {
                        iHashCode = str.hashCode();
                        if (iHashCode != -1662735862) {
                            if (iHashCode != -1662541442) {
                                if (iHashCode == 1331836730) {
                                    i10 = 0;
                                    i4 = 8;
                                }
                            } else if (str.equals(MimeTypes.VIDEO_H265)) {
                                i10 = 0;
                                i4 = 2;
                            }
                        } else if (str.equals(MimeTypes.VIDEO_AV1)) {
                            i10 = 0;
                            i4 = 2;
                        }
                    }
                    if (this.f13719i) {
                        codecCapabilities = this.f13714d;
                        codecProfileLevelArr = codecCapabilities.profileLevels;
                        if (codecProfileLevelArr == null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        if (str.equals("audio/ac4")) {
                            audioCapabilities = codecCapabilities.getAudioCapabilities();
                            if (audioCapabilities != null) {
                                i11 = 16;
                            }
                            if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{dz1.c(1026, i11)};
                            } else {
                                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{dz1.c(257, i11), dz1.c(513, i11), dz1.c(514, i11), dz1.c(1026, i11), dz1.c(1028, i11)};
                            }
                        }
                        length = codecProfileLevelArr.length;
                        for (i12 = 0; i12 < length; i12++) {
                            codecProfileLevel = codecProfileLevelArr[i12];
                            if (codecProfileLevel.profile != i4) {
                            }
                        }
                        String str5 = jy1Var.f9556k;
                        i(s.f0.q(new StringBuilder(str3.length() + String.valueOf(str5).length() + 22), "codec.profileLevel, ", str5, ", ", str3));
                        return false;
                    }
                    codecCapabilities = this.f13714d;
                    codecProfileLevelArr = codecCapabilities.profileLevels;
                    if (codecProfileLevelArr == null) {
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                    }
                    if (str.equals("audio/ac4")) {
                        audioCapabilities = codecCapabilities.getAudioCapabilities();
                        if (audioCapabilities != null) {
                            i11 = 16;
                        }
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{dz1.c(1026, i11)};
                        } else {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{dz1.c(257, i11), dz1.c(513, i11), dz1.c(514, i11), dz1.c(1026, i11), dz1.c(1028, i11)};
                        }
                    }
                    length = codecProfileLevelArr.length;
                    while (i12 < length) {
                        codecProfileLevel = codecProfileLevelArr[i12];
                        if (codecProfileLevel.profile != i4) {
                        }
                    }
                    String str6 = jy1Var.f9556k;
                    i(s.f0.q(new StringBuilder(str3.length() + String.valueOf(str6).length() + 22), "codec.profileLevel, ", str6, ", ", str3));
                    return false;
                }
            }
        } else if (va0VarD != null) {
            z8 = va0VarD.f13835b;
            if (!z8) {
                return false;
            }
            iz.N(z8);
            i4 = va0VarD.f13834a;
            iz.N(z8);
            i10 = va0VarD.f13836c;
            zEquals = "video/dolby-vision".equals(str2);
            str = this.f13712b;
            i11 = 8;
            if (zEquals) {
                iHashCode = str.hashCode();
                if (iHashCode != -1662735862) {
                    if (iHashCode != -1662541442) {
                        if (iHashCode == 1331836730 && str.equals(MimeTypes.VIDEO_H264)) {
                            i10 = 0;
                            i4 = 8;
                        }
                    } else if (str.equals(MimeTypes.VIDEO_H265)) {
                        i10 = 0;
                        i4 = 2;
                    }
                } else if (str.equals(MimeTypes.VIDEO_AV1)) {
                    i10 = 0;
                    i4 = 2;
                }
            }
            if (this.f13719i || str.equals("audio/ac4") || i4 == 42) {
                codecCapabilities = this.f13714d;
                codecProfileLevelArr = codecCapabilities.profileLevels;
                if (codecProfileLevelArr == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (str.equals("audio/ac4") && codecProfileLevelArr.length == 0) {
                    audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities != null && audioCapabilities.getMaxInputChannelCount() > 18) {
                        i11 = 16;
                    }
                    if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{dz1.c(1026, i11)};
                    } else {
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{dz1.c(257, i11), dz1.c(513, i11), dz1.c(514, i11), dz1.c(1026, i11), dz1.c(1028, i11)};
                    }
                }
                length = codecProfileLevelArr.length;
                while (i12 < length) {
                    codecProfileLevel = codecProfileLevelArr[i12];
                    if (codecProfileLevel.profile != i4 && (codecProfileLevel.level >= i10 || !z2)) {
                        HashSet hashSet = r5.f12318a;
                        if (MimeTypes.VIDEO_H265.equals(str) && i4 == 2) {
                            String str7 = Build.DEVICE;
                            if ("sailfish".equals(str7) || "marlin".equals(str7)) {
                            }
                        }
                    }
                }
                String str8 = jy1Var.f9556k;
                i(s.f0.q(new StringBuilder(str3.length() + String.valueOf(str8).length() + 22), "codec.profileLevel, ", str8, ", ", str3));
                return false;
            }
        }
        return true;
    }

    public final boolean g(jy1 jy1Var) {
        return (Objects.equals(jy1Var.f9560o, "audio/flac") && jy1Var.K == 22 && Build.VERSION.SDK_INT < 34 && this.f13711a.equals("c2.android.flac.decoder")) ? false : true;
    }

    public final void i(String str) {
        String str2 = zr0.f15760a;
        String str3 = this.f13712b;
        int length = String.valueOf(str3).length();
        int length2 = String.valueOf(str2).length();
        int length3 = str.length() + 14;
        String str4 = this.f13711a;
        StringBuilder sb2 = new StringBuilder(str4.length() + length3 + 2 + length + 3 + length2 + 1);
        a4.a.u(sb2, "NoSupport [", str, "] [", str4);
        a4.a.u(sb2, ", ", str3, "] [", str2);
        sb2.append("]");
        yv0.i("MediaCodecInfo", sb2.toString());
    }

    public final String toString() {
        return this.f13711a;
    }
}
