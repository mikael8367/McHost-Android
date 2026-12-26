package androidx.compose.foundation;

import d1.m0;
import d1.o0;
import kotlin.jvm.internal.m;
import m2.e;
import s1.s0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNodeElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f1093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f1094c;

    public BorderModifierNodeElement(float f10, o0 o0Var, m0 m0Var) {
        this.f1092a = f10;
        this.f1093b = o0Var;
        this.f1094c = m0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        return e.a(this.f1092a, borderModifierNodeElement.f1092a) && this.f1093b.equals(borderModifierNodeElement.f1093b) && m.a(this.f1094c, borderModifierNodeElement.f1094c);
    }

    @Override // s1.s0
    public final n f() {
        return new u.m(this.f1092a, this.f1093b, this.f1094c);
    }

    @Override // s1.s0
    public final int hashCode() {
        return this.f1094c.hashCode() + ((this.f1093b.hashCode() + (Float.hashCode(this.f1092a) * 31)) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        u.m mVar = (u.m) nVar;
        float f10 = mVar.M;
        a1.b bVar = mVar.P;
        float f11 = this.f1092a;
        if (!e.a(f10, f11)) {
            mVar.M = f11;
            bVar.z0();
        }
        o0 o0Var = mVar.N;
        o0 o0Var2 = this.f1093b;
        if (!m.a(o0Var, o0Var2)) {
            mVar.N = o0Var2;
            bVar.z0();
        }
        m0 m0Var = mVar.O;
        m0 m0Var2 = this.f1094c;
        if (m.a(m0Var, m0Var2)) {
            return;
        }
        mVar.O = m0Var2;
        bVar.z0();
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) e.b(this.f1092a)) + ", brush=" + this.f1093b + ", shape=" + this.f1094c + ')';
    }
}
