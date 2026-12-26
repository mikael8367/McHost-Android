package x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 implements r1.c, r1.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0.a1 f35153a = l0.p.M(new a0(), l0.o0.f26392e);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h1 f35154b;

    public e1(h1 h1Var) {
        this.f35154b = h1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e1) {
            return kotlin.jvm.internal.m.a(((e1) obj).f35154b, this.f35154b);
        }
        return false;
    }

    @Override // r1.f
    public final r1.h getKey() {
        return l1.f35219a;
    }

    @Override // r1.f
    public final Object getValue() {
        return (h1) this.f35153a.getValue();
    }

    public final int hashCode() {
        return this.f35154b.hashCode();
    }

    @Override // r1.c
    public final void l(r1.g gVar) {
        this.f35153a.setValue(new d1(this.f35154b, (h1) gVar.d(l1.f35219a)));
    }
}
