package dd;

import android.content.Context;
import android.widget.Toast;
import t1.o1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 implements xg.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19527b;

    public /* synthetic */ a1(Object obj, int i4) {
        this.f19526a = i4;
        this.f19527b = obj;
    }

    @Override // xg.h
    public final Object emit(Object obj, ag.c cVar) {
        Object objE;
        switch (this.f19526a) {
            case 0:
                i0 i0Var = (i0) obj;
                f1 f1Var = (f1) this.f19527b;
                kotlin.jvm.internal.m.f(i0Var, "<set-?>");
                f1Var.f19588h = i0Var;
                if (f1Var.j) {
                    f1Var.j = false;
                    f1Var.c();
                }
                Object objA = f1.a(f1Var, i0Var.f19628a.f19654a, c1.f19542a, cVar);
                return objA == bg.a.f2840a ? objA : vf.r.f34459a;
            case 1:
                ((o1) this.f19527b).f32631a.i(((Number) obj).floatValue());
                return vf.r.f34459a;
            case 2:
                Toast.makeText((Context) this.f19527b, (String) obj, 1).show();
                return vf.r.f34459a;
            default:
                w3.x xVar = (w3.x) this.f19527b;
                return ((xVar.f34701h.b() instanceof w3.h0) || (objE = w3.x.e(xVar, true, cVar)) != bg.a.f2840a) ? vf.r.f34459a : objE;
        }
    }
}
