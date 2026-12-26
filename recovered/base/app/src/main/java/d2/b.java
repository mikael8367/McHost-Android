package d2;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f19362b;

    public /* synthetic */ b(Object obj, int i4) {
        this.f19361a = i4;
        this.f19362b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f19361a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f19362b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f19362b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f19361a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f19362b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f19362b);
                break;
        }
    }
}
