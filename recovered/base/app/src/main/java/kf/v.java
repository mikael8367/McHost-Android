package kf;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import java.util.List;
import l0.e1;
import l0.r1;
import q1.v0;
import x.a1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26058a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.l f26059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.l f26060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f26061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.c f26062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f26063f;

    public /* synthetic */ v(xe.l lVar, xe.l lVar2, List list, kg.c cVar, boolean z2) {
        this.f26059b = lVar;
        this.f26060c = lVar2;
        this.f26061d = list;
        this.f26062e = cVar;
        this.f26063f = z2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        Object objI;
        int i4 = this.f26058a;
        xe.l lVar = this.f26059b;
        xe.l lVar2 = this.f26060c;
        List list = this.f26061d;
        kg.c cVar = this.f26062e;
        switch (i4) {
            case 0:
                boolean z2 = this.f26063f;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar.E()) {
                    float f10 = 8;
                    x0.o oVarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.layout.c.f1153a, 16, 10, 12, f10);
                    x0.f fVar = x0.b.F;
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(f10);
                    oVar.W(693286680);
                    q1.h0 h0VarA = a1.a(fVar2, fVar, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = v0.h(oVarM);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar);
                    }
                    l.c.s(0, aVarH, new r1(oVar), oVar, 2058660585);
                    of.l.g(null, 32, oVar, 48);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_cd922d961c);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "McHost";
                        }
                    } else {
                        str = "McHost";
                    }
                    a2.b0 b0Var = of.j0.f28722d;
                    long j = of.k.f28742t;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    a7.b(str, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar, 384, 1575984, 55288);
                    h0.z(lVar, lVar2, list, cVar, oVar, 0);
                    hf.a.a(0, oVar, z2);
                    oVar.s(false);
                    oVar.s(true);
                    oVar.s(false);
                    oVar.s(false);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            default:
                ((Integer) obj2).getClass();
                h0.y(lVar, lVar2, list, cVar, this.f26063f, (l0.o) obj, l0.p.X(1));
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ v(xe.l lVar, xe.l lVar2, List list, kg.c cVar, boolean z2, int i4) {
        this.f26059b = lVar;
        this.f26060c = lVar2;
        this.f26061d = list;
        this.f26062e = cVar;
        this.f26063f = z2;
    }
}
