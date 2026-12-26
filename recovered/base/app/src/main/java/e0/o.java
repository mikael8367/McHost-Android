package e0;

import a2.b0;
import a2.x;
import a2.y;
import cf.e1;
import d1.u;
import java.util.List;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f20430b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(p pVar, int i4) {
        super(1);
        this.f20429a = i4;
        this.f20430b = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d5  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        m2.b bVar;
        y yVar;
        switch (this.f20429a) {
            case 0:
                List list = (List) obj;
                p pVar = this.f20430b;
                e eVarZ0 = pVar.z0();
                b0 b0VarE = b0.e(pVar.K, u.f19349g, 0L, null, null, 0L, 0, 0L, 16777214);
                m2.l lVar = eVarZ0.f20399o;
                y yVar2 = null;
                if (lVar == null || (bVar = eVarZ0.f20394i) == null) {
                    yVar = null;
                } else {
                    a2.g gVar = new a2.g(6, eVarZ0.f20386a, null);
                    if (eVarZ0.j == null || eVarZ0.f20398n == null) {
                        yVar = null;
                    } else {
                        long jA = m2.a.a(eVarZ0.f20400p, 0, 0, 0, 0, 10);
                        int i4 = eVarZ0.f20391f;
                        boolean z2 = eVarZ0.f20390e;
                        int i10 = eVarZ0.f20389d;
                        f2.h hVar = eVarZ0.f20388c;
                        t tVar = t.f35060a;
                        yVar = new y(new x(gVar, b0VarE, tVar, i4, z2, i10, bVar, lVar, hVar, jA), new a2.l(new we.d(gVar, b0VarE, tVar, bVar, hVar), jA, eVarZ0.f20391f, eVarZ0.f20389d == 2), eVarZ0.f20396l);
                    }
                }
                if (yVar != null) {
                    list.add(yVar);
                    yVar2 = yVar;
                }
                return Boolean.valueOf(yVar2 != null);
            case 1:
                String str = ((a2.g) obj).f79a;
                p pVar2 = this.f20430b;
                n nVarB0 = pVar2.B0();
                if (nVarB0 == null) {
                    n nVar = new n(pVar2.J, str);
                    e eVar = new e(str, pVar2.K, pVar2.L, pVar2.M, pVar2.N, pVar2.O, pVar2.P);
                    eVar.c(pVar2.z0().f20394i);
                    nVar.f20428d = eVar;
                    pVar2.T.setValue(nVar);
                } else if (!kotlin.jvm.internal.m.a(str, nVarB0.f20426b)) {
                    nVarB0.f20426b = str;
                    e eVar2 = nVarB0.f20428d;
                    if (eVar2 != null) {
                        b0 b0Var = pVar2.K;
                        f2.h hVar2 = pVar2.L;
                        int i11 = pVar2.M;
                        boolean z8 = pVar2.N;
                        int i12 = pVar2.O;
                        int i13 = pVar2.P;
                        eVar2.f20386a = str;
                        eVar2.f20387b = b0Var;
                        eVar2.f20388c = hVar2;
                        eVar2.f20389d = i11;
                        eVar2.f20390e = z8;
                        eVar2.f20391f = i12;
                        eVar2.f20392g = i13;
                        eVar2.j = null;
                        eVar2.f20398n = null;
                        eVar2.f20399o = null;
                        eVar2.f20401q = -1;
                        eVar2.f20402r = -1;
                        eVar2.f20400p = kj.d.j(0, 0);
                        eVar2.f20396l = e1.a(0, 0);
                        eVar2.f20395k = false;
                    }
                }
                s1.f.v(pVar2);
                return Boolean.TRUE;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                p pVar3 = this.f20430b;
                if (pVar3.B0() == null) {
                    return Boolean.FALSE;
                }
                n nVarB1 = pVar3.B0();
                if (nVarB1 != null) {
                    nVarB1.f20427c = zBooleanValue;
                }
                s1.f.v(pVar3);
                s1.f.u(pVar3);
                s1.f.t(pVar3);
                return Boolean.TRUE;
        }
    }
}
