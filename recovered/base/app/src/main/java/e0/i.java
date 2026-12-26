package e0;

import bf.e3;
import d0.h1;
import f0.b1;
import f0.d1;
import f0.e1;
import f0.t;
import f0.u;
import f0.z;
import q1.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f20411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f20412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f20413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f20414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f20415e;

    public i(g gVar, b1 b1Var, long j) {
        this.f20413c = gVar;
        this.f20414d = b1Var;
        this.f20415e = j;
        long j10 = c1.c.f2936b;
        this.f20411a = j10;
        this.f20412b = j10;
    }

    @Override // d0.h1
    public final void a(long j) {
        r rVar = (r) this.f20413c.invoke();
        b1 b1Var = this.f20414d;
        if (rVar != null) {
            if (!rVar.i()) {
                return;
            }
            t tVar = u.f21451e;
            e3 e3Var = ((d1) b1Var).f21286f;
            if (e3Var != null) {
                e3Var.f(Boolean.TRUE, rVar, new c1.c(j), tVar);
            }
            this.f20411a = j;
        }
        if (e1.a(b1Var, this.f20415e)) {
            this.f20412b = c1.c.f2936b;
        }
    }

    @Override // d0.h1
    public final void b() {
        z zVar;
        long j = this.f20415e;
        b1 b1Var = this.f20414d;
        if (!e1.a(b1Var, j) || (zVar = ((d1) b1Var).f21288h) == null) {
            return;
        }
        zVar.invoke();
    }

    @Override // d0.h1
    public final void e(long j) {
        r rVar = (r) this.f20413c.invoke();
        if (rVar == null || !rVar.i()) {
            return;
        }
        b1 b1Var = this.f20414d;
        if (e1.a(b1Var, this.f20415e)) {
            long jG = c1.c.g(this.f20412b, j);
            this.f20412b = jG;
            long jG2 = c1.c.g(this.f20411a, jG);
            if (((d1) b1Var).b(rVar, jG2, this.f20411a, u.f21453g, true)) {
                this.f20411a = jG2;
                this.f20412b = c1.c.f2936b;
            }
        }
    }

    @Override // d0.h1
    public final void onCancel() {
        z zVar;
        long j = this.f20415e;
        b1 b1Var = this.f20414d;
        if (!e1.a(b1Var, j) || (zVar = ((d1) b1Var).f21288h) == null) {
            return;
        }
        zVar.invoke();
    }

    @Override // d0.h1
    public final void c() {
    }

    @Override // d0.h1
    public final void d() {
    }
}
