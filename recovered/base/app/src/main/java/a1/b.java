package a1;

import cf.e1;
import kotlin.jvm.internal.m;
import m2.l;
import q5.j;
import s1.h0;
import s1.o;
import s1.x0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements x0, a, o {
    public final c J;
    public boolean K;
    public kg.c L;

    public b(c cVar, kg.c cVar2) {
        this.J = cVar;
        this.L = cVar2;
        cVar.f40a = this;
    }

    @Override // s1.o
    public final void L() {
        z0();
    }

    @Override // a1.a
    public final m2.b b() {
        return s1.f.A(this).N;
    }

    @Override // s1.x0
    public final void b0() {
        z0();
    }

    @Override // a1.a
    public final long f() {
        return e1.K(s1.f.z(this, 128).f30210c);
    }

    @Override // a1.a
    public final l getLayoutDirection() {
        return s1.f.A(this).O;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // s1.o
    public final void i(h0 h0Var) {
        boolean z2 = this.K;
        c cVar = this.J;
        if (!z2) {
            cVar.f41b = null;
            s1.f.y(this, new a0.g(1, this, cVar));
            if (cVar.f41b == null) {
                throw new IllegalStateException("DrawResult not defined, did you forget to call onDraw?");
            }
            this.K = true;
        }
        j jVar = cVar.f41b;
        m.c(jVar);
        ((kotlin.jvm.internal.n) jVar.f30337b).invoke(h0Var);
    }

    public final void z0() {
        this.K = false;
        this.J.f41b = null;
        s1.f.t(this);
    }
}
