package d2;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements LineHeightSpan {
    public int F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f19367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f19371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19372f = Integer.MIN_VALUE;
    public int C = Integer.MIN_VALUE;
    public int D = Integer.MIN_VALUE;
    public int E = Integer.MIN_VALUE;

    public h(float f10, int i4, boolean z2, boolean z8, float f11) {
        this.f19367a = f10;
        this.f19368b = i4;
        this.f19369c = z2;
        this.f19370d = z8;
        this.f19371e = f11;
        if ((UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT > f11 || f11 > 1.0f) && f11 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i4, int i10, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        int i13 = fontMetricsInt.descent;
        int i14 = fontMetricsInt.ascent;
        if (i13 - i14 <= 0) {
            return;
        }
        boolean z2 = i4 == 0;
        boolean z8 = i10 == this.f19368b;
        boolean z10 = this.f19370d;
        boolean z11 = this.f19369c;
        if (z2 && z8 && z11 && z10) {
            return;
        }
        if (this.f19372f == Integer.MIN_VALUE) {
            int i15 = i13 - i14;
            int iCeil = (int) Math.ceil(this.f19367a);
            int i16 = iCeil - i15;
            float fAbs = this.f19371e;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) (i16 <= 0 ? Math.ceil(i16 * fAbs) : Math.ceil((1.0f - fAbs) * i16));
            int i17 = fontMetricsInt.descent;
            int i18 = iCeil2 + i17;
            this.D = i18;
            int i19 = i18 - iCeil;
            this.C = i19;
            if (z11) {
                i19 = fontMetricsInt.ascent;
            }
            this.f19372f = i19;
            if (z10) {
                i18 = i17;
            }
            this.E = i18;
            this.F = fontMetricsInt.ascent - i19;
            this.G = i18 - i17;
        }
        fontMetricsInt.ascent = z2 ? this.f19372f : this.C;
        fontMetricsInt.descent = z8 ? this.E : this.D;
    }
}
