package com.google.android.gms.internal.ads;

import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.MimeTypes;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends o {
    public final boolean C;
    public final boolean D;
    public final boolean E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final boolean M;
    public final int N;
    public final int O;
    public final boolean P;
    public final boolean Q;
    public final boolean R;
    public final int S;
    public final boolean T;
    public final String U;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f11452f;

    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:104:0x0132  */
    /* JADX WARN: Code duplicated, block: B:107:0x013b  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0145  */
    /* JADX WARN: Code duplicated, block: B:112:0x0147  */
    /* JADX WARN: Code duplicated, block: B:115:0x014f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0157  */
    /* JADX WARN: Code duplicated, block: B:118:0x0159  */
    /* JADX WARN: Code duplicated, block: B:120:0x0161  */
    /* JADX WARN: Code duplicated, block: B:121:0x0163  */
    /* JADX WARN: Code duplicated, block: B:123:0x016b  */
    /* JADX WARN: Code duplicated, block: B:124:0x016d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0175  */
    /* JADX WARN: Code duplicated, block: B:127:0x0177  */
    /* JADX WARN: Code duplicated, block: B:129:0x017f  */
    /* JADX WARN: Code duplicated, block: B:132:0x0184  */
    /* JADX WARN: Code duplicated, block: B:139:0x0196  */
    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX WARN: Code duplicated, block: B:142:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:169:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0051  */
    public p(int i4, ii iiVar, int i10, k kVar, int i11, String str, boolean z2) {
        boolean z8;
        boolean z10;
        int i12;
        int iH;
        boolean z11;
        boolean z12;
        boolean z13;
        int i13;
        boolean z14;
        jy1 jy1Var;
        k kVar2;
        boolean z15;
        bm1 bm1Var;
        int i14;
        int i15;
        jy1 jy1Var2;
        int i16;
        int i17;
        int i18;
        jy1 jy1Var3;
        int i19;
        int i20;
        int i21;
        super(i4, iiVar, i10);
        this.f11452f = kVar;
        boolean z16 = kVar.f9582x;
        v61 v61Var = kVar.f11690i;
        v61 v61Var2 = kVar.f11691k;
        int i22 = 1;
        int i23 = true != z16 ? 16 : 24;
        if (!z2 || (((i19 = (jy1Var3 = this.f11069d).f9567v) != -1 && i19 > kVar.f11682a) || ((i20 = jy1Var3.f9568w) != -1 && i20 > kVar.f11683b))) {
            z8 = false;
        } else {
            float f10 = jy1Var3.f9571z;
            if ((f10 == -1.0f || f10 <= kVar.f11684c) && ((i21 = jy1Var3.j) == -1 || i21 <= kVar.f11685d)) {
                z8 = true;
            } else {
                z8 = false;
            }
        }
        this.f11451e = z8;
        if (!z2 || (((i16 = (jy1Var2 = this.f11069d).f9567v) != -1 && i16 < 0) || ((i17 = jy1Var2.f9568w) != -1 && i17 < 0))) {
            z10 = false;
        } else {
            float f11 = jy1Var2.f9571z;
            if ((f11 == -1.0f || f11 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) && ((i18 = jy1Var2.j) == -1 || i18 >= 0)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        this.C = z10;
        this.D = yy1.H(i11, false);
        jy1 jy1Var4 = this.f11069d;
        float f12 = jy1Var4.f9571z;
        this.E = f12 != -1.0f && f12 >= 10.0f;
        this.F = jy1Var4.j;
        int i24 = jy1Var4.f9567v;
        this.G = (i24 == -1 || (i15 = jy1Var4.f9568w) == -1) ? -1 : i24 * i15;
        int i25 = 0;
        while (true) {
            i12 = Integer.MAX_VALUE;
            if (i25 >= v61Var2.size()) {
                iH = 0;
                i25 = Integer.MAX_VALUE;
                break;
            } else {
                iH = q.h(this.f11069d, (String) v61Var2.get(i25), false);
                if (iH > 0) {
                    break;
                } else {
                    i25++;
                }
            }
        }
        this.I = i25;
        this.J = iH;
        int i26 = this.f11069d.f9552f;
        this.K = (i26 == 0 || i26 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        int i27 = this.f11069d.f9552f;
        this.M = i27 == 0 || (i27 & 1) != 0;
        this.N = q.h(this.f11069d, str, q.g(str) == null);
        jy1 jy1Var5 = this.f11069d;
        String str2 = jy1Var5.f9560o;
        int i28 = i11 & 384;
        int i29 = 256;
        if (i28 == 256) {
            String strD = dz1.d(jy1Var5);
            str2 = strD != null ? strD : str2;
            i28 = 256;
        }
        for (int i30 = 0; i30 < v61Var.size(); i30++) {
            if (str2 != null && str2.equals(v61Var.get(i30))) {
                i12 = i30;
                break;
            }
        }
        this.H = i12;
        this.L = q.i(this.f11069d, kVar.j);
        if (i28 != 128) {
            if (i28 != 256) {
                i29 = i28;
                z11 = false;
            }
            this.P = z11;
            if (i29 == 128) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.Q = z12;
            if ((i11 & 64) == 64) {
                z13 = true;
            } else {
                z13 = false;
            }
            this.R = z13;
            this.U = str2;
            if (str2 == null) {
                switch (str2) {
                    case "video/dolby-vision":
                        i13 = 5;
                        break;
                    case "video/av01":
                        i13 = 4;
                        break;
                    case "video/hevc":
                        i13 = 3;
                        break;
                    case "video/avc":
                        i13 = 1;
                        break;
                    case "video/x-vnd.on2.vp9":
                        i13 = 2;
                        break;
                    default:
                        i13 = 0;
                        break;
                }
            } else {
                i13 = 0;
            }
            this.S = i13;
            if (z12) {
                bm1Var = this.f11069d.F;
                bm1 bm1Var2 = bm1.f6596h;
                if (bm1Var == null && ((i14 = bm1Var.f6599c) == 7 || i14 == 6)) {
                    z14 = true;
                } else {
                    z14 = false;
                }
            } else {
                z14 = false;
            }
            this.T = z14;
            jy1Var = this.f11069d;
            if ((jy1Var.f9552f & 16384) != 0) {
                i22 = 0;
            } else {
                kVar2 = this.f11452f;
                if (yy1.H(i11, kVar2.B) || !((z15 = this.f11451e) || kVar2.f9581w)) {
                    i22 = 0;
                } else if (yy1.H(i11, false) && this.C && z15 && jy1Var.j != -1 && (i23 & i11) != 0) {
                    i22 = 2;
                }
            }
            this.O = i22;
        }
        i29 = i28;
        z11 = true;
        this.P = z11;
        if (i29 == 128) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.Q = z12;
        if ((i11 & 64) == 64) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.R = z13;
        this.U = str2;
        if (str2 == null) {
            switch (str2) {
                case -1851077871:
                    if (!str2.equals("video/dolby-vision")) {
                        i13 = 5;
                    }
                    break;
                case -1662735862:
                    if (!str2.equals(MimeTypes.VIDEO_AV1)) {
                        i13 = 4;
                    }
                    break;
                case -1662541442:
                    if (!str2.equals(MimeTypes.VIDEO_H265)) {
                        i13 = 3;
                    }
                    break;
                case 1331836730:
                    if (!str2.equals(MimeTypes.VIDEO_H264)) {
                        i13 = 1;
                    }
                    break;
                case 1599127257:
                    if (!str2.equals("video/x-vnd.on2.vp9")) {
                        i13 = 2;
                    }
                    break;
                default:
                    i13 = 0;
                    break;
            }
        } else {
            i13 = 0;
        }
        this.S = i13;
        if (z12) {
            bm1Var = this.f11069d.F;
            bm1 bm1Var3 = bm1.f6596h;
            if (bm1Var == null) {
                z14 = false;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        this.T = z14;
        jy1Var = this.f11069d;
        if ((jy1Var.f9552f & 16384) != 0) {
            i22 = 0;
        } else {
            kVar2 = this.f11452f;
            if (yy1.H(i11, kVar2.B)) {
                i22 = 0;
            } else if (yy1.H(i11, false)) {
                i22 = 2;
            }
        }
        this.O = i22;
    }

    public static int b(p pVar, p pVar2) {
        n61 n61VarD = n61.f10794a.d(pVar.D, pVar2.D);
        Integer numValueOf = Integer.valueOf(pVar.I);
        Integer numValueOf2 = Integer.valueOf(pVar2.I);
        p71 p71Var = p71.f11548c;
        return n61VarD.a(numValueOf, numValueOf2, p71Var).b(pVar.J, pVar2.J).b(pVar.K, pVar2.K).a(Integer.valueOf(pVar.L), Integer.valueOf(pVar2.L), p71Var).d(pVar.M, pVar2.M).b(pVar.N, pVar2.N).d(pVar.E, pVar2.E).d(pVar.f11451e, pVar2.f11451e).d(pVar.C, pVar2.C).a(Integer.valueOf(pVar.H), Integer.valueOf(pVar2.H), p71Var).d(pVar.P, pVar2.P).d(pVar.R, pVar2.R).e();
    }

    public static int c(p pVar, p pVar2) {
        Comparator y71Var = (pVar.f11451e && pVar.D) ? q.f11804k : new y71();
        pVar.f11452f.getClass();
        n61 n61VarA = n61.f10794a.d(pVar.T, pVar2.T).a(Integer.valueOf(pVar.G), Integer.valueOf(pVar2.G), y71Var);
        if (pVar.P && pVar.R) {
            n61VarA = n61VarA.b(pVar.S, pVar2.S);
        }
        return n61VarA.d(pVar.Q, pVar2.Q).a(Integer.valueOf(pVar.F), Integer.valueOf(pVar2.F), y71Var).e();
    }

    @Override // com.google.android.gms.internal.ads.o
    public final /* bridge */ /* synthetic */ boolean a(o oVar) {
        p pVar = (p) oVar;
        if (!Objects.equals(this.U, pVar.U)) {
            return false;
        }
        this.f11452f.getClass();
        return this.P == pVar.P && this.R == pVar.R;
    }

    @Override // com.google.android.gms.internal.ads.o
    public final int zza() {
        return this.O;
    }
}
