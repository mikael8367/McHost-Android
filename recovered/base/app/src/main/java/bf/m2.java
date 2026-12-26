package bf;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import cf.pj;
import com.unity3d.services.UnityAdsConstants;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m2 implements kg.c {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2569a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f2573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2574f;

    public /* synthetic */ m2(Context context, gf.z zVar, List list, Map map, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, xe.g gVar, zg.d dVar) {
        this.f2574f = list;
        this.C = dVar;
        this.D = context;
        this.E = zVar;
        this.F = gVar;
        this.f2570b = t0Var;
        this.f2571c = t0Var2;
        this.f2572d = t0Var3;
        this.f2573e = t0Var4;
        this.G = map;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        String str;
        switch (this.f2569a) {
            case 0:
                g3 g3Var = (g3) this.f2574f;
                l0.h2 h2Var = (l0.h2) this.C;
                p3 p3Var = (p3) this.G;
                l0.h2 h2Var2 = (l0.h2) this.D;
                l0.h2 h2Var3 = (l0.h2) this.E;
                l0.h2 h2Var4 = (l0.h2) this.F;
                y.f LazyColumn = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                y.f.a(LazyColumn, null, new t0.a(1600161883, new af.t0(1, g3Var, this.f2570b), true), 3);
                y.f.a(LazyColumn, null, a.f2322w, 3);
                if (((List) h2Var.getValue()).isEmpty()) {
                    y.f.a(LazyColumn, null, a.f2323x, 3);
                }
                List list = (List) h2Var.getValue();
                af.l lVar = new af.l(19);
                int size = list.size();
                af.x1 x1Var = new af.x1(3, lVar, list);
                af.a2 a2Var = new af.a2(3, list);
                l0.t0 t0Var = this.f2571c;
                l0.t0 t0Var2 = this.f2572d;
                LazyColumn.b(size, x1Var, a2Var, new t0.a(-632812321, new c3(list, p3Var, g3Var, t0Var, t0Var2), true));
                y.f.a(LazyColumn, null, a.f2324y, 3);
                if (((List) h2Var2.getValue()).isEmpty()) {
                    y.f.a(LazyColumn, null, a.f2325z, 3);
                }
                List list2 = (List) h2Var2.getValue();
                LazyColumn.b(list2.size(), new af.x1(4, new af.l(20), list2), new af.a2(4, list2), new t0.a(-632812321, new d3(list2, p3Var, g3Var, t0Var2, 0), true));
                l0.t0 t0Var3 = this.f2573e;
                y.f.a(LazyColumn, null, new t0.a(-69523564, new r2(0, (Object) p3Var, (Object) g3Var, (Object) t0Var3), true), 3);
                if (((Boolean) t0Var3.getValue()).booleanValue()) {
                    List list3 = (List) h2Var3.getValue();
                    str = null;
                    LazyColumn.b(list3.size(), null, new af.a2(2, list3), new t0.a(-632812321, new b3(0, list3), true));
                } else {
                    str = null;
                }
                y.f.a(LazyColumn, str, new t0.a(1745963925, new af.s0(h2Var4, g3Var, p3Var, t0Var2), true), 3);
                break;
            default:
                final List list4 = (List) this.f2574f;
                final zg.d dVar = (zg.d) this.C;
                final Context context = (Context) this.D;
                final gf.z zVar = (gf.z) this.E;
                final xe.g gVar = (xe.g) this.F;
                final Map map = (Map) this.G;
                y.f LazyColumn2 = (y.f) obj;
                kotlin.jvm.internal.m.f(LazyColumn2, "$this$LazyColumn");
                int size2 = list4.size();
                final l0.t0 t0Var4 = this.f2570b;
                final l0.t0 t0Var5 = this.f2571c;
                final l0.t0 t0Var6 = this.f2572d;
                final l0.t0 t0Var7 = this.f2573e;
                LazyColumn2.b(size2, null, y.p.f36313c, new t0.a(169301860, new kg.g() { // from class: lf.y3
                    @Override // kg.g
                    public final Object f(Object obj2, Object obj3, Object obj4, Object obj5) throws Throwable {
                        y.c items = (y.c) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        l0.o oVar = (l0.o) obj4;
                        int iIntValue2 = ((Integer) obj5).intValue();
                        kotlin.jvm.internal.m.f(items, "$this$items");
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= oVar.e(iIntValue) ? 32 : 16;
                        }
                        if ((iIntValue2 & 145) == 144 && oVar.E()) {
                            oVar.Q();
                        } else {
                            cf.q3 q3Var = (cf.q3) list4.get(iIntValue);
                            d1.m0 m0VarA = of.h0.a(12);
                            long j = of.k.f28724a;
                            u.n nVarB = pj.b(1, of.k.f28727d);
                            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                            oVar.W(-1224400529);
                            zg.d dVar2 = dVar;
                            boolean zI = oVar.i(dVar2);
                            Context context2 = context;
                            boolean zI2 = zI | oVar.i(context2) | oVar.g(q3Var);
                            gf.z zVar2 = zVar;
                            boolean zI3 = zI2 | oVar.i(zVar2);
                            xe.g gVar2 = gVar;
                            boolean zG = zI3 | oVar.g(gVar2);
                            Object objM = oVar.M();
                            if (zG || objM == l0.k.f26310a) {
                                z3 z3Var = new z3(dVar2, t0Var4, t0Var5, t0Var6, t0Var7, context2, q3Var, zVar2, gVar2);
                                oVar.i0(z3Var);
                                objM = z3Var;
                            }
                            oVar.s(false);
                            j0.k6.a(androidx.compose.foundation.a.f(fillElement, false, null, null, (kg.a) objM, 7), m0VarA, j, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, nVarB, t0.f.b(oVar, -1748649111, new af.x0(19, q3Var, map, context2)), oVar, 14156160, 56);
                        }
                        return vf.r.f34459a;
                    }
                }, true));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ m2(g3 g3Var, l0.t0 t0Var, l0.t0 t0Var2, p3 p3Var, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, l0.t0 t0Var7, l0.t0 t0Var8) {
        this.f2574f = g3Var;
        this.f2570b = t0Var;
        this.C = t0Var2;
        this.G = p3Var;
        this.f2571c = t0Var3;
        this.f2572d = t0Var4;
        this.D = t0Var5;
        this.f2573e = t0Var6;
        this.E = t0Var7;
        this.F = t0Var8;
    }
}
