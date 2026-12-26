package androidx.compose.foundation;

import kotlin.jvm.internal.m;
import s.f0;
import s1.s0;
import u.n1;
import u.o1;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLayoutElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n1 f1106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1107b;

    public ScrollingLayoutElement(n1 n1Var, boolean z2) {
        this.f1106a = n1Var;
        this.f1107b = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return m.a(this.f1106a, scrollingLayoutElement.f1106a) && this.f1107b == scrollingLayoutElement.f1107b;
    }

    @Override // s1.s0
    public final n f() {
        o1 o1Var = new o1();
        o1Var.J = this.f1106a;
        o1Var.K = this.f1107b;
        return o1Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return Boolean.hashCode(this.f1107b) + f0.f(this.f1106a.hashCode() * 31, 31, false);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        o1 o1Var = (o1) nVar;
        o1Var.J = this.f1106a;
        o1Var.K = this.f1107b;
    }
}
