package androidx.compose.foundation;

import kg.c;
import kotlin.jvm.internal.n;
import m2.e;
import m2.g;
import s.f0;
import s1.s0;
import u.g1;
import u.v0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class MagnifierElement extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f1102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f1103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g1 f1105d;

    /* JADX WARN: Multi-variable type inference failed */
    public MagnifierElement(c cVar, c cVar2, long j, g1 g1Var) {
        this.f1102a = (n) cVar;
        this.f1103b = (n) cVar2;
        this.f1104c = j;
        this.f1105d = g1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MagnifierElement)) {
            return false;
        }
        this.f1102a.equals(((MagnifierElement) obj).f1102a);
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kg.c, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r2v0, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // s1.s0
    public final x0.n f() {
        return new v0(this.f1102a, this.f1103b, this.f1104c, this.f1105d);
    }

    @Override // s1.s0
    public final int hashCode() {
        int iF = f0.f(f0.d(Float.NaN, this.f1102a.hashCode() * 961, 31), 31, true);
        int i4 = g.f28107d;
        return this.f1105d.hashCode() + ((this.f1103b.hashCode() + f0.f(f0.d(Float.NaN, f0.d(Float.NaN, f0.g(iF, this.f1104c, 31), 31), 31), 31, true)) * 31);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    @Override // s1.s0
    public final void m(x0.n nVar) {
        v0 v0Var = (v0) nVar;
        v0Var.getClass();
        long j = v0Var.L;
        g1 g1Var = v0Var.M;
        v0Var.J = this.f1102a;
        long j10 = this.f1104c;
        v0Var.L = j10;
        v0Var.K = this.f1103b;
        g1 g1Var2 = this.f1105d;
        v0Var.M = g1Var2;
        if (v0Var.P == null || !g1Var2.a()) {
            v0Var.z0();
        } else {
            int i4 = g.f28107d;
            if (j10 != j || !e.a(Float.NaN, Float.NaN) || !e.a(Float.NaN, Float.NaN) || !g1Var2.equals(g1Var)) {
                v0Var.z0();
            }
        }
        v0Var.A0();
    }
}
