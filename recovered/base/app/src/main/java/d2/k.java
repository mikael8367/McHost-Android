package d2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19382b;

    public k(boolean z2, boolean z8) {
        this.f19381a = z2;
        this.f19382b = z8;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f19381a);
        textPaint.setStrikeThruText(this.f19382b);
    }
}
