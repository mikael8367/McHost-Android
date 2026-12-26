package q1;

import cf.c1;
import cf.e1;
import cf.l3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f30210c = e1.a(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f30211d = s0.f30216a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f30212e;

    public q0() {
        int i4 = m2.i.f28111c;
        this.f30212e = m2.i.f28110b;
    }

    public Object F() {
        return null;
    }

    public abstract int T(n nVar);

    public int X() {
        return (int) (this.f30210c & 4294967295L);
    }

    public int a0() {
        return (int) (this.f30210c >> 32);
    }

    public final void b0() {
        this.f30208a = l3.n((int) (this.f30210c >> 32), m2.a.j(this.f30211d), m2.a.h(this.f30211d));
        int iN = l3.n((int) (this.f30210c & 4294967295L), m2.a.i(this.f30211d), m2.a.g(this.f30211d));
        this.f30209b = iN;
        int i4 = this.f30208a;
        long j = this.f30210c;
        this.f30212e = c1.a((i4 - ((int) (j >> 32))) / 2, (iN - ((int) (j & 4294967295L))) / 2);
    }

    public abstract void c0(long j, float f10, kg.c cVar);

    public final void f0(long j) {
        if (m2.k.a(this.f30210c, j)) {
            return;
        }
        this.f30210c = j;
        b0();
    }

    public final void g0(long j) {
        if (m2.a.b(this.f30211d, j)) {
            return;
        }
        this.f30211d = j;
        b0();
    }
}
