package yg;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d[] f36615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x f36618d;

    public final d c() {
        d dVarD;
        x xVar;
        synchronized (this) {
            try {
                d[] dVarArrF = this.f36615a;
                if (dVarArrF == null) {
                    dVarArrF = f();
                    this.f36615a = dVarArrF;
                } else if (this.f36616b >= dVarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(dVarArrF, dVarArrF.length * 2);
                    kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
                    this.f36615a = (d[]) objArrCopyOf;
                    dVarArrF = (d[]) objArrCopyOf;
                }
                int i4 = this.f36617c;
                do {
                    dVarD = dVarArrF[i4];
                    if (dVarD == null) {
                        dVarD = d();
                        dVarArrF[i4] = dVarD;
                    }
                    i4++;
                    if (i4 >= dVarArrF.length) {
                        i4 = 0;
                    }
                } while (!dVarD.a(this));
                this.f36617c = i4;
                this.f36616b++;
                xVar = this.f36618d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (xVar != null) {
            xVar.v(1);
        }
        return dVarD;
    }

    public abstract d d();

    public abstract d[] f();

    public final void g(d dVar) {
        x xVar;
        int i4;
        ag.c[] cVarArrB;
        synchronized (this) {
            try {
                int i10 = this.f36616b - 1;
                this.f36616b = i10;
                xVar = this.f36618d;
                if (i10 == 0) {
                    this.f36617c = 0;
                }
                kotlin.jvm.internal.m.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                cVarArrB = dVar.b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (ag.c cVar : cVarArrB) {
            if (cVar != null) {
                cVar.resumeWith(vf.r.f34459a);
            }
        }
        if (xVar != null) {
            xVar.v(-1);
        }
    }

    public final x h() {
        x xVar;
        synchronized (this) {
            xVar = this.f36618d;
            if (xVar == null) {
                int i4 = this.f36616b;
                xVar = new x(1, Integer.MAX_VALUE, wg.a.f35066b);
                xVar.e(Integer.valueOf(i4));
                this.f36618d = xVar;
            }
        }
        return xVar;
    }
}
