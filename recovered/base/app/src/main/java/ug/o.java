package ug;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f33584f;

    public /* synthetic */ o(m mVar, int i4) {
        this.f33583e = i4;
        this.f33584f = mVar;
    }

    @Override // ug.l1
    public final boolean j() {
        switch (this.f33583e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // ug.l1
    public final void k(Throwable th2) {
        switch (this.f33583e) {
            case 0:
                t1 t1VarI = i();
                m mVar = this.f33584f;
                Throwable thQ = mVar.q(t1VarI);
                if (mVar.w()) {
                    zg.g gVar = (zg.g) mVar.f33574d;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = zg.g.D;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(gVar);
                        ea.r rVar = zg.b.f37516c;
                        if (kotlin.jvm.internal.m.a(obj, rVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, rVar, thQ)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != rVar) {
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (true) {
                                if (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                                    if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                                    }
                                }
                            }
                        }
                    }
                }
                mVar.h(thQ);
                if (!mVar.w()) {
                    mVar.o();
                }
                break;
            default:
                this.f33584f.resumeWith(vf.r.f34459a);
                break;
        }
    }
}
