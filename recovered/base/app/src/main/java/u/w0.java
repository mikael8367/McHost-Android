package u;

import android.os.Build;
import androidx.compose.foundation.MagnifierElement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y1.t f33178a = new y1.t("MagnifierPositionInRoot");

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static x0.o b(kg.c cVar, kg.c cVar2, g1 g1Var) {
        long j = m2.g.f28106c;
        if (a()) {
            return new MagnifierElement(cVar, cVar2, j, g1Var);
        }
        x0.l lVar = x0.l.f35300a;
        return t1.f0.r(lVar, lVar);
    }
}
