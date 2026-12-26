package e3;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z0 f20618b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f20619a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f20618b = w0.f20612q;
        } else {
            f20618b = x0.f20616b;
        }
    }

    public z0(WindowInsets windowInsets) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            this.f20619a = new w0(this, windowInsets);
            return;
        }
        if (i4 >= 29) {
            this.f20619a = new v0(this, windowInsets);
        } else if (i4 >= 28) {
            this.f20619a = new u0(this, windowInsets);
        } else {
            this.f20619a = new t0(this, windowInsets);
        }
    }

    public static x2.c a(x2.c cVar, int i4, int i10, int i11, int i12) {
        int iMax = Math.max(0, cVar.f35314a - i4);
        int iMax2 = Math.max(0, cVar.f35315b - i10);
        int iMax3 = Math.max(0, cVar.f35316c - i11);
        int iMax4 = Math.max(0, cVar.f35317d - i12);
        return (iMax == i4 && iMax2 == i10 && iMax3 == i11 && iMax4 == i12) ? cVar : x2.c.b(iMax, iMax2, iMax3, iMax4);
    }

    public static z0 c(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        z0 z0Var = new z0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            Field field = e0.f20544a;
            z0 z0VarA = z.a(view);
            x0 x0Var = z0Var.f20619a;
            x0Var.r(z0VarA);
            x0Var.d(view.getRootView());
        }
        return z0Var;
    }

    public final WindowInsets b() {
        x0 x0Var = this.f20619a;
        if (x0Var instanceof s0) {
            return ((s0) x0Var).f20596c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof z0) {
            return Objects.equals(this.f20619a, ((z0) obj).f20619a);
        }
        return false;
    }

    public final int hashCode() {
        x0 x0Var = this.f20619a;
        if (x0Var == null) {
            return 0;
        }
        return x0Var.hashCode();
    }

    public z0() {
        this.f20619a = new x0(this);
    }
}
