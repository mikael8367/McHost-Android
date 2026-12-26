package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.unity3d.services.UnityAdsConstants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o8 implements q7 {
    public final int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f11217a = new bn0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f11222f;

    public o8(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f11219c = 0;
            this.f11220d = -1;
            this.f11221e = "sans-serif";
            this.f11218b = false;
            this.f11222f = 0.85f;
            this.C = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f11219c = bArr[24];
        this.f11220d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f11221e = true == "Serif".equals(new String(bArr, 43, bArr.length + (-43), StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i4 = bArr[25] * 20;
        this.C = i4;
        boolean z2 = (bArr[0] & 32) != 0;
        this.f11218b = z2;
        if (z2) {
            this.f11222f = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i4, 0.95f));
        } else {
            this.f11222f = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i4, int i10, int i11, int i12, int i13) {
        if (i4 != i10) {
            int i14 = i13 | 33;
            int i15 = i4 & 1;
            int i16 = i4 & 2;
            boolean z2 = true;
            if (i15 != 0) {
                if (i16 != 0) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i11, i12, i14);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i11, i12, i14);
                    z2 = false;
                }
            } else if (i16 != 0) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i11, i12, i14);
            } else {
                z2 = false;
            }
            if ((i4 & 4) != 0) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, i12, i14);
            } else {
                if (i15 != 0 || z2) {
                    return;
                }
                spannableStringBuilder.setSpan(new StyleSpan(0), i11, i12, i14);
            }
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i4, int i10, int i11, int i12, int i13) {
        if (i4 != i10) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i4 >>> 8) | ((i4 & 255) << 24)), i11, i12, i13 | 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.q7
    public final void e(byte[] bArr, int i4, int i10, b7.c cVar) {
        String strK;
        int i11;
        int i12;
        float f10;
        int i13;
        float fMax;
        int i14;
        bn0 bn0Var = this.f11217a;
        bn0Var.z(i4 + i10, bArr);
        bn0Var.E(i4);
        int i15 = 0;
        int i16 = 1;
        int i17 = 2;
        iz.l(bn0Var.B() >= 2);
        int iL = bn0Var.L();
        if (iL == 0) {
            strK = "";
        } else {
            int i18 = bn0Var.f6618b;
            Charset charsetQ = bn0Var.q();
            int i19 = bn0Var.f6618b - i18;
            if (charsetQ == null) {
                charsetQ = StandardCharsets.UTF_8;
            }
            strK = bn0Var.k(iL - i19, charsetQ);
        }
        if (strK.isEmpty()) {
            s61 s61Var = v61.f13811b;
            cVar.mo33zza(new l7(r71.f12346e, -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strK);
        int length = spannableStringBuilder.length();
        int i20 = this.f11219c;
        a(spannableStringBuilder, i20, 0, 0, length, 16711680);
        int i21 = i20;
        int length2 = spannableStringBuilder.length();
        int i22 = this.f11220d;
        b(spannableStringBuilder, i22, -1, 0, length2, 16711680);
        int i23 = i22;
        int length3 = spannableStringBuilder.length();
        String str = this.f11221e;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length3, 16711713);
        }
        float f11 = this.f11222f;
        while (bn0Var.B() >= 8) {
            int i24 = bn0Var.f6618b;
            int iB = bn0Var.b();
            int iB2 = bn0Var.b();
            if (iB2 == 1937013100) {
                iz.l(bn0Var.B() >= i17 ? i16 : i15);
                int iL2 = bn0Var.L();
                int i25 = i15;
                while (i25 < iL2) {
                    iz.l(bn0Var.B() >= 12 ? i16 : i15);
                    int iL3 = bn0Var.L();
                    int iL4 = bn0Var.L();
                    bn0Var.G(i17);
                    int i26 = iL2;
                    int iK = bn0Var.K();
                    bn0Var.G(i16);
                    int iB3 = bn0Var.b();
                    if (iL4 > spannableStringBuilder.length()) {
                        int length4 = spannableStringBuilder.length();
                        StringBuilder sb2 = new StringBuilder(a4.a.c(String.valueOf(iL4).length() + 44, 2, String.valueOf(length4)));
                        sb2.append("Truncating styl end (");
                        sb2.append(iL4);
                        sb2.append(") to cueText.length() (");
                        sb2.append(length4);
                        sb2.append(").");
                        yv0.A("Tx3gParser", sb2.toString());
                        iL4 = spannableStringBuilder.length();
                    }
                    if (iL3 >= iL4) {
                        StringBuilder sb3 = new StringBuilder(a4.a.c(String.valueOf(iL3).length() + 36, 2, String.valueOf(iL4)));
                        sb3.append("Ignoring styl with start (");
                        sb3.append(iL3);
                        sb3.append(") >= end (");
                        sb3.append(iL4);
                        sb3.append(").");
                        yv0.A("Tx3gParser", sb3.toString());
                        i14 = i23;
                    } else {
                        a(spannableStringBuilder, iK, i21, iL3, iL4, 0);
                        i14 = i23;
                        b(spannableStringBuilder, iB3, i14, iL3, iL4, 0);
                    }
                    iL2 = i26;
                    i23 = i14;
                    f11 = f11;
                    i21 = i21;
                    i16 = 1;
                    i17 = 2;
                    i25++;
                    i15 = 0;
                }
                i11 = i21;
                i12 = i23;
                f10 = f11;
                i13 = i17;
            } else {
                i11 = i21;
                i12 = i23;
                f10 = f11;
                if (iB2 == 1952608120 && this.f11218b) {
                    i13 = 2;
                    iz.l(bn0Var.B() >= 2);
                    float fL = bn0Var.L();
                    String str2 = zr0.f15760a;
                    fMax = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(fL / this.C, 0.95f));
                } else {
                    i13 = 2;
                }
                bn0Var.E(i24 + iB);
                i17 = i13;
                i23 = i12;
                i15 = 0;
                i16 = 1;
                f11 = fMax;
                i21 = i11;
            }
            fMax = f10;
            bn0Var.E(i24 + iB);
            i17 = i13;
            i23 = i12;
            i15 = 0;
            i16 = 1;
            f11 = fMax;
            i21 = i11;
        }
        cVar.mo33zza(new l7(v61.j(new f50(spannableStringBuilder, null, null, null, f11, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0)), -9223372036854775807L, -9223372036854775807L));
    }
}
