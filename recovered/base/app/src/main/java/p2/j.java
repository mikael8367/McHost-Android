package p2;

import af.x2;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.v;
import l0.e1;
import l0.i1;
import l0.p;
import q1.v0;
import s1.u;
import t1.c1;
import t1.n0;
import x0.o;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f29599a = new i();

    public static final void a(kg.c cVar, o oVar, kg.c cVar2, kg.c cVar3, l0.o oVar2, int i4) {
        oVar2.X(-180024211);
        if (((i4 | (oVar2.g(oVar) ? 32 : 16) | 384 | (oVar2.i(cVar2) ? 2048 : 1024) | (oVar2.i(cVar3) ? 16384 : 8192)) & 46811) == 9362 && oVar2.E()) {
            oVar2.Q();
        } else {
            int i10 = oVar2.P;
            o oVarC = x0.a.c(oVar2, oVar);
            m2.b bVar = (m2.b) oVar2.l(c1.f32534e);
            m2.l lVar = (m2.l) oVar2.l(c1.f32539k);
            e1 e1VarO = oVar2.o();
            v vVar = (v) oVar2.l(n0.f32619d);
            f5.h hVar = (f5.h) oVar2.l(n0.f32620e);
            oVar2.W(-88752490);
            oVar2.W(2030558801);
            m mVar = new m((Context) oVar2.l(n0.f32617b), cVar, p.Q(oVar2), (u0.j) oVar2.l(u0.l.f33224a), oVar2.P, (View) oVar2.l(n0.f32621f));
            oVar2.s(false);
            oVar2.W(1886828752);
            oVar2.R(null, 125, 1, null);
            oVar2.f26379q = true;
            if (oVar2.O) {
                oVar2.n(new a2.a(mVar, 25));
            } else {
                oVar2.l0();
            }
            s1.k.f31854y.getClass();
            p.V(e1VarO, s1.j.f31846e, oVar2);
            p.V(oVarC, k.f29602d, oVar2);
            p.V(bVar, k.f29603e, oVar2);
            p.V(vVar, k.f29604f, oVar2);
            p.V(hVar, k.C, oVar2);
            p.V(lVar, k.D, oVar2);
            s1.h hVar2 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar2, i10, hVar2);
            }
            p.V(cVar3, k.f29600b, oVar2);
            p.V(cVar2, k.f29601c, oVar2);
            oVar2.s(true);
            oVar2.s(false);
            oVar2.s(false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l(cVar, oVar, cVar2, cVar3, i4, 0);
        }
    }

    public static final void b(n nVar, androidx.compose.ui.node.a aVar) {
        long j = v0.j((u) aVar.S.f6747c);
        int iQ = x2.q(c1.c.d(j));
        int iQ2 = x2.q(c1.c.e(j));
        nVar.layout(iQ, iQ2, nVar.getMeasuredWidth() + iQ, nVar.getMeasuredHeight() + iQ2);
    }

    public static final n c(androidx.compose.ui.node.a aVar) {
        n nVar = aVar.F;
        if (nVar != null) {
            return nVar;
        }
        throw new IllegalStateException("Required value was null.");
    }
}
