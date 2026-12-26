package e3;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z0 f20613a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f20614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f20615c;

    public x(View view, l lVar) {
        this.f20614b = view;
        this.f20615c = lVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        z0 z0VarC = z0.c(view, windowInsets);
        int i4 = Build.VERSION.SDK_INT;
        l lVar = this.f20615c;
        if (i4 < 30) {
            y.a(windowInsets, this.f20614b);
            if (z0VarC.equals(this.f20613a)) {
                return lVar.c(view, z0VarC).b();
            }
        }
        this.f20613a = z0VarC;
        z0 z0VarC2 = lVar.c(view, z0VarC);
        if (i4 >= 30) {
            return z0VarC2.b();
        }
        Field field = e0.f20544a;
        w.c(view);
        return z0VarC2.b();
    }
}
