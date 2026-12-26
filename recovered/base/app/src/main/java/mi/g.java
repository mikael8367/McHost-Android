package mi;

import cf.ii;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends ii {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f28204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f28205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f28206g = new HashMap();

    public g(b0 b0Var, x xVar) {
        this.f28204e = b0Var;
        this.f28205f = new p(b0Var, xVar);
    }

    @Override // cf.ii
    public final Object J(ni.b bVar) {
        Object objZ;
        ni.f fVar = (ni.f) bVar.c(ni.f.class);
        ni.j jVar = (ni.j) bVar.c(ni.j.class);
        p pVar = this.f28205f;
        if (fVar != null && jVar != null) {
            b0 b0Var = this.f28204e;
            List list = (List) new b(b0Var, 1).z(fVar);
            if (list != null && !list.isEmpty() && (objZ = new c0(b0Var).z(jVar)) != null) {
                pVar.k(list, objZ, new x(bVar, 0)).forEach(new f(this, 0));
            }
        }
        return pVar;
    }

    @Override // cf.ii
    public final Object b(Object obj, Object obj2) {
        return this.f28205f;
    }

    @Override // cf.ii
    public final Object i() {
        return this.f28205f;
    }
}
