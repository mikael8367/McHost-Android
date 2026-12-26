package androidx.compose.foundation.layout;

import kg.e;
import kotlin.jvm.internal.n;
import s.f0;
import s1.s0;
import t.f;
import x.n1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class WrapContentElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f1150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1151c;

    /* JADX WARN: Multi-variable type inference failed */
    public WrapContentElement(int i4, e eVar, Object obj) {
        this.f1149a = i4;
        this.f1150b = (n) eVar;
        this.f1151c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WrapContentElement.class != obj.getClass()) {
            return false;
        }
        WrapContentElement wrapContentElement = (WrapContentElement) obj;
        return this.f1149a == wrapContentElement.f1149a && this.f1151c.equals(wrapContentElement.f1151c);
    }

    @Override // s1.s0
    public final x0.n f() {
        n1 n1Var = new n1();
        n1Var.J = this.f1149a;
        n1Var.K = this.f1150b;
        return n1Var;
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1151c.hashCode() + f0.f(f.d(this.f1149a) * 31, 31, false);
    }

    @Override // s1.s0
    public final void m(x0.n nVar) {
        n1 n1Var = (n1) nVar;
        n1Var.J = this.f1149a;
        n1Var.K = this.f1150b;
    }
}
