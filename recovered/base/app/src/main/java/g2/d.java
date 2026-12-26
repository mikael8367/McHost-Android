package g2;

import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, a2.y yVar, c1.d dVar) {
        int iH;
        int iH2;
        float f10 = dVar.f2942a;
        float f11 = dVar.f2945d;
        if (f10 < dVar.f2944c) {
            float f12 = dVar.f2943b;
            if (f12 < f11 && (iH = yVar.h(f12)) <= (iH2 = yVar.h(f11))) {
                while (true) {
                    builder.addVisibleLineBounds(yVar.i(iH), yVar.l(iH), yVar.j(iH), yVar.e(iH));
                    if (iH == iH2) {
                        break;
                    }
                    iH++;
                }
            }
        }
        return builder;
    }
}
