package ug;

import cf.hj;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends t1 implements ag.c, c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ag.h f33513c;

    public a(ag.h hVar, boolean z2) {
        super(z2);
        D((i1) hVar.get(h1.f33558a));
        this.f33513c = hVar.plus(this);
    }

    @Override // ug.t1
    public final void C(bb.m mVar) {
        e0.w(this.f33513c, mVar);
    }

    @Override // ug.t1
    public final void L(Object obj) {
        if (!(obj instanceof w)) {
            V(obj);
        } else {
            w wVar = (w) obj;
            U(wVar.f33614a, w.f33613b.get(wVar) == 1);
        }
    }

    public final void W(d0 d0Var, a aVar, kg.e eVar) {
        Object objInvoke;
        int iOrdinal = d0Var.ordinal();
        vf.r rVar = vf.r.f34459a;
        if (iOrdinal == 0) {
            try {
                zg.b.h(hj.l(hj.d(aVar, this, eVar)), rVar);
                return;
            } catch (Throwable th2) {
                th = th2;
                if (th instanceof l0) {
                    th = ((l0) th).f33571a;
                }
                resumeWith(n5.i(th));
                throw th;
            }
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                kotlin.jvm.internal.m.f(eVar, "<this>");
                hj.l(hj.d(aVar, this, eVar)).resumeWith(rVar);
                return;
            }
            if (iOrdinal != 3) {
                throw new bb.m(false);
            }
            try {
                ag.h hVar = this.f33513c;
                Object objN = zg.b.n(hVar, null);
                try {
                    if (eVar instanceof cg.a) {
                        kotlin.jvm.internal.f0.c(2, eVar);
                        objInvoke = eVar.invoke(aVar, this);
                    } else {
                        objInvoke = hj.w(eVar, aVar, this);
                    }
                    zg.b.g(hVar, objN);
                    if (objInvoke != bg.a.f2840a) {
                        resumeWith(objInvoke);
                    }
                } catch (Throwable th3) {
                    zg.b.g(hVar, objN);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                if (th instanceof l0) {
                    th = ((l0) th).f33571a;
                }
                resumeWith(n5.i(th));
            }
        }
    }

    @Override // ag.c
    public final ag.h getContext() {
        return this.f33513c;
    }

    @Override // ug.c0
    public final ag.h getCoroutineContext() {
        return this.f33513c;
    }

    @Override // ug.t1
    public final String q() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // ag.c
    public final void resumeWith(Object obj) {
        Throwable thB = vf.i.b(obj);
        if (thB != null) {
            obj = new w(thB, false);
        }
        Object objH = H(obj);
        if (objH == e0.f33535e) {
            return;
        }
        l(objH);
    }

    public void V(Object obj) {
    }

    public void U(Throwable th2, boolean z2) {
    }
}
