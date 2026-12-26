package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class iz {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AudioManager f9205a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final hi f9212h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ha0 f9214k;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final sn0 f9217n;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final en1 f9224u;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f9206b = {1, 2, 3, 6};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f9207c = {48000, 44100, 32000};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f9208d = {24000, 22050, 16000};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f9209e = {2, 1, 2, 3, 3, 4, 4, 5};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f9210f = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f9211g = {69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final hi f9213i = new hi(6);
    public static final hi j = new hi(17);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ha0 f9215l = new ha0(14);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ha0 f9216m = new ha0(21);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final sn0 f9218o = new sn0(9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final sn0 f9219p = new sn0(15);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte[] f9220q = {0, 0, 0, 1};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final float[] f9221r = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Object f9222s = new Object();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int[] f9223t = new int[10];

    static {
        int i4 = 2;
        byte b10 = 0;
        f9212h = new hi(b10);
        f9214k = new ha0(i4);
        f9217n = new sn0(i4);
        f9224u = new en1(4, b10);
    }

    public static String A(Context context, String str) {
        u7.k kVar = u7.k.C;
        String strB = kVar.f33330y.b(context);
        String strC = kVar.f33330y.c(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(strB)) {
            str = y(str, "gmp_app_id", strB).toString();
        }
        return (str.contains("fbs_aiid") || TextUtils.isEmpty(strC)) ? str : y(str, "fbs_aiid", strC).toString();
    }

    public static void B(View view, int i4, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(layoutParams);
        layoutParams2.height = i4;
        layoutParams2.width = i10;
        view.setLayoutParams(layoutParams2);
    }

    public static void C(String str, boolean z2, int i4) {
        if (!z2) {
            throw new IllegalArgumentException(s80.L(str, Integer.valueOf(i4)));
        }
    }

    public static void D(List list, b51 b51Var, int i4, int i10) {
        int size = list.size();
        while (true) {
            size--;
            if (size <= i10) {
                break;
            } else if (b51Var.zza(list.get(size))) {
                list.remove(size);
            }
        }
        while (true) {
            i10--;
            if (i10 < i4) {
                return;
            } else {
                list.remove(i10);
            }
        }
    }

    public static boolean E(byte[] bArr, int i4, jy1 jy1Var) {
        int i10;
        String str = jy1Var.f9560o;
        if (Objects.equals(str, MimeTypes.VIDEO_H264)) {
            byte b10 = bArr[4];
            if (((b10 & 96) >> 5) == 0 && ((i10 = b10 & 31) == 1 || i10 == 9 || i10 == 14)) {
                return false;
            }
        } else if (Objects.equals(str, MimeTypes.VIDEO_H265)) {
            y0 y0VarT = T(new b2(bArr, 4, i4 + 4));
            int i11 = y0VarT.f14685a;
            if (i11 == 35) {
                return false;
            }
            if (i11 <= 14 && i11 % 2 == 0 && y0VarT.f14687c == jy1Var.G - 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0188  */
    /* JADX WARN: Code duplicated, block: B:102:0x018d  */
    /* JADX WARN: Code duplicated, block: B:105:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:115:0x01db  */
    /* JADX WARN: Code duplicated, block: B:116:0x01de  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:125:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:128:0x0206  */
    /* JADX WARN: Code duplicated, block: B:131:0x020d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0219  */
    /* JADX WARN: Code duplicated, block: B:136:0x0239  */
    /* JADX WARN: Code duplicated, block: B:141:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:90:0x015f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0165  */
    /* JADX WARN: Code duplicated, block: B:94:0x016f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0181  */
    /* JADX WARN: Code duplicated, block: B:99:0x0184  */
    public static k41 F(byte[] bArr, int i4, int i10) {
        int iQ;
        int i11;
        int i12;
        int iQ2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iP;
        int i18;
        int i19;
        int iQ3;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        float f10;
        int i25;
        float f11;
        int iB;
        int iC;
        boolean zN;
        boolean zN2;
        int iO;
        int iO2;
        int i26;
        b2 b2Var = new b2(bArr, i4, i10);
        int iO3 = b2Var.o(8);
        int iO4 = b2Var.o(8);
        int iO5 = b2Var.o(8);
        int iQ4 = b2Var.q();
        if (iO3 == 100 || iO3 == 110 || iO3 == 122 || iO3 == 244 || iO3 == 44 || iO3 == 83 || iO3 == 86 || iO3 == 118 || iO3 == 128) {
            iQ = b2Var.q();
            if (iQ == 3) {
                b2Var.n();
                i11 = 3;
            } else {
                i11 = iQ;
            }
            i12 = 16;
            iQ2 = b2Var.q();
            int iQ5 = b2Var.q();
            b2Var.j();
            if (b2Var.n()) {
                if (i11 != 3) {
                    i14 = 8;
                } else {
                    i14 = 12;
                }
                for (i15 = 0; i15 < i14; i15++) {
                    if (!b2Var.n()) {
                        if (i15 < 6) {
                            i16 = 16;
                        } else {
                            i16 = 64;
                        }
                        iP = 8;
                        i18 = 8;
                        for (i17 = 0; i17 < i16; i17++) {
                            if (iP != 0) {
                                iP = ((b2Var.p() + i18) + 256) % 256;
                            }
                            if (iP != 0) {
                                i18 = iP;
                            }
                        }
                    }
                }
            }
            i13 = iQ5;
        } else if (iO3 == 138) {
            iO3 = 138;
            iQ = b2Var.q();
            if (iQ == 3) {
                b2Var.n();
                i11 = 3;
            } else {
                i11 = iQ;
            }
            i12 = 16;
            iQ2 = b2Var.q();
            int iQ6 = b2Var.q();
            b2Var.j();
            if (b2Var.n()) {
                if (i11 != 3) {
                    i14 = 8;
                } else {
                    i14 = 12;
                }
                while (i15 < i14) {
                    if (!b2Var.n()) {
                        if (i15 < 6) {
                            i16 = 16;
                        } else {
                            i16 = 64;
                        }
                        iP = 8;
                        i18 = 8;
                        while (i17 < i16) {
                            if (iP != 0) {
                                iP = ((b2Var.p() + i18) + 256) % 256;
                            }
                            if (iP != 0) {
                                i18 = iP;
                            }
                        }
                    }
                }
            }
            i13 = iQ6;
        } else {
            iQ = 1;
            i12 = 16;
            i13 = 0;
            iQ2 = 0;
        }
        b2Var.q();
        int iQ7 = b2Var.q();
        if (iQ7 == 0) {
            b2Var.q();
        } else if (iQ7 == 1) {
            b2Var.n();
            b2Var.p();
            b2Var.p();
            long jQ = b2Var.q();
            for (int i27 = 0; i27 < jQ; i27++) {
                b2Var.q();
            }
        }
        b2Var.q();
        b2Var.j();
        int iQ8 = b2Var.q() + 1;
        int iQ9 = b2Var.q() + 1;
        boolean zN3 = b2Var.n();
        int i28 = 2 - (zN3 ? 1 : 0);
        if (!zN3) {
            b2Var.j();
        }
        b2Var.j();
        int i29 = iQ8 * 16;
        int i30 = iQ9 * i28 * 16;
        if (b2Var.n()) {
            int iQ10 = b2Var.q();
            int iQ11 = b2Var.q();
            int iQ12 = b2Var.q();
            int iQ13 = b2Var.q();
            if (iQ == 0) {
                i26 = 1;
            } else {
                i26 = iQ == 3 ? 1 : 2;
                i28 *= iQ == 1 ? 2 : 1;
            }
            i29 -= (iQ10 + iQ11) * i26;
            i30 -= (iQ12 + iQ13) * i28;
        }
        int i31 = i29;
        if (iO3 != 44 && iO3 != 86 && iO3 != 100 && iO3 != 110 && iO3 != 122) {
            if (iO3 == 244) {
                i19 = 244;
            } else {
                iQ3 = i12;
                i20 = iO3;
            }
            i21 = -1;
            if (b2Var.n()) {
                if (b2Var.n()) {
                    iO = b2Var.o(8);
                    if (iO == 255) {
                        int i32 = i12;
                        iO2 = b2Var.o(i32);
                        int iO6 = b2Var.o(i32);
                        if (iO2 != 0 || iO6 == 0) {
                            f11 = 1.0f;
                        } else {
                            f11 = iO2 / iO6;
                        }
                    } else if (iO < 17) {
                        f11 = f9221r[iO];
                    } else {
                        a4.a.s(new StringBuilder(String.valueOf(iO).length() + 35), "Unexpected aspect_ratio_idc value: ", iO, "NalUnitUtil");
                        f11 = 1.0f;
                    }
                } else {
                    f11 = 1.0f;
                }
                if (b2Var.n()) {
                    b2Var.j();
                }
                if (b2Var.n()) {
                    b2Var.l(3);
                    int i33 = true != b2Var.n() ? 2 : 1;
                    if (b2Var.n()) {
                        int iO7 = b2Var.o(8);
                        int iO8 = b2Var.o(8);
                        b2Var.l(8);
                        iB = bm1.b(iO7);
                        iC = bm1.c(iO8);
                    } else {
                        iB = -1;
                        iC = -1;
                    }
                    i21 = i33;
                } else {
                    iB = -1;
                    iC = -1;
                }
                if (b2Var.n()) {
                    b2Var.q();
                    b2Var.q();
                }
                if (b2Var.n()) {
                    b2Var.l(65);
                }
                zN = b2Var.n();
                if (zN) {
                    Z(b2Var);
                }
                zN2 = b2Var.n();
                if (zN2) {
                    Z(b2Var);
                }
                if (zN || zN2) {
                    b2Var.j();
                }
                b2Var.j();
                if (b2Var.n()) {
                    b2Var.j();
                    b2Var.q();
                    b2Var.q();
                    b2Var.q();
                    b2Var.q();
                    iQ3 = b2Var.q();
                    b2Var.q();
                }
                i23 = iC;
                i22 = i21;
                f10 = f11;
                i24 = iQ3;
                i25 = iB;
            } else {
                i22 = -1;
                i23 = -1;
                i24 = iQ3;
                f10 = 1.0f;
                i25 = -1;
            }
            return new k41(i20, iO4, iO5, iQ4, i31, i30, f10, iQ2, i13, i25, i22, i23, i24);
        }
        i19 = iO3;
        if ((iO4 & 16) != 0) {
            i20 = i19;
            iQ3 = 0;
        } else {
            iQ3 = i12;
            i20 = i19;
        }
        i21 = -1;
        if (b2Var.n()) {
            if (b2Var.n()) {
                f11 = 1.0f;
            } else {
                iO = b2Var.o(8);
                if (iO == 255) {
                    int i34 = i12;
                    iO2 = b2Var.o(i34);
                    int iO9 = b2Var.o(i34);
                    if (iO2 != 0) {
                        f11 = 1.0f;
                    } else {
                        f11 = 1.0f;
                    }
                } else if (iO < 17) {
                    f11 = f9221r[iO];
                } else {
                    a4.a.s(new StringBuilder(String.valueOf(iO).length() + 35), "Unexpected aspect_ratio_idc value: ", iO, "NalUnitUtil");
                    f11 = 1.0f;
                }
            }
            if (b2Var.n()) {
                b2Var.j();
            }
            if (b2Var.n()) {
                b2Var.l(3);
                if (true != b2Var.n()) {
                }
                if (b2Var.n()) {
                    int iO10 = b2Var.o(8);
                    int iO11 = b2Var.o(8);
                    b2Var.l(8);
                    iB = bm1.b(iO10);
                    iC = bm1.c(iO11);
                } else {
                    iB = -1;
                    iC = -1;
                }
                i21 = i33;
            } else {
                iB = -1;
                iC = -1;
            }
            if (b2Var.n()) {
                b2Var.q();
                b2Var.q();
            }
            if (b2Var.n()) {
                b2Var.l(65);
            }
            zN = b2Var.n();
            if (zN) {
                Z(b2Var);
            }
            zN2 = b2Var.n();
            if (zN2) {
                Z(b2Var);
            }
            if (zN) {
                b2Var.j();
            } else {
                b2Var.j();
            }
            b2Var.j();
            if (b2Var.n()) {
                b2Var.j();
                b2Var.q();
                b2Var.q();
                b2Var.q();
                b2Var.q();
                iQ3 = b2Var.q();
                b2Var.q();
            }
            i23 = iC;
            i22 = i21;
            f10 = f11;
            i24 = iQ3;
            i25 = iB;
        } else {
            i22 = -1;
            i23 = -1;
            i24 = iQ3;
            f10 = 1.0f;
            i25 = -1;
        }
        return new k41(i20, iO4, iO5, iQ4, i31, i30, f10, iQ2, i13, i25, i22, i23, i24);
    }

    public static void G(long j10, String str, boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException(s80.L(str, Long.valueOf(j10)));
        }
    }

    public static void H(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putInt("init_without_write", 0).putInt("crash_without_write", 0).commit();
    }

    public static int I(int i4, int i10) {
        int i11;
        if (i4 < 0 || i4 >= 3 || i10 < 0 || (i11 = i10 >> 1) >= 19) {
            return -1;
        }
        int i12 = f9207c[i4];
        if (i12 == 44100) {
            int i13 = f9211g[i11] + (i10 & 1);
            return i13 + i13;
        }
        int i14 = f9210f[i11];
        return i12 == 32000 ? i14 * 6 : i14 * 4;
    }

    public static int J(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("admob", 0);
        if (sharedPreferences == null) {
            return 0;
        }
        try {
            return sharedPreferences.getInt(str, 0);
        } catch (ClassCastException unused) {
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:483:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0112  */
    /* JADX WARN: Code duplicated, block: B:66:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x013e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0143  */
    /* JADX WARN: Code duplicated, block: B:74:0x014b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static hx K(byte[] bArr, int i4, int i10) {
        l11 l11Var;
        boolean z2;
        int iO;
        int iO2;
        int iO3;
        int iO4;
        boolean z8;
        int i11;
        int[] iArr;
        boolean[][] zArr;
        r71 r71Var;
        boolean[][] zArr2;
        int[] iArr2;
        int i12;
        int i13;
        boolean zN;
        int i14;
        int i15;
        int i16;
        int iQ;
        int i17;
        int i18;
        int i19;
        boolean z10;
        boolean z11;
        b2 b2Var = new b2(bArr, i4, i10);
        T(b2Var);
        b2Var.l(4);
        boolean zN2 = b2Var.n();
        boolean zN3 = b2Var.n();
        int iO5 = b2Var.o(6);
        int i20 = iO5 + 1;
        int iO6 = b2Var.o(3);
        b2Var.l(17);
        y01 y01VarV = V(b2Var, true, iO6, null);
        for (int i21 = true != b2Var.n() ? iO6 : 0; i21 <= iO6; i21++) {
            b2Var.q();
            b2Var.q();
            b2Var.q();
        }
        int iO7 = b2Var.o(6);
        int iQ2 = b2Var.q() + 1;
        int i22 = 6;
        int i23 = 1;
        l11 l11Var2 = new l11(v61.j(y01VarV), new int[1], 0);
        boolean z12 = i20 >= 2 && iQ2 >= 2;
        boolean z13 = zN2 && zN3;
        int i24 = iO7 + 1;
        if (!z12 || !z13 || i24 < i20) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        Class cls = Integer.TYPE;
        int[][] iArr3 = (int[][]) Array.newInstance((Class<?>) cls, iQ2, i24);
        int[] iArr4 = new int[iQ2];
        int[] iArr5 = new int[iQ2];
        iArr3[0][0] = 0;
        iArr4[0] = 1;
        iArr5[0] = 0;
        for (int i25 = 1; i25 < iQ2; i25++) {
            int i26 = 0;
            for (int i27 = 0; i27 <= iO7; i27++) {
                if (b2Var.n()) {
                    iArr3[i25][i26] = i27;
                    iArr5[i25] = i27;
                    i26++;
                }
                iArr4[i25] = i26;
            }
        }
        if (b2Var.n()) {
            b2Var.l(64);
            if (b2Var.n()) {
                b2Var.q();
            }
            int iQ3 = b2Var.q();
            int i28 = 0;
            while (i28 < iQ3) {
                b2Var.q();
                if (i28 == 0 || b2Var.n()) {
                    boolean zN4 = b2Var.n();
                    boolean zN5 = b2Var.n();
                    z11 = zN4;
                    z10 = zN5;
                    if (zN4 || zN5) {
                        zN = b2Var.n();
                        if (zN) {
                            b2Var.l(19);
                        }
                        b2Var.l(8);
                        if (zN) {
                            b2Var.l(4);
                        }
                        b2Var.l(15);
                        i15 = zN4;
                        i14 = zN5;
                    }
                    i16 = 0;
                    while (i16 <= iO6) {
                        if (!b2Var.n() || b2Var.n()) {
                            b2Var.q();
                        } else {
                            if (b2Var.n()) {
                                iQ = 0;
                            }
                            int[][] iArr6 = iArr3;
                            i17 = i15 + i14;
                            int[] iArr7 = iArr5;
                            i18 = 0;
                            while (i18 < i17) {
                                int i29 = i17;
                                for (i19 = 0; i19 <= iQ; i19++) {
                                    b2Var.q();
                                    b2Var.q();
                                    if (zN) {
                                        b2Var.q();
                                        b2Var.q();
                                    }
                                    b2Var.j();
                                }
                                i18++;
                                i17 = i29;
                            }
                            i16++;
                            iArr3 = iArr6;
                            i28 = i28;
                            iArr5 = iArr7;
                        }
                        iQ = b2Var.q();
                        int[][] iArr8 = iArr3;
                        i17 = i15 + i14;
                        int[] iArr9 = iArr5;
                        i18 = 0;
                        while (i18 < i17) {
                            int i210 = i17;
                            while (i19 <= iQ) {
                                b2Var.q();
                                b2Var.q();
                                if (zN) {
                                    b2Var.q();
                                    b2Var.q();
                                }
                                b2Var.j();
                            }
                            i18++;
                            i17 = i210;
                        }
                        i16++;
                        iArr3 = iArr8;
                        i28 = i28;
                        iArr5 = iArr9;
                    }
                    i28++;
                } else {
                    z11 = false;
                    z10 = false;
                }
                zN = false;
                i15 = z11;
                i14 = z10;
                i16 = 0;
                while (i16 <= iO6) {
                    if (b2Var.n()) {
                        b2Var.q();
                        iQ = b2Var.q();
                    } else {
                        b2Var.q();
                        iQ = b2Var.q();
                    }
                    int[][] iArr10 = iArr3;
                    i17 = i15 + i14;
                    int[] iArr11 = iArr5;
                    i18 = 0;
                    while (i18 < i17) {
                        int i211 = i17;
                        while (i19 <= iQ) {
                            b2Var.q();
                            b2Var.q();
                            if (zN) {
                                b2Var.q();
                                b2Var.q();
                            }
                            b2Var.j();
                        }
                        i18++;
                        i17 = i211;
                    }
                    i16++;
                    iArr3 = iArr10;
                    i28 = i28;
                    iArr5 = iArr11;
                }
                i28++;
            }
        }
        int[][] iArr12 = iArr3;
        int[] iArr13 = iArr5;
        if (!b2Var.n()) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        int i30 = b2Var.f6415e;
        if (i30 > 0) {
            b2Var.l(8 - i30);
        }
        y01 y01VarV2 = V(b2Var, false, iO6, y01VarV);
        boolean zN6 = b2Var.n();
        boolean[] zArr3 = new boolean[16];
        int i31 = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            boolean zN7 = b2Var.n();
            zArr3[i32] = zN7;
            if (zN7) {
                i31++;
            }
        }
        if (i31 == 0 || !zArr3[1]) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        int i33 = i31 + 1;
        int[] iArr14 = new int[i31];
        for (int i34 = 0; i34 < i31 - (zN6 ? 1 : 0); i34++) {
            iArr14[i34] = b2Var.o(3);
        }
        int[] iArr15 = new int[i33];
        if (zN6) {
            for (int i35 = 1; i35 < i31; i35++) {
                for (int i36 = 0; i36 < i35; i36++) {
                    iArr15[i35] = iArr14[i36] + 1 + iArr15[i35];
                }
            }
            iArr15[i31] = 6;
        }
        int[][] iArr16 = (int[][]) Array.newInstance((Class<?>) cls, i20, i31);
        int[] iArr17 = new int[i20];
        iArr17[0] = 0;
        boolean zN8 = b2Var.n();
        int i37 = 1;
        while (i37 < i20) {
            if (zN8) {
                iArr17[i37] = b2Var.o(i22);
            } else {
                iArr17[i37] = i37;
            }
            if (zN6) {
                i13 = i37;
                int i38 = 0;
                while (i38 < i31) {
                    int i39 = i38 + 1;
                    iArr16[i13][i38] = (iArr17[i13] & ((1 << iArr15[i39]) - 1)) >> iArr15[i38];
                    i38 = i39;
                }
            } else {
                int i40 = 0;
                while (i40 < i31) {
                    iArr16[i37][i40] = b2Var.o(iArr14[i40] + 1);
                    i40++;
                    i37 = i37;
                }
                i13 = i37;
            }
            i37 = i13 + 1;
            i22 = 6;
        }
        int[] iArr18 = new int[i24];
        int i41 = 1;
        int i42 = 0;
        while (i42 < i20) {
            iArr18[iArr17[i42]] = -1;
            int[] iArr19 = iArr18;
            int i43 = 0;
            int i44 = 0;
            while (i43 < 16) {
                if (zArr3[i43]) {
                    i12 = i23;
                    if (i43 == i12) {
                        iArr19[iArr17[i42]] = iArr16[i42][i44];
                        i43 = i12;
                    }
                    i44++;
                } else {
                    i12 = i23;
                }
                i43 += i12;
                i23 = i12;
            }
            if (i42 > 0) {
                int i45 = 0;
                while (true) {
                    if (i45 >= i42) {
                        i41++;
                        break;
                    }
                    int i46 = i45;
                    if (iArr19[iArr17[i42]] == iArr19[iArr17[i45]]) {
                        break;
                    }
                    i45 = i46 + 1;
                }
            }
            i42++;
            iArr18 = iArr19;
            i23 = 1;
        }
        int[] iArr20 = iArr18;
        int iO8 = b2Var.o(4);
        if (i41 < 2 || iO8 == 0) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        int[] iArr21 = new int[i41];
        for (int i47 = 0; i47 < i41; i47++) {
            iArr21[i47] = b2Var.o(iO8);
        }
        int[] iArr22 = new int[i24];
        int i48 = 0;
        while (i48 < i20) {
            int[] iArr23 = iArr22;
            iArr23[Math.min(iArr17[i48], iO7)] = i48;
            i48++;
            iArr22 = iArr23;
        }
        int[] iArr24 = iArr22;
        r41.w(4, "initialCapacity");
        int i49 = i41;
        Object[] objArrCopyOf = new Object[4];
        int i50 = 0;
        int i51 = 0;
        while (i51 <= iO7) {
            int[] iArr25 = iArr17;
            int i52 = i51;
            int iMin = Math.min(iArr20[i51], i49 - 1);
            int[] iArr26 = iArr4;
            yz0 yz0Var = new yz0(iArr24[i52], iMin >= 0 ? iArr21[iMin] : -1);
            int length = objArrCopyOf.length;
            int i53 = i50 + 1;
            int iD = p61.d(length, i53);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i50] = yz0Var;
            i51 = i52 + 1;
            i50 = i53;
            iArr17 = iArr25;
            iArr4 = iArr26;
        }
        int[] iArr27 = iArr17;
        int[] iArr28 = iArr4;
        r71 r71VarP = v61.p(objArrCopyOf, i50);
        if (((yz0) r71VarP.get(0)).f15473b == -1) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        int i54 = 1;
        while (true) {
            if (i54 > iO7) {
                i54 = -1;
                break;
            }
            if (((yz0) r71VarP.get(i54)).f15473b != -1) {
                break;
            }
            i54++;
        }
        if (i54 == -1) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        Class cls2 = Boolean.TYPE;
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) cls2, i20, i20);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) cls2, i20, i20);
        int i55 = 1;
        while (i55 < i20) {
            boolean[][] zArr6 = zArr5;
            for (int i56 = 0; i56 < i55; i56++) {
                boolean[] zArr7 = zArr4[i55];
                boolean[] zArr8 = zArr6[i55];
                boolean zN9 = b2Var.n();
                zArr8[i56] = zN9;
                zArr7[i56] = zN9;
            }
            i55++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i57 = 1; i57 < i20; i57++) {
            int i58 = 0;
            while (i58 < iO5) {
                boolean[][] zArr10 = zArr4;
                for (int i59 = 0; i59 < i57; i59++) {
                    boolean[] zArr11 = zArr9[i57];
                    if (zArr11[i59] && zArr9[i59][i58]) {
                        zArr11[i58] = true;
                        break;
                    }
                }
                i58++;
                zArr4 = zArr10;
            }
        }
        boolean[][] zArr12 = zArr4;
        int[] iArr29 = new int[i24];
        for (int i60 = 0; i60 < i20; i60++) {
            int i61 = 0;
            for (int i62 = 0; i62 < i60; i62++) {
                i61 += zArr12[i60][i62] ? 1 : 0;
            }
            iArr29[iArr27[i60]] = i61;
        }
        int i63 = 0;
        for (int i64 = 0; i64 < i20; i64++) {
            if (iArr29[iArr27[i64]] == 0) {
                i63++;
            }
        }
        if (i63 > 1) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        int[] iArr30 = new int[i20];
        int[] iArr31 = new int[iQ2];
        if (b2Var.n()) {
            int i65 = 0;
            while (i65 < i20) {
                int i66 = i65;
                iArr30[i66] = b2Var.o(3);
                i65 = i66 + 1;
            }
        } else {
            Arrays.fill(iArr30, 0, i20, iO6);
        }
        int i67 = 0;
        while (i67 < iQ2) {
            int i68 = i67;
            int[] iArr32 = iArr30;
            int[] iArr33 = iArr31;
            int iMax = 0;
            for (int i69 = 0; i69 < iArr28[i68]; i69++) {
                iMax = Math.max(iMax, iArr32[((yz0) r71VarP.get(iArr12[i68][i69])).f15472a]);
            }
            iArr33[i68] = iMax + 1;
            i67 = i68 + 1;
            iArr30 = iArr32;
            iArr31 = iArr33;
        }
        int[] iArr34 = iArr31;
        if (b2Var.n()) {
            int i70 = 0;
            while (i70 < iO5) {
                int i71 = i70 + 1;
                int i72 = i71;
                while (i72 < i20) {
                    if (zArr12[i72][i70]) {
                        b2Var.l(3);
                    }
                    i72++;
                    iO5 = iO5;
                }
                i70 = i71;
            }
        }
        b2Var.j();
        int iQ4 = b2Var.q() + 1;
        r61 r61Var = new r61(4);
        r61Var.a(y01VarV);
        if (iQ4 > 1) {
            r61Var.a(y01VarV2);
            for (int i73 = 2; i73 < iQ4; i73++) {
                y01VarV2 = V(b2Var, b2Var.n(), iO6, y01VarV2);
                r61Var.a(y01VarV2);
            }
        }
        r71 r71VarF = r61Var.f();
        int iQ5 = b2Var.q() + iQ2;
        if (iQ5 > iQ2) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        int iO9 = b2Var.o(2);
        boolean[][] zArr13 = (boolean[][]) Array.newInstance((Class<?>) cls2, iQ5, i24);
        int[] iArr35 = new int[iQ5];
        int i74 = 0;
        int[] iArr36 = new int[iQ5];
        int i75 = 0;
        while (i75 < iQ2) {
            iArr35[i75] = i74;
            int i76 = i75;
            int i77 = iArr13[i76];
            iArr36[i76] = i77;
            if (iO9 == 0) {
                zArr2 = zArr13;
                r71Var = r71VarF;
                iArr2 = iArr35;
                Arrays.fill(zArr13[i76], i74, iArr28[i76], true);
                iArr2[i76] = iArr28[i76];
            } else {
                r71Var = r71VarF;
                zArr2 = zArr13;
                iArr2 = iArr35;
                if (iO9 == 1) {
                    for (int i78 = 0; i78 < iArr28[i76]; i78++) {
                        zArr2[i76][i78] = iArr12[i76][i78] == i77;
                    }
                    iArr2[i76] = 1;
                } else {
                    i74 = 0;
                    zArr2[0][0] = true;
                    iArr2[0] = 1;
                }
                i75 = i76 + 1;
                zArr13 = zArr2;
                iArr35 = iArr2;
                r71VarF = r71Var;
            }
            i74 = 0;
            i75 = i76 + 1;
            zArr13 = zArr2;
            iArr35 = iArr2;
            r71VarF = r71Var;
        }
        r71 r71Var2 = r71VarF;
        boolean[][] zArr14 = zArr13;
        int[] iArr37 = iArr35;
        int[] iArr38 = new int[i24];
        int i79 = 2;
        int[] iArr39 = new int[2];
        iArr39[1] = i24;
        iArr39[i74] = iQ5;
        boolean[][] zArr15 = (boolean[][]) Array.newInstance((Class<?>) cls2, iArr39);
        int i80 = 1;
        int i81 = 0;
        while (i80 < iQ5) {
            if (iO9 == i79) {
                for (int i82 = 0; i82 < iArr28[i80]; i82++) {
                    zArr14[i80][i82] = b2Var.n();
                    int i83 = iArr37[i80];
                    boolean z14 = zArr14[i80][i82];
                    iArr37[i80] = i83 + (z14 ? 1 : 0);
                    if (z14) {
                        iArr36[i80] = iArr12[i80][i82];
                    }
                }
            }
            if (i81 == 0) {
                i11 = 0;
                if (iArr12[i80][0] == 0 && zArr14[i80][0]) {
                    i81 = 0;
                    for (int i84 = 1; i84 < iArr28[i80]; i84++) {
                        if (iArr12[i80][i84] == i54 && zArr14[i80][i54]) {
                            i81 = i80;
                        }
                    }
                } else {
                    i81 = 0;
                }
            } else {
                i11 = 0;
            }
            int i85 = i11;
            while (i85 < iArr28[i80]) {
                if (iQ4 > 1) {
                    zArr15[i80][i85] = zArr14[i80][i85];
                    iArr = iArr38;
                    zArr = zArr15;
                    RoundingMode roundingMode = RoundingMode.CEILING;
                    int iB = p81.b(iQ4);
                    if (!zArr[i80][i85]) {
                        int i86 = ((yz0) r71VarP.get(iArr12[i80][i85])).f15472a;
                        int i87 = i11;
                        while (i87 < i85) {
                            int i88 = i87;
                            if (zArr9[i86][((yz0) r71VarP.get(iArr12[i80][i88])).f15472a]) {
                                zArr[i80][i85] = true;
                                break;
                            }
                            i87 = i88 + 1;
                        }
                    }
                    if (zArr[i80][i85]) {
                        if (i81 <= 0 || i80 != i81) {
                            b2Var.l(iB);
                        } else {
                            iArr[i85] = b2Var.o(iB);
                        }
                    }
                } else {
                    iArr = iArr38;
                    zArr = zArr15;
                }
                i85++;
                iArr38 = iArr;
                zArr15 = zArr;
            }
            int[] iArr40 = iArr38;
            boolean[][] zArr16 = zArr15;
            if (iArr37[i80] == 1 && iArr29[iArr36[i80]] > 0) {
                b2Var.j();
            }
            i80++;
            iArr38 = iArr40;
            zArr15 = zArr16;
            i79 = 2;
        }
        int[] iArr41 = iArr38;
        boolean[][] zArr17 = zArr15;
        if (i81 == 0) {
            return new hx((r71) null, l11Var2, (u50) null, (l11) null);
        }
        int iQ6 = b2Var.q();
        int i89 = iQ6 + 1;
        r41.w(i89, "expectedSize");
        r41.w(i89, "initialCapacity");
        int[] iArr42 = new int[i20];
        Object[] objArrCopyOf2 = new Object[i89];
        int i90 = 0;
        int i91 = 0;
        boolean z15 = false;
        while (i90 < i89) {
            int iO10 = b2Var.o(16);
            int iO11 = b2Var.o(16);
            if (b2Var.n()) {
                iO2 = b2Var.o(2);
                if (iO2 == 3) {
                    b2Var.j();
                }
                iO3 = b2Var.o(4);
                iO4 = b2Var.o(4);
            } else {
                iO2 = 0;
                iO3 = 0;
                iO4 = 0;
            }
            if (b2Var.n()) {
                int iQ7 = b2Var.q();
                int iQ8 = b2Var.q();
                int iQ9 = b2Var.q();
                int iQ10 = b2Var.q();
                iO10 -= (iQ7 + iQ8) * ((iO2 == 1 || iO2 == 2) ? 2 : 1);
                iO11 -= (iO2 == 1 ? 2 : 1) * (iQ9 + iQ10);
            }
            u11 u11Var = new u11(iO2, iO3, iO4, iO10, iO11);
            int length2 = objArrCopyOf2.length;
            int iD2 = p61.d(length2, i91 + 1);
            if (iD2 > length2 || z15 != 0) {
                objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iD2);
                z8 = false;
            } else {
                z8 = z15;
            }
            objArrCopyOf2[i91] = u11Var;
            i91++;
            i90++;
            z15 = z8;
        }
        if (i89 <= 1 || !b2Var.n()) {
            for (int i92 = 1; i92 < i20; i92++) {
                iArr42[i92] = Math.min(i92, iQ6);
            }
        } else {
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            int iB2 = p81.b(i89);
            for (int i93 = 1; i93 < i20; i93++) {
                iArr42[i93] = b2Var.o(iB2);
            }
        }
        u50 u50Var = new u50(v61.p(objArrCopyOf2, i91), iArr42);
        b2Var.l(2);
        for (int i94 = 1; i94 < i20; i94++) {
            if (iArr29[iArr27[i94]] == 0) {
                b2Var.j();
            }
        }
        for (int i95 = 1; i95 < iQ5; i95++) {
            boolean zN10 = b2Var.n();
            int i96 = 0;
            while (i96 < iArr34[i95]) {
                if ((i96 <= 0 || !zN10) ? i96 == 0 : b2Var.n()) {
                    for (int i97 = 0; i97 < iArr28[i95]; i97++) {
                        if (zArr17[i95][i97]) {
                            b2Var.q();
                        }
                    }
                    b2Var.q();
                    b2Var.q();
                }
                i96++;
            }
        }
        int iQ11 = b2Var.q() + 2;
        if (b2Var.n()) {
            b2Var.l(iQ11);
        } else {
            for (int i98 = 1; i98 < i20; i98++) {
                for (int i99 = 0; i99 < i98; i99++) {
                    if (zArr12[i98][i99]) {
                        b2Var.l(iQ11);
                    }
                }
            }
        }
        int iQ12 = b2Var.q();
        for (int i100 = 1; i100 <= iQ12; i100++) {
            b2Var.l(8);
        }
        if (b2Var.n()) {
            int i101 = b2Var.f6415e;
            if (i101 > 0) {
                b2Var.l(8 - i101);
            }
            if (b2Var.n() || b2Var.n()) {
                b2Var.j();
            }
            boolean zN11 = b2Var.n();
            boolean zN12 = b2Var.n();
            if (zN11 || zN12) {
                for (int i102 = 0; i102 < iQ2; i102++) {
                    for (int i103 = 0; i103 < iArr34[i102]; i103++) {
                        boolean zN13 = zN11 ? b2Var.n() : false;
                        boolean zN14 = zN12 ? b2Var.n() : false;
                        if (zN13) {
                            b2Var.l(32);
                        }
                        if (zN14) {
                            b2Var.l(18);
                        }
                    }
                }
            }
            boolean zN15 = b2Var.n();
            if (zN15) {
                z2 = true;
                iO = b2Var.o(4) + 1;
            } else {
                z2 = true;
                iO = i20;
            }
            r41.w(iO, "expectedSize");
            r41.w(iO, "initialCapacity");
            int[] iArr43 = new int[i20];
            Object[] objArrCopyOf3 = new Object[iO];
            int i104 = 0;
            int i105 = 0;
            boolean z16 = false;
            while (i104 < iO) {
                b2Var.l(3);
                int i106 = z2 != b2Var.n() ? 2 : 1;
                int iB3 = bm1.b(b2Var.o(8));
                int iC = bm1.c(b2Var.o(8));
                b2Var.l(8);
                a31 a31Var = new a31(iB3, i106, iC);
                int length3 = objArrCopyOf3.length;
                int iD3 = p61.d(length3, i105 + 1);
                if (iD3 > length3 || z16) {
                    objArrCopyOf3 = Arrays.copyOf(objArrCopyOf3, iD3);
                    z16 = false;
                }
                objArrCopyOf3[i105] = a31Var;
                i104++;
                i105++;
                z2 = true;
                z16 = z16;
            }
            if (zN15 && iO > 1) {
                for (int i107 = 0; i107 < i20; i107++) {
                    iArr43[i107] = b2Var.o(4);
                }
            }
            l11Var = new l11(v61.p(objArrCopyOf3, i105), iArr43, 1);
        } else {
            l11Var = null;
        }
        return new hx(r71VarP, new l11(r71Var2, iArr41, 0), u50Var, l11Var);
    }

    public static void L(boolean z2, String str, Object obj) {
        if (!z2) {
            throw new IllegalArgumentException(s80.L(str, obj));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:203:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00be  */
    public static r21 M(byte[] bArr, int i4, int i10, hx hxVar) {
        int i11;
        boolean z2;
        int i12;
        int i13;
        int i14;
        int i15;
        int iQ;
        int i16;
        int i17;
        int i18;
        int i19;
        float f10;
        int i20;
        int i21;
        int i22;
        int i23;
        int iB;
        int iC;
        int i24;
        l11 l11Var;
        int i25;
        u50 u50Var;
        y0 y0VarT = T(new b2(bArr, i4, i10));
        b2 b2Var = new b2(bArr, i4 + 2, i10);
        int i26 = 4;
        b2Var.l(4);
        int iO = b2Var.o(3);
        int i27 = y0VarT.f14686b;
        if (i27 == 0 || iO != 7) {
            i11 = iO;
            z2 = false;
        } else {
            z2 = true;
            i11 = 7;
        }
        if (hxVar != null) {
            v61 v61Var = (v61) hxVar.f8821b;
            if (v61Var.isEmpty()) {
                i12 = 0;
            } else {
                i12 = ((yz0) v61Var.get(Math.min(i27, v61Var.size() - 1))).f15472a;
            }
        } else {
            i12 = 0;
        }
        y01 y01VarV = null;
        if (!z2) {
            b2Var.j();
            y01VarV = V(b2Var, true, i11, null);
        } else if (hxVar != null) {
            l11 l11Var2 = (l11) hxVar.f8822c;
            int i28 = l11Var2.f10014b[i12];
            v61 v61Var2 = l11Var2.f10013a;
            if (v61Var2.size() > i28) {
                y01VarV = (y01) v61Var2.get(i28);
            }
        }
        y01 y01Var = y01VarV;
        b2Var.q();
        if (z2) {
            int iO2 = b2Var.n() ? b2Var.o(8) : -1;
            if (hxVar == null || (u50Var = (u50) hxVar.f8823d) == null) {
                i14 = 0;
                i18 = 0;
                iQ = 0;
                i17 = 0;
                i15 = 0;
                i16 = 0;
            } else {
                if (iO2 == -1) {
                    iO2 = ((int[]) u50Var.f13492c)[i12];
                }
                if (iO2 != -1) {
                    v61 v61Var3 = (v61) u50Var.f13491b;
                    if (v61Var3.size() > iO2) {
                        u11 u11Var = (u11) v61Var3.get(iO2);
                        int i29 = u11Var.f13411a;
                        int i30 = u11Var.f13414d;
                        int i31 = u11Var.f13415e;
                        int i32 = u11Var.f13412b;
                        i15 = i30;
                        i16 = i31;
                        iQ = u11Var.f13413c;
                        i17 = i15;
                        i18 = i32;
                        i14 = i16;
                    } else {
                        i14 = 0;
                        i18 = 0;
                        iQ = 0;
                        i17 = 0;
                        i15 = 0;
                        i16 = 0;
                    }
                } else {
                    i14 = 0;
                    i18 = 0;
                    iQ = 0;
                    i17 = 0;
                    i15 = 0;
                    i16 = 0;
                }
            }
        } else {
            int iQ2 = b2Var.q();
            if (iQ2 == 3) {
                b2Var.j();
                iQ2 = 3;
            }
            int iQ3 = b2Var.q();
            int iQ4 = b2Var.q();
            if (b2Var.n()) {
                int iQ5 = b2Var.q();
                int iQ6 = b2Var.q();
                int iQ7 = b2Var.q();
                int iQ8 = b2Var.q();
                i13 = iQ3 - ((iQ5 + iQ6) * ((iQ2 == 1 || iQ2 == 2) ? 2 : 1));
                i14 = iQ4 - ((iQ2 == 1 ? 2 : 1) * (iQ7 + iQ8));
            } else {
                i13 = iQ3;
                i14 = iQ4;
            }
            int iQ9 = b2Var.q();
            i15 = iQ3;
            iQ = b2Var.q();
            i16 = iQ4;
            i17 = i13;
            i18 = iQ9;
        }
        int iQ10 = b2Var.q();
        if (z2) {
            i19 = -1;
        } else {
            int iMax = -1;
            for (int i33 = true != b2Var.n() ? i11 : 0; i33 <= i11; i33++) {
                b2Var.q();
                iMax = Math.max(b2Var.q(), iMax);
                b2Var.q();
            }
            i19 = iMax;
        }
        b2Var.q();
        b2Var.q();
        b2Var.q();
        b2Var.q();
        b2Var.q();
        b2Var.q();
        if (b2Var.n()) {
            if (z2 && b2Var.n()) {
                b2Var.l(6);
            } else if (b2Var.n()) {
                int i34 = 0;
                while (i34 < i26) {
                    int i35 = 0;
                    while (i35 < 6) {
                        if (b2Var.n()) {
                            int iMin = Math.min(64, 1 << ((i34 + i34) + i26));
                            if (i34 > 1) {
                                b2Var.p();
                            }
                            for (int i36 = 0; i36 < iMin; i36++) {
                                b2Var.p();
                            }
                        } else {
                            b2Var.q();
                        }
                        i35 += i34 == 3 ? 3 : 1;
                        i26 = 4;
                    }
                    i34++;
                    i26 = 4;
                }
            }
        }
        b2Var.l(2);
        if (b2Var.n()) {
            b2Var.l(8);
            b2Var.q();
            b2Var.q();
            b2Var.j();
        }
        int iQ11 = b2Var.q();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i37 = 0;
        int i38 = -1;
        int i39 = -1;
        while (i37 < iQ11) {
            if (i37 == 0 || !b2Var.n()) {
                int iQ12 = b2Var.q();
                int iQ13 = b2Var.q();
                int[] iArr2 = new int[iQ12];
                int i40 = 0;
                while (i40 < iQ12) {
                    iArr2[i40] = (i40 > 0 ? iArr2[i40 - 1] : 0) - (b2Var.q() + 1);
                    b2Var.j();
                    i40++;
                }
                int[] iArr3 = new int[iQ13];
                int i41 = 0;
                while (i41 < iQ13) {
                    iArr3[i41] = b2Var.q() + 1 + (i41 > 0 ? iArr3[i41 - 1] : 0);
                    b2Var.j();
                    i41++;
                }
                i39 = iQ13;
                iArr = iArr2;
                iArrCopyOf = iArr3;
                i38 = iQ12;
            } else {
                int i42 = i38 + i39;
                boolean zN = b2Var.n();
                int iQ14 = b2Var.q() + 1;
                int i43 = 1 - ((zN ? 1 : 0) + (zN ? 1 : 0));
                int i44 = i42 + 1;
                boolean[] zArr = new boolean[i44];
                for (int i45 = 0; i45 <= i42; i45++) {
                    if (b2Var.n()) {
                        zArr[i45] = true;
                    } else {
                        zArr[i45] = b2Var.n();
                    }
                }
                int i46 = i39 - 1;
                int[] iArr4 = new int[i44];
                int[] iArr5 = new int[i44];
                int i47 = 0;
                while (true) {
                    i25 = i43 * iQ14;
                    if (i46 < 0) {
                        break;
                    }
                    int i48 = iArrCopyOf[i46] + i25;
                    if (i48 < 0 && zArr[i38 + i46]) {
                        iArr4[i47] = i48;
                        i47++;
                    }
                    i46--;
                }
                if (i25 < 0 && zArr[i42]) {
                    iArr4[i47] = i25;
                    i47++;
                }
                int[] iArr6 = iArr;
                int i49 = i47;
                for (int i50 = 0; i50 < i38; i50++) {
                    int i51 = iArr6[i50] + i25;
                    if (i51 < 0 && zArr[i50]) {
                        iArr4[i49] = i51;
                        i49++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i49);
                int i52 = 0;
                for (int i53 = i38 - 1; i53 >= 0; i53--) {
                    int i54 = iArr6[i53] + i25;
                    if (i54 > 0 && zArr[i53]) {
                        iArr5[i52] = i54;
                        i52++;
                    }
                }
                if (i25 > 0 && zArr[i42]) {
                    iArr5[i52] = i25;
                    i52++;
                }
                int i55 = i52;
                for (int i56 = 0; i56 < i39; i56++) {
                    int i57 = iArrCopyOf[i56] + i25;
                    if (i57 > 0 && zArr[i38 + i56]) {
                        iArr5[i55] = i57;
                        i55++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i55);
                i38 = i49;
                i39 = i55;
                iArr = iArrCopyOf2;
            }
            i37++;
            iQ11 = iQ11;
            i12 = i12;
        }
        int i58 = i12;
        if (b2Var.n()) {
            int iQ15 = b2Var.q();
            for (int i59 = 0; i59 < iQ15; i59++) {
                b2Var.l(iQ10 + 5);
            }
        }
        b2Var.l(2);
        float f11 = 1.0f;
        if (b2Var.n()) {
            if (b2Var.n()) {
                int iO3 = b2Var.o(8);
                if (iO3 == 255) {
                    int iO4 = b2Var.o(16);
                    int iO5 = b2Var.o(16);
                    if (iO4 != 0 && iO5 != 0) {
                        f11 = iO4 / iO5;
                    }
                } else if (iO3 < 17) {
                    f11 = f9221r[iO3];
                } else {
                    a4.a.s(new StringBuilder(String.valueOf(iO3).length() + 35), "Unexpected aspect_ratio_idc value: ", iO3, "NalUnitUtil");
                }
            }
            if (b2Var.n()) {
                b2Var.j();
            }
            if (b2Var.n()) {
                b2Var.l(3);
                i24 = true != b2Var.n() ? 2 : 1;
                if (b2Var.n()) {
                    int iO6 = b2Var.o(8);
                    int iO7 = b2Var.o(8);
                    b2Var.l(8);
                    iB = bm1.b(iO6);
                    iC = bm1.c(iO7);
                } else {
                    iB = -1;
                    iC = -1;
                }
            } else if (hxVar == null || (l11Var = (l11) hxVar.f8824e) == null) {
                iB = -1;
                iC = -1;
                i24 = -1;
            } else {
                int i60 = l11Var.f10014b[i58];
                v61 v61Var4 = l11Var.f10013a;
                if (v61Var4.size() > i60) {
                    a31 a31Var = (a31) v61Var4.get(i60);
                    int i61 = a31Var.f6129a;
                    int i62 = a31Var.f6130b;
                    iC = a31Var.f6131c;
                    iB = i61;
                    i24 = i62;
                } else {
                    iB = -1;
                    iC = -1;
                    i24 = -1;
                }
            }
            if (b2Var.n()) {
                b2Var.q();
                b2Var.q();
            }
            b2Var.j();
            if (b2Var.n()) {
                i14 += i14;
            }
            i21 = iB;
            i23 = iC;
            f10 = f11;
            i22 = i24;
            i20 = i14;
        } else {
            f10 = 1.0f;
            i20 = i14;
            i21 = -1;
            i22 = -1;
            i23 = -1;
        }
        return new r21(i11, y01Var, i18, iQ, i17, i20, i15, i16, f10, i19, i21, i22, i23);
    }

    public static void N(boolean z2) {
        if (!z2) {
            throw new IllegalStateException();
        }
    }

    public static int O(byte[] bArr, int i4, int i10, boolean[] zArr) {
        int i11 = i10 - i4;
        N(i11 >= 0);
        if (i11 == 0) {
            return i10;
        }
        if (zArr[0]) {
            R(zArr);
            return i4 - 3;
        }
        if (i11 > 1 && zArr[1] && bArr[i4] == 1) {
            R(zArr);
            return i4 - 2;
        }
        if (i11 > 2 && zArr[2] && bArr[i4] == 0 && bArr[i4 + 1] == 1) {
            R(zArr);
            return i4 - 1;
        }
        int i12 = i10 - 1;
        int i13 = i4 + 2;
        while (i13 < i12) {
            byte b10 = bArr[i13];
            if ((b10 & 254) == 0) {
                int i14 = i13 - 2;
                if (bArr[i14] == 0 && bArr[i13 - 1] == 0 && b10 == 1) {
                    R(zArr);
                    return i14;
                }
                i13 = i14;
            }
            i13 += 3;
        }
        zArr[0] = i11 <= 2 ? !(i11 != 2 ? !(zArr[1] && bArr[i12] == 1) : !(zArr[2] && bArr[i10 + (-2)] == 0 && bArr[i12] == 1)) : bArr[i10 + (-3)] == 0 && bArr[i10 + (-2)] == 0 && bArr[i12] == 1;
        zArr[1] = i11 <= 1 ? zArr[2] && bArr[i12] == 0 : bArr[i10 + (-2)] == 0 && bArr[i12] == 0;
        zArr[2] = bArr[i12] == 0;
        return i10;
    }

    public static void P(String str, boolean z2) {
        if (!z2) {
            throw new IllegalStateException(str);
        }
    }

    public static void Q(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void R(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static String S(List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            byte[] bArr = (byte[]) list.get(i4);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                s61 s61Var = v61.f13811b;
                r41.w(4, "initialCapacity");
                Object[] objArrCopyOf = new Object[4];
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i10 >= length2) {
                        break;
                    }
                    int iO = O(bArr, i10, length2, zArr);
                    if (iO != length2) {
                        Integer numValueOf = Integer.valueOf(iO);
                        int length3 = objArrCopyOf.length;
                        int i12 = i11 + 1;
                        int iD = p61.d(length3, i12);
                        if (iD > length3) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                        }
                        objArrCopyOf[i11] = numValueOf;
                        i11 = i12;
                    }
                    i10 = iO + 3;
                }
                r71 r71VarP = v61.p(objArrCopyOf, i11);
                for (int i13 = 0; i13 < r71VarP.f12348d; i13++) {
                    if (((Integer) r71VarP.get(i13)).intValue() + 3 < length) {
                        b2 b2Var = new b2(bArr, ((Integer) r71VarP.get(i13)).intValue() + 3, length);
                        y0 y0VarT = T(b2Var);
                        if (y0VarT.f14685a == 33 && y0VarT.f14686b == 0) {
                            b2Var.l(4);
                            int iO2 = b2Var.o(3);
                            b2Var.j();
                            y01 y01VarV = V(b2Var, true, iO2, null);
                            return eb0.a(y01VarV.f14692a, y01VarV.f14693b, y01VarV.f14694c, y01VarV.f14695d, y01VarV.f14696e, y01VarV.f14697f);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static y0 T(b2 b2Var) {
        b2Var.j();
        return new y0(b2Var.o(6), b2Var.o(6), b2Var.o(3) - 1, false);
    }

    public static void U(int i4, int i10) {
        String strL;
        if (i4 < 0 || i4 >= i10) {
            if (i4 < 0) {
                strL = s80.L("%s (%s) must not be negative", "index", Integer.valueOf(i4));
            } else {
                if (i10 < 0) {
                    throw new IllegalArgumentException(s.f0.m(i10, "negative size: ", new StringBuilder(String.valueOf(i10).length() + 15)));
                }
                strL = s80.L("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i4), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strL);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c A[SYNTHETIC] */
    public static y01 V(b2 b2Var, boolean z2, int i4, y01 y01Var) {
        int[] iArr;
        int i10;
        boolean z8;
        int i11;
        int i12;
        boolean zN;
        int iO;
        int i13;
        int i14;
        int[] iArr2 = new int[6];
        if (!z2) {
            if (y01Var != null) {
                int i15 = y01Var.f14692a;
                zN = y01Var.f14693b;
                iO = y01Var.f14694c;
                i13 = y01Var.f14695d;
                iArr2 = y01Var.f14696e;
                i10 = i15;
            } else {
                iArr = iArr2;
                i10 = 0;
                z8 = false;
                i11 = 0;
                i12 = 0;
            }
            int iO2 = b2Var.o(8);
            i14 = 0;
            for (int i16 = 0; i16 < i4; i16++) {
                if (b2Var.n()) {
                    i14 += 88;
                }
                if (b2Var.n()) {
                    i14 += 8;
                }
            }
            b2Var.l(i14);
            if (i4 > 0) {
                int i17 = 8 - i4;
                b2Var.l(i17 + i17);
            }
            return new y01(i10, z8, i11, i12, iArr, iO2);
        }
        int iO3 = b2Var.o(2);
        zN = b2Var.n();
        iO = b2Var.o(5);
        i13 = 0;
        for (int i18 = 0; i18 < 32; i18++) {
            if (b2Var.n()) {
                i13 |= 1 << i18;
            }
        }
        for (int i19 = 0; i19 < 6; i19++) {
            iArr2[i19] = b2Var.o(8);
        }
        i10 = iO3;
        iArr = iArr2;
        z8 = zN;
        i11 = iO;
        i12 = i13;
        int iO4 = b2Var.o(8);
        i14 = 0;
        while (i16 < i4) {
            if (b2Var.n()) {
                i14 += 88;
            }
            if (b2Var.n()) {
                i14 += 8;
            }
        }
        b2Var.l(i14);
        if (i4 > 0) {
            int i110 = 8 - i4;
            b2Var.l(i110 + i110);
        }
        return new y01(i10, z8, i11, i12, iArr, iO4);
    }

    public static void W(int i4, int i10) {
        if (i4 < 0 || i4 > i10) {
            throw new IndexOutOfBoundsException(Y(i4, i10, "index"));
        }
    }

    public static void X(int i4, int i10, int i11) {
        String strY;
        if (i4 < 0 || i10 < i4 || i10 > i11) {
            if (i4 < 0 || i4 > i11) {
                strY = Y(i4, i11, "start index");
            } else {
                strY = (i10 < 0 || i10 > i11) ? Y(i10, i11, "end index") : s80.L("end index (%s) must not be less than start index (%s)", Integer.valueOf(i10), Integer.valueOf(i4));
            }
            throw new IndexOutOfBoundsException(strY);
        }
    }

    public static String Y(int i4, int i10, String str) {
        if (i4 < 0) {
            return s80.L("%s (%s) must not be negative", str, Integer.valueOf(i4));
        }
        if (i10 >= 0) {
            return s80.L("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i4), Integer.valueOf(i10));
        }
        throw new IllegalArgumentException(s.f0.m(i10, "negative size: ", new StringBuilder(String.valueOf(i10).length() + 15)));
    }

    public static void Z(b2 b2Var) {
        int iQ = b2Var.q() + 1;
        b2Var.l(8);
        for (int i4 = 0; i4 < iQ; i4++) {
            b2Var.q();
            b2Var.q();
            b2Var.j();
        }
        b2Var.l(20);
    }

    public static byte a(long j10) {
        G(j10, "out of range: %s", (j10 >> 8) == 0);
        return (byte) j10;
    }

    public static String a0(jy1 jy1Var) {
        String str;
        String str2 = jy1Var.f9560o;
        if (Objects.equals(str2, "video/dolby-vision") && (str = jy1Var.f9556k) != null) {
            if (str.startsWith("dva1") || str.startsWith("dvav")) {
                return MimeTypes.VIDEO_H264;
            }
            if (str.startsWith("dvh1") || str.startsWith("dvhe")) {
                return MimeTypes.VIDEO_H265;
            }
        }
        return str2;
    }

    public static int b(int i4) {
        if (i4 == 0) {
            return 1;
        }
        if (i4 == 1) {
            return 2;
        }
        if (i4 == 2) {
            return 3;
        }
        if (i4 != 3) {
            return i4 != 4 ? 0 : 5;
        }
        return 4;
    }

    public static int c(int i4, byte[] bArr) {
        int i10;
        synchronized (f9222s) {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i4) {
                while (true) {
                    try {
                        if (i11 >= i4 - 2) {
                            i11 = i4;
                            break;
                        }
                        int i13 = i11 + 1;
                        if (bArr[i11] == 0 && bArr[i13] == 0 && bArr[i11 + 2] == 3) {
                            break;
                        }
                        i11 = i13;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (i11 < i4) {
                    int[] iArr = f9223t;
                    int length = iArr.length;
                    if (length <= i12) {
                        f9223t = Arrays.copyOf(iArr, length + length);
                    }
                    f9223t[i12] = i11;
                    i11 += 3;
                    i12++;
                }
            }
            i10 = i4 - i12;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = f9223t[i16] - i14;
                System.arraycopy(bArr, i14, bArr, i15, i17);
                int i18 = i15 + i17;
                int i19 = i18 + 1;
                bArr[i18] = 0;
                i15 = i18 + 2;
                bArr[i19] = 0;
                i14 += i17 + 3;
            }
            System.arraycopy(bArr, i14, bArr, i15, i10 - i15);
        }
        return i10;
    }

    public static int d(long j10, long j11) {
        if (j10 <= 0 || j11 <= 0) {
            return -2147483647;
        }
        long jW = zr0.w(j10, 8000000L, j11, RoundingMode.HALF_UP);
        if (jW <= 0 || jW > 2147483647L) {
            return -2147483647;
        }
        return (int) jW;
    }

    public static long e(String str) {
        String str2 = zr0.f15760a;
        String[] strArrSplit = str.split("\\.", 2);
        long j10 = 0;
        for (String str3 : strArrSplit[0].split(":", -1)) {
            j10 = (j10 * 60) + Long.parseLong(str3);
        }
        long j11 = j10 * 1000;
        if (strArrSplit.length == 2) {
            String strTrim = strArrSplit[1].trim();
            if (strTrim.length() != 3) {
                throw new IllegalArgumentException("Expected 3 decimal places, got: ".concat(strTrim));
            }
            j11 += Long.parseLong(strTrim);
        }
        return j11 * 1000;
    }

    public static synchronized AudioManager f(Context context) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                f9205a = null;
            }
            AudioManager audioManager = f9205a;
            if (audioManager != null) {
                return audioManager;
            }
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper != null && looperMyLooper != Looper.getMainLooper()) {
                dc0 dc0Var = new dc0();
                s80.j().execute(new pa.k0(11, applicationContext, dc0Var));
                dc0Var.b();
                AudioManager audioManager2 = f9205a;
                if (audioManager2 != null) {
                    return audioManager2;
                }
                throw null;
            }
            AudioManager audioManager3 = (AudioManager) applicationContext.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            f9205a = audioManager3;
            if (audioManager3 != null) {
                return audioManager3;
            }
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static rb1 g(String str) throws GeneralSecurityException {
        String str2;
        try {
            byte[] bArrB = new nb1(new ByteArrayInputStream(str.getBytes(nb1.f10838b))).a().b();
            try {
                yo1 yo1Var = yo1.f15347a;
                int i4 = jo1.f9456a;
                nj1 nj1VarC = nj1.C(bArrB, yo1.f15348b);
                for (mj1 mj1Var : nj1VarC.A()) {
                    if (mj1Var.z().F() == 2 || mj1Var.z().F() == 3 || mj1Var.z().F() == 4) {
                        int iF = mj1Var.z().F();
                        if (iF == 2) {
                            str2 = "UNKNOWN_KEYMATERIAL";
                        } else if (iF == 3) {
                            str2 = "SYMMETRIC";
                        } else if (iF == 4) {
                            str2 = "ASYMMETRIC_PRIVATE";
                        } else if (iF != 5) {
                            str2 = iF != 6 ? "UNRECOGNIZED" : "REMOTE";
                        } else {
                            str2 = "ASYMMETRIC_PUBLIC";
                        }
                        throw new GeneralSecurityException("keyset contains key material of type " + str2 + " for type url " + mj1Var.z().z());
                    }
                }
                return rb1.a(nj1VarC);
            } catch (qp1 unused) {
                throw new GeneralSecurityException("invalid keyset");
            }
        } catch (IOException unused2) {
            throw new GeneralSecurityException("Parse keyset failed");
        }
    }

    public static String h(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static String i(String str, Context context, boolean z2, HashMap map) {
        String strD;
        ul ulVar = yl.f15028i1;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue() && !z2) {
            return str;
        }
        u7.k kVar = u7.k.C;
        kx kxVar = kVar.f33330y;
        z7.d0 d0Var = kVar.f33309c;
        kx kxVar2 = kVar.f33330y;
        if (!kxVar.a(context) || TextUtils.isEmpty(str) || (strD = kxVar2.d(context)) == null) {
            return str;
        }
        String str2 = (String) wlVar2.a(yl.f14908b1);
        if (((Boolean) wlVar2.a(yl.f14890a1)).booleanValue() && str.contains(str2)) {
            if (d0Var.F(str)) {
                Map map2 = (Map) map.get("_ac");
                kxVar2.getClass();
                kxVar2.h(context, kx.f(map2), "_ac", strD);
                return A(context, str).replace(str2, strD);
            }
            if (!d0Var.G(str)) {
                return str;
            }
            Map map3 = (Map) map.get("_ai");
            kxVar2.getClass();
            kxVar2.h(context, kx.f(map3), "_ai", strD);
            return A(context, str).replace(str2, strD);
        }
        if (str.contains("fbs_aeid") || ((Boolean) wlVar2.a(yl.Z0)).booleanValue()) {
            return str;
        }
        if (d0Var.F(str)) {
            Map map4 = (Map) map.get("_ac");
            kxVar2.getClass();
            kxVar2.h(context, kx.f(map4), "_ac", strD);
            return y(A(context, str), "fbs_aeid", strD).toString();
        }
        if (!d0Var.G(str)) {
            return str;
        }
        Map map5 = (Map) map.get("_ai");
        kxVar2.getClass();
        kxVar2.h(context, kx.f(map5), "_ai", strD);
        return y(A(context, str), "fbs_aeid", strD).toString();
    }

    public static void j(int i4, String str, Throwable th2) {
        String strM = s.f0.m(i4, "Ad failed to load : ", new StringBuilder(String.valueOf(i4).length() + 20));
        int i10 = z7.z.f37050b;
        a8.m.e(strM);
        z7.z.l(str, th2);
        if (i4 == 3) {
            return;
        }
        u7.k.C.f33314h.e(str, th2);
    }

    public static void k(File file, byte[] bArr) throws IOException {
        file.getClass();
        int i4 = b71.f6498c;
        FileOutputStream fileOutputStream = new FileOutputStream(file, x71.F.contains(m81.f10507a));
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.close();
        } catch (Throwable th2) {
            try {
                fileOutputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static void l(boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException();
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v5 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static boolean m(com.google.android.gms.internal.ads.bn0 r27, com.google.android.gms.internal.ads.u2 r28, int r29, cf.e4 r30) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.iz.m(com.google.android.gms.internal.ads.bn0, com.google.android.gms.internal.ads.u2, int, cf.e4):boolean");
    }

    public static final boolean n(short s3, int i4, byte[] versionArray) {
        kotlin.jvm.internal.m.f(versionArray, "versionArray");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(6);
        kotlin.jvm.internal.m.e(byteBufferAllocate, "allocate(...)");
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putShort(s3);
        byteBufferAllocate.putInt(i4);
        byte[] bArrArray = byteBufferAllocate.array();
        kotlin.jvm.internal.m.e(bArrArray, "array(...)");
        return Arrays.equals(bArrArray, versionArray);
    }

    public static byte[] o(BigInteger bigInteger) {
        if (bigInteger.signum() != -1) {
            return bigInteger.toByteArray();
        }
        throw new IllegalArgumentException("n must not be negative");
    }

    public static float p(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long q(bn0 bn0Var, int i4, int i10) {
        bn0Var.E(i4);
        if (bn0Var.B() < 5) {
            return -9223372036854775807L;
        }
        int iB = bn0Var.b();
        if ((8388608 & iB) != 0 || ((iB >> 8) & 8191) != i10 || (iB & 32) == 0 || bn0Var.K() < 7 || bn0Var.B() < 7 || (bn0Var.K() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        bn0Var.H(bArr, 0, 6);
        long j10 = bArr[0];
        long j11 = bArr[1];
        long j12 = bArr[2];
        long j13 = bArr[3] & 255;
        return ((j10 & 255) << 25) | ((j11 & 255) << 17) | ((j12 & 255) << 9) | (j13 + j13) | ((((long) bArr[4]) & 255) >> 7);
    }

    public static Object r(z71 z71Var, String str) {
        e71 e71Var = new e71(z71Var, z71Var.f15589a, z71Var.f15590b);
        return e71Var.hasNext() ? e71Var.next() : str;
    }

    public static void s(Context context, boolean z2) {
        if (z2) {
            int i4 = z7.z.f37050b;
            a8.m.e("This request is sent from a test device.");
            return;
        }
        a8.f fVar = v7.p.f34156g.f34157a;
        String strC = a8.f.c(context);
        String strJ = a4.a.j(new StringBuilder(String.valueOf(strC).length() + 102), "Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"", strC, "\")) to get test ads on this device.");
        int i10 = z7.z.f37050b;
        a8.m.e(strJ);
    }

    public static void t(File file) throws IOException {
        file.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException("Unable to create parent directories of ".concat(file.toString()));
        }
    }

    public static void u(String str, boolean z2) {
        if (!z2) {
            throw new IllegalArgumentException(str);
        }
    }

    public static byte[] v(BigInteger bigInteger, int i4) throws GeneralSecurityException {
        if (bigInteger.signum() == -1) {
            throw new IllegalArgumentException("integer must be nonnegative");
        }
        byte[] byteArray = bigInteger.toByteArray();
        int length = byteArray.length;
        if (length == i4) {
            return byteArray;
        }
        int i10 = i4 + 1;
        if (length > i10) {
            throw new GeneralSecurityException("integer too large");
        }
        if (length == i10) {
            if (byteArray[0] == 0) {
                return Arrays.copyOfRange(byteArray, 1, length);
            }
            throw new GeneralSecurityException("integer too large");
        }
        byte[] bArr = new byte[i4];
        System.arraycopy(byteArray, 0, bArr, i4 - length, length);
        return bArr;
    }

    public static int w(int i4, bn0 bn0Var) {
        switch (i4) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i4 - 2);
            case 6:
                return bn0Var.K() + 1;
            case 7:
                return bn0Var.L() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i4 - 8);
            default:
                return -1;
        }
    }

    public static int x(jy1 jy1Var) {
        String strA0 = a0(jy1Var);
        if (Objects.equals(strA0, MimeTypes.VIDEO_H264)) {
            return 1;
        }
        return (Objects.equals(strA0, MimeTypes.VIDEO_H265) || Objects.equals(strA0, "video/vvc")) ? 2 : 0;
    }

    public static Uri y(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i4 = iIndexOf + 1;
        StringBuilder sb2 = new StringBuilder(str.substring(0, i4));
        a4.a.u(sb2, str2, "=", str3, "&");
        sb2.append(str.substring(i4));
        return Uri.parse(sb2.toString());
    }

    public static TextView z(Context context, String str, int i4, int i10, float f10, String str2) {
        TextView textView = new TextView(context);
        textView.setTag(str2);
        B(textView, -2, -2);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new TableRow.LayoutParams();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.bottomMargin = (int) TypedValue.applyDimension(1, f10, textView.getResources().getDisplayMetrics());
        textView.setLayoutParams(marginLayoutParams);
        textView.setTextAppearance(context, i4);
        textView.setTextColor(i10);
        textView.setText(str);
        return textView;
    }
}
