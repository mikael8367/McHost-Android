package xg;

import cf.pj;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class d extends yg.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36061d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f36062e;

    public d(Iterable iterable, ag.h hVar, int i4, wg.a aVar) {
        super(hVar, i4, aVar);
        this.f36062e = iterable;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Iterable, java.lang.Object] */
    @Override // yg.e
    public Object c(wg.u uVar, ag.c cVar) {
        switch (this.f36061d) {
            case 0:
                Object objInvoke = ((cg.i) this.f36062e).invoke(uVar, cVar);
                return objInvoke == bg.a.f2840a ? objInvoke : vf.r.f34459a;
            default:
                yg.v vVar = new yg.v(uVar);
                Iterator it = this.f36062e.iterator();
                while (it.hasNext()) {
                    ug.e0.D(uVar, null, null, new qf.q0((g) it.next(), vVar, null, 25), 3);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cg.i, kg.e] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Iterable, java.lang.Object] */
    @Override // yg.e
    public yg.e d(ag.h hVar, int i4, wg.a aVar) {
        switch (this.f36061d) {
            case 0:
                return new d((kg.e) this.f36062e, hVar, i4, aVar);
            default:
                return new d((Iterable) this.f36062e, hVar, i4, aVar);
        }
    }

    @Override // yg.e
    public wg.t g(ug.c0 c0Var) {
        switch (this.f36061d) {
            case 1:
                kg.e q0Var = new qf.q0(this, (ag.c) null, 23);
                wg.a aVar = wg.a.f35065a;
                ug.d0 d0Var = ug.d0.f33522a;
                wg.t tVar = new wg.t(ug.e0.E(c0Var, this.f36622a), pj.c(this.f36623b, 4, aVar));
                tVar.W(d0Var, tVar, q0Var);
                return tVar;
            default:
                return super.g(c0Var);
        }
    }

    @Override // yg.e
    public String toString() {
        switch (this.f36061d) {
            case 0:
                return "block[" + ((cg.i) this.f36062e) + "] -> " + super.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(kg.e eVar, ag.h hVar, int i4, wg.a aVar) {
        super(hVar, i4, aVar);
        this.f36062e = (cg.i) eVar;
    }
}
