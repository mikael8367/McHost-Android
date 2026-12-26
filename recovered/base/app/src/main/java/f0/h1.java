package f0;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h1 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f21326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f21329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f21330e;

    public h1(boolean z2, int i4, int i10, s sVar, q qVar) {
        this.f21326a = z2;
        this.f21327b = i4;
        this.f21328c = i10;
        this.f21329d = sVar;
        this.f21330e = qVar;
    }

    @Override // f0.m0
    public final boolean a() {
        return this.f21326a;
    }

    @Override // f0.m0
    public final q b() {
        return this.f21330e;
    }

    @Override // f0.m0
    public final s c() {
        return this.f21329d;
    }

    @Override // f0.m0
    public final q d() {
        return this.f21330e;
    }

    @Override // f0.m0
    public final int e() {
        return this.f21328c;
    }

    @Override // f0.m0
    public final q g() {
        return this.f21330e;
    }

    @Override // f0.m0
    public final Map h(s sVar) {
        boolean z2 = sVar.f21441c;
        r rVar = sVar.f21440b;
        r rVar2 = sVar.f21439a;
        if ((z2 && rVar2.f21433b >= rVar.f21433b) || (!z2 && rVar2.f21433b <= rVar.f21433b)) {
            return wf.a0.k0(new vf.g(Long.valueOf(this.f21330e.f21424a), sVar));
        }
        throw new IllegalStateException(("unexpectedly miss-crossed selection: " + sVar).toString());
    }

    @Override // f0.m0
    public final int i() {
        return this.f21330e.b();
    }

    @Override // f0.m0
    public final q j() {
        return this.f21330e;
    }

    @Override // f0.m0
    public final int k() {
        return this.f21327b;
    }

    @Override // f0.m0
    public final boolean l(m0 m0Var) {
        if (this.f21329d == null || m0Var == null || !(m0Var instanceof h1)) {
            return true;
        }
        h1 h1Var = (h1) m0Var;
        if (this.f21326a != h1Var.f21326a) {
            return true;
        }
        q qVar = h1Var.f21330e;
        q qVar2 = this.f21330e;
        return (qVar2.f21424a == qVar.f21424a && qVar2.f21426c == qVar.f21426c && qVar2.f21427d == qVar.f21427d) ? false : true;
    }

    @Override // f0.m0
    public final int m() {
        return 1;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SingleSelectionLayout(isStartHandle=");
        sb2.append(this.f21326a);
        sb2.append(", crossed=");
        q qVar = this.f21330e;
        sb2.append(com.google.android.recaptcha.internal.a.v(qVar.b()));
        sb2.append(", info=\n\t");
        sb2.append(qVar);
        sb2.append(')');
        return sb2.toString();
    }

    @Override // f0.m0
    public final void f(kg.c cVar) {
    }
}
