package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.ads.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jy1 {
    public static final /* synthetic */ int R = 0;
    public final int A;
    public final boolean B;
    public final float C;
    public final byte[] D;
    public final int E;
    public final bm1 F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public int Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v61 f9549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9555i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f9556k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d8 f9557l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f9558m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f9559n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f9560o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f9561p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f9562q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f9563r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final kw1 f9564s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f9565t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f9566u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f9567v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f9568w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f9569x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f9570y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f9571z;

    static {
        new jy1(new nx1());
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
        Integer.toString(15, 36);
        Integer.toString(16, 36);
        Integer.toString(17, 36);
        Integer.toString(18, 36);
        Integer.toString(19, 36);
        Integer.toString(20, 36);
        Integer.toString(21, 36);
        Integer.toString(22, 36);
        Integer.toString(23, 36);
        Integer.toString(24, 36);
        Integer.toString(25, 36);
        Integer.toString(26, 36);
        Integer.toString(27, 36);
        Integer.toString(28, 36);
        Integer.toString(29, 36);
        Integer.toString(30, 36);
        Integer.toString(31, 36);
        Integer.toString(32, 36);
        Integer.toString(33, 36);
        Integer.toString(34, 36);
        Integer.toString(35, 36);
        Integer.toString(36, 36);
        Integer.toString(37, 36);
        Integer.toString(38, 36);
        Integer.toString(39, 36);
        Integer.toString(40, 36);
        Integer.toString(41, 36);
    }

    public jy1(nx1 nx1Var) {
        boolean z2;
        String str;
        this.f9547a = nx1Var.f11025a;
        String strQ = zr0.q(nx1Var.f11028d);
        this.f9550d = strQ;
        if (nx1Var.f11027c.isEmpty() && nx1Var.f11026b != null) {
            this.f9549c = v61.j(new iz1(strQ, nx1Var.f11026b));
            this.f9548b = nx1Var.f11026b;
        } else if (nx1Var.f11027c.isEmpty() || nx1Var.f11026b != null) {
            if (!nx1Var.f11027c.isEmpty() || nx1Var.f11026b != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= nx1Var.f11027c.size()) {
                        z2 = false;
                        break;
                    } else {
                        if (((iz1) nx1Var.f11027c.get(i4)).f9226b.equals(nx1Var.f11026b)) {
                            z2 = true;
                            break;
                        }
                        i4++;
                    }
                }
            } else {
                z2 = true;
                break;
            }
            iz.N(z2);
            this.f9549c = nx1Var.f11027c;
            this.f9548b = nx1Var.f11026b;
        } else {
            v61 v61Var = nx1Var.f11027c;
            this.f9549c = v61Var;
            Iterator it = v61Var.iterator();
            while (true) {
                o51 o51Var = (o51) it;
                if (!o51Var.hasNext()) {
                    str = ((iz1) v61Var.get(0)).f9226b;
                    break;
                }
                iz1 iz1Var = (iz1) o51Var.next();
                if (TextUtils.equals(iz1Var.f9225a, strQ)) {
                    str = iz1Var.f9226b;
                    break;
                }
            }
            this.f9548b = str;
        }
        this.f9551e = nx1Var.f11029e;
        iz.P("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", nx1Var.f11031g == 0 || (nx1Var.f11030f & 32768) != 0);
        this.f9552f = nx1Var.f11030f;
        this.f9553g = nx1Var.f11031g;
        int i10 = nx1Var.f11032h;
        this.f9554h = i10;
        int i11 = nx1Var.f11033i;
        this.f9555i = i11;
        this.j = i11 != -1 ? i11 : i10;
        this.f9556k = nx1Var.j;
        this.f9557l = nx1Var.f11034k;
        this.f9558m = nx1Var.f11035l;
        this.f9559n = nx1Var.f11036m;
        this.f9560o = nx1Var.f11037n;
        this.f9561p = nx1Var.f11038o;
        this.f9562q = nx1Var.f11039p;
        List list = nx1Var.f11040q;
        this.f9563r = list == null ? Collections.EMPTY_LIST : list;
        kw1 kw1Var = nx1Var.f11041r;
        this.f9564s = kw1Var;
        this.f9565t = nx1Var.f11042s;
        this.f9566u = nx1Var.f11043t;
        this.f9567v = nx1Var.f11044u;
        this.f9568w = nx1Var.f11045v;
        this.f9569x = nx1Var.f11046w;
        this.f9570y = nx1Var.f11047x;
        this.f9571z = nx1Var.f11048y;
        int i12 = nx1Var.f11049z;
        this.A = i12 == -1 ? 0 : i12;
        this.B = nx1Var.A;
        float f10 = nx1Var.B;
        this.C = f10 == -1.0f ? 1.0f : f10;
        this.D = nx1Var.C;
        this.E = nx1Var.D;
        this.F = nx1Var.E;
        this.G = nx1Var.F;
        int i13 = nx1Var.G;
        this.H = i13;
        int i14 = nx1Var.H;
        this.I = i14;
        if (i13 != -1 && i14 != -1 && Integer.bitCount(i14) != i13) {
            throw new IllegalStateException(s80.L("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i13), Integer.valueOf(i14)));
        }
        this.J = nx1Var.I;
        this.K = nx1Var.J;
        int i15 = nx1Var.K;
        this.L = i15 == -1 ? 0 : i15;
        int i16 = nx1Var.L;
        this.M = i16 != -1 ? i16 : 0;
        this.N = nx1Var.M;
        this.O = nx1Var.N;
        int i17 = nx1Var.O;
        if (i17 != 0 || kw1Var == null) {
            this.P = i17;
        } else {
            this.P = 1;
        }
    }

    public static String c(jy1 jy1Var) {
        String str;
        String str2;
        String string;
        int i4;
        int i10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("id=");
        sb2.append(jy1Var.f9547a);
        sb2.append(", mimeType=");
        sb2.append(jy1Var.f9560o);
        String str3 = jy1Var.f9559n;
        if (str3 != null) {
            sb2.append(", container=");
            sb2.append(str3);
        }
        String str4 = jy1Var.f9558m;
        if (str4 != null) {
            sb2.append(", primaryGroupId=");
            sb2.append(str4);
        }
        int i11 = jy1Var.j;
        if (i11 != -1) {
            sb2.append(", bitrate=");
            sb2.append(i11);
        }
        String str5 = jy1Var.f9556k;
        if (str5 != null) {
            sb2.append(", codecs=");
            sb2.append(str5);
        }
        kw1 kw1Var = jy1Var.f9564s;
        if (kw1Var != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i12 = 0; i12 < kw1Var.f9944d; i12++) {
                UUID uuid = kw1Var.f9941a[i12].f9191b;
                if (uuid.equals(lw0.f10362b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(lw0.f10363c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(lw0.f10365e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(lw0.f10364d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(lw0.f10361a)) {
                    linkedHashSet.add("universal");
                } else {
                    String string2 = uuid.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 10);
                    sb3.append("unknown (");
                    sb3.append(string2);
                    sb3.append(")");
                    linkedHashSet.add(sb3.toString());
                }
            }
            sb2.append(", drm=[");
            bp1.H(sb2, linkedHashSet.iterator(), ",");
            sb2.append(']');
        }
        int i13 = jy1Var.f9567v;
        if (i13 != -1 && (i10 = jy1Var.f9568w) != -1) {
            a4.a.t(sb2, ", res=", i13, "x", i10);
        }
        int i14 = jy1Var.f9569x;
        if (i14 != -1 && (i4 = jy1Var.f9570y) != -1) {
            a4.a.t(sb2, ", decRes=", i14, "x", i4);
        }
        float f10 = jy1Var.C;
        int i15 = p81.f11561a;
        double d10 = f10;
        if (Math.copySign((-1.0d) + d10, 1.0d) > 0.001d && d10 != 1.0d && (!Double.isNaN(d10) || !Double.isNaN(1.0d))) {
            sb2.append(", par=");
            Object[] objArr = {Float.valueOf(f10)};
            String str6 = zr0.f15760a;
            sb2.append(String.format(Locale.US, "%.3f", objArr));
        }
        bm1 bm1Var = jy1Var.F;
        if (bm1Var != null) {
            int i16 = bm1Var.f6602f;
            int i17 = bm1Var.f6601e;
            if ((i17 != -1 && i16 != -1) || bm1Var.d()) {
                sb2.append(", color=");
                if (bm1Var.d()) {
                    String strE = bm1.e(bm1Var.f6597a);
                    String strG = bm1.g(bm1Var.f6598b);
                    String strF = bm1.f(bm1Var.f6599c);
                    String str7 = zr0.f15760a;
                    Locale locale = Locale.US;
                    str2 = strE + "/" + strG + "/" + strF;
                } else {
                    str2 = "NA/NA/NA";
                }
                if (i17 == -1 || i16 == -1) {
                    string = "NA/NA";
                } else {
                    StringBuilder sb4 = new StringBuilder(s.f0.e(i17, 1) + String.valueOf(i16).length());
                    sb4.append(i17);
                    sb4.append("/");
                    sb4.append(i16);
                    string = sb4.toString();
                }
                StringBuilder sb5 = new StringBuilder(string.length() + str2.length() + 1);
                sb5.append(str2);
                sb5.append("/");
                sb5.append(string);
                sb2.append(sb5.toString());
            }
        }
        float f11 = jy1Var.f9571z;
        if (f11 != -1.0f) {
            sb2.append(", fps=");
            sb2.append(f11);
        }
        int i18 = jy1Var.A;
        if (i18 != 0) {
            sb2.append(", rotation=");
            sb2.append(i18);
        }
        if (jy1Var.B) {
            sb2.append(", mirrorHorizontal");
        }
        int i19 = jy1Var.G;
        if (i19 != -1) {
            sb2.append(", maxSubLayers=");
            sb2.append(i19);
        }
        int i20 = jy1Var.H;
        if (i20 != -1) {
            sb2.append(", channels=");
            sb2.append(i20);
        }
        int i21 = jy1Var.I;
        if (i21 != -1) {
            sb2.append(", channel_mask=");
            sb2.append(i21);
        }
        int i22 = jy1Var.J;
        if (i22 != -1) {
            sb2.append(", sample_rate=");
            sb2.append(i22);
        }
        String str8 = jy1Var.f9550d;
        if (str8 != null) {
            sb2.append(", language=");
            sb2.append(str8);
        }
        v61 v61Var = jy1Var.f9549c;
        if (!v61Var.isEmpty()) {
            sb2.append(", labels=[");
            bp1.H(sb2, s80.E(v61Var, f21.f7839h).iterator(), ",");
            sb2.append("]");
        }
        int i23 = jy1Var.f9551e;
        if (i23 != 0) {
            sb2.append(", selectionFlags=[");
            String str9 = zr0.f15760a;
            ArrayList arrayList = new ArrayList();
            if ((i23 & 1) != 0) {
                arrayList.add(BuildConfig.FLAVOR);
            }
            if ((i23 & 2) != 0) {
                arrayList.add("forced");
            }
            bp1.H(sb2, arrayList.iterator(), ",");
            sb2.append("]");
        }
        int i24 = jy1Var.f9552f;
        if (i24 != 0) {
            sb2.append(", roleFlags=[");
            int i25 = i24 & 32768;
            String str10 = zr0.f15760a;
            ArrayList arrayList2 = new ArrayList();
            if ((i24 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i24 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i24 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i24 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i24 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i24 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i24 & 64) != 0) {
                arrayList2.add("caption");
            }
            if ((i24 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i24 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i24 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i24 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i24 & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i24 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i24 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i24 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if (i25 != 0) {
                arrayList2.add("auxiliary");
            }
            bp1.H(sb2, arrayList2.iterator(), ",");
            sb2.append("]");
        }
        if ((i24 & 32768) != 0) {
            sb2.append(", auxiliaryTrackType=");
            int i26 = jy1Var.f9553g;
            String str11 = zr0.f15760a;
            if (i26 == 0) {
                str = "undefined";
            } else if (i26 == 1) {
                str = "original";
            } else if (i26 == 2) {
                str = "depth-linear";
            } else if (i26 == 3) {
                str = "depth-inverse";
            } else {
                if (i26 != 4) {
                    throw new IllegalStateException("Unsupported auxiliary track type");
                }
                str = "depth metadata";
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public final nx1 a() {
        return new nx1(this);
    }

    public final boolean b(jy1 jy1Var) {
        List list = this.f9563r;
        int size = list.size();
        List list2 = jy1Var.f9563r;
        if (size != list2.size()) {
            return false;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            if (!Arrays.equals((byte[]) list.get(i4), (byte[]) list2.get(i4))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i4;
        if (this == obj) {
            return true;
        }
        if (obj == null || jy1.class != obj.getClass()) {
            return false;
        }
        jy1 jy1Var = (jy1) obj;
        int i10 = this.Q;
        return (i10 == 0 || (i4 = jy1Var.Q) == 0 || i10 == i4) && this.f9551e == jy1Var.f9551e && this.f9552f == jy1Var.f9552f && this.f9553g == jy1Var.f9553g && this.f9554h == jy1Var.f9554h && this.f9555i == jy1Var.f9555i && this.f9561p == jy1Var.f9561p && this.f9565t == jy1Var.f9565t && this.f9567v == jy1Var.f9567v && this.f9568w == jy1Var.f9568w && this.f9569x == jy1Var.f9569x && this.f9570y == jy1Var.f9570y && this.A == jy1Var.A && this.B == jy1Var.B && this.E == jy1Var.E && this.G == jy1Var.G && this.H == jy1Var.H && this.I == jy1Var.I && this.J == jy1Var.J && this.K == jy1Var.K && this.L == jy1Var.L && this.M == jy1Var.M && this.N == jy1Var.N && this.P == jy1Var.P && Float.compare(this.f9571z, jy1Var.f9571z) == 0 && Float.compare(-1.0f, -1.0f) == 0 && Float.compare(this.C, jy1Var.C) == 0 && Objects.equals(this.f9547a, jy1Var.f9547a) && Objects.equals(this.f9548b, jy1Var.f9548b) && this.f9549c.equals(jy1Var.f9549c) && Objects.equals(this.f9556k, jy1Var.f9556k) && Objects.equals(this.f9558m, jy1Var.f9558m) && Objects.equals(this.f9559n, jy1Var.f9559n) && Objects.equals(this.f9560o, jy1Var.f9560o) && Objects.equals(this.f9550d, jy1Var.f9550d) && Arrays.equals(this.D, jy1Var.D) && Objects.equals(this.f9557l, jy1Var.f9557l) && Objects.equals(this.F, jy1Var.F) && Objects.equals(this.f9564s, jy1Var.f9564s) && b(jy1Var);
    }

    public final int hashCode() {
        int i4 = this.Q;
        if (i4 != 0) {
            return i4;
        }
        String str = this.f9547a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f9548b;
        int iHashCode2 = this.f9549c.hashCode() + ((((iHashCode + 527) * 31) + (str2 == null ? 0 : str2.hashCode())) * 31);
        String str3 = this.f9550d;
        int iFloatToIntBits = (((((((Float.floatToIntBits(-1.0f) + (((((((iHashCode2 * 31) + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f9551e) * 31) + this.f9552f) * 31)) * 31) + this.f9553g) * 31) + this.f9554h) * 31) + this.f9555i) * 31;
        String str4 = this.f9556k;
        int iHashCode3 = (iFloatToIntBits + (str4 == null ? 0 : str4.hashCode())) * 31;
        d8 d8Var = this.f9557l;
        int iHashCode4 = iHashCode3 + (d8Var == null ? 0 : d8Var.hashCode());
        String str5 = this.f9558m;
        int iHashCode5 = ((iHashCode4 * 961) + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f9559n;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f9560o;
        int iFloatToIntBits2 = ((((((((((((((((((((((((Float.floatToIntBits(this.C) + ((((((Float.floatToIntBits(this.f9571z) + ((((((((((((((((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.f9561p) * 31) + ((int) this.f9565t)) * 31) + this.f9567v) * 31) + this.f9568w) * 31) - 1) * 31) + this.f9569x) * 31) + this.f9570y) * 31)) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31)) * 31) + this.E) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.M) * 31) + this.N) * 31) - 1) * 31) - 1) * 31) + this.P;
        this.Q = iFloatToIntBits2;
        return iFloatToIntBits2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.F);
        String str = this.f9547a;
        int length = String.valueOf(str).length();
        String str2 = this.f9548b;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f9559n;
        int length3 = String.valueOf(str3).length();
        String str4 = this.f9560o;
        int length4 = String.valueOf(str4).length();
        String str5 = this.f9556k;
        int length5 = String.valueOf(str5).length();
        int i4 = this.j;
        int length6 = String.valueOf(i4).length();
        String str6 = this.f9550d;
        int length7 = String.valueOf(str6).length();
        int i10 = this.f9567v;
        int length8 = String.valueOf(i10).length();
        int i11 = this.f9568w;
        int length9 = String.valueOf(i11).length();
        float f10 = this.f9571z;
        int length10 = String.valueOf(f10).length();
        int length11 = strValueOf.length();
        int i12 = this.H;
        int length12 = String.valueOf(i12).length();
        int i13 = this.I;
        int length13 = String.valueOf(i13).length();
        int i14 = this.J;
        StringBuilder sb2 = new StringBuilder(length + 9 + length2 + 2 + length3 + 2 + length4 + 2 + length5 + 2 + length6 + 2 + length7 + 3 + length8 + 2 + length9 + 2 + length10 + 2 + length11 + 4 + length12 + 2 + length13 + 2 + String.valueOf(i14).length() + 2);
        a4.a.u(sb2, "Format(", str, ", ", str2);
        a4.a.u(sb2, ", ", str3, ", ", str4);
        sb2.append(", ");
        sb2.append(str5);
        sb2.append(", ");
        sb2.append(i4);
        sb2.append(", ");
        sb2.append(str6);
        sb2.append(", [");
        sb2.append(i10);
        sb2.append(", ");
        sb2.append(i11);
        sb2.append(", ");
        sb2.append(f10);
        sb2.append(", ");
        sb2.append(strValueOf);
        sb2.append("], [");
        sb2.append(i12);
        a4.a.t(sb2, ", ", i13, ", ", i14);
        sb2.append("])");
        return sb2.toString();
    }
}
