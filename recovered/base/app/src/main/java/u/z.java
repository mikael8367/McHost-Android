package u;

import android.graphics.Canvas;
import android.widget.EdgeEffect;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends t1.f0 implements a1.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f33190c;

    public z(d dVar) {
        this.f33190c = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        return kotlin.jvm.internal.m.a(this.f33190c, ((z) obj).f33190c);
    }

    public final int hashCode() {
        return this.f33190c.hashCode();
    }

    @Override // a1.e
    public final void i(s1.h0 h0Var) {
        boolean zG;
        h0Var.a();
        d dVar = this.f33190c;
        c1 c1Var = dVar.f33058a;
        EdgeEffect edgeEffect = dVar.f33061d;
        EdgeEffect edgeEffect2 = dVar.f33063f;
        EdgeEffect edgeEffect3 = dVar.f33060c;
        EdgeEffect edgeEffect4 = dVar.f33062e;
        EdgeEffect edgeEffect5 = dVar.f33066i;
        EdgeEffect edgeEffect6 = dVar.f33067k;
        EdgeEffect edgeEffect7 = dVar.f33065h;
        EdgeEffect edgeEffect8 = dVar.j;
        if (c1.f.e(dVar.f33072p)) {
            return;
        }
        d1.s sVarH = h0Var.f31833a.f21508b.h();
        dVar.f33068l = dVar.f33069m.h();
        Canvas canvasA = d1.e.a(sVarH);
        if (ea.z.g(edgeEffect8) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            dVar.h(h0Var, edgeEffect8, canvasA);
            edgeEffect8.finish();
        }
        if (edgeEffect4.isFinished()) {
            zG = false;
        } else {
            zG = dVar.g(h0Var, edgeEffect4, canvasA);
            ea.z.m(edgeEffect8, ea.z.g(edgeEffect4));
        }
        if (ea.z.g(edgeEffect7) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            dVar.f(h0Var, edgeEffect7, canvasA);
            edgeEffect7.finish();
        }
        if (!edgeEffect3.isFinished()) {
            int iSave = canvasA.save();
            canvasA.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, h0Var.W(c1Var.f33057b.f35253b));
            boolean zDraw = edgeEffect3.draw(canvasA);
            canvasA.restoreToCount(iSave);
            zG = zDraw || zG;
            ea.z.m(edgeEffect7, ea.z.g(edgeEffect3));
        }
        if (ea.z.g(edgeEffect6) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            dVar.g(h0Var, edgeEffect6, canvasA);
            edgeEffect6.finish();
        }
        if (!edgeEffect2.isFinished()) {
            zG = dVar.h(h0Var, edgeEffect2, canvasA) || zG;
            ea.z.m(edgeEffect6, ea.z.g(edgeEffect2));
        }
        if (ea.z.g(edgeEffect5) != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            int iSave2 = canvasA.save();
            canvasA.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, h0Var.W(c1Var.f33057b.f35253b));
            edgeEffect5.draw(canvasA);
            canvasA.restoreToCount(iSave2);
            edgeEffect5.finish();
        }
        if (!edgeEffect.isFinished()) {
            boolean z2 = dVar.f(h0Var, edgeEffect, canvasA) || zG;
            ea.z.m(edgeEffect5, ea.z.g(edgeEffect));
            zG = z2;
        }
        if (zG) {
            dVar.i();
        }
    }

    public final String toString() {
        return "DrawOverscrollModifier(overscrollEffect=" + this.f33190c + ')';
    }
}
