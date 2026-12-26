package e3;

import cf.pc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f20590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x2.c[] f20591b;

    public r0() {
        this(new z0());
    }

    public final void a() {
        x2.c[] cVarArr = this.f20591b;
        if (cVarArr != null) {
            x2.c cVarF = cVarArr[0];
            x2.c cVarF2 = cVarArr[1];
            z0 z0Var = this.f20590a;
            if (cVarF2 == null) {
                cVarF2 = z0Var.f20619a.f(2);
            }
            if (cVarF == null) {
                cVarF = z0Var.f20619a.f(1);
            }
            g(x2.c.a(cVarF, cVarF2));
            x2.c cVar = this.f20591b[pc.k(16)];
            if (cVar != null) {
                f(cVar);
            }
            x2.c cVar2 = this.f20591b[pc.k(32)];
            if (cVar2 != null) {
                d(cVar2);
            }
            x2.c cVar3 = this.f20591b[pc.k(64)];
            if (cVar3 != null) {
                h(cVar3);
            }
        }
    }

    public abstract z0 b();

    public void c(int i4, x2.c cVar) {
        if (this.f20591b == null) {
            this.f20591b = new x2.c[9];
        }
        for (int i10 = 1; i10 <= 256; i10 <<= 1) {
            if ((i4 & i10) != 0) {
                this.f20591b[pc.k(i10)] = cVar;
            }
        }
    }

    public abstract void e(x2.c cVar);

    public abstract void g(x2.c cVar);

    public r0(z0 z0Var) {
        this.f20590a = z0Var;
    }

    public void d(x2.c cVar) {
    }

    public void f(x2.c cVar) {
    }

    public void h(x2.c cVar) {
    }
}
