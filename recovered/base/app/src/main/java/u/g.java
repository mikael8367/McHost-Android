package u;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x0.o f33086a;

    static {
        int i4 = Build.VERSION.SDK_INT;
        x0.o oVarB = x0.l.f35300a;
        if (i4 >= 31) {
            oVarB = androidx.compose.ui.layout.a.b(androidx.compose.ui.layout.a.b(oVarB, f.f33079b), f.f33080c);
        }
        f33086a = oVarB;
    }
}
