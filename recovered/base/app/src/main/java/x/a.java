package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l0.a1 f35127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l0.a1 f35128d;

    public a(int i4, String str) {
        this.f35125a = i4;
        this.f35126b = str;
        l0.o0 o0Var = l0.o0.f26392e;
        this.f35127c = l0.p.M(x2.c.f35313e, o0Var);
        this.f35128d = l0.p.M(Boolean.TRUE, o0Var);
    }

    @Override // x.h1
    public final int a(m2.b bVar, m2.l lVar) {
        return e().f35314a;
    }

    @Override // x.h1
    public final int b(m2.b bVar, m2.l lVar) {
        return e().f35316c;
    }

    @Override // x.h1
    public final int c(m2.b bVar) {
        return e().f35317d;
    }

    @Override // x.h1
    public final int d(m2.b bVar) {
        return e().f35315b;
    }

    public final x2.c e() {
        return (x2.c) this.f35127c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f35125a == ((a) obj).f35125a;
        }
        return false;
    }

    public final void f(e3.z0 z0Var, int i4) {
        int i10 = this.f35125a;
        if (i4 == 0 || (i4 & i10) != 0) {
            this.f35127c.setValue(z0Var.f20619a.f(i10));
            this.f35128d.setValue(Boolean.valueOf(z0Var.f20619a.p(i10)));
        }
    }

    public final int hashCode() {
        return this.f35125a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f35126b);
        sb2.append('(');
        sb2.append(e().f35314a);
        sb2.append(", ");
        sb2.append(e().f35315b);
        sb2.append(", ");
        sb2.append(e().f35316c);
        sb2.append(", ");
        return com.google.android.recaptcha.internal.a.n(sb2, e().f35317d, ')');
    }
}
