package zg;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import ug.d2;
import ug.e0;
import ug.l0;
import ug.n0;
import ug.y;
import ug.z0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends n0 implements cg.d, ag.c {
    public static final /* synthetic */ AtomicReferenceFieldUpdater D = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation$volatile");
    public final Object C;
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f37526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final cg.c f37527e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f37528f;

    public g(y yVar, cg.c cVar) {
        super(-1);
        this.f37526d = yVar;
        this.f37527e = cVar;
        this.f37528f = b.f37515b;
        this.C = b.m(cVar.getContext());
    }

    @Override // cg.d
    public final cg.d getCallerFrame() {
        return this.f37527e;
    }

    @Override // ag.c
    public final ag.h getContext() {
        return this.f37527e.getContext();
    }

    @Override // ug.n0
    public final Object k() {
        Object obj = this.f37528f;
        this.f37528f = b.f37515b;
        return obj;
    }

    @Override // ag.c
    public final void resumeWith(Object obj) throws l0 {
        Throwable thB = vf.i.b(obj);
        Object wVar = thB == null ? obj : new ug.w(thB, false);
        cg.c cVar = this.f37527e;
        ag.h context = cVar.getContext();
        y yVar = this.f37526d;
        if (b.j(yVar, context)) {
            this.f37528f = wVar;
            this.f33580c = 0;
            b.i(yVar, cVar.getContext(), this);
            return;
        }
        z0 z0VarA = d2.a();
        if (z0VarA.f33626b >= 4294967296L) {
            this.f37528f = wVar;
            this.f33580c = 0;
            z0VarA.q0(this);
            return;
        }
        z0VarA.s0(true);
        try {
            ag.h context2 = cVar.getContext();
            Object objN = b.n(context2, this.C);
            try {
                cVar.resumeWith(obj);
                b.g(context2, objN);
                while (z0VarA.u0()) {
                }
            } catch (Throwable th2) {
                b.g(context2, objN);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                j(th3);
            } finally {
                z0VarA.p0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f37526d + ", " + e0.L(this.f37527e) + ']';
    }

    @Override // ug.n0
    public final ag.c e() {
        return this;
    }
}
