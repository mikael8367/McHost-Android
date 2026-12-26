package b2;

import android.graphics.text.LineBreakConfig;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorBoundsInfo;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ LineBreakConfig.Builder h() {
        return new LineBreakConfig.Builder();
    }

    public static /* synthetic */ BoringLayout l(CharSequence charSequence, TextPaint textPaint, int i4, Layout.Alignment alignment, float f10, float f11, BoringLayout.Metrics metrics, boolean z2, boolean z8, TextUtils.TruncateAt truncateAt, int i10) {
        return new BoringLayout(charSequence, textPaint, i4, alignment, f10, f11, metrics, z2, truncateAt, i10, z8);
    }

    public static /* synthetic */ EditorBoundsInfo.Builder n() {
        return new EditorBoundsInfo.Builder();
    }
}
