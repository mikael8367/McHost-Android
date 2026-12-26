package r2;

import cf.jg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends jg {
    @Override // cf.jg
    public final boolean c(g gVar, c cVar, c cVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f31257b != cVar) {
                    return false;
                }
                gVar.f31257b = cVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.jg
    public final boolean d(g gVar, Object obj, Object obj2) {
        synchronized (gVar) {
            try {
                if (gVar.f31256a != obj) {
                    return false;
                }
                gVar.f31256a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.jg
    public final boolean e(g gVar, f fVar, f fVar2) {
        synchronized (gVar) {
            try {
                if (gVar.f31258c != fVar) {
                    return false;
                }
                gVar.f31258c = fVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.jg
    public final void v(f fVar, f fVar2) {
        fVar.f31252b = fVar2;
    }

    @Override // cf.jg
    public final void w(f fVar, Thread thread) {
        fVar.f31251a = thread;
    }
}
