package e3;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {
    public static z0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        z0 z0VarC = z0.c(null, rootWindowInsets);
        x0 x0Var = z0VarC.f20619a;
        x0Var.r(z0VarC);
        x0Var.d(view.getRootView());
        return z0VarC;
    }
}
