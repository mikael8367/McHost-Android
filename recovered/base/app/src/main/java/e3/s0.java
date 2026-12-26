package e3;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import cf.pc;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class s0 extends x0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f20592h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Method f20593i;
    public static Class j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Field f20594k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Field f20595l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WindowInsets f20596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x2.c[] f20597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x2.c f20598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public z0 f20599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x2.c f20600g;

    public s0(z0 z0Var, WindowInsets windowInsets) {
        super(z0Var);
        this.f20598e = null;
        this.f20596c = windowInsets;
    }

    private x2.c t(int i4, boolean z2) {
        x2.c cVarA = x2.c.f35313e;
        for (int i10 = 1; i10 <= 256; i10 <<= 1) {
            if ((i4 & i10) != 0) {
                cVarA = x2.c.a(cVarA, u(i10, z2));
            }
        }
        return cVarA;
    }

    private x2.c v() {
        z0 z0Var = this.f20599f;
        return z0Var != null ? z0Var.f20619a.i() : x2.c.f35313e;
    }

    private x2.c w(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f20592h) {
            y();
        }
        Method method = f20593i;
        if (method != null && j != null && f20594k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f20594k.get(f20595l.get(objInvoke));
                if (rect != null) {
                    return x2.c.b(rect.left, rect.top, rect.right, rect.bottom);
                }
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
        }
        return null;
    }

    private static void y() {
        try {
            f20593i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            f20594k = cls.getDeclaredField("mVisibleInsets");
            f20595l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f20594k.setAccessible(true);
            f20595l.setAccessible(true);
        } catch (ReflectiveOperationException e10) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
        }
        f20592h = true;
    }

    @Override // e3.x0
    public void d(View view) {
        x2.c cVarW = w(view);
        if (cVarW == null) {
            cVarW = x2.c.f35313e;
        }
        z(cVarW);
    }

    @Override // e3.x0
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f20600g, ((s0) obj).f20600g);
        }
        return false;
    }

    @Override // e3.x0
    public x2.c f(int i4) {
        return t(i4, false);
    }

    @Override // e3.x0
    public x2.c g(int i4) {
        return t(i4, true);
    }

    @Override // e3.x0
    public final x2.c k() {
        if (this.f20598e == null) {
            WindowInsets windowInsets = this.f20596c;
            this.f20598e = x2.c.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f20598e;
    }

    @Override // e3.x0
    public z0 m(int i4, int i10, int i11, int i12) {
        r0 p0Var;
        z0 z0VarC = z0.c(null, this.f20596c);
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 30) {
            p0Var = new q0(z0VarC);
        } else {
            p0Var = i13 >= 29 ? new p0(z0VarC) : new o0(z0VarC);
        }
        p0Var.g(z0.a(k(), i4, i10, i11, i12));
        p0Var.e(z0.a(i(), i4, i10, i11, i12));
        return p0Var.b();
    }

    @Override // e3.x0
    public boolean o() {
        return this.f20596c.isRound();
    }

    @Override // e3.x0
    public boolean p(int i4) {
        for (int i10 = 1; i10 <= 256; i10 <<= 1) {
            if ((i4 & i10) != 0 && !x(i10)) {
                return false;
            }
        }
        return true;
    }

    @Override // e3.x0
    public void q(x2.c[] cVarArr) {
        this.f20597d = cVarArr;
    }

    @Override // e3.x0
    public void r(z0 z0Var) {
        this.f20599f = z0Var;
    }

    public x2.c u(int i4, boolean z2) {
        x2.c cVarI;
        int i10;
        if (i4 == 1) {
            return z2 ? x2.c.b(0, Math.max(v().f35315b, k().f35315b), 0, 0) : x2.c.b(0, k().f35315b, 0, 0);
        }
        if (i4 == 2) {
            if (z2) {
                x2.c cVarV = v();
                x2.c cVarI2 = i();
                return x2.c.b(Math.max(cVarV.f35314a, cVarI2.f35314a), 0, Math.max(cVarV.f35316c, cVarI2.f35316c), Math.max(cVarV.f35317d, cVarI2.f35317d));
            }
            x2.c cVarK = k();
            z0 z0Var = this.f20599f;
            cVarI = z0Var != null ? z0Var.f20619a.i() : null;
            int iMin = cVarK.f35317d;
            if (cVarI != null) {
                iMin = Math.min(iMin, cVarI.f35317d);
            }
            return x2.c.b(cVarK.f35314a, 0, cVarK.f35316c, iMin);
        }
        x2.c cVar = x2.c.f35313e;
        if (i4 == 8) {
            x2.c[] cVarArr = this.f20597d;
            cVarI = cVarArr != null ? cVarArr[pc.k(8)] : null;
            if (cVarI != null) {
                return cVarI;
            }
            x2.c cVarK2 = k();
            x2.c cVarV2 = v();
            int i11 = cVarK2.f35317d;
            if (i11 > cVarV2.f35317d) {
                return x2.c.b(0, 0, 0, i11);
            }
            x2.c cVar2 = this.f20600g;
            if (cVar2 != null && !cVar2.equals(cVar) && (i10 = this.f20600g.f35317d) > cVarV2.f35317d) {
                return x2.c.b(0, 0, 0, i10);
            }
        } else {
            if (i4 == 16) {
                return j();
            }
            if (i4 == 32) {
                return h();
            }
            if (i4 == 64) {
                return l();
            }
            if (i4 == 128) {
                z0 z0Var2 = this.f20599f;
                d dVarE = z0Var2 != null ? z0Var2.f20619a.e() : e();
                if (dVarE != null) {
                    int i12 = Build.VERSION.SDK_INT;
                    return x2.c.b(i12 >= 28 ? a3.e.i(dVarE.f20539a) : 0, i12 >= 28 ? a3.e.k(dVarE.f20539a) : 0, i12 >= 28 ? a3.e.j(dVarE.f20539a) : 0, i12 >= 28 ? a3.e.h(dVarE.f20539a) : 0);
                }
            }
        }
        return cVar;
    }

    public boolean x(int i4) {
        if (i4 != 1 && i4 != 2) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 8 && i4 != 128) {
                return true;
            }
        }
        return !u(i4, false).equals(x2.c.f35313e);
    }

    public void z(x2.c cVar) {
        this.f20600g = cVar;
    }
}
