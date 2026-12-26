package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g1 implements h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0.a1 f35161b;

    public g1(k0 k0Var, String str) {
        this.f35160a = str;
        this.f35161b = l0.p.M(k0Var, l0.o0.f26392e);
    }

    @Override // x.h1
    public final int a(m2.b bVar, m2.l lVar) {
        return e().f35207a;
    }

    @Override // x.h1
    public final int b(m2.b bVar, m2.l lVar) {
        return e().f35209c;
    }

    @Override // x.h1
    public final int c(m2.b bVar) {
        return e().f35210d;
    }

    @Override // x.h1
    public final int d(m2.b bVar) {
        return e().f35208b;
    }

    public final k0 e() {
        return (k0) this.f35161b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g1) {
            return kotlin.jvm.internal.m.a(e(), ((g1) obj).e());
        }
        return false;
    }

    public final void f(k0 k0Var) {
        this.f35161b.setValue(k0Var);
    }

    public final int hashCode() {
        return this.f35160a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f35160a);
        sb2.append("(left=");
        sb2.append(e().f35207a);
        sb2.append(", top=");
        sb2.append(e().f35208b);
        sb2.append(", right=");
        sb2.append(e().f35209c);
        sb2.append(", bottom=");
        return com.google.android.recaptcha.internal.a.n(sb2, e().f35210d, ')');
    }
}
