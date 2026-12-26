package c3;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import b2.n;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f2959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextDirectionHeuristic f2960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2962d;

    public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i4, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            n.h(textPaint).setBreakStrategy(i4).setHyphenationFrequency(i10).setTextDirection(textDirectionHeuristic).build();
        }
        this.f2959a = textPaint;
        this.f2960b = textDirectionHeuristic;
        this.f2961c = i4;
        this.f2962d = i10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f2961c != aVar.f2961c || this.f2962d != aVar.f2962d) {
            return false;
        }
        TextPaint textPaint = this.f2959a;
        float textSize = textPaint.getTextSize();
        TextPaint textPaint2 = aVar.f2959a;
        if (textSize != textPaint2.getTextSize() || textPaint.getTextScaleX() != textPaint2.getTextScaleX() || textPaint.getTextSkewX() != textPaint2.getTextSkewX() || textPaint.getLetterSpacing() != textPaint2.getLetterSpacing() || !TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) || textPaint.getFlags() != textPaint2.getFlags() || !textPaint.getTextLocales().equals(textPaint2.getTextLocales())) {
            return false;
        }
        if (textPaint.getTypeface() == null) {
            if (textPaint2.getTypeface() != null) {
                return false;
            }
        } else if (!textPaint.getTypeface().equals(textPaint2.getTypeface())) {
            return false;
        }
        return this.f2960b == aVar.f2960b;
    }

    public final int hashCode() {
        TextPaint textPaint = this.f2959a;
        return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f2960b, Integer.valueOf(this.f2961c), Integer.valueOf(this.f2962d));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        StringBuilder sb3 = new StringBuilder("textSize=");
        TextPaint textPaint = this.f2959a;
        sb3.append(textPaint.getTextSize());
        sb2.append(sb3.toString());
        sb2.append(", textScaleX=" + textPaint.getTextScaleX());
        sb2.append(", textSkewX=" + textPaint.getTextSkewX());
        sb2.append(", letterSpacing=" + textPaint.getLetterSpacing());
        sb2.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
        sb2.append(", textLocale=" + textPaint.getTextLocales());
        sb2.append(", typeface=" + textPaint.getTypeface());
        sb2.append(", variationSettings=" + textPaint.getFontVariationSettings());
        sb2.append(", textDir=" + this.f2960b);
        sb2.append(", breakStrategy=" + this.f2961c);
        sb2.append(", hyphenationFrequency=" + this.f2962d);
        sb2.append("}");
        return sb2.toString();
    }

    public a(PrecomputedText.Params params) {
        this.f2959a = params.getTextPaint();
        this.f2960b = params.getTextDirection();
        this.f2961c = params.getBreakStrategy();
        this.f2962d = params.getHyphenationFrequency();
    }
}
