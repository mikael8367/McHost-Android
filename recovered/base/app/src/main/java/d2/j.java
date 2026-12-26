package d2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f19379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19380d;

    public j(float f10, float f11, float f12, int i4) {
        this.f19377a = i4;
        this.f19378b = f10;
        this.f19379c = f11;
        this.f19380d = f12;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f19380d, this.f19378b, this.f19379c, this.f19377a);
    }
}
