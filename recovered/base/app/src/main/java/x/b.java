package x;

import android.view.View;
import java.util.WeakHashMap;
import v.a2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35130a;

    public /* synthetic */ b(int i4) {
        this.f35130a = i4;
    }

    public static final a b(int i4, String str) {
        WeakHashMap weakHashMap = i1.f35183v;
        return new a(i4, str);
    }

    public static final g1 d(int i4, String str) {
        WeakHashMap weakHashMap = i1.f35183v;
        return new g1(new k0(0, 0, 0, 0), str);
    }

    public static i1 e(l0.o oVar) throws Throwable {
        i1 i1Var;
        oVar.W(-1366542614);
        View view = (View) oVar.l(t1.n0.f32621f);
        WeakHashMap weakHashMap = i1.f35183v;
        synchronized (weakHashMap) {
            try {
                Object i1Var2 = weakHashMap.get(view);
                if (i1Var2 == null) {
                    i1Var2 = new i1(view);
                    weakHashMap.put(view, i1Var2);
                }
                i1Var = (i1) i1Var2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        l0.p.e(i1Var, new a2(4, i1Var, view), oVar);
        oVar.s(false);
        return i1Var;
    }

    @Override // x.g
    public void c(q1.j0 j0Var, int i4, int[] iArr, int[] iArr2) {
        switch (this.f35130a) {
            case 0:
                i.c(i4, iArr, iArr2, false);
                break;
            default:
                i.b(iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.f35130a) {
            case 0:
                return "Arrangement#Bottom";
            case 1:
                return "Arrangement#Top";
            default:
                return super.toString();
        }
    }
}
