package j0;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p3 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Serializable f24457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f24458f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p3(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, Object obj5, int i4) {
        super(1);
        this.f24453a = i4;
        this.f24454b = obj;
        this.f24455c = obj2;
        this.f24456d = obj3;
        this.f24457e = serializable;
        this.f24458f = obj4;
        this.C = obj5;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = this.f24453a;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = this.C;
        Object obj3 = this.f24458f;
        Serializable serializable = this.f24457e;
        Object obj4 = this.f24456d;
        Object obj5 = this.f24455c;
        Object obj6 = this.f24454b;
        switch (i4) {
            case 0:
                y1.j jVar = (y1.j) obj;
                f5 f5Var = (f5) obj6;
                String str = (String) obj4;
                String str2 = (String) serializable;
                zg.d dVar = (zg.d) obj2;
                d0.r rVar2 = new d0.r(3, (kg.a) obj3);
                qg.p[] pVarArr = y1.s.f36466a;
                jVar.d(y1.i.f36415s, new y1.a((String) obj5, rVar2));
                g5 g5Var = (g5) ((l0.a1) f5Var.f24123b.f6492f).getValue();
                g5 g5Var2 = g5.f24161c;
                if (g5Var == g5Var2) {
                    jVar.d(y1.i.f36413q, new y1.a(str, new a0.m(1, f5Var, dVar, f5Var)));
                } else if (f5Var.f24123b.d().f24761a.containsKey(g5Var2)) {
                    jVar.d(y1.i.f36414r, new y1.a(str2, new a0.g(12, f5Var, dVar)));
                }
                break;
            default:
                q1.p0 p0Var = (q1.p0) obj;
                q1.q0[] q0VarArr = (q1.q0[]) obj6;
                List list = (List) obj5;
                q1.j0 j0Var = (q1.j0) obj4;
                kotlin.jvm.internal.a0 a0Var = (kotlin.jvm.internal.a0) serializable;
                kotlin.jvm.internal.a0 a0Var2 = (kotlin.jvm.internal.a0) obj3;
                x.p pVar = (x.p) obj2;
                int length = q0VarArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i10;
                    q1.q0 q0Var = q0VarArr[i12];
                    kotlin.jvm.internal.m.d(q0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    x.n.b(p0Var, q0Var, (q1.g0) list.get(i11), j0Var.getLayoutDirection(), a0Var.f26120a, a0Var2.f26120a, pVar.f35236a);
                    i10 = i12 + 1;
                    i11++;
                }
                break;
        }
        return rVar;
    }
}
