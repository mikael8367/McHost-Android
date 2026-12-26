package f0;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m2.b f21252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f21253c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a1(m2.b bVar, l0.t0 t0Var, int i4) {
        super(1);
        this.f21251a = i4;
        this.f21252b = bVar;
        this.f21253c = t0Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f21251a) {
            case 0:
                long j = ((m2.g) obj).f28108a;
                float fB = m2.g.b(j);
                m2.b bVar = this.f21252b;
                this.f21253c.setValue(new m2.k(cf.e1.a(bVar.d0(fB), bVar.d0(m2.g.a(j)))));
                return vf.r.f34459a;
            case 1:
                z0 z0Var = new z0(0, (kg.a) obj);
                a1 a1Var = new a1(this.f21252b, this.f21253c, 0);
                if (u.w0.a()) {
                    return u.w0.b(z0Var, a1Var, Build.VERSION.SDK_INT == 28 ? u.i1.f33090b : u.i1.f33091c);
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            case 2:
                long j10 = ((m2.g) obj).f28108a;
                float fB2 = m2.g.b(j10);
                m2.b bVar2 = this.f21252b;
                this.f21253c.setValue(new m2.k(cf.e1.a(bVar2.d0(fB2), bVar2.d0(m2.g.a(j10)))));
                return vf.r.f34459a;
            default:
                z0 z0Var2 = new z0(1, (kg.a) obj);
                a1 a1Var2 = new a1(this.f21252b, this.f21253c, 2);
                if (u.w0.a()) {
                    return u.w0.b(z0Var2, a1Var2, Build.VERSION.SDK_INT == 28 ? u.i1.f33090b : u.i1.f33091c);
                }
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }
}
