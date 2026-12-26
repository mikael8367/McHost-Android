package pa;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends cf.v {
    @Override // cf.v
    public final q A(r rVar) {
        q qVar;
        q qVar2 = q.f29871c;
        synchronized (rVar) {
            try {
                qVar = rVar.f29880c;
                if (qVar != qVar2) {
                    rVar.f29880c = qVar2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qVar;
    }

    @Override // cf.v
    public final void K(q qVar, q qVar2) {
        qVar.f29873b = qVar2;
    }

    @Override // cf.v
    public final void L(q qVar, Thread thread) {
        qVar.f29872a = thread;
    }

    @Override // cf.v
    public final boolean f(r rVar, f fVar, f fVar2) {
        synchronized (rVar) {
            try {
                if (rVar.f29879b != fVar) {
                    return false;
                }
                rVar.f29879b = fVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.v
    public final boolean g(r rVar, Object obj, Object obj2) {
        synchronized (rVar) {
            try {
                if (rVar.f29878a != obj) {
                    return false;
                }
                rVar.f29878a = obj2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.v
    public final boolean h(r rVar, q qVar, q qVar2) {
        synchronized (rVar) {
            try {
                if (rVar.f29880c != qVar) {
                    return false;
                }
                rVar.f29880c = qVar2;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // cf.v
    public final f z(r rVar) {
        f fVar;
        f fVar2 = f.f29840d;
        synchronized (rVar) {
            try {
                fVar = rVar.f29879b;
                if (fVar != fVar2) {
                    rVar.f29879b = fVar2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }
}
