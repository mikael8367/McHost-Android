package cg;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.m;
import ug.y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends a {
    private final ag.h _context;
    private transient ag.c intercepted;

    public c(ag.c cVar, ag.h hVar) {
        super(cVar);
        this._context = hVar;
    }

    @Override // ag.c
    public ag.h getContext() {
        ag.h hVar = this._context;
        m.c(hVar);
        return hVar;
    }

    public final ag.c intercepted() {
        ag.c cVar = this.intercepted;
        if (cVar != null) {
            return cVar;
        }
        ag.e eVar = (ag.e) getContext().get(ag.d.f964a);
        ag.c gVar = eVar != null ? new zg.g((y) eVar, this) : this;
        this.intercepted = gVar;
        return gVar;
    }

    @Override // cg.a
    public void releaseIntercepted() {
        ag.c cVar = this.intercepted;
        if (cVar != null && cVar != this) {
            ag.f fVar = getContext().get(ag.d.f964a);
            m.c(fVar);
            zg.g gVar = (zg.g) cVar;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zg.g.D;
            while (atomicReferenceFieldUpdater.get(gVar) == zg.b.f37516c) {
            }
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            ug.m mVar = obj instanceof ug.m ? (ug.m) obj : null;
            if (mVar != null) {
                mVar.o();
            }
        }
        this.intercepted = b.f5467a;
    }

    public c(ag.c cVar) {
        this(cVar, cVar != null ? cVar.getContext() : null);
    }
}
