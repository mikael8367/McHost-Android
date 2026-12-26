package s;

import t.b1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.jvm.internal.n f31733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b1 f31734b;

    /* JADX WARN: Multi-variable type inference failed */
    public l0(kg.c cVar, b1 b1Var) {
        this.f31733a = (kotlin.jvm.internal.n) cVar;
        this.f31734b = b1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return this.f31733a.equals(l0Var.f31733a) && this.f31734b.equals(l0Var.f31734b);
    }

    public final int hashCode() {
        return this.f31734b.hashCode() + (this.f31733a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f31733a + ", animationSpec=" + this.f31734b + ')';
    }
}
