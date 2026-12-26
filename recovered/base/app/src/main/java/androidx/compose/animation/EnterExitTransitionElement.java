package androidx.compose.animation;

import kotlin.jvm.internal.m;
import s.b0;
import s.c0;
import s.d0;
import s.v;
import s1.s0;
import t.t0;
import t.y0;
import x0.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class EnterExitTransitionElement extends s0 {
    public final v C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f1082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f1083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f1084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t0 f1085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c0 f1086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f1087f;

    public EnterExitTransitionElement(y0 y0Var, t0 t0Var, t0 t0Var2, t0 t0Var3, c0 c0Var, d0 d0Var, v vVar) {
        this.f1082a = y0Var;
        this.f1083b = t0Var;
        this.f1084c = t0Var2;
        this.f1085d = t0Var3;
        this.f1086e = c0Var;
        this.f1087f = d0Var;
        this.C = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EnterExitTransitionElement)) {
            return false;
        }
        EnterExitTransitionElement enterExitTransitionElement = (EnterExitTransitionElement) obj;
        return m.a(this.f1082a, enterExitTransitionElement.f1082a) && m.a(this.f1083b, enterExitTransitionElement.f1083b) && m.a(this.f1084c, enterExitTransitionElement.f1084c) && m.a(this.f1085d, enterExitTransitionElement.f1085d) && m.a(this.f1086e, enterExitTransitionElement.f1086e) && m.a(this.f1087f, enterExitTransitionElement.f1087f) && m.a(this.C, enterExitTransitionElement.C);
    }

    @Override // s1.s0
    public final n f() {
        return new b0(this.f1082a, this.f1083b, this.f1084c, this.f1085d, this.f1086e, this.f1087f, this.C);
    }

    @Override // s1.s0
    public final int hashCode() {
        int iHashCode = this.f1082a.hashCode() * 31;
        t0 t0Var = this.f1083b;
        int iHashCode2 = (iHashCode + (t0Var == null ? 0 : t0Var.hashCode())) * 31;
        t0 t0Var2 = this.f1084c;
        int iHashCode3 = (iHashCode2 + (t0Var2 == null ? 0 : t0Var2.hashCode())) * 31;
        t0 t0Var3 = this.f1085d;
        return this.C.hashCode() + ((this.f1087f.f31705a.hashCode() + ((this.f1086e.f31696a.hashCode() + ((iHashCode3 + (t0Var3 != null ? t0Var3.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    @Override // s1.s0
    public final void m(n nVar) {
        b0 b0Var = (b0) nVar;
        b0Var.J = this.f1082a;
        b0Var.K = this.f1083b;
        b0Var.L = this.f1084c;
        b0Var.M = this.f1085d;
        b0Var.N = this.f1086e;
        b0Var.O = this.f1087f;
        b0Var.P = this.C;
    }

    public final String toString() {
        return "EnterExitTransitionElement(transition=" + this.f1082a + ", sizeAnimation=" + this.f1083b + ", offsetAnimation=" + this.f1084c + ", slideAnimation=" + this.f1085d + ", enter=" + this.f1086e + ", exit=" + this.f1087f + ", graphicsLayerBlock=" + this.C + ')';
    }
}
