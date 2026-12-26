package e3;

import android.graphics.Rect;
import android.util.Log;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends r0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f20581e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f20582f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Constructor f20583g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f20584h = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WindowInsets f20585c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x2.c f20586d;

    public o0() {
        this.f20585c = i();
    }

    private static WindowInsets i() {
        if (!f20582f) {
            try {
                f20581e = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e10) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e10);
            }
            f20582f = true;
        }
        Field field = f20581e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get(null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e11) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e11);
            }
        }
        if (!f20584h) {
            try {
                f20583g = WindowInsets.class.getConstructor(Rect.class);
            } catch (ReflectiveOperationException e12) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e12);
            }
            f20584h = true;
        }
        Constructor constructor = f20583g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Rect());
            } catch (ReflectiveOperationException e13) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e13);
            }
        }
        return null;
    }

    @Override // e3.r0
    public z0 b() {
        a();
        z0 z0VarC = z0.c(null, this.f20585c);
        x2.c[] cVarArr = this.f20591b;
        x0 x0Var = z0VarC.f20619a;
        x0Var.q(cVarArr);
        x0Var.s(this.f20586d);
        return z0VarC;
    }

    @Override // e3.r0
    public void e(x2.c cVar) {
        this.f20586d = cVar;
    }

    @Override // e3.r0
    public void g(x2.c cVar) {
        WindowInsets windowInsets = this.f20585c;
        if (windowInsets != null) {
            this.f20585c = windowInsets.replaceSystemWindowInsets(cVar.f35314a, cVar.f35315b, cVar.f35316c, cVar.f35317d);
        }
    }

    public o0(z0 z0Var) {
        super(z0Var);
        this.f20585c = z0Var.b();
    }
}
