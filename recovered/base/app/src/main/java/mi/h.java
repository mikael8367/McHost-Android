package mi;

import cf.ii;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends ii {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f28207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f28208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f28209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p f28210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f28211i;

    public h(b0 b0Var, a aVar) {
        this.f28207e = b0Var;
        this.f28208f = aVar;
        p pVar = new p(b0Var, new x(1, 1));
        this.f28209g = pVar;
        this.f28210h = pVar;
        this.f28211i = new HashMap();
    }

    @Override // cf.ii
    public final Object J(ni.b bVar) {
        b0 b0Var = this.f28207e;
        ni.f fVar = (ni.f) bVar.c(ni.f.class);
        ni.j jVar = (ni.j) bVar.c(ni.j.class);
        p pVar = this.f28209g;
        if (fVar != null && jVar != null) {
            try {
                List list = (List) new b(b0Var, 1).z(fVar);
                if (list != null && !list.isEmpty()) {
                    b0 b0Var2 = b0.f28192b;
                    if (!(b0Var.ordinal() > 0) && list.size() > 1) {
                        throw new w("Dotted keys are not supported", new x(fVar, 0));
                    }
                    Object objZ = new c0(b0Var).z(jVar);
                    if (objZ != null) {
                        this.f28210h.k(list, objZ, new x(bVar, 0)).forEach(new f(this, 1));
                        return pVar;
                    }
                }
            } catch (w e10) {
                this.f28208f.g(e10);
            }
        }
        return pVar;
    }

    @Override // cf.ii
    public final Object b(Object obj, Object obj2) {
        p pVar = (p) obj2;
        if (((p) obj) == null) {
            return null;
        }
        return pVar;
    }

    @Override // cf.ii
    public final Object b0(ni.g gVar) {
        e eVar = new e();
        HashMap map = this.f28211i;
        map.forEach(eVar);
        map.clear();
        ni.f fVar = (ni.f) gVar.c(ni.f.class);
        a aVar = this.f28208f;
        p pVar = this.f28209g;
        if (fVar == null) {
            aVar.g(new w("Empty table key", new x(gVar, 0)));
            return pVar;
        }
        List list = (List) new b(this.f28207e, 1).z(fVar);
        if (list == null) {
            return pVar;
        }
        try {
            this.f28210h = pVar.h(list, new x(gVar, 0));
            return pVar;
        } catch (w e10) {
            aVar.g(e10);
            return pVar;
        }
    }

    @Override // cf.ii
    public final Object i() {
        return this.f28209g;
    }

    @Override // cf.ii
    public final Object v(ni.b bVar) {
        e eVar = new e();
        HashMap map = this.f28211i;
        map.forEach(eVar);
        map.clear();
        ni.f fVar = (ni.f) bVar.c(ni.f.class);
        a aVar = this.f28208f;
        p pVar = this.f28209g;
        if (fVar == null) {
            aVar.g(new w("Empty table key", new x(bVar, 0)));
            return pVar;
        }
        List list = (List) new b(this.f28207e, 1).z(fVar);
        if (list == null) {
            return pVar;
        }
        try {
            this.f28210h = pVar.i(list, new x(bVar, 0));
            return pVar;
        } catch (w e10) {
            aVar.g(e10);
            return pVar;
        }
    }
}
