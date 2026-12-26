package x;

import androidx.compose.foundation.layout.LayoutWeightElement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f35249a = new t();

    public static x0.o a(x0.o oVar, float f10) {
        if (f10 <= 0.0d) {
            throw new IllegalArgumentException(l.c.g("invalid weight ", f10, "; must be greater than zero").toString());
        }
        if (f10 > Float.MAX_VALUE) {
            f10 = Float.MAX_VALUE;
        }
        return oVar.j(new LayoutWeightElement(f10, true));
    }
}
