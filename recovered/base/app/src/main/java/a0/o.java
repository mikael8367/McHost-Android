package a0;

import android.graphics.Rect;
import android.view.View;
import q1.r;
import q1.v0;
import t1.n0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f39a;

    public o(a aVar) {
        this.f39a = aVar;
    }

    @Override // a0.d
    public final Object h0(r rVar, kg.a aVar, cg.c cVar) {
        View view = (View) s1.f.p(this.f39a, n0.f32621f);
        long j = v0.j(rVar);
        c1.d dVar = (c1.d) aVar.invoke();
        c1.d dVarG = dVar != null ? dVar.g(j) : null;
        if (dVarG != null) {
            view.requestRectangleOnScreen(new Rect((int) dVarG.f2942a, (int) dVarG.f2943b, (int) dVarG.f2944c, (int) dVarG.f2945d), false);
        }
        return vf.r.f34459a;
    }
}
