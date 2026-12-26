package h6;

import hb.v;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.m;
import ph.f0;
import ph.h0;
import ph.n;
import ph.t;
import ph.y;
import wf.k;
import wf.q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f23115b;

    public c(n delegate) {
        m.f(delegate, "delegate");
        this.f23115b = delegate;
    }

    @Override // ph.n
    public final f0 a(y file) {
        m.f(file, "file");
        return this.f23115b.a(file);
    }

    @Override // ph.n
    public final void b(y source, y target) {
        m.f(source, "source");
        m.f(target, "target");
        this.f23115b.b(source, target);
    }

    @Override // ph.n
    public final void c(y yVar) {
        this.f23115b.c(yVar);
    }

    @Override // ph.n
    public final void d(y path) {
        m.f(path, "path");
        this.f23115b.d(path);
    }

    @Override // ph.n
    public final List g(y yVar) {
        List<y> listG = this.f23115b.g(yVar);
        ArrayList arrayList = new ArrayList();
        for (y path : listG) {
            m.f(path, "path");
            arrayList.add(path);
        }
        q.W(arrayList);
        return arrayList;
    }

    @Override // ph.n
    public final v i(y path) {
        m.f(path, "path");
        v vVarI = this.f23115b.i(path);
        if (vVarI == null) {
            return null;
        }
        y yVar = (y) vVarI.f23348d;
        if (yVar == null) {
            return vVarI;
        }
        boolean z2 = vVarI.f23346b;
        boolean z8 = vVarI.f23347c;
        Long l10 = (Long) vVarI.f23349e;
        Long l11 = (Long) vVarI.f23350f;
        Long l12 = (Long) vVarI.f23351g;
        Long l13 = (Long) vVarI.f23352h;
        Map extras = (Map) vVarI.f23353i;
        m.f(extras, "extras");
        return new v(z2, z8, yVar, l10, l11, l12, l13, extras);
    }

    @Override // ph.n
    public final t j(y yVar) {
        return this.f23115b.j(yVar);
    }

    @Override // ph.n
    public final f0 k(y yVar) {
        y yVarB = yVar.b();
        n nVar = this.f23115b;
        if (yVarB != null) {
            k<y> kVar = new k();
            while (yVarB != null && !f(yVarB)) {
                kVar.addFirst(yVarB);
                yVarB = yVarB.b();
            }
            for (y dir : kVar) {
                m.f(dir, "dir");
                nVar.c(dir);
            }
        }
        return nVar.k(yVar);
    }

    @Override // ph.n
    public final h0 l(y file) {
        m.f(file, "file");
        return this.f23115b.l(file);
    }

    public final String toString() {
        return d0.a(c.class).c() + '(' + this.f23115b + ')';
    }
}
