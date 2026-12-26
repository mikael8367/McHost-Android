package bf;

import java.util.List;
import java.util.Set;
import lf.g4;
import qf.q4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o2 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2624e;

    public /* synthetic */ o2(Object obj, boolean z2, Object obj2, Object obj3, int i4, int i10) {
        this.f2620a = i10;
        this.f2622c = obj;
        this.f2621b = z2;
        this.f2623d = obj2;
        this.f2624e = obj3;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f2620a) {
            case 0:
                kg.e eVar = (kg.e) this.f2622c;
                l0.t0 t0Var = (l0.t0) this.f2623d;
                l0.t0 t0Var2 = (l0.t0) this.f2624e;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-1746271574);
                    boolean zG = oVar.g(eVar);
                    Object objM = oVar.M();
                    if (zG || objM == l0.k.f26310a) {
                        objM = new af.r0(eVar, t0Var, t0Var2, 10);
                        oVar.i0(objM);
                    }
                    kg.a aVar = (kg.a) objM;
                    oVar.s(false);
                    Set values = (Set) t0Var.getValue();
                    kotlin.jvm.internal.m.f(values, "values");
                    of.f0.o(aVar, null, !values.contains(g2.f2453e) || values.contains(g2.f2452d), null, null, null, null, t0.f.b(oVar, -1513484725, new u2(0, this.f2621b)), oVar, 805306368, 506);
                }
                return vf.r.f34459a;
            case 1:
                ((Integer) obj2).getClass();
                a.g((Set) this.f2623d, this.f2621b, (kg.a) this.f2624e, (kg.e) this.f2622c, (l0.o) obj, l0.p.X(385));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ef.p1.b((qf.d3) this.f2622c, (Integer) this.f2623d, this.f2621b, (kg.a) this.f2624e, (l0.o) obj, l0.p.X(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                kf.h0.q((q4) this.f2622c, this.f2621b, (kg.a) this.f2623d, (kg.c) this.f2624e, (l0.o) obj, l0.p.X(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                lf.n0.b((String) this.f2622c, this.f2621b, (String) this.f2623d, (kg.a) this.f2624e, (l0.o) obj, l0.p.X(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                lf.x.f0((xe.g) this.f2622c, this.f2621b, (kg.a) this.f2623d, (gf.u) this.f2624e, (l0.o) obj, l0.p.X(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                lf.x.l0((String) this.f2622c, (String) this.f2623d, (String) this.f2624e, this.f2621b, (l0.o) obj, l0.p.X(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                g4.a((List) this.f2622c, this.f2621b, (kg.a) this.f2623d, (kg.c) this.f2624e, (l0.o) obj, l0.p.X(1));
                break;
            default:
                ((Integer) obj2).getClass();
                lf.x.A((String) this.f2622c, this.f2621b, (kg.a) this.f2623d, (kg.a) this.f2624e, (l0.o) obj, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ o2(String str, String str2, String str3, boolean z2, int i4) {
        this.f2620a = 6;
        this.f2622c = str;
        this.f2623d = str2;
        this.f2624e = str3;
        this.f2621b = z2;
    }

    public /* synthetic */ o2(Set set, boolean z2, kg.a aVar, kg.e eVar, int i4) {
        this.f2620a = 1;
        this.f2623d = set;
        this.f2621b = z2;
        this.f2624e = aVar;
        this.f2622c = eVar;
    }

    public /* synthetic */ o2(kg.e eVar, l0.t0 t0Var, l0.t0 t0Var2, boolean z2) {
        this.f2620a = 0;
        this.f2622c = eVar;
        this.f2623d = t0Var;
        this.f2624e = t0Var2;
        this.f2621b = z2;
    }

    public /* synthetic */ o2(qf.d3 d3Var, Integer num, boolean z2, kg.a aVar, int i4) {
        this.f2620a = 2;
        this.f2622c = d3Var;
        this.f2623d = num;
        this.f2621b = z2;
        this.f2624e = aVar;
    }
}
