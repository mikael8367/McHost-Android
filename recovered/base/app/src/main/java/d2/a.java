package d2;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19360b;

    public /* synthetic */ a(int i4, float f10) {
        this.f19359a = i4;
        this.f19360b = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f19359a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f19360b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f19360b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f19359a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f19360b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f19360b);
                break;
        }
    }
}
