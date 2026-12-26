package d1;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final e1.c a(Bitmap bitmap) {
        e1.c cVarB;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (cVarB = x.b(colorSpace)) == null) ? e1.d.f20443c : cVarB;
    }

    public static final Bitmap b(int i4, int i10, int i11, boolean z2, e1.c cVar) {
        return Bitmap.createBitmap((DisplayMetrics) null, i4, i10, h0.v(i11), z2, x.a(cVar));
    }
}
