package g2;

import android.graphics.RectF;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorBoundsInfo;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, c1.d dVar) {
        EditorBoundsInfo.Builder builderN = b2.a.n();
        float f10 = dVar.f2942a;
        float f11 = dVar.f2943b;
        float f12 = dVar.f2944c;
        float f13 = dVar.f2945d;
        return builder.setEditorBoundsInfo(builderN.setEditorBounds(new RectF(f10, f11, f12, f13)).setHandwritingBounds(new RectF(dVar.f2942a, f11, f12, f13)).build());
    }
}
