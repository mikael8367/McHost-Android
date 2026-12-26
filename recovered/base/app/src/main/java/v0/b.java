package v0;

import af.a2;
import t.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public b(int i4, k kVar) {
        kg.c a2Var;
        synchronized (m.f33947b) {
            ?? r7 = m.f33953h;
            a2Var = (kg.c) wf.m.F0(r7);
            a2Var = a2Var == null ? new a2(26, r7) : a2Var;
        }
        super(i4, kVar, null, a2Var);
    }

    @Override // v0.c
    public final c A(kg.c cVar, kg.c cVar2) {
        return (c) ((g) m.f(new q0(new a(cVar, cVar2, 0), 1)));
    }

    @Override // v0.c, v0.g
    public final void c() {
        synchronized (m.f33947b) {
            int i4 = this.f33931d;
            if (i4 >= 0) {
                m.t(i4);
                this.f33931d = -1;
            }
        }
    }

    @Override // v0.c, v0.g
    public final void k() {
        s.e();
        throw null;
    }

    @Override // v0.c, v0.g
    public final void l() {
        s.e();
        throw null;
    }

    @Override // v0.c, v0.g
    public final void m() {
        m.a();
    }

    @Override // v0.c, v0.g
    public final g t(kg.c cVar) {
        return (g) m.f(new q0(new l0.q0(cVar, 3), 1));
    }

    @Override // v0.c
    public final s v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
