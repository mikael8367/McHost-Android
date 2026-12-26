package lf;

import java.io.File;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d0 implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26817a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f26820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.z0 f26821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f26822f;

    public /* synthetic */ d0(File file, kg.a aVar, zg.d dVar, gf.i iVar, l0.t0 t0Var, j0.y5 y5Var, l0.t0 t0Var2) {
        this.f26818b = file;
        this.f26819c = aVar;
        this.f26820d = dVar;
        this.f26821e = iVar;
        this.f26822f = t0Var;
        this.D = y5Var;
        this.C = t0Var2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f26817a;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.D;
        Object obj4 = this.C;
        Object obj5 = this.f26822f;
        androidx.lifecycle.z0 z0Var = this.f26821e;
        Object obj6 = this.f26820d;
        Object obj7 = this.f26819c;
        Object obj8 = this.f26818b;
        switch (i4) {
            case 0:
                File file = (File) obj8;
                kg.a aVar = (kg.a) obj7;
                zg.d dVar = (zg.d) obj6;
                gf.i iVar = (gf.i) z0Var;
                l0.t0 t0Var = (l0.t0) obj5;
                j0.y5 y5Var = (j0.y5) obj3;
                l0.t0 t0Var2 = (l0.t0) obj4;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    t0.a aVarB = t0.f.b(oVar, -247823288, new e0(file, 0));
                    t0.a aVarB2 = t0.f.b(oVar, -495791482, new af.y0(16, aVar));
                    t0.a aVarB3 = t0.f.b(oVar, 1449970429, new f0(iVar, y5Var, file, t0Var, t0Var2, dVar));
                    long j = of.k.f28725b;
                    oVar.W(1896017784);
                    long j10 = d1.u.f19349g;
                    j0.i1 i1Var = (j0.i1) oVar.l(j0.k1.f24278a);
                    j0.b7 b7Var = i1Var.R;
                    if (b7Var == null) {
                        int i10 = k0.z.f25413a;
                        b7Var = new j0.b7(j0.k1.c(i1Var, 35), d1.u.d(j0.k1.c(i1Var, 35), i1Var.f24215p) ? j0.k1.e(i1Var, k0.a0.f25174e) : j0.k1.c(i1Var, 35), j0.k1.c(i1Var, k0.z.f25414b), j0.k1.c(i1Var, k0.z.f25413a), j0.k1.c(i1Var, k0.z.f25415c));
                        i1Var.R = b7Var;
                    }
                    j0.b7 b7VarA = b7Var.a(j, j10, j10, j10, j10);
                    oVar.s(false);
                    j0.i0.a(aVarB, null, aVarB2, aVarB3, null, b7VarA, oVar, 3462);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                x6.y((String) obj8, (List) obj7, (kg.c) obj6, (gf.z) z0Var, (kg.c) obj5, (Map) obj4, (kg.c) obj3, (l0.o) obj, l0.p.X(24577));
                break;
        }
        return rVar;
    }

    public /* synthetic */ d0(String str, List list, kg.c cVar, gf.z zVar, kg.c cVar2, Map map, kg.c cVar3, int i4) {
        this.f26818b = str;
        this.f26819c = list;
        this.f26820d = cVar;
        this.f26821e = zVar;
        this.f26822f = cVar2;
        this.C = map;
        this.D = cVar3;
    }
}
