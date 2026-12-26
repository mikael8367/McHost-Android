package b2;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f1870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f1871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f1873d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1874e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f1875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1876g;

    public i(CharSequence charSequence, TextPaint textPaint, int i4) {
        this.f1870a = charSequence;
        this.f1871b = textPaint;
        this.f1872c = i4;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f1876g) {
            TextDirectionHeuristic textDirectionHeuristicA = y.a(this.f1872c);
            int i4 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f1870a;
            TextPaint textPaint = this.f1871b;
            this.f1875f = i4 >= 33 ? b.b(charSequence, textPaint, textDirectionHeuristicA) : c.b(charSequence, textPaint, textDirectionHeuristicA);
            this.f1876g = true;
        }
        return this.f1875f;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    public final float b() {
        if (!Float.isNaN(this.f1873d)) {
            return this.f1873d;
        }
        BoringLayout.Metrics metricsA = a();
        Float fValueOf = metricsA != null ? Float.valueOf(metricsA.width) : null;
        TextPaint textPaint = this.f1871b;
        CharSequence charSequence = this.f1870a;
        if (fValueOf == null) {
            fValueOf = Float.valueOf((float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint)));
        }
        if (fValueOf.floatValue() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (spanned.nextSpanTransition(-1, spanned.length(), d2.f.class) != spanned.length() || spanned.nextSpanTransition(-1, spanned.length(), d2.e.class) != spanned.length()) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                } else if (textPaint.getLetterSpacing() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
                }
            } else if (textPaint.getLetterSpacing() != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
            }
        }
        float fFloatValue = fValueOf.floatValue();
        this.f1873d = fFloatValue;
        return fFloatValue;
    }
}
