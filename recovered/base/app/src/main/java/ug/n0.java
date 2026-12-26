package ug;

import cf.n5;
import com.google.android.gms.internal.ads.ea1;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 extends bh.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33580c;

    public n0(int i4) {
        super(false, 0L);
        this.f33580c = i4;
    }

    public abstract ag.c e();

    public Throwable f(Object obj) {
        w wVar = obj instanceof w ? (w) obj : null;
        if (wVar != null) {
            return wVar.f33614a;
        }
        return null;
    }

    public final void j(Throwable th2) {
        e0.w(e().getContext(), new ea1("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    public abstract Object k();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ag.c cVarE = e();
            kotlin.jvm.internal.m.d(cVarE, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            zg.g gVar = (zg.g) cVarE;
            cg.c cVar = gVar.f37527e;
            Object obj = gVar.C;
            ag.h context = cVar.getContext();
            Object objN = zg.b.n(context, obj);
            i1 i1Var = null;
            j2 j2VarO = objN != zg.b.f37517d ? e0.O(cVar, context, objN) : null;
            try {
                ag.h context2 = cVar.getContext();
                Object objK = k();
                Throwable thF = f(objK);
                if (thF == null) {
                    int i4 = this.f33580c;
                    boolean z2 = true;
                    if (i4 != 1 && i4 != 2) {
                        z2 = false;
                    }
                    if (z2) {
                        i1Var = (i1) context2.get(h1.f33558a);
                    }
                }
                if (i1Var != null && !i1Var.isActive()) {
                    CancellationException cancellationException = i1Var.getCancellationException();
                    b(cancellationException);
                    cVar.resumeWith(n5.i(cancellationException));
                } else if (thF != null) {
                    cVar.resumeWith(n5.i(thF));
                } else {
                    cVar.resumeWith(g(objK));
                }
            } finally {
                if (j2VarO == null || j2VarO.Z()) {
                    zg.b.g(context, objN);
                }
            }
        } catch (l0 e10) {
            e0.w(e().getContext(), e10.f33571a);
        } catch (Throwable th2) {
            j(th2);
        }
    }

    public void b(CancellationException cancellationException) {
    }

    public Object g(Object obj) {
        return obj;
    }
}
